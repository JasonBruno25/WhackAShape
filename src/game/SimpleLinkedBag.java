package game;

import bag.SimpleBagInterface;
import bag.Node;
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
 * WhackAShape class. This method is implemented as a node We have a node that
 * when you remove you would want to replace the firstNode with the replaced
 * index. Then remove the firstNode and set the next one as the first. Java
 * would automatically remove this node. Instantiate all fields within the
 * constructor
 * 
 * @author jasonb19
 * @version Sep 26, 2023
 * @param <T>
 *            is the generic object we wish to use to make our class
 */
public class SimpleLinkedBag<T>
    implements SimpleBagInterface<T>
{

    // ~ Fields ................................................................

    private Node<T> firstNode;
    private int numberOfEntries;

    // ~ Constructors ..........................................................

    // ----------------------------------------------------------
    /**
     * Create a new SimpleLinkedBag object. Set the numberOfEntries to 0 the
     * first value of the node (firstNode) is set to null
     */
    public SimpleLinkedBag()
    {
        firstNode = null;
        numberOfEntries = 0;
    }

    // ~Public Methods ........................................................


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Determines if arg0 is null. If so then returns false. If
     * not then we create a new node with arg0 as our data and then set its next
     * to firstNode, hence null. Now that we have a value you set the firstNode
     * to your new node and then increment your entries. This should return true
     * once completed.
     * 
     * @param objAdd
     *            Is the generic object we wish to add as a node
     * @return Boolean if our object if null it will return false. If our object
     *             was added as a node then we return true
     */
    @Override
    public boolean add(T objAdd)
    {
        if (objAdd == null)
        {
            return false;
        }

        Node<T> currentNode = new Node<T>(objAdd, firstNode);
        firstNode = currentNode;
        numberOfEntries++;
        return true;

    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Pulls the numberOfEntries field Which is how many objects
     * are within the node
     * 
     * @return Int of the numberOfEntries within the node
     */
    @Override
    public int getCurrentSize()
    {
        return numberOfEntries;
    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Determines if the node contains no elements
     * 
     * @return true if the node is empty or false if it is not
     */
    @Override
    public boolean isEmpty()
    {
        return numberOfEntries == 0;
    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} This method checks to see if isEmpty() is true and if it is
     * empty it returns null. Finally we have to check out all values until we
     * arrive at the iteration through our node that we produced a random index
     * for.
     * 
     * @return T is the value from our Node. We have to get the node.data().
     *             Otherwise if it is empty() then we return null;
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

        // loop through the currentNode
        Node<T> currentNode = firstNode;
        T value = currentNode.getData();
        int counter = 0;
        while (currentNode != null)
        {
            if (counter == index)
            {
                value = currentNode.getData();
                break;
            }
            currentNode = currentNode.getNext();
            counter++;
        }

        return value;
    }


    // ----------------------------------------------------------
    /**
     * {@inheritDoc} Calls on the getreferenceTo method so we can check our
     * Node<T> This is a simple invoking method since our getReferenceTo method
     * is private so it cannot be called outside our class
     * 
     * @param objRemove
     *            Is the object we are checking for our method
     * @return Boolean is either false because our value is null or true because
     *             our value was actually removed
     */
    @Override
    public boolean remove(T objRemove)
    {
        Node<T> value = getReferenceTo(objRemove);
        if (value == null)
        {
            return false;
        }

        value.setData(firstNode.getData());
        firstNode = firstNode.getNext();
        numberOfEntries--;
        return true;
    }


    // ----------------------------------------------------------
    /**
     * This is a helper method for remove. We will not call on this method
     * outside of our class. Remove would call on this for assistance.
     * 
     * @param ind
     *            Is the generic value we wish to find the node for.
     * @return Node<T> which is the Node<T> set we wish to find that holds the
     *             generic value.
     */
    private Node<T> getReferenceTo(T ind)
    {
        boolean found = false;
        Node<T> currentNode = firstNode;

        while (currentNode != null && !found)
        {
            if (currentNode.getData().equals(ind))
            {
                found = true;
                break;
            }
            currentNode = currentNode.getNext();
        }

        return currentNode;
    }

}
