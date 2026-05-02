# COMP250-Project4-Eamon_Murphy

For this project, I found the trinary tree which represents a provided maze, and altered a provided main module (the original is included in the repository for reference, titled "Provided_code-main") which originally found all paths to leaves for a binary tree to work with this new trinary tree.

Step 1: Alter the code to work for a trinary tree instead of a binary tree.
For this step, I:
- Altered the Node constructor in class Node to have a third child node attribute center, in addition to node attributes left and right
- Changed the provided example tree arbitrarily to be a trinary tree for testing
- Changed the if statement in printPathsRecur which checks to see if a node is a leaf to see the center child node is null in addition to the left and right nodes
- Changed the else block of the mentioned if statement which tries all subtrees if the current node is not a leaf to also try the subtree with the center child node as its root

Step 2: Translate the given maze into a trinary tree
For this step, I numbered all the nodes in the given tree (original included, titled "Original_Maze") and then translated those numbered nodes to a trinary tree. Two pictures which view the full tree are included, and titled "Tree1" and "Tree2". "Original_Maze" has shapes in the maze wherever there is a node, squares representing leaf nodes, circles representing nodes with two children, and diamonds representing nodes with three children. The numbered maze is also included, titled "NumberedMaze". I decided to number every node arbitrarily, starting from one, going left to right. Initially I tried to use Google Gemini to number them for me, but somehow the so called advanced AI developed by the five trillion dollar tech company failed miserably at **numbering shapes**, so I had to print out the maze and number them by hand. A screenshot of the failure is included, titled "how".
After numbering them all, I made the tree such that the left, center, and right child nodes of each parent node would have their position determined as if I was viewing the parent node top down from the direction it was approached by its own parent node. For clarity, if the line between the "grandparent" node and the parent node would is positioned vertically, the "grandparent" would be at the very top, parent in the middle, and children at the bottom. Also, although node 49 was a circle, and has two paths splitting off from it, there were no leaf nodes at the end of those paths. I added nodes not included in the maze 49L and 49R to my code, as I believe there were intended to be nodes there, and this is reflected in my tree, but I chose not to draw them into my numbered maze.

Step 3: Run the code to find all paths and the solution to the maze
For this step, I wrote my translated trinary tree into Main in place of the example tree. Running the program successfully prints every path to every leaf, including the correct path from start to finish. A screenshot is included, titled "results".

