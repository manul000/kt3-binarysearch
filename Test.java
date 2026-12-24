import java.util.List;

public class Test {
    static void check(BinarySearchTree tree) {
        List<Integer> values = tree.inOrderTraversal();
        for (int i = 1; i < values.size(); i++) assert values.get(i - 1) < values.get(i);
    }

    static BinarySearchTree example() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int x : new int[]{5, 3, 8, 1, 4, 7, 9}) {
            tree.insert(x);
            check(tree);
        }
        return tree;
    }

    static void remove(BinarySearchTree tree, int x, Integer... expected) {
        tree.remove(x);
        check(tree);
        assert !tree.contains(x);
        assert tree.inOrderTraversal().equals(List.of(expected));
    }

    public static void main(String[] args) {
        BinarySearchTree tree = example();
        assert tree.inOrderTraversal().equals(List.of(1,3,4,5,7,8,9));
        assert tree.preOrderTraversal().equals(List.of(5,3,1,4,8,7,9));
        assert tree.postOrderTraversal().equals(List.of(1,4,3,7,9,8,5));
        assert tree.contains(7) && tree.contains(5) && !tree.contains(6) && !tree.contains(10);
        remove(tree, 1, 3,4,5,7,8,9);
        remove(tree, 3, 4,5,7,8,9);
        remove(tree, 10, 4,5,7,8,9);
        tree = example();
        remove(tree, 8, 1,3,4,5,7,9);
        assert tree.preOrderTraversal().equals(List.of(5,3,1,4,9,7));
    }
}
