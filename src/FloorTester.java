/**
 * Test CallButton and Floor by themselves. Run main and compare with the expected values.
 * (Provided by the teacher.)
 */
public class FloorTester
{
    public static void main(String[] args)
    {
        CallButton b = new CallButton();
        System.out.println("New button lit? " + b.isLit() + "   (expected false)");
        b.press();
        System.out.println("After press? " + b.isLit() + "   (expected true)");
        b.press();
        System.out.println("After a second press? " + b.isLit() + "   (expected true)");
        b.clear();
        System.out.println("After clear? " + b.isLit() + "   (expected false)");
        System.out.println();

        Floor f = new Floor(4);
        System.out.println("Floor number: " + f.getNumber() + "   (expected 4)");
        System.out.println("New floor has a call? " + f.hasCall() + "   (expected false)");
        f.pressUp();
        System.out.println("Up lit? " + f.isUpLit() + "  Down lit? " + f.isDownLit()
                + "   (expected true, false)");
        System.out.println("Has a call? " + f.hasCall() + "   (expected true)");
        f.pressDown();
        System.out.println("Down lit now? " + f.isDownLit() + "   (expected true)");
        f.clearButtons();
        System.out.println("After clearButtons: up " + f.isUpLit() + ", down " + f.isDownLit()
                + ", has a call " + f.hasCall() + "   (expected false, false, false)");
    }
}
