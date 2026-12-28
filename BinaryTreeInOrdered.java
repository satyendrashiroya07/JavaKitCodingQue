import java.util.ArrayList;
import java.util.List;

class TreeNode {
    long val;
    TreeNode left;
    TreeNode right;
    TreeNode(long x) {
        val = x;
        left = null;
        right = null;
    }

    @Override
    public String toString() {
        return "TreeNode{" +
                "val=" + val +
                ", left=" + left +
                ", right=" + right +
                '}';
    }
}

public class BinaryTreeInOrdered {
    public List<Long> inorderTraversal(TreeNode root) {
        List<Long> inOrder = new ArrayList<>();
        inorderHelper(root, inOrder);
        return inOrder;
    }

    private void inorderHelper(TreeNode node, List<Long> inOrder) {
        if (node == null) {
            return;
        }
        System.out.println(node);
        inorderHelper(node.left, inOrder);   // 1. Left
        inOrder.add(node.val);               // 2. Root
        System.out.println(node.val);
        inorderHelper(node.right, inOrder);  // 3. Right
    }

    public List<List<Integer>> levelInorderTraversal(TreeNode root){
        List<List<Integer>> answer = new ArrayList<>();


        levelInorderHelper(root, answer);
        return answer;
    }

    public void levelInorderHelper(TreeNode node, List<List<Integer>> answer){
        //
    }


    public boolean binaryTreeSearching(TreeNode root, int k) {
        List<Long> list = new ArrayList<>();
        if(root == null){
            return false;
        }

        binaryTreeSearchingHelper(root, list);

        System.out.println(list);

        if(list.contains((long) k))
        {
            return true;
        }

        return false;
    }

    public void binaryTreeSearchingHelper(TreeNode node, List<Long> list){
        if(node == null){
            return;
        }


        list.add(node.val);
        binaryTreeSearchingHelper(node.left, list);
        binaryTreeSearchingHelper(node.right, list);
    }

    public static void main(String[] args){
        BinaryTreeInOrdered bt = new BinaryTreeInOrdered();

        // Sample Input 1: root 5, left 1, right 4 (left 3, right 6)
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(3);
        root.right.right = new TreeNode(6);

        List<Long> result = bt.inorderTraversal(root);

        System.out.println(bt.binaryTreeSearching(root,3));

        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result.get(i));
        }
        System.out.println();
    }
}