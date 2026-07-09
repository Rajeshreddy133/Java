import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
 }
public class BTreeInOrderTraversal {
    
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
              result.add(current.val);  
            current = current.right;
        }
        return result;
    }
    public static void main(String[] args) {

        /*
                1
                 \
                  2
                 /
                3

        Inorder: 1 3 2
        */

        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.left = new TreeNode(3);
        root.right.right=new TreeNode(4);

        BTreeInOrderTraversal obj = new BTreeInOrderTraversal();

        List<Integer> result = obj.inorderTraversal(root);

        System.out.println("Inorder Traversal:");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
