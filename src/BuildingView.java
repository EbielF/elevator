import java.util.ArrayList;

/**
 * Draws the building with Princeton's StdDraw library and turns mouse
 * clicks into button presses. StdDraw.java must be in the project folder.
 *
 * Suggested coordinates (set them up in the constructor):
 *   x: 0 on the left, increasing to the right
 *   y: floor k is the band from y = k to y = k + 1; one extra band on top for the title
 * Suggested columns:  floor number | call buttons | shaft 1 | shaft 2 | ...
 * (ClickTester uses the layout constants below. If you change them, change ClickTester too.)
 *
 * Read the building ONLY through its getters (getFloors, getElevators,
 * getNumFloors, getTick) and the getters on Floor and Elevator.
 * Press buttons ONLY through building.pressHallButton and building.pressCarButton.
 *
 * Team: Graphics
 * Do NOT change the headers of the constructor, draw, listen or handleClick.
 */
public class BuildingView
{
    public static final double BUTTON_X = 1.4;     // x of the call buttons
    public static final double BUTTON_R = 0.18;    // their radius
    public static final double SHAFT_LEFT = 2.2;   // x where the first shaft starts
    public static final double SHAFT_WIDTH = 1.5;

    private Building building;
    private boolean mouseWasDown;

    public BuildingView(Building building)
    {
        this.building = building;
        mouseWasDown = false;
        // TODO: StdDraw.setCanvasSize, setXscale, setYscale, enableDoubleBuffering
    }

    /**
     * Draw one complete frame: clear; for each floor its line, number and
     * call buttons (orange when lit; no up button on the top floor, no down
     * button in the lobby); for each elevator its shaft, its stops, and the
     * car (open and closed must look different); the tick number on top;
     * then StdDraw.show().
     */
    public void draw()
    {
        // TODO
    }

    /**
     * Turn a click at (x, y) into a button press:
     *   on an up/down call button  -> building.pressHallButton(floor, Elevator.UP or Elevator.DOWN)
     *   inside shaft i at floor k  -> building.pressCarButton(i, k)
     * Anywhere else: do nothing.  Hint: (int) y is the floor that was clicked.
     */
    public void handleClick(double x, double y)
    {
        // TODO
    }

    /**
     * PROVIDED -- you don't need to change this.
     * Waits about ms milliseconds, checking the mouse every 10 ms, and calls
     * handleClick once for each new click.
     */
    public void listen(int ms)
    {
        for (int waited = 0; waited < ms; waited += 10)
        {
            boolean down = StdDraw.isMousePressed();
            if (down && !mouseWasDown)
            {
                handleClick(StdDraw.mouseX(), StdDraw.mouseY());
                draw();   // show the lit button right away
            }
            mouseWasDown = down;
            StdDraw.pause(10);
        }
    }
}
