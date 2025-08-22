import processing.core.PApplet;
public class Main extends PApplet {
    /*
    Bells and Whistles
    - Multiple sized boards
    - Accurate looking tiles, bombs, flags, restart button, and numbers
    -Temporarily pause game
     */

    /**The current game of Minesweeper */
    MineSweeper game;

    public static void main(String[] args){
        PApplet.main("Main");
    }
    public void settings(){
        size(900, 875);
    }
    /**
     * Processing SETUP
     * Runs once at start
     */
    public void setup(){

        game = new MineSweeper(0);
    }

    /**
     * Processing DRAW
     * Runs repeatedly
     */
    public void draw(){
        background(0, 0, 0);
        game.draw(this);
    }

    /**
     * Processing KEYPRESSED
     * Runs when a key is pressed
     */
    public void keyPressed(){
        if (key == 'a'){
            game.leftClick(mouseX, mouseY);
        }
        if (key == 'd'){
            game.rightClick(mouseX, mouseY);
        }
        if (key == 'r'){
            game.restart();
        }
        if (key == 'p'){
            game.pauseGame();
        }

        if (key == '1'){
            game.restart(0);
        }
        if (key == '2'){
            game.restart(1);
        }
    }

    /**
     * Processes a mouse click
     * Runs when the mouse is clicked
     */
    public void mouseClicked(){
        if (mouseButton == LEFT){
            game.leftClick(mouseX, mouseY);
        }
        if (mouseButton == RIGHT){
            game.rightClick(mouseX, mouseY);
        }
    }
}