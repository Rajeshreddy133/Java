class DNode{
    int data;
    DNode prev;
    DNode next;

    DNode(int data){
        this.data=data;
    }

}
public class DoubleList {
    DNode root;

    void addLast(int data){
        DNode n=new DNode(data);
        if(root==null){
            root=n;
            n.prev=null;
            n.next=null;
            return;
        }
        DNode temp=root;
        while(temp.next!=null){
            temp=temp.next;
        }
        n.prev=temp;
        temp.next=n;

    }

    void addFirst(int data){
        DNode n=new DNode(data);
        if(root==null){
            root.next=n;
            return;
        }
        n.prev=root;
        n.next=root.next;
        root=n;
    }

    void addMiddle(int data,int k){
        DNode n=new DNode(data);
        if(k<0 || k==1){
            addFirst(data);
            return;
        }
        if(k>=count()){
            addLast(data);
            return;
        }
        DNode temp=root;
        for(int i=1;i<k-1;i++){
            temp=temp.next;
        }
        temp.next.prev=n;
        n.next=temp.next;
        temp.next=n;
        n.prev=temp;
    }

    void removeFirst(){
        if(root==null){
            System.out.println("List is Empty ");
            return;
        }
        root=root.next;
        root.prev=null;
    }

    void removeLast(){
        if(root==null){
            System.out.println("List is Empty ");
            return;
        }
        DNode temp=root;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next.prev=null;
        temp.next=null;
    }

    void removeMiddle(int k){
        if(root==null){
            System.out.println("List is Empty ");
            return;
        }
        if(k<0 || k>count()){
            System.out.println("Invalid Position ");
            return;
        }
        DNode temp=root;
        for(int i=1;i<k-1;i++){
            temp=temp.next;
        }
        temp.next.next.prev=temp;
        temp.next=temp.next.next;
    }

    void reverseList(){
        DNode l=root;
        DNode r=root;
        while(r.next!=null){
            r=r.next;
        }
        while(l!=r){
            int temp=l.data;
            l.data=r.data;
            r.data=temp;
            l=l.next;
            r=r.prev;
        }
    }

    void reverse(){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        DNode present=root;
        DNode prev=null;
        DNode next=present.next;
        while(present!=null){
            next=present.next;
            present.next=prev;
            prev=present;
            present=next;
        }
        root=prev;
    }



    void removeByValue(int v){
        DNode temp=root;
        int cnt=1;
        while(temp.data!=v && temp.next!=null){
            cnt++;
            temp=temp.next;
        }
        if(cnt==1){
            removeFirst();
            return;
        }
        if(cnt==count()){
            removeLast();
            return ;
        }
        removeMiddle(cnt);
    }

    int count(){
        DNode n=root;
        int cnt=0;
        while(n!=null){
            n=n.next;
            cnt++;
        }
        return cnt;
    }

    void printList(){
        DNode temp=root;
        if(root==null){
            System.out.println("List is Empty ");
            return;
        }
        while(temp.next!=null){
            System.out.println(temp.prev+"   "+temp.data+"    "+temp.next);
            temp=temp.next;
        }
         System.out.println(temp.prev+"   "+temp.data+"    "+temp.next);
    }
    public static void main(String[] args) {
        DoubleList l=new DoubleList();
        System.out.println("Initial List : "+l.root);

        System.out.println("Add Last : ");
        l.addLast(3);
        l.addLast(4);
        l.addLast(5);
        l.addLast(6);
        l.addLast(7);
        l.printList();

        // System.out.println("Length is : "+l.count());

        // System.out.println("Add First : ");
        // l.addFirst(3);
        // l.printList();

        //  System.out.println("Add At Position 3  : ");
        // l.addMiddle(0,3);
        // l.printList();

        //   System.out.println("Remove First  : ");
        // l.removeFirst();
        // l.printList();


        // System.out.println("Remove Last  : ");
        //  l.removeLast();
        //  l.printList();

        //  System.out.println("Remove At Position 2 : ");
        //  l.removeMiddle(2);
        //  l.printList();

        //  System.out.println("Remove By Valiue  4: ");
        //  l.removeByValue(2);
        //  l.printList();


        System.out.println("Reverse List : ");
        l.reverse();
        l.printList();

    }
}
