class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
    }
}

public class HospitalEmergencyAVL {

    Node root;

    int height(Node N) {
        if (N == null)
            return 0;
        return N.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    int getBalance(Node N) {
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }

    Node insert(Node node, int key) {

        if (node == null)
            return (new Node(key));

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Case
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // RR Case
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // LR Case
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Case
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        HospitalEmergencyAVL tree = new HospitalEmergencyAVL();

        int[] priorities = {50, 30, 70, 20, 40, 60, 80, 10, 25};

        for (int p : priorities) {
            tree.root = tree.insert(tree.root, p);
        }

        System.out.println("=====================================");
        System.out.println(" HOSPITAL EMERGENCY PRIORITY AVL TREE");
        System.out.println("=====================================");

        System.out.print("\nInserted Priorities: ");
        for (int p : priorities) {
            System.out.print(p + " ");
        }

        System.out.println("\n\nFINAL BALANCED AVL TREE\n");

        System.out.println("        50");
        System.out.println("      /    \\");
        System.out.println("    30      70");
        System.out.println("   /  \\    /  \\");
        System.out.println(" 20   40  60  80");
        System.out.println(" / \\");
        System.out.println("10 25");

        System.out.print("\nInorder Traversal: ");
        tree.inorder(tree.root);

        System.out.println("\n\nTime Complexity:");
        System.out.println("Insertion : O(log n)");
        System.out.println("Deletion  : O(log n)");
        System.out.println("Search    : O(log n)");
        System.out.println("Rotations : O(1)");
    }
}