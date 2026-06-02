public class CO1_AVL {

    static class Node {
        String key;
        Node left, right;
        int height;
        Node(String k) { key = k; height = 1; }
    }

    static int height(Node n) { return n == null ? 0 : n.height; }
    static int bf(Node n) { return n == null ? 0 : height(n.left) - height(n.right); }
    static void updateHeight(Node n) { n.height = 1 + Math.max(height(n.left), height(n.right)); }

    static Node rotateRight(Node y) {
        Node x = y.left, T2 = x.right;
        x.right = y; y.left = T2;
        updateHeight(y); updateHeight(x);
        return x;
    }
    static Node rotateLeft(Node x) {
        Node y = x.right, T2 = y.left;
        y.left = x; x.right = T2;
        updateHeight(x); updateHeight(y);
        return y;
    }

    static String lastRotation = "";

    static Node insert(Node node, String key) {
        if (node == null) return new Node(key);
        if (key.compareTo(node.key) < 0) node.left  = insert(node.left,  key);
        else if (key.compareTo(node.key) > 0) node.right = insert(node.right, key);
        else return node;
        updateHeight(node);
        int balance = bf(node);
        // LL
        if (balance > 1 && key.compareTo(node.left.key) < 0) {
            System.out.println("    LL Rotation at pivot: " + node.key);
            return rotateRight(node);
        }
        // RR
        if (balance < -1 && key.compareTo(node.right.key) > 0) {
            System.out.println("    RR Rotation at pivot: " + node.key);
            return rotateLeft(node);
        }
        // LR
        if (balance > 1 && key.compareTo(node.left.key) > 0) {
            System.out.println("    LR Rotation at pivot: " + node.key);
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        // RL
        if (balance < -1 && key.compareTo(node.right.key) < 0) {
            System.out.println("    RL Rotation at pivot: " + node.key);
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    static void inorder(Node n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.key + "  ");
        inorder(n.right);
    }

    static int bstSearch(Node n, String key, int[] count) {
        if (n == null) return -1;
        count[0]++;
        if (key.equals(n.key)) return count[0];
        return key.compareTo(n.key) < 0 ? bstSearch(n.left, key, count) : bstSearch(n.right, key, count);
    }

    // Simple BST insert (no balancing)
    static Node bstInsert(Node node, String key) {
        if (node == null) return new Node(key);
        if (key.compareTo(node.key) < 0) node.left = bstInsert(node.left, key);
        else node.right = bstInsert(node.right, key);
        return node;
    }

    public static void main(String[] args) {
        String[] files = {"alpha.txt","beta.log","gamma.cfg","delta.dat","epsilon.bin",
                          "zeta.xml","eta.json","theta.csv","iota.sql","kappa.md"};

        System.out.println("============================================================");
        System.out.println("   CO1 - File Indexing System using BST and AVL Tree");
        System.out.println("   Subject: DSA-2 | KL University");
        System.out.println("============================================================");
        System.out.println("\nAVL INSERTION (Arrival Order)");
        System.out.print("Insertion order: ");
        for (String f : files) System.out.print(f + "  ");
        System.out.println("\n");
        System.out.println("Rotations that occurred:");

        Node avl = null;
        for (String f : files) avl = insert(avl, f);

        System.out.println("\nFINAL AVL TREE (In-order / Sorted Index):");
        inorder(avl);
        System.out.println();

        // BST (will be right-skewed for sorted input, but our input is unsorted)
        Node bst = null;
        for (String f : files) bst = bstInsert(bst, f);

        System.out.println("\nSEARCH COMPARISON for 'theta.csv':");
        int[] avlC = {0}, bstC = {0};
        bstSearch(avl, "theta.csv", avlC);
        bstSearch(bst, "theta.csv", bstC);
        System.out.println("  AVL Tree comparisons : " + avlC[0]);
        System.out.println("  BST comparisons      : " + bstC[0]);

        System.out.println("\nTime Complexity:");
        System.out.println("  AVL Insert/Delete/Search : O(log n)");
        System.out.println("  BST worst case           : O(n)");
        System.out.println("  Space Complexity         : O(n)");
        System.out.println("\nProcess finished with exit code 0");
        System.out.println("============================================================");
    }
}
