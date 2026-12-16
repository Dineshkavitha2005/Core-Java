class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}

class Queue{
    Node head=null;
    Node tail=null;

    void add(int d){
        Node new_node=new Node(d);
        if(head==null){
            head=tail=new_node;
            return;
        }
        tail.next=new_node;
        tail=new_node;
    }

    void pool(){
        Node temp=head;
        head=head.next;
        temp.next=null;
    }

    void peek(){
        System.out.println(head.data);
    }
}

public class QueueDSA {
    public static void main(String[] args) {
        Queue q=new Queue();
        
        q.add(1);
        q.add(2);
        q.add(3);
        q.pool();
        q.peek();
    }
    
}
