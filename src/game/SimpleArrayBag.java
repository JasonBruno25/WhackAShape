package game;

import bag.SimpleBagInterface;
import student.TestableRandom;

// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Jason Bruno Terceros (jasonb19)

// -------------------------------------------------------------------------
/**
 * This is one of two classes we will make that will function with our future
 * WhackAShape class. This method is implemented as a bag We have a static size
 * for our bag. Instantiate all fields within the constructor
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 * @param <T>
 *            is the generic object we wish to use to make our class
 */
public class SimpleArrayBag<T>
    implements SimpleBagInterface<T>
{

    // ~ Fields ................................................................

    private T[] bag;
    private static final int MAX = 18;
    private int numberOfEntries;

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * Create a new SimpleArrayBag object. We are instantiating the bag and
     * numberOfEntries. There is a small piece that was given to us drectly from
     * instruction numberOfEntires is set to 0
     */

    public SimpleArrayBag()
    {
        @SuppressWarnings("unchecked")
        T[] tempbag = (T[])new Object[MAX];
        bag = tempbag;
        numberOfEntries = 0;
    }

    // ~Public Methods ........................................................


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} This method first finds if numberOfEntries is full and
     * checks our parameter value if it is null. If either of these two
     * conditions are true our method returns false. Otherwise, it added our
     * value to our bag and returns true
     * 
     * @param objAdd
     *            Is our generic value we wish to check
     * @return if we added a new value to our Bag or false if we did not
     */
    @Override
    public boolean add(T objAdd)
    {
        if (numberOfEntries > MAX) // since MAX is 18 and static final
        {
            return false; // bag is full
            // does not add anything and returns false
        }
        if (objAdd == null)
        {
            return false; // T value is null
            // does not add anything and returns false
        }

        bag[numberOfEntries] = objAdd;
        numberOfEntries++;
        return true;

    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Pulls the numberOfEntries field Which is how many objects
     * are within the bag
     * 
     * @return Int of the numberOfEntries within the bag
     */
    @Override
    public int getCurrentSize()
    {
        return numberOfEntries;
    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Determines if the bag contains no elements
     * 
     * @return true if the bag is empty or false if it is not
     */
    @Override
    public boolean isEmpty()
    {
        return numberOfEntries == 0;
    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Determines if our bag is empty. If it is we return null.
     * Otherwise we generate a random number from 0 to our numberOfEntries and
     * return the random index value we had generated within our bag.
     * 
     * @return T is our generic value. We will be grabbing from a random value
     *             within our bag and returning that
     */
    @Override
    public T pick()
    {
        if (isEmpty())
        {
            return null;
        }

        TestableRandom generator = new TestableRandom();
        int index = generator.nextInt(numberOfEntries);
        return bag[index];

    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Calls on getIndexOf method to check if our generic value
     * exists in our bag. If it does not we return false. Otherwise we replace
     * the index we could with getIndexOf method with the last value in our bag
     * and then set the last value to null. Then we decrement our bag by 1.
     * 
     * @param objRemove
     *            Is our generic value we wish to check if it is in our bag or
     *            not
     * @return Boolean if the value of getIndexOf(obj) is -1 then we return
     *             false. Otherwise we set the geIndexOf from our bag to the
     *             last index in our bag and then set the last index to null.
     *             Finally we decrement our bag by 1.
     */
    @Override
    public boolean remove(T objRemove)
    {
        if (getIndexOf(objRemove) == -1)
        {
            return false;
        }

        bag[getIndexOf(objRemove)] = bag[numberOfEntries - 1];
        bag[numberOfEntries - 1] = null;
        numberOfEntries--;
        return true;
    }


    // ----------------------------------------------------------
    /**
     * This is a helper method for remove. We will not call on this method
     * outside of our class. Remove would call on this for assistance.
     * 
     * @param ind
     *            Is the generic value we wish to find the index for within our
     *            bag. Otherwise if it is not in our bag return -1
     * @return Int which is the index of the generic value we wish to to locate
     */
    private int getIndexOf(T ind)
    {

        for (int i = 0; i < numberOfEntries; i++)
        {
            // this loop needs to go through all values of the bag
            if (bag[i].equals(ind))
            {
                return i;
            }
        }

        return -1; // this would only execute when we have gone through
        // the entire loop and have not return anything
    }

}
