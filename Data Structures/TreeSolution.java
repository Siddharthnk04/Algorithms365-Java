public class TreeSolution 
{
    public static void main(String[] args) 
    {
        TreeNode root = createBinaryTree();

        System.out.println("Count of Nodes : " + getCountOfNodes(root));
        System.out.println(getCountBadCode(root));

        System.out.println(findKey(root, 87));
        System.out.println("Sum of all nodes : " + getSumOfAllNodes(root));

        System.out.println("Max element : " + getMaxElement(root));
        System.out.println("Min element : " + getMinElement(root));
    }

    public static void treeTraversal(TreeNode root)
    {
        System.out.println("Pre order Traversal");
        preOrderTraversal(root);
        System.out.println();

        System.out.println("Post order Traversal");
        postOrderTraversal(root);
        System.out.println();

        System.out.println("In order Traversal");
        inOrderTraversal(root);
        System.out.println();
    }

    public static TreeNode createBinaryTree()
    {
        TreeNode root = new TreeNode(10);

        // Children of root  1st Generation 1st level
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // Second generaion or 2nd level
        // Children of left child of root
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(60);

        // Children if right child of root
        root.right.left = new TreeNode(90);
        root.right.right = new TreeNode(100);

        return root;
    }

    public static void printTreeBadCode(TreeNode root)
    {
        System.out.println(root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);
        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

    public static void preOrderTraversal(TreeNode root)
    {
        if (root != null)
        {
            System.out.print(root.data + " ");
            preOrderTraversal(root.left);
            preOrderTraversal(root.right);
        }
    }

    public static void inOrderTraversal (TreeNode root)
    {
        if (root != null)
        {
            inOrderTraversal(root.left);
            System.out.print(root.data + " ");
            inOrderTraversal(root.right);
        }
    }

    public static void postOrderTraversal (TreeNode root)
    {
        if (root != null)
        {
            postOrderTraversal(root.left);
            postOrderTraversal(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static int getCountOfNodes(TreeNode root)
    {
        if (root == null)
            return 0;

        int leftSubTreeCount = getCountOfNodes(root.left);
        int rightSubTreeCount = getCountOfNodes(root.right);
        int myOwnCount = 1;
        int totalCount = myOwnCount + leftSubTreeCount + rightSubTreeCount;

        return totalCount;

    }

    public static int getCountBadCode(TreeNode root)
    {
        return root == null ? 0 : getCountBadCode(root.left) + getCountBadCode(root.right) + 1;
    }

    public static boolean findKey(TreeNode root, int key)
    {
        if (root == null)
            return false;

        // return root.data == key || findKey(root.left, key) || findKey(root.right, key);

        if (root.data == key)
            return true;

        boolean keyFoundInLeftSubTree = findKey(root.left, key);
        boolean keyFoundInRightSubTree = findKey(root.right, key);

        return keyFoundInLeftSubTree || keyFoundInRightSubTree;
    }

    public static int getSumOfAllNodes(TreeNode root)
    {
        if (root == null)
            return 0;

        // return getSumOfAllNodes(root.left) + getSumOfAllNodes(root.right) + root.data;
        int sumOfLeftSumTree = getSumOfAllNodes(root.left);
        int sumOfRightSubTree = getSumOfAllNodes(root.right);
        int totalSum = sumOfLeftSumTree + sumOfRightSubTree + root.data;

        return totalSum;
    }

    public static int getMaxElement(TreeNode root)
    {
        if (root == null)
            return Integer.MIN_VALUE;

        int max = Math.max(getMaxElement(root.left), getMaxElement(root.right));
        return Math.max(root.data, max);
    }

    public static int getMinElement(TreeNode root)
    {
        if (root == null)
            return Integer.MAX_VALUE;

        int minOfLeftSubTree = getMinElement(root.left);
        int minOfRightSubTree = getMinElement(root.right);
        int min = Math.min(minOfLeftSubTree, minOfRightSubTree);
        return Math.min(root.data, min);
    }

}
