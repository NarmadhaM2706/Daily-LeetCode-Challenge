/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        String s="";
        if(root==null) return s;
        Queue<TreeNode> q= new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            TreeNode p=q.poll();
            if(p==null)
            {
                s+="# ";
                continue;
            }
            s+=String.valueOf(p.val)+" ";
            q.add(p.left);
            q.add(p.right); 
        }
        return s;
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr= data.split(" ");
        if(arr[0].equals("#") || data.equals("")) return null;
        Queue<TreeNode> q=new LinkedList<>();
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        q.add(root);//whenever u add in tree ,add in q
        int i=1;
        while(i<arr.length){//unti i have element
            TreeNode p=q.poll();
            if(arr[i].equals("#")){
                p.left=null;
            }
            else
            {
            p.left = new TreeNode(Integer.parseInt(arr[i]));
            q.add(p.left);
            }
            i++;
            if(i<arr.length){
                if(arr[i].equals("#")){
                    p.right=null;
                }
            else{    
            p.right=new TreeNode(Integer.parseInt(arr[i]));
            q.add(p.right);
            }
            i++;
            }
        }
return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));