class Symmetric{
    public boolean isSymmetric(TreeNode root) {
        if(root==null)return true;
        return isMirror(root.left,root.right);
    }
    private boolean isMirror(TreeNode left,TreeNode right){
        //both null-->symmetric
        if(left==null&& right==null)
        return true;
        //one null-->not symmetric
        if(left==null||right==null)
        return false;
        //value mustmatch
        if(left.val != right.val)
        return false;
        //mirror check
        return isMirror(left.left,right.right)&& isMirror(left.right,right.left);
    }
    }