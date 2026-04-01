class SameTree  {
    public boolean isSameTree(TreeNode p, TreeNode q) {
      //case1:both null->same
      if(p==null&&q==null)
      return true;
      //case2:one null
      if(p==null||q==null)
      return false;
      //case3:value mismatch
      if(p.val!=q.val)
      return false;
      //case4:check left+right
      return isSameTree(p.left,q.left)&& isSameTree(p.right,q.right); 
    }
}