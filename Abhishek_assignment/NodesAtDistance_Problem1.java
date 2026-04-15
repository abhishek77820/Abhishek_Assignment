
// problem 1 : print all nodes at distance k from root of a binary tree.public 
/* Approach :
- use recursion . at each node reduce k by 1
- when k becomes 0, print  thenode.
- recurse leftbandrightwith   (k-1)

 */
public class NodesAtDistance_Problem1 {
    //nod class given as in assignment

    static class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }

    /*
      -recursively prints all nodes at distance k from given node .
      - @param node - current node
      - @param k - remaning distance
     */
    static void printNodesAtDistanceK(Node node, int k) {
        // Base case 1 : if node is null, nothing to do

        if (node == null) {
            return;
        }

        // base case 2 : if k is 0 , we rached required distance and print node
        if (k == 0) {
            System.out.print(node.data);
            return;

        }

        // recurse into left subtree with k-1
        printNodesAtDistanceK(node.right, k - 1);

    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        //Test k =2 
        System.out.println("Nodes at distance 2 : ");
        printNodesAtDistanceK(root, 2);
        System.out.println();

        // Teest k =1;
        System.out.print("nodes at distance 1 : ");
        printNodesAtDistanceK(root, 1);
        System.out.println();

        // test k =0;
        System.out.print("Node at distance 0 : ");
        printNodesAtDistanceK(root, 0);
        System.out.println();

    }
}
