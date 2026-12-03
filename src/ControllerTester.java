import java.util.ArrayList;

/**
 * Test the Controller. Needs working Floor and CallButton, plus the simple
 * Elevator methods (constructor, getters, addStop, hasStop, getStops, isIdle).
 * (Provided by the teacher.)
 */
public class ControllerTester
{
    public static void main(String[] args)
    {
        Floor[] floors = new Floor[10];
        for (int i = 0; i < 10; i++)
        {
            floors[i] = new Floor(i);
        }
        ArrayList<Elevator> elevators = new ArrayList<Elevator>();
        elevators.add(new Elevator(1, 0));   // E1 idle in the lobby
        elevators.add(new Elevator(2, 8));   // E2 idle on floor 8

        Controller c = new Controller();

        floors[7].pressDown();
        c.assignCalls(floors, elevators);
        System.out.println("Call on 7:  E1 stops " + elevators.get(0).getStops()
                + "  E2 stops " + elevators.get(1).getStops());
        System.out.println("   Stage 1 expected: E1 [7]  E2 []");
        System.out.println("   Stage 2+ expected: E1 []  E2 [7]");

        c.assignCalls(floors, elevators);   // same call again -- must NOT be assigned twice
        System.out.println("After a second assignCalls, total stops = "
                + (elevators.get(0).getStops().size() + elevators.get(1).getStops().size())
                + "   (expected 1)");

        floors[1].pressUp();
        c.assignCalls(floors, elevators);
        System.out.println("Call on 1:  E1 stops " + elevators.get(0).getStops()
                + "  E2 stops " + elevators.get(1).getStops());
        System.out.println("   Stage 2+ expected: E1 [1]  E2 [7]");
    }
}
