/**
 * One floor of the building: an up call button and a down call button.
 * A floor knows nothing about people -- only about its buttons.
 *
 * Team: Floors
 * Do NOT change the method headers -- other students' code depends on them.
 */
public class Floor
{
    private int number;
    private CallButton upButton;
    private CallButton downButton;

    public Floor(int number)
    {
        // TODO: store the number and create both buttons
    }

    /** @return this floor's number (0 is the lobby) */
    public int getNumber()
    {
        // TODO
        return 0;
    }

    public void pressUp()
    {
        // TODO
    }

    public void pressDown()
    {
        // TODO
    }

    /** @return true if the up button is lit */
    public boolean isUpLit()
    {
        // TODO
        return false;
    }

    /** @return true if the down button is lit */
    public boolean isDownLit()
    {
        // TODO
        return false;
    }

    /** @return true if either button is lit */
    public boolean hasCall()
    {
        // TODO
        return false;
    }

    /** An elevator opened its doors here: turn both buttons off. */
    public void clearButtons()
    {
        // TODO
    }
}
