package game;

import bag.SimpleBagInterface;
import student.TestableRandom;
import cs2.*;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.awt.Color;

// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Jason Bruno Terceros (jasonb19)

// -------------------------------------------------------------------------
/**
 * Declare and instantiate a window Declare and instantiate a SimpleBagInterface
 * Declare and instantiate a TestableRandom numbers Declare and instantiate a
 * Button Write two default constructors one that does not take in any value
 * Another that takes in a string of values. You will tie two methods together.
 * The buildShape() and clickedShape() Will need to fill in the bag using a for
 * loop or while loop. It will have to read all values and ensure every value
 * goes into the bag
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 */
public class WhackAShape
{

    // ~ Fields ................................................................

    private static final String[] STRINGS =
        { "red circle", "blue circle", "red square", "blue square" };
    private SimpleBagInterface<Shape> bag;
    private Window window;
    private TestableRandom randomGenerator;
    private Button quitButton;

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * Create a new WhackAShape object. Instantiate all fields Fill in bag with
     * for loop
     */
    public WhackAShape()
    {
        bag = new SimpleArrayBag<>();
        // bag = new SimpleLinkedBag<>(); // either should work

        window = new Window();// creates window

        // add a Quit Button to the windows East Side
        quitButton = new Button("Quit");
        quitButton.onClick(this, "clickedQuit");
        window.addButton(quitButton, WindowSide.EAST);

        // now you will fill up your bag with some Shape
        // but first generate a random number of how much the bag can contain
        randomGenerator = new TestableRandom();
        int index = randomGenerator.nextInt(9) + 6;
        // but it is 14 inclusively so it has to be greater by 1
        for (int i = 0; i < index; i++)
        {
            // another random number that selects a random index from STRINGs
            // should be of length 4
            int ranIndex = randomGenerator.nextInt(STRINGS.length);

            // this add that random index to the bag
            bag.add(buildShape(STRINGS[ranIndex]));
            // keeps adding until size of index
        }

        // add the first shape to the window by calling pick
        window.addShape(bag.pick());

    }


    // ----------------------------------------------------------
    /**
     * Create a new WhackAShape object. Instantiate all fields Fill in bag with
     * for loop But takes in a string where we have to loop through that and
     * call a try-catch so we can make sure the user input a valid argument
     * 
     * @param str
     *            Is the users input to the constructor
     */
    public WhackAShape(String[] str)
    {
        bag = new SimpleArrayBag<>();
        // bag = new SimpleLinkedBag<>(); // either should work

        window = new Window();// creates window

        // add a Quit Button to the windows East Side
        quitButton = new Button("Quit");
        quitButton.onClick(this, "clickedQuit");
        window.addButton(quitButton, WindowSide.EAST);

        for (int i = 0; i < str.length; i++)
        {
            try
            {
                Shape newShape = buildShape(str[i]);
                bag.add(newShape);
            }
            catch (IllegalArgumentException e)
            {
                e.printStackTrace();
            }
        }

        window.addShape(bag.pick()); // same as default constructor
    }

    // ~Public Methods ........................................................


    // ----------------------------------------------------------
    /**
     * Calls the window field and returns it
     * 
     * @return Window If we need to get the windwo field
     */
    public Window getWindow()
    {
        return window;
    }


    // ----------------------------------------------------------
    /**
     * Gets the bag that was declared in the field
     * 
     * @return SimpleBagInterface<Shape> would be a Bag Array that holds a
     *             generic object. Would be used from our implemented classes
     */
    public SimpleBagInterface<Shape> getBag()
    {
        return bag;
    }


    // ----------------------------------------------------------
    /**
     * Does not return anything. This will be called to exit the system we
     * created
     */
    public void clickedQuit(Button quit)
    {
        System.exit(0);
    }


    // ----------------------------------------------------------
    /**
     * This method is meant to work with the window in the constructor If the
     * bag is empty would return a shape that says You Win! in the center of the
     * window. Even though it doesn't look like it is the center
     * 
     * @param shape
     *            Is the shape we converted for the clickedShape to read
     */
    public void clickedShape(Shape shape)
    {
        window.removeShape(shape);
        bag.remove(shape);
        Shape nextShape = bag.pick();
        if (nextShape == null)
        {
            int x = window.getGraphPanelWidth() / 2;
            int y = window.getGraphPanelHeight() / 2;
            TextShape textShape = new TextShape(x, y, "You Win!");
            window.addShape(textShape);
        }
        else
        {
            window.addShape(nextShape);
        }
    }


    // ----------------------------------------------------------
    /**
     * We will use a few random generator to get values we are not aware of And
     * have them placed anywhere we want when we call on respective classes.
     * Such as Color and Shape
     * 
     * @param str
     *            Is the string we wish to read
     * @return Shape is the window object we would convert our string value to.
     *             We also have to call random numbers and make sure they go
     *             into random coordinates once it is created
     */
    private Shape buildShape(String str)
    {
        randomGenerator = new TestableRandom();
        int index = randomGenerator.nextInt(101) + 100;

        // x is over the windows width
        int xVal = randomGenerator.nextInt(window.getGraphPanelWidth() - index);

        // y is over the windows height
        int yVal =
            randomGenerator.nextInt(window.getGraphPanelHeight() - index);

        // this checks for the color
        Color color;
        if (str.contains("red"))
        {
            color = Color.RED;
        }
        else if (str.contains("blue"))
        {
            color = Color.BLUE;
        }
        else
        {
            throw new IllegalArgumentException();
        }

        // so if it is red color will be red
        // then color gets called in our respective shape

        // this checks for the shape
        Shape currentShape;
        if (str.contains("circle"))
        {
            currentShape = new CircleShape(xVal, yVal, index, color);
        }
        else if (str.contains("square"))
        {
            currentShape = new SquareShape(xVal, yVal, index, color);
        }
        else
        {
            throw new IllegalArgumentException();
        }

        currentShape.onClick(this, "clickedShape");// tying these two together

        return currentShape;
    }

}
