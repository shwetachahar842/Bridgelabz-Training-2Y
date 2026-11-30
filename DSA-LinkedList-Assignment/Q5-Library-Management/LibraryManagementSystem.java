public class LibraryManagementSystem {
    static class Book {
        String title,author,genre;int id;boolean available;Book prev,next;
        Book(String t,String a,String g,int i,boolean av){title=t;author=a;genre=g;id=i;available=av;}
        public String toString(){return "ID: "+id+", "+title+" | "+author+" | "+genre+" | "+(available?"Available":"Issued");}
    }
    private Book head,tail;private int count;
    public void addBeginning(String t,String a,String g,int id,boolean av){
        Book x=new Book(t,a,g,id,av);if(head==null)head=tail=x;
        else{x.next=head;head.prev=x;head=x;}count++;
    }
    public void addEnd(String t,String a,String g,int id,boolean av){
        Book x=new Book(t,a,g,id,av);if(tail==null)head=tail=x;
        else{tail.next=x;x.prev=tail;tail=x;}count++;
    }
    public void addAtPosition(int pos,String t,String a,String g,int id,boolean av){
        if(pos<1||pos>count+1)throw new IndexOutOfBoundsException("Invalid position");
        if(pos==1){addBeginning(t,a,g,id,av);return;}if(pos==count+1){addEnd(t,a,g,id,av);return;}
        Book p=head;for(int i=1;i<pos-1;i++)p=p.next;
        Book x=new Book(t,a,g,id,av);x.next=p.next;x.prev=p;p.next.prev=x;p.next=x;count++;
    }
    public boolean removeById(int id){
        Book p=head;while(p!=null&&p.id!=id)p=p.next;if(p==null)return false;
        if(p.prev==null)head=p.next;else p.prev.next=p.next;
        if(p.next==null)tail=p.prev;else p.next.prev=p.prev;
        count--;return true;
    }
    public void searchByTitle(String title){
        boolean f=false;for(Book p=head;p!=null;p=p.next)if(p.title.equalsIgnoreCase(title)){System.out.println(p);f=true;}
        if(!f)System.out.println("Book not found.");
    }
    public void searchByAuthor(String author){
        boolean f=false;for(Book p=head;p!=null;p=p.next)if(p.author.equalsIgnoreCase(author)){System.out.println(p);f=true;}
        if(!f)System.out.println("Book not found.");
    }
    public boolean updateAvailability(int id,boolean available){
        for(Book p=head;p!=null;p=p.next)if(p.id==id){p.available=available;return true;}return false;
    }
    public void displayForward(){for(Book p=head;p!=null;p=p.next)System.out.println(p);}
    public void displayReverse(){for(Book p=tail;p!=null;p=p.prev)System.out.println(p);}
    public int getBookCount(){return count;}
    public static void main(String[] args){
        LibraryManagementSystem l=new LibraryManagementSystem();
        l.addEnd("Clean Code","Robert C. Martin","Programming",1,true);
        l.addBeginning("The Hobbit","J.R.R. Tolkien","Fantasy",2,true);
        l.addAtPosition(2,"Effective Java","Joshua Bloch","Programming",3,false);
        l.updateAvailability(3,true);
        System.out.println("Forward:");l.displayForward();
        System.out.println("Reverse:");l.displayReverse();
        System.out.println("Total books: "+l.getBookCount());
    }
}
