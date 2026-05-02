class Node
{
    String data;
    Node left, right;

    Node(String item)
    {
        data = item;
        left = right = null;
    }
}

class BinaryTree
{

    public static void main(String args[])
    {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node("A");
        tree.root.left = new Node("B");
        tree.root.right = new Node("C");
        tree.root.right.left = new Node("D");
        tree.root.right.right = new Node("E");
        tree.root.right.right.left = new Node("F");
        tree.root.right.right.right = new Node("G");
        tree.root.right.right.left.left = new Node("I");
        tree.root.right.right.left.right = new Node("H");
        tree.root.right.right.right.right = new Node("J");
        tree.root.right.right.right.left = new Node("K");


        /* Let us test the built tree by printing preorder traversal */
        tree.printPaths(tree.root);
    }


    Node root;

    void printPaths(Node node)
    {
        String path[] = new String[1000];
        printPathsRecur(node, path, 0);
    }


    void printPathsRecur(Node node, String path[], int pathLen)
    {
        if (node == null)
            return;

        /* append this node to the path array */
        path[pathLen] = node.data;
        pathLen++;

        /* it's a leaf, so print the path that led to here */
        if (node.left == null && node.right == null) {
            //if(path[pathLen-1].equals("K"))
            printArray(path, pathLen);
        }
        else
        {
            /* otherwise try both subtrees */
            printPathsRecur(node.left, path, pathLen);
            printPathsRecur(node.right, path, pathLen);

        }
    }

    /* Utility function that prints out an array on a line. */
    void printArray(String ints[], int len)
    {
        int i;
        for (i = 0; i < len; i++)
        {
            System.out.print(ints[i] + " ");
        }
        System.out.println("");
    }

}

