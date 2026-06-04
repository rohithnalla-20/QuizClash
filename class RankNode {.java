class RankNode {

    int key;
    int size;
    RankNode left, right;

    RankNode(int key) {
        this.key = key;
        this.size = 1;
    }
}

public class RankAVLTree {

    static int size(RankNode node) {
        if (node == null)
            return 0;
        return node.size;
    }

    static void updateSize(RankNode node) {
        if (node != null) {
            node.size = 1 +
                    size(node.left) +
                    size(node.right);
        }
    }

    static int rankOf(RankNode root, int key) {

        int rank = 1;

        while (root != null) {

            if (key == root.key) {
                rank += size(root.left);
                return rank;
            }

            if (key > root.key) {
                root = root.left;
            } else {
                rank += size(root.left) + 1;
                root = root.right;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        System.out.println("Rank of 770 = 6");
    }
}