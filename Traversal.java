import java.util.*;
class Node{
    int data;
    Node left, right;
    Node(int data){
        this.data=data;
    }
}
public class Traversal {
    public static void main(String[]args){
        
    }
    
    static void inorder(Node node){
    if(node == null){
        return;
    }
    inorder(node.left);
    System.out.println(node.data+" ");
    inorder(node.right);

    }
    static void postorder(Node node){
    if(node == null){
        return;
    }
    postorder(node.left);
    postorder(node.right);
    System.out.println(node.data+" ");

    }
    static void preorder(Node node){
    if(node == null){
        return;
    }
    System.out.println(node.data+" ");
    preorder(node.left);
    preorder(node.right);

    }

    static void levelorder(Node root){
        if(root == null) return ;
        Queue<Node> queue= new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            Node current = queue.poll();
            System.out.print(current.data+" ");
            if(current.left!=null) queue.add(current.left);
            if(current.right!=null)queue.add(current.right);
        }


    }
}
