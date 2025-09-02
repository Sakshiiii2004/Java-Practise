package LinkedList;
public class AddRemoveNode {

     public class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
         Node newNode = new Node(data);
         size++;
         if(head==null){
             head = tail = newNode;
             return;
         }
         newNode.next = head;
         head = newNode;
    }

    public int removeFirst(){
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if(size==1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    public void addLast(int data) {
         Node newNode = new Node(data);
         size++;
         if(head == null) {
             head = tail = newNode;
             return;
         }
         tail.next = newNode;
         tail = newNode;

    }
    public void addMiddle(int idx, int data) {
         if(idx==0){
             addFirst(data);
             return;
         }
         Node newNode = new Node(data);
         size++;
         Node temp = head;
         int i=0;
         while(i < idx-1){
             temp = temp.next;
             i++;
         }
         newNode.next = temp.next;
         temp.next = newNode;
    }

    public void print() {
         if(head==null){
             System.out.println("LinkedList is empty." );
             return;
         }

         Node temp = head;
         while(temp!=null){     //till null i.e. till end
             System.out.print(temp.data+" -> ");
             temp = temp.next;
         }
        System.out.println("null");
    }

    public static void main(String[] args) {
        AddRemoveNode list = new AddRemoveNode();
        list.print();
        list.addFirst(1);
        list.print();
        list.addFirst(2);
        list.print();
        list.addLast(3);
        list.print();
        list.addLast(4);
        list.print();
        list.addMiddle(2,9);
        list.print();
        list.removeFirst();
        list.print();
        System.out.println("Size: "+list.size);
    }
}
