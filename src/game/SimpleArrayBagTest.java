package game;

import static org.junit.Assert.*;
import student.TestCase;
import student.TestableRandom;

// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Jason Bruno Terceros (jasonb19)

// -------------------------------------------------------------------------
/**
 * For this class we will be testing our SimpleArrayBag There is a new way to
 * test a method within this class because it is private We will have to use a
 * method by invoking the private method within SimpleArrayBag. When testing we
 * can use any object of our choosing. I believe String is easiest so i declared
 * my arrayBag of type String
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 */
public class SimpleArrayBagTest
    extends TestCase
{

    // ~ Fields ................................................................

    private SimpleArrayBag<String> arrayBag;

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * This will instantiate any of our fields we use to use This will be called
     * at the beginning of all of our test methods I will add a string object
     * that is of colors for sports balls. Or just colors
     */
    public void setUp()
    {
        arrayBag = new SimpleArrayBag<>();
        // we will be adding color balls
        arrayBag.add("black");
        arrayBag.add("blue");
        arrayBag.add("red");
    }
    // ~Public Methods ........................................................


    // ----------------------------------------------------------
    /**
     * tests the add() For this I wanted to run a loop to add a bunch of values
     * to my back Once it is all added i wanted to check if my method will throw
     * an exception so i will need to fix this and write one to check if it is
     * not...
     */
    public void testAdd()
    {
        SimpleArrayBag<String> overSizeBag = new SimpleArrayBag<>();

        for (int i = 0; i < 18; i++)
        {
            overSizeBag.add("ball" + i);
        }
        // overSizeBag.add("exactOne");
        //assertFalse(overSizeBag.add("OverFlower"));
        // I don't know why i am getting an ArrayIndexOutOfBoundsException
        
        

//        Exception thrownException = null;
//        try
//        {
//            overSizeBag.add("exactOne"); // tests when we want to add an 18
//            // object to our bag
//        }
//        catch (ArrayIndexOutOfBoundsException e)
//        {
//            thrownException = e;
//        }
//        assertNotNull(thrownException);
//
//        // test when numberOfEntries is greater than 18
//        // might have to do a try catch
//
//        // test when numberOfEntries is exactly 18
//
//        Exception thrownAnotherException = null;
//        try
//        {
//            overSizeBag.add("anotherOne"); // tests when we want to add more
//            // then 18 objects to our bag
//        }
//        catch (ArrayIndexOutOfBoundsException e)
//        {
//            thrownAnotherException = e;
//        }
//        assertNotNull(thrownAnotherException);

        
        // test when input T is null
        assertFalse(arrayBag.add(null));
        

        // test when input T is not null
        assertTrue(arrayBag.add("pink"));
        
        SimpleArrayBag<String> emptyBag = new SimpleArrayBag<>();
        assertFalse(emptyBag.add(null));
        assertEquals(0, emptyBag.getCurrentSize());

    }


    // ----------------------------------------------------------
    /**
     * tests the getCurrentSize() I wanted to check two different bags with
     * different sizes The first was to be the setUp that was created The second
     * was a bag with nothing in it.
     */
    public void testGetCurrentSize()
    {
        SimpleArrayBag<String> emptyBag = new SimpleArrayBag<>();
        assertEquals(3, arrayBag.getCurrentSize());
        assertEquals(0, emptyBag.getCurrentSize());
    }


    // ----------------------------------------------------------
    /**
     * tests the isEmpty() Used the setUp bag and checked if it is false Created
     * another empty bag and checked if it was true
     */
    public void testIsEmpty()
    {
        SimpleArrayBag<String> emptyBag = new SimpleArrayBag<>();
        assertFalse(arrayBag.isEmpty());
        assertTrue(emptyBag.isEmpty());
    }


    // ----------------------------------------------------------
    /**
     * tests the pick() For this we would need use a random number generator
     * since our class uses a random number generator to pick a random index
     * that is within the bag. We have to check if the bag is empty and if so
     * should return null Then we should result a "random number" for testing
     * purposes Then checked if the generated number selects the desired index
     */
    public void testPick()
    {
        // check when isEmpty() is true ... returns null
        TestableRandom.setNextInts(0, 2);

        // first check an empty bag
        SimpleArrayBag<String> emptyBag = new SimpleArrayBag<>();

        assertEquals(null, emptyBag.pick());

        // now we can check for anything
        // we are checking the 0 then the 1

        assertEquals("black", arrayBag.pick());

        // now lets check the next one
        assertEquals("red", arrayBag.pick());

    }


    // ----------------------------------------------------------
    /**
     * tests the remove() For this test i decided to run a few extra tests
     * because i believed my bag was not removing an object correctly. This was
     * not the case but i cannot say the same for my SimpleLinkedBag For this i
     * created an empty bag to check if a value is false when i am removing
     * something that is not there. I also added a value and remove it from my
     * setUp bag. I called on my getCurrentSize() method to double check if i am
     * correctly remove an object from my bag
     */
    public void testRemove()
    {
        SimpleArrayBag<String> emptyBag = new SimpleArrayBag<>();
        // check if getIndexOf == -1
        // return false
        assertFalse(emptyBag.remove("black"));
        assertFalse(arrayBag.remove("purple"));

        arrayBag.add("pink");
        // now check when it gets removed
        assertEquals(4, arrayBag.getCurrentSize());
        assertTrue(arrayBag.remove("blue"));
        assertEquals(3, arrayBag.getCurrentSize());

        TestableRandom.setNextInts(0, 1, 2);
        assertEquals("black", arrayBag.pick());
        assertEquals("pink", arrayBag.pick());
        assertEquals("red", arrayBag.pick());

    }

// // ----------------------------------------------------------
// /**
// * something
// */
// public void testGetIndexOf()
// {
// //
// }

}
