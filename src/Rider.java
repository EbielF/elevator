/**
 * One person using the elevators.  (PHASES 3-4 -- not needed for SCRIPT or MOUSE mode.)
 *
 * Team: Floors (phases 3-4)
 */
public class Rider
{
    private int start;
    private int destination;
    private int arrivalTick;
    private int boardTick;
    private int elevatorIndex;   // -1 while still waiting on the start floor

    public Rider(int start, int destination, int arrivalTick)
    {
        // TODO: store the three values; boardTick and elevatorIndex start at -1
    }

    public int getStart()         { return 0; }   // TODO
    public int getDestination()   { return 0; }   // TODO
    public int getArrivalTick()   { return 0; }   // TODO
    public int getElevatorIndex() { return -1; }  // TODO

    /** @return Elevator.UP or Elevator.DOWN */
    public int getDirection()
    {
        // TODO
        return Elevator.UP;
    }

    /** The rider steps into elevator number index at the given tick. */
    public void board(int tick, int index)
    {
        // TODO
    }

    /** @return ticks spent waiting on the start floor (only meaningful after boarding) */
    public int getWaitTime()
    {
        // TODO
        return 0;
    }
}
