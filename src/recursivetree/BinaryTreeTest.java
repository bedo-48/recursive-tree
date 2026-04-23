package recursivetree;

import student.TestCase;

/**
 * Tests the BinaryTree class.
 * 
 * @author Obed Mavungu
 * @version 2026.04.23
 */
public class BinaryTreeTest extends TestCase {
    private BinaryTree<String> single;
    private BinaryTree<String> full;
    private BinaryTree<String> chain;

    /**
     * Sets up test objects.
     */
    public void setUp() {
        single = new BinaryTree<String>("A");

        BinaryTree<String> left = new BinaryTree<String>("B");
        BinaryTree<String> right = new BinaryTree<String>("C");
        full = new BinaryTree<String>("A", left, right);

        BinaryTree<String> c = new BinaryTree<String>("C");
        BinaryTree<String> b = new BinaryTree<String>("B", c, null);
        chain = new BinaryTree<String>("A", b, null);
    }


    /**
     * Tests getElement().
     */
    public void testGetElement() {
        assertEquals("A", single.getElement());
    }


    /**
     * Tests setElement().
     */
    public void testSetElement() {
        single.setElement("Z");
        assertEquals("Z", single.getElement());
    }


    /**
     * Tests getLeft().
     */
    public void testGetLeft() {
        assertEquals("B", full.getLeft().getElement());
    }


    /**
     * Tests getRight().
     */
    public void testGetRight() {
        assertEquals("C", full.getRight().getElement());
    }


    /**
     * Tests size().
     */
    public void testSize() {
        assertEquals(1, single.size());
        assertEquals(3, full.size());
        assertEquals(3, chain.size());
    }


    /**
     * Tests height().
     */
    public void testHeight() {
        assertEquals(1, single.height());
        assertEquals(2, full.height());
        assertEquals(3, chain.height());
    }


    /**
     * Tests pre-order traversal.
     */
    public void testPreOrder() {
        assertEquals("(A)", single.toPreOrderString());
        assertEquals("(A(B)(C))", full.toPreOrderString());
    }


    /**
     * Tests in-order traversal.
     */
    public void testInOrder() {
        assertEquals("(A)", single.toInOrderString());
        assertEquals("((B)A(C))", full.toInOrderString());
    }


    /**
     * Tests post-order traversal.
     */
    public void testPostOrder() {
        assertEquals("(A)", single.toPostOrderString());
        assertEquals("((B)(C)A)", full.toPostOrderString());
    }


    /**
     * Tests setRight().
     */
    public void testSetRight() {
        BinaryTree<String> newRight = new BinaryTree<String>("Y");
        single.setRight(newRight);
        assertEquals("Y", single.getRight().getElement());
    }


    /**
     * Tests setLeft().
     */
    public void testSetLeft() {
        BinaryTree<String> newLeft = new BinaryTree<String>("X");
        single.setLeft(newLeft);
        assertEquals("X", single.getLeft().getElement());
    }
}
