package Exercise2;

import ExampleCode.BinaryTree;
import ExampleCode.Position;
import ExampleCode.LinkedBinaryTree;

public class exercise2 {
    public static void main(String[] args){
        //Create tree and fill it
        LinkedBinaryTree<Integer> tree = new LinkedBinaryTree<>();

        Position<Integer> root = tree.addRoot(1);
        Position<Integer> n2 = tree.addLeft(root, 2);
        Position<Integer> n3 = tree.addRight(root, 3);
        Position<Integer> n4 = tree.addLeft(n2, 4);
        Position<Integer> n5 = tree.addRight(n2, 5);
        Position<Integer> n6 = tree.addLeft(n3, 6);
        Position<Integer> n7 = tree.addRight(n4, 7);

        //Postorder would be: 7 4 5 2 6 3 1

        System.out.println("Preorder traversal: ");
        postorderHeight(tree, root);
    }

    public static <E> int postorderHeight(BinaryTree<E> T, Position<E> p) {

        //Start height calculations at -1 so leaf increases height to 0
        int leftHeight = -1, rightHeight = -1;

        //Postorder starts on left before right then root
        //If left isn't null recursive call postorderHeight
        //Make leftHeight the height of the subtree
        if (T.left(p) != null) {
            leftHeight = postorderHeight(T, T.left(p));
        }

        //Same thing but for the right
        if (T.right(p) != null) {
            rightHeight = postorderHeight(T, T.right(p));
        }

        //Calculate Height with +1 to include the current position
        int height = 1 + Math.max(leftHeight, rightHeight);

        //Print out the information for current p position
        System.out.print("Position: " + p + "\nElement: " + p.getElement() + "\nSubtree Height: " + height);
        System.out.println("\n");

        return height;
    }
}
