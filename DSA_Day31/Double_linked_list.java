class Node{
    int data;
    Node prev,next;
    Node(int d){
        data=d;
        prev=null;
        next=null;
    }
}
class DLL{
    Node head,tail;
    
    void insert(int d){
        Node new_node=new Node(d);
        if(head==null){
            head=tail=new_node;
            return;
        }
        tail.next=new_node;
        new_node.prev=tail;
        tail=new_node;
    }

    void insertBegin(int d){
        Node new_node=new Node(d);
        if(head==null){
            head=tail=new_node;
            return;
        }
        new_node.next=head;
        head.prev=new_node;
        head=new_node;
    }

    void insertMiddle(int d,int pos){
        if(pos<=1){
            insertBegin(d);
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1 && temp!=null;i++){
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("Invalid Position");
            return;
        }
        if(temp==tail){
            insert(d);
            return;
        }
        Node newNode=new Node(d);
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next.prev=newNode;
        temp.next=newNode;
    }

    void deleteBegin(){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        head=head.next;
        temp.next=null;
        head.prev=null;
    }

    void deleteEnd(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        if(head==tail){
            head=tail=null;
            return;
        }
        tail=tail.prev;
        tail.next=null;
    }

    void deleteMiddle(int pos){
        if(head==null||pos<1){
            System.out.println("Invalid position");
            return;
        }
        if(pos==1){
            deleteBegin();
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1 && temp!=null;i++){
            temp=temp.next;
        }
        if(temp==null||temp.next==null){
            System.out.println("Invalid Position");
            return;
        }
        if(temp.next==tail){
            deleteEnd();
            return;
        }
        temp.next=temp.next.next;
        temp.next.prev=temp;
    }

    void printForward(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" <-> ");
            temp=temp.next;
        }
        System.out.println("NULL");
    }

    void printBackward(){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data+" <-> ");
            temp=temp.prev;
        }
        System.out.println("NULL");
    }
}

public class Double_linked_list {
    public static void main(String[] args) {
        DLL l=new DLL();
        l.insert(10);
        l.insert(20);
        l.insert(30);
        l.insert(40);
        l.insertBegin(5);
        l.insertMiddle(25, 4);
        System.out.println("Forward:");
        l.printForward();
        System.out.println("Backward:");
        l.printBackward();
        l.deleteBegin();
        l.deleteEnd();
        l.deleteMiddle(2);
        System.out.println("After Deletion(forward):");
        l.printForward();
        System.out.println("After Deletion(Backward):");
        l.printBackward();
        
    }
}
