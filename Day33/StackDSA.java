class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}

class stack{
    Node head=null;

    void push(int d){
        Node new_node=new Node(d);
        if(head==null){
            head=new_node;
            return;
        }
        new_node.next=head;
        head=new_node;
    }

    void pop(){
        Node temp=head;
        head=head.next;
        temp.next=null;
    }

    void peek(){
        System.out.println(head.data);
    }
}

public class StackDSA {
    public static void main(String[] args) {
        stack s=new stack();
        
        s.push(1);
        s.push(2);
        s.push(3);
        s.pop();
        s.peek();
    }
    
}
