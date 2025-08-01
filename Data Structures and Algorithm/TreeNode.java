// // class TreeNode {
// //     int key;
// //     TreeNode left, right;

// //     TreeNode(int value) {
// //         key = value;
// //         left = right = null;
// //     }
// // }

// // class BinaryTreeHeight {
// //     TreeNode root;

// //     int findHeight(TreeNode node) {
// //         if (node == null)
// //             return 0;

// //         int leftHeight = findHeight(node.left);
// //         int rightHeight = findHeight(node.right);

// //         return Math.max(leftHeight, rightHeight) + 1;
// //     }

// //     public static void main(String[] args) {
// //         BinaryTreeHeight tree = new BinaryTreeHeight();


// //         tree.root = new TreeNode(1);
// //         tree.root.left = new TreeNode(2);
// //         tree.root.right = new TreeNode(3);
// //         tree.root.left.left = new TreeNode(4);
// //         tree.root.left.right = new TreeNode(5);

// //         System.out.println("Height of the tree is: " + tree.findHeight(tree.root));
// //     }
// // }
// class TreeNode {
//     int key;
//     TreeNode leftChild, rightChild;

//     TreeNode(int value) {
//         key = value;
//         leftChild = rightChild = null;
//     }
// }

// class BinaryTree {
//     TreeNode rootNode;

//     void inorderTraversal(TreeNode currentNode) {
//         if (currentNode != null) {
//             inorderTraversal(currentNode.leftChild);
//             System.out.print(currentNode.key + " ");
//             inorderTraversal(currentNode.rightChild);
//         }
//     }

//     public static void main(String[] args) {
//         BinaryTree tree = new BinaryTree();
//         tree.rootNode = new TreeNode(1);
//         tree.rootNode.leftChild = new TreeNode(2);
//         tree.rootNode.rightChild = new TreeNode(3);
//         tree.rootNode.leftChild.leftChild = new TreeNode(4);
//         tree.rootNode.leftChild.rightChild = new TreeNode(5);

//         System.out.print("Inorder Traversal: ");
//         tree.inorderTraversal(tree.rootNode);
//     }
// }
class TreeNode {
    int key, height = 1;
    TreeNode left, right;

    TreeNode(int value) {
        key = value;
    }
}

class AVLTree {
    TreeNode root;

    int height(TreeNode node) {
        return node == null ? 0 : node.height;
    }

    int getBalance(TreeNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    TreeNode rightRotate(TreeNode y) {
        TreeNode x = y.left;
        TreeNode T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    TreeNode leftRotate(TreeNode x) {
        TreeNode y = x.right;
        TreeNode T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    TreeNode insert(TreeNode node, int key) {
        if (node == null) return new TreeNode(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // 4 cases
        if (balance > 1 && key < node.left.key) return rightRotate(node);
        if (balance < -1 && key > node.right.key) return leftRotate(node);
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void insert(int key) {
        root = insert(root, key);
    }

    int findHeight() {
        return height(root);
    }

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        int[] keys = {10, 20, 30, 40, 50, 25};
        for (int key : keys) tree.insert(key);
        System.out.println("Height of AVL Tree is: " + tree.findHeight());
    }
}
