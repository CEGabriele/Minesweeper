import processing.core.PApplet;
public class Tile {
    /** The clue for this tile*/
    int numberOfSurroundingMines;
    /**Whether this tile contains a mine */
    boolean isMine;

    /** The state of this Tile, closed, open or flagged */
    int state;

    private final static int CLOSED = 0;
    private final static int OPEN = 1;
    private final static int FLAGGED = 2;


    public Tile(){
        state = CLOSED;
        isMine = false;
        numberOfSurroundingMines = 0;
    }

    public Tile(int surrounding, boolean isMine){
        this.isMine = isMine();
        numberOfSurroundingMines = surrounding;
        state = CLOSED;
    }

    /**
     * Opens a previously closed tile
     */
    public void open(){
        if (state == CLOSED)
            state = OPEN;
    }

    public int getSurrounding(){
        return numberOfSurroundingMines;
    }

    /**
     * Flags closed spots and closes flagged spots
     */
    public int toggleFlag(){
        if (state == CLOSED) {
            state = FLAGGED;
            return -1;
        }
        else if (state == FLAGGED) {
            state = CLOSED;
            return 1;
        }
        return 0;
    }

    /**
     * True if Tile contains a mine
     * @return true if has mine, false otherwise
     */
    public boolean isMine(){
        return isMine;
    }

    public void setMine(){
        isMine = true;
    }

    /**
     * True if Tile is not opened
     * @return true if not opened, false otherwise
     */
    public boolean isClosed(){
        return state != OPEN;
    }

    /**
     * True if Tile is  opened
     * @return true if opened, false otherwise
     */
    public boolean isOpened(){
        return state == OPEN;
    }

    /**
     * True if this Tile is flagged
     * @return true if flagged, false otherwise
     */
    public boolean isFlagged(){
        return state == FLAGGED;
    }

    /**
     * Draws this Tile at the specified location in the state of the Tile
     * @param p The PApplet to draw on
     * @param x The x location of the upper left corner of the tile
     * @param y The y location of the upper left corner of the tile
     * @param size The height and width of the tile
     */
    public void draw (PApplet p, int x, int y, int size) {
        p.stroke(128, 128, 128);
        p.strokeWeight(5);


        if (isOpened()){
            p.fill(192, 192, 192);
            p.rect(x, y, size, size);
            if (numberOfSurroundingMines > 0){
                int[][] colors = {{0,0,0}, {0,0,243}, {54, 124, 33}, {231, 51, 35}, {1, 0, 124}, {119, 21, 12}, {55, 126, 126}, {0, 0, 0}, {128, 128, 128}};
                p.fill(colors[numberOfSurroundingMines][0], colors[numberOfSurroundingMines][1], colors[numberOfSurroundingMines][2]);
                p.textSize(25);
                p.text(numberOfSurroundingMines+"", x+20, y+30);
            }
            if (isMine){
                drawMine(p, x, y);


            }
        }
        else {
            p.fill(192, 192, 192);
            p.rect(x, y, size, size);
            p.stroke(255, 255, 255);
            p.line(x+5, y+5, x+5, y+45);
            p.line(x+5, y+5, x+45, y+5);

            if (isFlagged()){
                drawFlag(p, x, y);
            }
        }

    }

    public void drawFlag(PApplet p, int x, int y){
        p.strokeWeight(5);
        p.fill(255, 0, 0);
        p.stroke(0, 0, 0);
        p.line(x+15, y+40, x+40, y+40);
        p.line(x+20, y+35, x+35, y+35);
        p.line(x+27, y+35, x+27, y+20);
        p.strokeWeight(0);
        p.stroke(255, 0, 0);
        p.fill(255, 0, 0);
        p.triangle(x+30, y+25, x+30, y+10, x+15, y+17);
    }

    public void drawMine(PApplet p, int x, int y){
        p.fill(0, 0, 0);
        p.stroke(0, 0, 0);
        p.strokeWeight(2);
        p.circle(x+25, y+25, 15);
        p.line(x+25, y+32, x+25, y+39);
        p.line(x+28, y+28, x+35, y+35);
        p.line(x+32, y+25, x+39, y+25);
        p.line(x+28, y+21, x+35, y+14);
        p.line(x+25, y+18, x+25, y+11);
        p.line(x+21, y+21, x+14, y+14);
        p.line(x+18, y+25, x+11, y+25);
        p.line(x+21, y+28, x+14, y+35);
    }




    public void setNumberOfSurroundingMines(int numberOfSurroundingMines){
        this.numberOfSurroundingMines = numberOfSurroundingMines;
    }




}
