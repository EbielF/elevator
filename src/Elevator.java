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

    public Elevator(int id, int startFloor) // instance variables done
    {
        this.id = id;
        currentFloor = startFloor;
        direction = IDLE;
        doorsOpen = false;
        doorTimer = 0;
        stops = new ArrayList<Integer>();
        lastAction = "WAIT";
    }

    // getters done

    public int getId() // done
    {
        return id;
    }

    public int getCurrentFloor() // done
    {
        return currentFloor;
    }

    /** @return UP, DOWN or IDLE */ 
    public int getDirection() // done
    {
        return direction;
    }

    public boolean areDoorsOpen() //done
    {
        return doorsOpen;
    }

    public String getLastAction() // done
    {
        return lastAction;
    }

    public boolean isIdle() //done
    {
        return stops.isEmpty() && !doorsOpen;
    }

    public void addStop(int floor) //done
    {
        if (!stops.contains(floor))
        {
            stops.add(floor);
        }
    }

    public boolean hasStop(int floor) //done
    {
        return stops.contains(floor);
    }

    public ArrayList<Integer> getStops() //done
    {
        return new ArrayList<Integer>(stops);
    }

    // main stuff going on here going below

    public String step()
    {
        // first, checking if doors are open
      if (doorsOpen) {
        if (doorTimer > 0) { 
          doorTimer--; // waiting, down 1 tick
          lastAction = "WAIT";
        } else {
          doorsOpen = false; // timer reached 0, close doors
          lastAction = "CLOSE";
        }

        //second, standing on a floor that is in the stop list
      } else if (stops.contains(currentFloor)) {
        stops.remove(Integer.valueOf(currentFloor)); //remove the stop from the list
        doorsOpen = true;
        doorTimer = DOOR_WAIT_TICKS; // how many ticks to wait before closing the doors
        lastAction = "OPEN";

        //third, no stops at all
      } else if (stops.isEmpty()) {
        direction = IDLE;
        lastAction = "WAIT";

        //fourth, pick a direction and move one floor
      } else {
        // pick a direction and move one floor
        if (direction == UP) {
          if (!hasStopAbove()) { // no stops above, switch to down
            direction = DOWN;
          }
        } else if (direction == DOWN) {
          if (!hasStopBelow()) { // no stops below, switch to up
            direction = UP;
          }
        } else { // IDLE  
          if (hasStopAbove()) { // if any stop is above, go up
            direction = UP;
          } else {
            direction = DOWN;
          }
        }
 // move one floor in the chosen direction
        if (direction == UP) {
          currentFloor++;
          lastAction = "UP"; // move up one floor
        } else if (direction == DOWN) {
          currentFloor--;
          lastAction = "DOWN"; // move down one floor
        }
      }
      return lastAction; // return the action taken
    }


// helper methods, private only elevator can use them
    private boolean hasStopAbove() {
      for (int stop : stops) {
        if (stop > currentFloor) {
          return true; // found a stop above
        }
      }
      return false; // no stops above
    }

    private boolean hasStopBelow() {
      for (int stop : stops) {
        if (stop < currentFloor) {
          return true; // found a stop below
        }
      }
      return false; // no stops below
    }
}