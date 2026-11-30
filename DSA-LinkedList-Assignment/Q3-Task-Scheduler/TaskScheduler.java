public class TaskScheduler {
    static class Task {
        int id,priority; String name,dueDate; Task next;
        Task(int i,String n,int p,String d){id=i;name=n;priority=p;dueDate=d;}
        public String toString(){return "ID: "+id+", Task: "+name+", Priority: "+priority+", Due: "+dueDate;}
    }
    private Task head,current;
    public void addBeginning(int id,String name,int priority,String due){
        Task x=new Task(id,name,priority,due);
        if(head==null){head=x;x.next=x;}
        else{Task last=head;while(last.next!=head)last=last.next;x.next=head;last.next=x;head=x;}
        if(current==null)current=x;
    }
    public void addEnd(int id,String name,int priority,String due){
        Task x=new Task(id,name,priority,due);
        if(head==null){head=x;x.next=x;current=x;return;}
        Task last=head;while(last.next!=head)last=last.next;
        last.next=x;x.next=head;
    }
    // 1-based position
    public void addAtPosition(int pos,int id,String name,int priority,String due){
        if(pos<1)throw new IllegalArgumentException("Position must be >= 1");
        if(pos==1){addBeginning(id,name,priority,due);return;}
        if(head==null)throw new IndexOutOfBoundsException("Invalid position");
        Task p=head;int i=1;
        while(i<pos-1 && p.next!=head){p=p.next;i++;}
        if(i!=pos-1)throw new IndexOutOfBoundsException("Invalid position");
        Task x=new Task(id,name,priority,due);x.next=p.next;p.next=x;
    }
    public boolean removeById(int id){
        if(head==null)return false;
        Task p=head,prev=null;
        do{
            if(p.id==id){
                if(p==head && p.next==head){head=current=null;return true;}
                if(prev==null){Task last=head;while(last.next!=head)last=last.next;head=head.next;last.next=head;}
                else prev.next=p.next;
                if(current==p)current=p.next;
                return true;
            }
            prev=p;p=p.next;
        }while(p!=head);
        return false;
    }
    public Task viewCurrent(){return current;}
    public Task moveNext(){if(current!=null)current=current.next;return current;}
    public void searchByPriority(int priority){
        if(head==null){System.out.println("No tasks.");return;}
        Task p=head;do{if(p.priority==priority)System.out.println(p);p=p.next;}while(p!=head);
    }
    public void display(){
        if(head==null){System.out.println("No tasks.");return;}
        Task p=head;do{System.out.println(p);p=p.next;}while(p!=head);
    }
    public static void main(String[] args){
        TaskScheduler s=new TaskScheduler();
        s.addEnd(1,"Complete assignment",1,"2026-12-02");
        s.addBeginning(2,"Revise DSA",2,"2026-12-03");
        s.addAtPosition(2,3,"Practice Java",1,"2026-12-04");
        s.display();
        System.out.println("Current: "+s.viewCurrent());
        System.out.println("Next: "+s.moveNext());
        s.removeById(1);System.out.println("After removal:");s.display();
    }
}
