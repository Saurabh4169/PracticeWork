

public class CreatingNode {

    public static class Node{
        int  data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }

    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data){
        // step1 create new node
        Node newNode= new Node(data);
        if(head==null){
            head=tail=newNode;
            return;

        }

        // step2 link node
        newNode.next=head;
        // step 3 making new node as head
        head=newNode;
    }

    public void addLast(int data){
        Node newNode=new Node(data); // step  1 created new node

        if(head==null){
            head=tail=newNode;
            return;
        }

          //step 2 - link tail to new node
          tail.next=newNode;
          tail=newNode;

    }
    public void printData(){

        if(head==null){
            System.out.print("LL is empty");
        }
        Node  temp;
        temp=head;
        while(temp!=null){
            System.out.print(temp.data);
            temp=temp.next;
        }
        System.out.println("");

    }

    public void addMiddle(int idx, int data){
        
    
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode =new Node(data);
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;


    }


    public static void main(String args[]){
        CreatingNode ll=new CreatingNode();
        
        ll.printData();
        ll.addFirst(2);

       
        
        ll.printData();
        ll.addFirst(1);

        ll.printData();
        ll.addLast(3);

        ll.printData();
        ll.addLast(4);
        ll.addMiddle(2, 5);

        ll.printData();

    }
    
}
