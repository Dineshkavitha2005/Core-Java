import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}

class BinaryTree{
    Node root;
    void insert(int d){
        Node new_node=new Node(d);
        if(root==null){
            root=new_node;
            return;
        }
        Queue<Node> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            Node temp=q.poll();
            if(temp.left==null){
                temp.left=new_node;
                return;
            }
            else{
                q.offer(temp.left);
            }
            if(temp.right==null){
                temp.right=new_node;
                return;
            }
            else{
                q.offer(temp.right);
            }
        }
    }
    void levelOrder(Node root){
        if(root==null)
            return;
        Queue<Node> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            Node temp=q.poll();
            System.out.print(temp.data+" ");
            if(temp.left!=null)
                q.offer(temp.left);
            if(temp.right!=null)
                q.offer(temp.right);
        }
    }
    void inorder(Node temp){
        if(temp==null)
            return;
        inorder(temp.left);
        System.out.print(temp.data+" ");
        inorder(temp.right);
    }
    void preorder(Node temp){
        if(temp==null)
            return;
        System.out.print(temp.data+" ");
        preorder(temp.left);
        preorder(temp.right);
    }
    void postorder(Node temp){
        if(temp==null)
            return;
        postorder(temp.left);
        postorder(temp.right);
        System.out.print(temp.data+" ");
    }

}
public class TreeTraversal {
    public static void main(String[] args) {
        BinaryTree tree=new BinaryTree();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);
        tree.insert(6);
        tree.insert(7);
        System.out.print("Levelorder: ");
        tree.levelOrder(tree.root);
        System.out.println();
        System.out.print("Inorder: ");
        tree.inorder(tree.root);
        System.out.println();
        System.out.print("Preorder: ");
        tree.preorder(tree.root);
        System.out.println();
        System.out.print("Postorder: ");
        tree.postorder(tree.root);
    }
}
