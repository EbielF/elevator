import java.util.ArrayList;

/**
 * One elevator car. Each call to step() is one tick of time, and in one
 * tick the elevator does exactly one of these actions:
 *     "UP"     move up one floor
 *     "DOWN"   move down one floor
 *     "OPEN"   open the doors
 *     "CLOSE"  close the doors
 *     "WAIT"   do nothing (idle, or holding the doors open)
 *
 * Team: Elevator
 * Do NOT change the constants or method headers -- other students' code depends on them.
 * You may add private helper methods.
 */
public class Elevator
{
    public static final int UP = 1;
    public static final int DOWN = -1;
    public static final int IDLE = 0;

    /** Number of WAIT ticks between OPEN and CLOSE. */
    public static final int DOOR_WAIT_TICKS = 1;

    private int id;
    private int currentFloor;
    private int direction;          // UP, DOWN or IDLE
    private boolean doorsOpen;
    private int doorTimer;          // WAIT ticks left before the doors close
    private ArrayList<Integer> stops;
    private String lastAction;

    public Elevator(int id, int startFloor)
    {
        // TODO: initialize every instance variable.
        //       Start IDLE, doors closed, no stops, lastAction "WAIT".
    }

    // ---- Simple getters (finish these first: the Controller needs them!) ----

    public int getId()
    {
        // TODO
        return 0;
    }

    public int getCurrentFloor()
    {
        // TODO
        return 0;
    }

    /** @return UP, DOWN or IDLE */
    public int getDirection()
    {
        // TODO
        return IDLE;
    }

    public boolean areDoorsOpen()
    {
        // TODO
        return false;
    }

    /** @return the action from the most recent step() */
    public String getLastAction()
    {
        // TODO
        return "WAIT";
    }

    /** @return true if the stop list is empty AND the doors are closed */
    public boolean isIdle()
    {
        // TODO
        return true;
    }

    /** Add a floor to the stop list, unless it is already there. */
    public void addStop(int floor)
    {
        // TODO
    }

    /** @return true if floor is already on the stop list */
    public boolean hasStop(int floor)
    {
        // TODO
        return false;
    }

    /** @return a COPY of the stop list (so nobody else can change ours) */
    public ArrayList<Integer> getStops()
    {
        // TODO
        return new ArrayList<Integer>();
    }

    // ---- The main event ----

    /**
     * Advance one tick and return the action taken. Check these in order:
     *  1. Doors open?  If doorTimer > 0, count it down and "WAIT";
     *                  otherwise close the doors: "CLOSE".
     *  2. Current floor is on the stop list?  Remove it, open the doors,
     *                  set doorTimer = DOOR_WAIT_TICKS: "OPEN".
     *  3. No stops at all?  direction = IDLE: "WAIT".
     *  4. Otherwise pick a direction and move one floor ("UP" or "DOWN"):
     *       - going UP but no stops above   -> switch to DOWN
     *       - going DOWN but no stops below -> switch to UP
     *       - IDLE -> UP if any stop is above, otherwise DOWN
     * Always store the action in lastAction before returning it.
     *
     * Watch out: stops.remove(3) removes the item at INDEX 3.
     *            stops.remove(Integer.valueOf(3)) removes the VALUE 3.
     */
    public String step()
    {
        // TODO
        return "WAIT";
    }
}
