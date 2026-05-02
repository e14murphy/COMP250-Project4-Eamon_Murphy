class Node
{
    String data;
    //Step 1 Change 1
    //added third child node
    Node left, right, center;

    Node(String item)
    {
        data = item;
        left = right = center = null;
    }
}

class BinaryTree
{

    public static void main(String args[])
    {
        //Step 1 Change 2
        //Added center nodes to some parts of tree in a way reminiscent of the original tree.
        //I didn't have any exact idea in mind for this, just did what felt right

        //Step 3
        //Overwrote arbitrary test tree with tree derived from maze.
        //The maze was made with the direction of each child node being relative to the path used to approach the parent
        //node visually, always viewing the parent and child nodes with the path used to approach the parent being
        //"above" the parent node and vertical.
        //The numberings are arbitrary. I numbered every node left to right as they appear in the maze, without regard
        //to the walls.
        //Also, added nodes 49L and 49R, the children of node 49 missing in the original maze
        BinaryTree tree = new BinaryTree();
        tree.root = new Node("A");
        tree.root.left = new Node("2");
        tree.root.left.left = new Node("1");
        tree.root.left.left.left = new Node("23");
        tree.root.left.left.left.left = new Node("48");
        tree.root.left.left.left.right = new Node("25");
        tree.root.left.left.right = new Node("19");
        tree.root.left.left.right.left = new Node("24");
        tree.root.left.left.right.right = new Node("20");
        tree.root.left.right = new Node("6");
        tree.root.right = new Node("8");
        tree.root.right.left = new Node("7");
        tree.root.right.right = new Node("9");
        tree.root.right.right.left = new Node("15");
        tree.root.right.right.left.left = new Node("14");
        tree.root.right.right.left.center = new Node("26");
        tree.root.right.right.left.center.left = new Node("21");
        tree.root.right.right.left.center.right = new Node("30");
        tree.root.right.right.left.center.right.left = new Node("35");
        tree.root.right.right.left.center.right.left.left = new Node("34");
        tree.root.right.right.left.center.right.left.left.left = new Node("33");
        tree.root.right.right.left.center.right.left.left.left.left = new Node("29");
        tree.root.right.right.left.center.right.left.left.left.right = new Node("43");
        tree.root.right.right.left.center.right.left.left.left.right.left = new Node("42");
        tree.root.right.right.left.center.right.left.left.left.right.center = new Node("49");
        tree.root.right.right.left.center.right.left.left.left.right.center.left = new Node("49L");
        tree.root.right.right.left.center.right.left.left.left.right.center.right = new Node("49R");
        tree.root.right.right.left.center.right.left.left.left.right.right = new Node("44");
        tree.root.right.right.left.center.right.left.left.left.right.right.left = new Node("45");
        tree.root.right.right.left.center.right.left.left.left.right.right.left.left = new Node("46");
        tree.root.right.right.left.center.right.left.left.left.right.right.left.left.left = new Node("47");
        tree.root.right.right.left.center.right.left.left.left.right.right.left.left.right = new Node("Z");
        tree.root.right.right.left.center.right.left.left.left.right.right.left.right = new Node("41");
        tree.root.right.right.left.center.right.left.left.left.right.right.right = new Node("39");
        tree.root.right.right.left.center.right.left.left.right = new Node("40");
        tree.root.right.right.left.center.right.left.right = new Node("36");
        tree.root.right.right.left.center.right.right = new Node("31");
        tree.root.right.right.left.right = new Node("27");
        tree.root.right.right.left.right.left = new Node("32");
        tree.root.right.right.left.right.left.left = new Node("37");
        tree.root.right.right.left.right.left.right = new Node("38");
        tree.root.right.right.left.right.left.right.left = new Node("50");
        tree.root.right.right.left.right.left.right.right = new Node("18");
        tree.root.right.right.left.right.left.right.right.left = new Node("13");
        tree.root.right.right.left.right.left.right.right.right = new Node("17");
        tree.root.right.right.left.right.left.right.right.right.left = new Node("5");
        tree.root.right.right.left.right.left.right.right.right.center = new Node("16");
        tree.root.right.right.left.right.left.right.right.right.right = new Node("22");
        tree.root.right.right.left.right.right = new Node("28");
        tree.root.right.right.right = new Node("10");
        tree.root.right.right.right.left = new Node("11");
        tree.root.right.right.right.left.left = new Node("12");
        tree.root.right.right.right.left.right = new Node("4");
        tree.root.right.right.right.right = new Node("3");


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
        //Step 1 Change 3
        //added check to see if center child node is null
        if (node.left == null && node.center == null && node.right == null) {
            //if(path[pathLen-1].equals("K"))
            printArray(path, pathLen);
        }
        else
        {
            /* otherwise try both subtrees */
            //Step 1 Change 4
            //added line to print center node recursively
            printPathsRecur(node.left, path, pathLen);
            printPathsRecur(node.center, path, pathLen);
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

