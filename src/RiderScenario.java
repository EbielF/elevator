import java.util.ArrayList;

/**
 * Makes riders appear and moves them through the building.  (PHASES 3-4: RANDOM and OFFICE modes)
 * It uses the building ONLY through pressHallButton, pressCarButton and
 * getters -- exactly the way real people use a real building.
 *
 * Patterns:
 *   "random"  every rider starts on a random floor and goes to a random floor
 *   "office"  a workday: each rider has a home floor where they work.
 *             First 30% of the day: mostly lobby -> home floor
 *             Middle 40%: lunch trips (home <-> lobby) and some floor-to-floor
 *             Last 30%: mostly home floor -> lobby
 *             (Use Building.NUM_TICKS to tell what part of the day it is.)
 *
 * Team: Floors (phases 3-4)
 * Do NOT change the headers of the constructor, step or printReport -- Building calls them.
 */
public class RiderScenario
{
    public static final double ARRIVAL_CHANCE = 0.2;   // chance per tick that someone new shows up

    private String pattern;
    private ArrayList<Rider> waiting;    // standing on a floor
    private ArrayList<Rider> riding;     // inside an elevator
    // TODO: counters for the report (riders delivered, total wait, longest wait, ...)

    public RiderScenario(String pattern)
    {
        this.pattern = pattern;
        waiting = new ArrayList<Rider>();
        riding = new ArrayList<Rider>();
    }

    /**
     * Called once per tick, right after the building's step().
     *  1. For each elevator i whose getLastAction() is "OPEN" at floor f:
     *       - riders in elevator i going to f get off (remove them, count them)
     *       - riders waiting on f get on: r.board(tick, i), move them to riding,
     *         and b.pressCarButton(i, r.getDestination())
     *  2. With probability ARRIVAL_CHANCE, make a new rider (skip it if its
     *     start equals its destination), add it to waiting, and
     *     b.pressHallButton(r.getStart(), r.getDirection()).
     * Careful: when you remove from an ArrayList inside a loop, loop backwards.
     */
    public void step(Building b)
    {
        // TODO
    }

    /** Print how it went: riders delivered, average wait, longest wait, ... */
    public void printReport()
    {
        // TODO
    }
}
