class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root==null){
		        return null;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root); //adding to the queue
        
        while(!queue.isEmpty()){
		        TreeNode curr = queue.poll(); //removes head of queue
		        TreeNode temp = curr.left;
		        curr.left = curr.right;
		        curr.right = temp;
		        
		        if(curr.left != null){
				        queue.offer(curr.left);
		        }
		        if(curr.right != null){
				        queue.offer(curr.right);
		        }
        }
        return root;
    }
}