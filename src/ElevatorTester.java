/**
 * Test the Elevator class by itself. Run main and compare with EXPECTED.
 * (Provided by the teacher.)
 */
public class ElevatorTester
{
    public static void main(String[] args)
    {
        Elevator e = new Elevator(1, 0);
        System.out.println("New elevator idle? " + e.isIdle() + "   (expected true)");

        e.addStop(3);
        e.addStop(1);
        e.addStop(3);   // duplicate -- should be ignored
        System.out.println("Stops: " + e.getStops() + "   (expected [3, 1])");
        System.out.println("hasStop(1)? " + e.hasStop(1) + "   (expected true)");
        System.out.println();

        for (int t = 1; t <= 12; t++)
        {
            String action = e.step();
            System.out.println("tick " + t + ": " + action + "  floor " + e.getCurrentFloor()
                    + "  doors open " + e.areDoorsOpen() + "  stops " + e.getStops());
        }
        System.out.println("Idle at the end? " + e.isIdle() + "   (expected true)");
    }
}

/* EXPECTED OUTPUT
New elevator idle? true   (expected true)
Stops: [3, 1]   (expected [3, 1])
hasStop(1)? true   (expected true)

tick 1: UP  floor 1  doors open false  stops [3, 1]
tick 2: OPEN  floor 1  doors open true  stops [3]
tick 3: WAIT  floor 1  doors open true  stops [3]
tick 4: CLOSE  floor 1  doors open false  stops [3]
tick 5: UP  floor 2  doors open false  stops [3]
tick 6: UP  floor 3  doors open false  stops [3]
tick 7: OPEN  floor 3  doors open true  stops []
tick 8: WAIT  floor 3  doors open true  stops []
tick 9: CLOSE  floor 3  doors open false  stops []
tick 10: WAIT  floor 3  doors open false  stops []
tick 11: WAIT  floor 3  doors open false  stops []
tick 12: WAIT  floor 3  doors open false  stops []
Idle at the end? true   (expected true)
*/
