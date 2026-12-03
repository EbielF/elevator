/**
 * Graphics student, first assignment: practice StdDraw here BEFORE the rest
 * of the team's code works. Draw a building from made-up numbers, and learn
 * how the mouse works. (Needs StdDraw.java in this folder.)
 */
public class DrawingSandbox
{
    public static void main(String[] args)
    {
        int numFloors = 10;
        StdDraw.setCanvasSize(300, 660);
        StdDraw.setXscale(0, 5);
        StdDraw.setYscale(0, numFloors + 1);
        StdDraw.enableDoubleBuffering();

        boolean wasDown = false;
        while (true)
        {
            StdDraw.clear(StdDraw.WHITE);

            // floor lines and numbers
            for (int k = 0; k < numFloors; k++)
            {
                StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
                StdDraw.line(0, k, 5, k);
                StdDraw.setPenColor(StdDraw.BLACK);
                StdDraw.text(0.5, k + 0.5, "" + k);
            }

            // a pretend elevator on floor 4 with its doors closed
            StdDraw.setPenColor(StdDraw.DARK_GRAY);
            StdDraw.filledRectangle(3.5, 4.5, 0.45, 0.4);   // center x, center y, half-width, half-height

            StdDraw.setPenColor(StdDraw.BLACK);
            StdDraw.text(2.5, numFloors + 0.5, "Sandbox -- click anywhere");
            StdDraw.show();

            // print where each click lands, in YOUR coordinates
            boolean down = StdDraw.isMousePressed();
            if (down && !wasDown)
            {
                double x = StdDraw.mouseX();
                double y = StdDraw.mouseY();
                System.out.println("click at x = " + x + ", y = " + y + "  -> floor " + (int) y);
            }
            wasDown = down;
            StdDraw.pause(20);

            // TODO: draw a lit "up" button on floor 7 and an open elevator on floor 2.
            // TODO: make clicking on the up button turn it orange.
        }
    }
}
