class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    public TreeNode(int val){
        this.val = val;
        left = null;
        right = null;
    }
}
public class Main{

    public static TreeNode findLCA(TreeNode root,int n1,int n2){
        if(root == null){
            return null;
        }
        if(root.val == n1 || root.val == n2){
            return root;
        }

        TreeNode left = findLCA(root.left,n1,n2);
        TreeNode right = findLCA(root.right,n1,n2);

        if(left != null && right != null){
            return root;
        }
        if(left != null){
            return left;
        }
        return right;
    }

    public static void main(String[] args){
        TreeNode t1 = new TreeNode(1);
        TreeNode t2 = new TreeNode(2);
        TreeNode t3 = new TreeNode(3);
        TreeNode t4 = new TreeNode(4);
        TreeNode t5 = new TreeNode(5);
        TreeNode t6 = new TreeNode(6);
        TreeNode t7 = new TreeNode(7);

        t4.left = t2;
        t4.right = t5;
        t2.left = t1;
        t2.right = t3;
        t5.left = t6;
        t5.right = t7;

        TreeNode ans = findLCA(t4,3,6);
        System.out.print(ans.val);
    }
}