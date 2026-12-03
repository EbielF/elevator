import java.util.ArrayList;

/**
 * The "brain" of the building. Every tick, the controller looks for lit
 * call buttons that no elevator is coming to yet, and sends an elevator
 * (by calling addStop on it).
 *
 * Team: Controller
 * Do NOT change the header of assignCalls -- Building calls it every tick.
 * You may (and should) add private helper methods.
 */
public class Controller
{
    public Controller()
    {
    }

    /**
     * For each floor with a lit button: if no elevator already has that
     * floor on its stop list, choose an elevator and add the floor as a stop.
     *
     * Stage 1: always choose elevators.get(0).
     * Stage 2: choose the elevator closest to the floor.
     * Stage 3: your own smarter rule. Ideas: prefer an idle elevator, or one
     *          already heading toward the floor; try to keep riders' waits short.
     */
    public void assignCalls(Floor[] floors, ArrayList<Elevator> elevators)
    {
        // TODO
    }
}
