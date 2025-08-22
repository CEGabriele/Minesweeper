import processing.core.PApplet;

public class Timer {
    /** The time when the Timer started */
    private long startTime;
    /** whether the timer is still running */
    private boolean isRunning;
    /**Stores time if Timer not running */
    private int savedTime;

    public Timer(){
        isRunning = false;
        savedTime = 0;
    }

    /**
     * Starts the timer
     */
    public void start(){
        startTime = System.currentTimeMillis();
        isRunning = true;
    }

    /**
     * Stops the timer and stores previous time
     */
    public void stop(){
        savedTime = read();
        isRunning = false;
    }

    /**
     * Returns the current duration of the timer
     * @return The number of seconds since the timer was started
     */
    public int read(){
        if (isRunning()) {
            return (int) ((System.currentTimeMillis() - startTime) / 1000) + savedTime ;

        } else{
            return (int) savedTime;
        }
    }

    /**
     * Draws the current time at the specified location
     * @param p The PApplet to draw on
     * @param x The upper left X coordinate to draw at
     * @param y The upper left Y coordinate to draw at
     */
    public void draw(PApplet p, int x, int y){
        p.fill(255, 0, 0);
        p.textSize(40);
        p.text(read()+"s", x, y);
    }


    /**
     * Returns whether the timer is currently running
     * @return true if running, false if not
     */
    public boolean isRunning() {
        return isRunning;
    }

    /**
     * Returns the time that is currently saved by the timer
     * @return the saved time
     */
    public int getSavedTime(){
        return savedTime;
    }

}
