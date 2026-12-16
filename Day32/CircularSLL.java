class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class CircularLinkedList{
    Node head;
    Node tail;

    void insertAtBegin(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            tail=nn;
            tail.next=head;
            return;
        }
        nn.next=head;
        head=nn;
        tail.next=head;
    
    }

    void insertAtEnd(int data){
        Node nn=new Node(data);
        if(head==null){
            head=nn;
            tail=nn;
            tail.next=head;
            return;
        }
        tail.next=nn;
        tail=nn;
        tail.next=head;
    }

    void insertAtPosition(int data,int position){
        if(position<1){
            System.out.println("Invalid Position");
            return;
        }
        if(position==1){
            insertAtBegin(data);
            return;
        }
        if(head==null){
            return;
        }
        Node temp=head;
        for(int i=1;i<position-1;i++){
            temp=temp.next;
            
            if(temp==head) return;

        }
        Node nn=new Node(data);
        nn.next=temp.next;
        temp.next=nn;
    }

    void deleteAtBegin(){
        if(head==null) return;
        if(head==tail){
            head=null;
            tail=null;
            return;
        }
        head=head.next;
        tail.next=head;
    }

    void deleteAtEnd(){
        if(head==null) return;
        if(head==tail){
            head=null;
            tail=null;
            return;
        }
        Node temp=head;
        while(temp.next!=tail){
            temp=temp.next;
        }
        tail=temp;
        tail.next=head;
    }
    
    void display(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        do { 
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        } while (temp!=head);
        System.out.println("Connected with head");
    }
}

public class CircularSLL {
    public static void main(String[] args) {
        CircularLinkedList l=new CircularLinkedList();

    /*  l.insertAtBegin(10);
        l.insertAtBegin(20);
        l.insertAtBegin(30);
        l.insertAtBegin(40);
        l.insertAtBegin(50);
        l.display();*/

        l.insertAtEnd(10);
        l.insertAtEnd(20);
        l.insertAtEnd(30);
        l.insertAtEnd(40);
        l.insertAtEnd(50);
        l.display();
        l.deleteAtBegin();
        l.deleteAtEnd();
        l.display();
        l.insertAtPosition(35, 3);
        l.display();
    }
}