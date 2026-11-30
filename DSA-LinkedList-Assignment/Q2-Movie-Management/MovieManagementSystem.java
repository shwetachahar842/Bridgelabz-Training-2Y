public class MovieManagementSystem {
    static class Movie {
        String title,director; int year; double rating;
        Movie prev,next;
        Movie(String t,String d,int y,double r){title=t;director=d;year=y;rating=r;}
        public String toString(){return title+" | "+director+" | "+year+" | Rating: "+rating;}
    }
    private Movie head,tail;
    public void addBeginning(String t,String d,int y,double r){
        Movie x=new Movie(t,d,y,r);
        if(head==null)head=tail=x;
        else{x.next=head;head.prev=x;head=x;}
    }
    public void addEnd(String t,String d,int y,double r){
        Movie x=new Movie(t,d,y,r);
        if(tail==null)head=tail=x;
        else{tail.next=x;x.prev=tail;tail=x;}
    }
    // 1-based position
    public void addAtPosition(int pos,String t,String d,int y,double r){
        if(pos<1)throw new IllegalArgumentException("Position must be >= 1");
        if(pos==1){addBeginning(t,d,y,r);return;}
        Movie p=head; for(int i=1;p!=null && i<pos-1;i++)p=p.next;
        if(p==null)throw new IndexOutOfBoundsException("Invalid position");
        if(p==tail){addEnd(t,d,y,r);return;}
        Movie x=new Movie(t,d,y,r); x.next=p.next;x.prev=p;
        p.next.prev=x;p.next=x;
    }
    public boolean removeByTitle(String title){
        Movie p=head;while(p!=null&&!p.title.equalsIgnoreCase(title))p=p.next;
        if(p==null)return false;
        if(p.prev==null)head=p.next;else p.prev.next=p.next;
        if(p.next==null)tail=p.prev;else p.next.prev=p.prev;
        return true;
    }
    public void searchByDirector(String director){
        boolean found=false;
        for(Movie p=head;p!=null;p=p.next)if(p.director.equalsIgnoreCase(director)){System.out.println(p);found=true;}
        if(!found)System.out.println("No matching movie.");
    }
    public void searchByRating(double rating){
        boolean found=false;
        for(Movie p=head;p!=null;p=p.next)if(Double.compare(p.rating,rating)==0){System.out.println(p);found=true;}
        if(!found)System.out.println("No matching movie.");
    }
    public boolean updateRating(String title,double rating){
        for(Movie p=head;p!=null;p=p.next)if(p.title.equalsIgnoreCase(title)){p.rating=rating;return true;}
        return false;
    }
    public void displayForward(){for(Movie p=head;p!=null;p=p.next)System.out.println(p);}
    public void displayReverse(){for(Movie p=tail;p!=null;p=p.prev)System.out.println(p);}
    public static void main(String[] args){
        MovieManagementSystem m=new MovieManagementSystem();
        m.addEnd("3 Idiots","Rajkumar Hirani",2009,8.4);
        m.addBeginning("Dangal","Nitesh Tiwari",2016,8.3);
        m.addAtPosition(2,"Taare Zameen Par","Aamir Khan",2007,8.3);
        m.updateRating("Dangal",8.5);
        System.out.println("Forward:");m.displayForward();
        System.out.println("Reverse:");m.displayReverse();
        System.out.println("Director search:");m.searchByDirector("Aamir Khan");
    }
}
