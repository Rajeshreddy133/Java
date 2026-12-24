class Bottle{
    int data;
    Bottle add;
    
    Bottle(int data){
        this.data=data;
    }
}

public class LinkedList
{
    Bottle root;
    
    void addFirst(int data){
        Bottle b=new Bottle(data);
        if(root==null){
            root=b;
            return;
        }
        b.add=root;
        root=b;
    }
    
    void addEnd(int data)
    {
        Bottle b=new Bottle(data);
        if(root==null){
            root=b;
            return;
        }
        Bottle d=root;
        while(d.add!=null){
            d=d.add;
        }
        d.add=b;
    }
    
    void addMiddle(int data,int k){
        Bottle b=new Bottle(data);
        if(root==null){
            root=b;
            return;
        }
        if(k<0){
            k=1;
        }else if(k>this.count()){
            k=this.count();
        }
        Bottle temp=root;
        int i=1;
        while(i<k-1){
            temp=temp.add;
            i++;
        }
        b.add=temp.add;
        temp.add=b;

    }
    
    void deleteLast(){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        Bottle temp=root;
        while(temp.add.add!=null){
            temp=temp.add;
        }
        temp.add=null;
    }
    
    void deleteFirst(){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        if(this.count()>1){
            root=root.add;
        }else{
            root=null;
        }
    }
    
    void deleteMiddle(int k){
        if(root==null){
            System.out.println("List is Empty");
            return;
        }
        if(k<0 || k>=this.count()){
            System.out.println("Invalid Position ");
        }else{
            Bottle temp=root;
            int i=1;
            while(i<k-1){
                temp=temp.add;
                i++;
            }
            if(temp.add!=null){
                temp.add=temp.add.add;
            }else{
                temp=null;
            }
        }
        
    }

     void deleteByValue(int v){
        Bottle b=root;
        if(root==null){
            System.out.println("List is Empty ");
            return;
        }
        int cnt=1;
        while(b.data!=v && b.add!=null){
            b=b.add;
            cnt++;
        }
        if(cnt==1){
            deleteFirst();
        }
        else if(b.data==v){
            deleteMiddle(cnt);
        }else{
            System.out.println("Element not  data");
        }
    }
    

    void reverseList(){
        int idx=count();
        Bottle temp=root;
        int arr[]=new int[idx];
        for(int i=0;i<idx;i++){
            arr[i]=temp.data;
            temp=temp.add;
        }
        temp=root;
        for(int i=idx-1;i>=0;i--){
            temp.data=arr[i];
            temp=temp.add;
        }
    }

    void bubbleSort(){
        if(root==null || root.add==null){
            return;
        }
        for(Bottle i=root;i.add!=null;i=i.add){
            for( Bottle j=root;j.add!=null;j=j.add){
                if(j.data>j.add.data){
                    int temp=j.data;
                    j.data=j.add.data;
                    j.add.data=temp;
                }
            }
        }
    }

    void selectionSort(){
        for(Bottle i=root;i.add!=null;i=i.add){
            for(Bottle j=i.add;j.add!=null;j=j.add){
                if(i.data>j.data){
                    int temp=i.data;
                    i.data=j.data;
                    j.data=temp;
                }
            }
        }
    }

    void insertionSort(){
        for(Bottle i=root.add;i!=null;i=i.add){
            Bottle j=root;
            int key=i.data;
            while(i!=j){
                if(j.data>key){
                    int temp=j.data;
                    j.data=key;
                    key=temp;
                }
                j=j.add;
            }
            i.data=key;
        }
    }

    int count(){
        Bottle b=root;
        int cnt=0;
        while(b!=null){
            b=b.add;
            cnt++;
        }
        return cnt;
    }

    void printList(){
        Bottle temp=root;
        while(temp.add!=null){
	        System.out.println(temp.data+" "+temp.add);
	       temp=temp.add;
	    }
	    System.out.println(temp.data+" "+temp.add);
    }
    
	public static void main(String[] args) {
		LinkedList l=new LinkedList();
	    System.out.println("Initial Root : "+l.root);
	    l.addEnd(19);
	    l.addEnd(3);
	    l.addEnd(34);
	    l.addEnd(11);
        l.addEnd(4);
	    System.out.println("After Inserting Elelments : ");
	    l.printList();


        l.reverseList();
         System.out.println("Reverse List: ");
	    l.printList();

        // System.out.println("Insertion Sort List : ");
        // l.insertionSort();
        // l.printList();
        
        // System.out.println("Bubblesort List is : ");
        //  l.bubbleSort();
        // l.printList();

	    // System.out.println("Afetr Adding 18 in First : ");
	    // l.addFirst(18);
	    // l.printList();

	    // System.out.println("Insereting 25 at position 4 : ");
	    // l.addMiddle(25,3);
	    // l.printList();
	     
	     System.out.println("length of linked List is : "+l.count());

        //  System.out.println("Selection Sort List : ");
        //  l.selectionSort();
        //  l.printList();

        //  System.out.println("After deleting last element : ");
	    //  l.deleteLast();
	    //  l.printList();

        // System.out.println("Afetr deleting First Element : ");
	    //  l.deleteFirst();
	    //  l.printList();
	     
        //  System.out.println("Afetr deleting Element At Position 2 : ");
	    //  l.deleteMiddle(2);
	    //  l.printList();

        //  System.out.println(" Deleting Node by value : 99");

        //  l.deleteByValue(99);
        //  l.printList();

        //  System.out.println(l.root.data);
	}
}
