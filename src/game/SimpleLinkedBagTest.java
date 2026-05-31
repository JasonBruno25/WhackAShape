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
 * For this class we will be testing our SimpleLinkedBag There is a new way to
 * test a method within this class because it is private We will have to use a
 * method by invoking the private method within SimpleLinkedBag. When testing we
 * can use any object of our choosing. I believe String is easiest so i declared
 * my arrayBag of type String I did decide to tese this class a little more
 * thoroughly than the SimpleArrayBagTest
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 */
public class SimpleLinkedBagTest
    extends TestCase
{

    // ~ Fields ................................................................

    private SimpleLinkedBag<String> linkedBag;

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * This method instantiates the linkedBag I also added three different
     * objects to the bag to be tested.
     */
    public void setUp()
    {
        linkedBag = new SimpleLinkedBag<>();
        // candy
        linkedBag.add("kitkat");
        linkedBag.add("crunch");
        linkedBag.add("twix");

    }

    // ~Public Methods ........................................................


    // ----------------------------------------------------------
    /**
     * I tested if i was adding a null value. I also used the currentSize() to
     * double check if i was adding a node to my bag
     */
    public void testAdd()
    {
        // if arg0 is null
        assertFalse(linkedBag.add(null));

        // now add another and check if size increase
        assertEquals(3, linkedBag.getCurrentSize());
        assertTrue(linkedBag.add("snickers"));
        assertEquals(4, linkedBag.getCurrentSize());
    }


    // ----------------------------------------------------------
    /**
     * tests the getCurrentSize() This method was as simple test. I just checked
     * if my setUp bag has the correct amount of values
     */
    public void testGetCurrentSize()
    {
        assertEquals(3, linkedBag.getCurrentSize());
    }


    // ----------------------------------------------------------
    /**
     * tests the isEmpty() For this method i tested my setUp bag and an emptyBag
     * i had created
     */
    public void testIsEmpty()
    {
        SimpleLinkedBag<String> emptyBag = new SimpleLinkedBag<>();
        assertTrue(emptyBag.isEmpty());

        assertFalse(linkedBag.isEmpty());
    }


    // ----------------------------------------------------------
    /**
     * tests the pick() For this we would need use a random number generator
     * since our class uses a random number generator to pick a random index
     * that is within the bag. We have to check if the bag is empty and if so
     * should return null Then we should result a "random number" for testing
     * purposes Then checked if the generated number selects the desired index.
     * I also need to remember how nodes are added to a bag I had to extensively
     * use the debug method because my bag was not properly working. It works
     * now
     */
    public void testPick()
    {
        // check when isEmpty() is true ... returns null
        TestableRandom.setNextInts(0, 2);

        // first check an empty bag
        SimpleLinkedBag<String> emptyBag = new SimpleLinkedBag<>();

        // now check when isEmpty is true
        assertEquals(null, emptyBag.pick());

        // when it is not. it needs to grab a random node but
        // we will add the random values ourselves

        assertEquals("twix", linkedBag.pick());

        // now lets check the next one

        assertEquals("kitkat", linkedBag.pick());
        
        
        SimpleLinkedBag<String> overSizeBag = new SimpleLinkedBag<>();

        for (int i = 0; i < 18; i++)
        {
            overSizeBag.add("kitkat" + i);
        }
        // i guess this is supposed to loop through the while loop
        TestableRandom.setNextInts(16, 15);
        assertEquals("kitkat1", overSizeBag.pick());
        assertEquals("kitkat2", overSizeBag.pick());

    }


    // ----------------------------------------------------------
    /**
     * tests the remove() For this method i added a few more assertions
     * conditions because i had realized i was not properly removing the values.
     * I use my debug extensively for this test I was able to realize that i had
     * to break my loop within my GetReferneceTo() because it was not stopping
     * and i was not properly iterating through it
     */
    public void testRemove()
    {
        // remove an object that is not there
        assertFalse(linkedBag.remove("skittles"));

        // now we have to remove something that is actually there
        assertEquals(3, linkedBag.getCurrentSize());
        assertTrue(linkedBag.remove("crunch"));
        assertEquals(2, linkedBag.getCurrentSize());

        TestableRandom.setNextInts(0, 1);
        assertEquals("twix", linkedBag.pick());
        assertEquals("kitkat", linkedBag.pick());
        
        SimpleLinkedBag<String> overSizeBag = new SimpleLinkedBag<>();

        for (int i = 0; i < 18; i++)
        {
            overSizeBag.add("kitkat" + i);
        }
        
        overSizeBag.remove("kitkat1");
        overSizeBag.remove("kitkat2");
        
        // i guess this is supposed to loop through the while loop
        TestableRandom.setNextInts(15, 14, 13, 12);
        assertEquals("kitkat0", overSizeBag.pick());
        assertEquals("kitkat17", overSizeBag.pick());
        assertEquals("kitkat16", overSizeBag.pick());
        assertEquals("kitkat3", overSizeBag.pick());

    }

// // ----------------------------------------------------------
// /**
// * something
// */
// public void testGetReferenceTo()
// {
// // tests method
// }

}
