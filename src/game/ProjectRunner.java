package game;

// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Jason Bruno Terceros (jasonb19)

// -------------------------------------------------------------------------
/**
 * Meant to instantiate the WhackAShape class. We will write an if statement to
 * check if the parameter args holds any values
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 */
public class ProjectRunner
{

    // ~ Fields ................................................................

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * Create a new ProjectRunner object. Constructor will never be used. Should
     * be empty
     */
    public ProjectRunner()
    {
        // method stub
        // Because we do not call upon this class
        // no field no instantiation
    }

    // ~Public Methods ........................................................


    /**
     * This is my main method
     * Does not return anything
     * @param args Can either be empty/default or hold and array of strings
     *  We used the Run Configuration option to allow some values within
     *  the argument
     */
    public static void main(String[] args)
    {
        if (args.length > 0)
        {
            WhackAShape whackAShape = new WhackAShape(args);
        }
        else
        {
            WhackAShape whackAShape = new WhackAShape();
        }
    }
}
