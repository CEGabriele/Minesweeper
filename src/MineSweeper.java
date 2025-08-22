import processing.core.PApplet;
import processing.core.PConstants;

public class MineSweeper {
    /** the timer for a game of minesweeper*/
    Timer timer;
    /** All the tiles for a game of minesweeper*/
    Tile [][] grid;
    /** Number of flags remaining to theoretically cover all mines*/
    int flagsRemaining;
    /**The number of mines in this game of minesweeper*/
    int numberOfMines;

    public MineSweeper(){
        restart();
    }

    public MineSweeper(int level){
        restart(level);
    }

    /**
     * Places a flag on the board or removed a flag, changes number of remaining flags
     * @param r row in which to toggle the flag
     * @param c column in which to toggle the flag
     */
    public void placeFlag(int r, int c){
        flagsRemaining += grid[r][c].toggleFlag();
    }


    /**
     * Populates the board by placing mines and generating clues for each spot
     * @param r row to put the first click at
     * @param c col to put the first click at
     */
    private void populateBoard(int r, int c){
        grid[r][c] = new Tile(0, false);
        if (r > 0){
            if (c>0){
                grid[r-1][c-1] = new Tile(-2, false);
            }
            grid[r-1][c] = new Tile(-2, false);
            if (c!=grid.length-1){
                grid[r-1][c+1] = new Tile(-2, false);
            }
        }
        if (r != grid.length-1){
            if (c>0){
                grid[r+1][c-1] = new Tile(-2, false);
            }
            grid[r+1][c] = new Tile(-2, false);
            if (c!=grid.length-1){
                grid[r+1][c+1] = new Tile(-2, false);
            }
        }
        if (c>0){
            grid[r][c-1] = new Tile(-2, false);
        }
        if (c!=grid.length-1){
            grid[r][c+1] = new Tile(-2, false);
        }

        for (int i=0; i<numberOfMines; i++){
            placeMine();
        }
        generateClues();
        open(r, c);
    }

    /**
     * Finds a valid position for a mine on the grid and places it
     */
    private void placeMine(){
        int row = (int) (Math.random()*grid.length);
        int col = (int) (Math.random()*grid.length);
        while (grid[row][col].getSurrounding() != -1 || grid[row][col].isMine()){
            row = (int) (Math.random()*grid.length);
            col = (int) (Math.random()*grid.length);
        }
        grid[row][col].setMine();

    }

    /**
     * Opens a spot on the grid if it is valid and currently closed. Will also open surrounding tiles if the spot has zero surrounding mines
     * @param r the row of the tile
     * @param c the column of the tile
     */
    private void open(int r, int c){
        if (r < 0 || r >= grid.length || c<0 || c>=grid.length || grid[r][c].isFlagged() || grid[r][c].isOpened()){
            return;
        }
        else{
            grid[r][c].open();
            if (grid[r][c].getSurrounding() == 0){
                open(r-1, c-1);
                open(r-1, c);
                open(r-1, c+1);
                open(r+1, c-1);
                open(r+1, c);
                open(r+1, c+1);
                open(r, c-1);
                open(r, c+1);
            }
        }
    }

    /**
     * Generates the hints for each tile based on the number of mines that surround the tile
     */
    private void generateClues(){
        for (int r=0; r< grid.length; r++){
            for(int c=0; c<grid[0].length; c++){
                if (grid[r][c].isMine()){
                    grid[r][c].setNumberOfSurroundingMines(-1);
                }
                else{
                    int count = 0;

                    if (r >0){
                        if (c>0){
                            if (grid[r-1][c-1].isMine()){
                                count +=1;
                            }
                        }
                        if (grid[r-1][c].isMine()){
                            count +=1;
                        }

                        if (c!=grid.length-1){
                            if (grid[r-1][c+1].isMine()){
                                count +=1;
                            }
                        }
                    }
                    if (r != grid.length-1){
                        if (c>0){
                            if (grid[r+1][c-1].isMine()){
                                count +=1;
                            }
                        }
                        if (grid[r+1][c].isMine()){
                            count +=1;
                        }

                        if (c!=grid.length-1){
                            if (grid[r+1][c+1].isMine()){
                                count +=1;
                            }
                        }
                    }

                    if (c>0){
                        if (grid[r][c-1].isMine()){
                            count +=1;
                        }
                    }

                    if (c!=grid.length-1){
                        if (grid[r][c+1].isMine()){
                            count +=1;
                        }
                    }
                    grid[r][c].setNumberOfSurroundingMines(count);
                }
            }
        }
    }

    /**
     * Restarts the game by setting all instance variables
     */
    public void restart(){
        timer = new Timer();
        grid = new Tile[16][16];
        for(int r=0; r<16; r++){
            for (int c=0; c<16; c++){
                grid[r][c] = new Tile(-1, false);
            }
        }

        numberOfMines = 40;
        flagsRemaining = numberOfMines;
    }

    /**
     * Restarts the game by setting all instance variables
     * @param level at which the game will be played at 0 = easy, 1 = harder
     */
    public void restart(int level){
        if (level == 0){
            timer = new Timer();
            grid = new Tile[9][9];

            numberOfMines = 10;
            flagsRemaining = numberOfMines;
        }
        else{
            timer = new Timer();
            grid = new Tile[16][16];

            numberOfMines = 40;
            flagsRemaining = numberOfMines;
        }

        for(int r=0; r<grid.length; r++){
            for (int c=0; c<grid[0].length; c++){
                grid[r][c] = new Tile(-1, false);
            }
        }
    }

    /**
     * Draws the current state of the game to the PApplet p
     * @param p The PApplet to display the game on
     */
    public void draw(PApplet p){
        //game paused
        if (!isGameOver() && !timer.isRunning() && timer.getSavedTime() > 0){
            p.fill(255, 255, 0);
            p.text("Game Paused", 420, 430);
        }


        else{
            if (isGameOver()){
                timer.stop();
            }
            timer.draw(p, 820, 40);

            p.fill(255, 0, 0);
            p.text(flagsRemaining+"", 25, 40);

            for (int r=0; r< grid.length; r++){
                for (int c=0; c<grid[0].length; c++){
                    grid[r][c].draw(p, r*50+50, c*50+60, 50);
                }
            }

            p.strokeWeight(5);
            p.stroke(128, 128, 128);
            p.fill(192, 192, 192);
            p.rect(430, 10, 40, 40);
            p.strokeWeight(1);
            p.stroke(0, 0, 0);
            p.fill(255, 255, 0);
            p.circle(450, 30, 30);
            p.noFill();


            if (!isGameOver()){
                p.strokeWeight(3);
                p.stroke(0, 0, 0);
                p.arc(450, 35, 10, 10, 0, PConstants.PI);
                p.fill(0, 0, 0);
                p.strokeWeight(0);
                p.circle(445, 27, 5);
                p.circle(455, 27, 5);
            }
            else if (gameLost()){
                p.strokeWeight(3);
                p.stroke(0, 0, 0);
                p.arc(450, 37, 10, 10, PConstants.PI, PConstants.TWO_PI);
                p.fill(0, 0, 0);
                p.strokeWeight(0);
                p.circle(445, 27, 5);
                p.circle(455, 27, 5);

                p.fill(255, 0, 0);
                p.strokeWeight(10);
                p.stroke(100, 0, 0);
                p.rect(100, 700, 600, 100);
                p.fill(100, 0, 0);
                p.text("Game lost!", 350, 770);

            } else{
                p.strokeWeight(3);
                p.stroke(0, 0, 0);
                p.arc(450, 35, 10, 10, 0, PConstants.PI);
                p.fill(0, 0, 0);
                p.strokeWeight(0);
                p.rect(440, 25, 7, 7);
                p.rect(454, 25, 7, 7);
                p.strokeWeight(3);
                p.line(442, 28, 454, 28);

                p.fill(0, 255, 0);
                p.strokeWeight(10);
                p.stroke(0, 100, 0);
                p.rect(100, 700, 600, 100);
                p.fill(0, 100, 0);
                p.text("Game won in " + timer.getSavedTime()+" seconds!", 190, 770);

            }
        }

    }

    /**
     * Indicates if the game is over
     * @return true if any revealed mines or all non-mines opened, otherwise false
     */
    private boolean isGameOver(){
        return gameLost() || gameWon();
    }

    /**
     * Indicates if the game has been won
     * @return true if the player has opened all non-mines, otherwise false
     */
    private boolean gameWon(){
        int count = 0;

        for (Tile[] row : grid) {
            for (Tile tile: row) {
                if (tile.isOpened()) {
                    if (tile.isMine()) {
                        return false;
                    } else {
                        count += 1;
                    }
                }
            }
        }

        return count == grid.length*grid.length - numberOfMines;
    }

    /**
     * Indicates if the game has been lost
     * @return true if the player has opened a mine, otherwise false
     */
    private boolean gameLost(){
        int count = 0;

        for (Tile[] row : grid) {
            for (Tile tile: row) {
                if (tile.isOpened()) {
                    if (tile.isMine()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Processes a left click by the user at location x,y
     * Opens tile, resets game, or sweeps valid open locations
     * @param x X coordinate mouse location
     * @param y Y coordinate mouse location
     */
    public void leftClick(int x, int y){
        if (x >= 430 && x<= 470 && y>= 10 && y<= 50){
            restart();
        }

        else if (findRow(x) >= 0 && findRow(x)<grid.length && findCol(y) >= 0 && findCol(y)<grid.length) {
            if (!timer.isRunning() && timer.getSavedTime() == 0) {
                populateBoard(findRow(x), findCol(y));
                timer.start();
            } else if (timer.isRunning() && grid[findRow(x)][findCol(y)].isOpened()) {
                sweep(findRow(x), findCol(y));
            } else {
                if (timer.isRunning()){
                    open(findRow(x), findCol(y));
                }
            }
        }
    }


    /**
     * Opens all surrounding spots if there is a correct number of flagged spots
     * @param r row of the tile to sweep
     * @param c column of the tile to sweep
     */
    public void sweep(int r, int c){
        if (countSurroundingFlags(r,c) == grid[r][c].getSurrounding()){
            open(r-1, c-1);
            open(r-1, c);
            open(r-1, c+1);
            open(r+1, c-1);
            open(r+1, c);
            open(r+1, c+1);
            open(r, c-1);
            open(r, c+1);
        }
    }

    /**
     * Processes a right click by the user at location x,y
     * Opens tile, resets game, or sweeps valid open locations
     * @param x X coordinate mouse location
     * @param y Y coordinate mouse location
     */
    public void rightClick(int x, int y){
        placeFlag(findRow(x), findCol(y));

    }

    /**
     * Determines which row of the grid the click was made in
     * @param x the x coordinate to be converted to row
     * @return row of the 2d array
     */
    private int findRow(int x){
        return x / 50 -1;
    }

    /**
     * Determines which col of the grid the click was made in
     * @param y the y coordinate to be converted to a column
     * @return col of the 2d array
     */
    private int findCol(int y){
        return (y-60)/50;
    }

    /**
     * Counts the number of flags surrounding a tile
     * @param r row of the tile to look at
     * @param c column of the tile to look at
     * @return number of flags adjacent to the tile at r, c
     */
    public int countSurroundingFlags(int r, int c) {
        int count = 0;
        if (r > 0) {
            if (c > 0) {
                if (grid[r - 1][c - 1].isFlagged()) {
                    count += 1;
                }
            }
            if (grid[r - 1][c].isFlagged()) {
                count += 1;
            }

            if (c != grid.length - 1) {
                if (grid[r - 1][c + 1].isFlagged()) {
                    count += 1;
                }
            }
        }
        if (r != grid.length - 1) {
            if (c > 0) {
                if (grid[r + 1][c - 1].isFlagged()) {
                    count += 1;
                }
            }
            if (grid[r + 1][c].isFlagged()) {
                count += 1;
            }

            if (c != grid.length - 1) {
                if (grid[r + 1][c + 1].isFlagged()) {
                    count += 1;
                }
            }
        }
        if (c > 0) {
            if (grid[r][c - 1].isFlagged()) {
                count += 1;
            }
        }
        if (c != grid.length - 1) {
            if (grid[r][c + 1].isFlagged()) {
                count += 1;
            }
        }
        return count;
    }

    /**
     * Pauses or unpauses the game
     */
    public void pauseGame(){
        if (timer.isRunning()){
            timer.stop();
        }else{
            timer.start();
        }
    }



}
