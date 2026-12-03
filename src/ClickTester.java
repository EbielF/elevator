/**
 * Test BuildingView.handleClick without touching the mouse: pretend clicks
 * at chosen (x, y) points and see which buttons they pressed.
 * Uses the default layout (call buttons at x = 1.4, shafts starting at x = 2.2,
 * each 1.5 wide). If you change the layout, change the points below to match.
 * (Provided by the teacher.)
 */
public class ClickTester
{
    public static void main(String[] args)
    {
        Building b = new Building(10, 2);
        BuildingView view = new BuildingView(b);

        view.handleClick(1.4, 5.75);   // up button on floor 5
        view.handleClick(1.4, 8.25);   // down button on floor 8
        view.handleClick(1.4, 9.75);   // up button on the TOP floor -- should be ignored
        view.handleClick(2.9, 3.5);    // inside shaft 1 at floor 3
        view.handleClick(4.4, 6.5);    // inside shaft 2 at floor 6
        view.handleClick(0.3, 2.5);    // on a floor number -- should do nothing

        System.out.println("Floor 5 up lit?   " + b.getFloors()[5].isUpLit() + "   (expected true)");
        System.out.println("Floor 8 down lit? " + b.getFloors()[8].isDownLit() + "   (expected true)");
        System.out.println("Floor 9 up lit?   " + b.getFloors()[9].isUpLit() + "   (expected false)");
        System.out.println("E1 stops: " + b.getElevators().get(0).getStops() + "   (expected [3])");
        System.out.println("E2 stops: " + b.getElevators().get(1).getStops() + "   (expected [6])");
        view.draw();
    }
}
