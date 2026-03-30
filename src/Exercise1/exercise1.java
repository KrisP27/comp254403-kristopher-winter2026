package Exercise1;

import ExampleCode.BinaryTree;
import ExampleCode.Position;
import ExampleCode.LinkedBinaryTree;

public class exercise1 {
    public static void main(String[] args) {
        //Creates a tree and fills it with positions
        LinkedBinaryTree<Integer> tree = new LinkedBinaryTree<>();

        Position<Integer> root = tree.addRoot(1);
        Position<Integer> n2 = tree.addLeft(root, 2);
        Position<Integer> n3 = tree.addRight(root, 3);
        Position<Integer> n4 = tree.addLeft(n2, 4);
        Position<Integer> n5 = tree.addRight(n2, 5);
        Position<Integer> n6 = tree.addLeft(n3, 6);
        Position<Integer> n7 = tree.addRight(n4, 7);

        //Preorder would be: 1 2 4 7 5 3 6 in this scenario
        System.out.print("Preorder traversal: ");

        Position<Integer> p = root;

        while (p != null) {
            System.out.print(p.getElement() + " ");
            p = preorderNext(tree, p);
        }

        System.out.println();
    }

    public static <E> Position<E> preorderNext(BinaryTree<E> T, Position<E> p) {

        //In Preoder Traversal Search Root, Left, then Right
        //From Position P, Search Left first

        //If left isn't null, return left
        if (T.left(p) != null) {
            return T.left(p);
        }

        //If left null then check right

        //If right isn't null, return right
        if (T.right(p) != null) {
            return T.right(p);
        }

        //if both null move back up the tree
        Position<E> move = p;
        Position<E> parent = T.parent(move);

        //While moving up, check if there is a right
        //If there is a right return, if not continue up the tree until root
        while (parent != null) {
            if (move == T.left(parent) && T.right(parent) != null) {
                return T.right(parent);
            }

            move = parent;
            parent = T.parent(move);
        }

        //If no returns, p is the last node, position after p is null
        return null;
    }
}
