
class Node {
    int data;
    Node next;

    Node(int val) {
        this.data = val;                                                                                                                                  
    }
}

public class CircularList {
    Node root;

    void addLast(int data) {
        Node s = new Node(data);

        if (root == null) {
            root = s;
            s.next = root;
            return;
        }

        Node temp = root;

        while (temp.next != root) {
            temp = temp.next;
        }

        temp.next = s;
        s.next = root;
    }

    void addFirst(int data){
        Node s=new Node(data);
        Node temp=root;
        while(temp.next!=root){
            temp=temp.next;
        }
        if(root==null){
            root=s;
            s.next=root;
            return;
        }
        s.next=root;
        root=s;
        temp.next=root;
    }

    void addMiddle(int data,int k){
        Node b=new Node(data);
        if(root==null){
            root=b;
            return;
        }
        if(k<0 || k==1){
            addFirst(data);
            return;
        }else if(k>=this.count()){
            addLast(data);
            return;
        }
        Node temp=root;
        int i=1;
        while(i<k-1){
            temp=temp.next;
            i++;
        }
        b.next=temp.next;
        temp.next=b;

    }

    void printList() {
        if (root == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = root;

       do{
            System.out.println(temp.data);
            temp = temp.next;
        } while (temp != root);
    }

    void removeLast(){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        Node temp=root;
        do{
            temp=temp.next;
        }while(temp.next.next!=root);
        temp.next=root;
    }

    void removeFirst(){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        Node temp=root;

        do{
            temp=temp.next;
        }while(temp.next!=root);
        root=root.next;
        temp.next=root;
    }

    void removeMiddle(int k){
        if(root==null){
            System.out.println("List Is Empty ");
            return;
        }
        if(k<0 || k>count()){
            System.out.println("Invalid Position ");
            return;
        }
        if(k==1){
            removeFirst();
            return;
        }
        if(k==count()){
            removeLast();
            return;
        }
        Node temp=root;
        for(int i=1;i<k-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }

    int count(){
        Node b=root;
        int cnt=1;
        do{
            b=b.next;
            cnt++;
        }while(b.next!=root);
        return cnt;
    }

    public static void main(String[] args) {
        CircularList l = new CircularList();

        System.out.println("Inserting at End : ");
        l.addLast(10);
        l.addLast(20);
        l.addLast(30);

        l.printList();

        System.out.println("Inserting at First : ");
        l.addFirst(5);
        l.printList();

        System.out.println("Length is : "+l.count());
        
        System.out.println("Inserting At 3 Position value : 15 ");
        l.addMiddle(15,3);
         l.printList();

         System.out.println("Remove At the Last :");
         l.removeLast();
         l.printList();

         System.out.println("Remove At First : ");
         l.removeFirst();
         l.printList();

         System.out.println("Remove At Position 2 : ");
         l.removeMiddle(2);
         l.printList();
    }
}
