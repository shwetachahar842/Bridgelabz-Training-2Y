import java.util.*;

public class StudentRecordManagement {
    static class Student {
        int rollNo, age;
        String name, grade;
        Student next;
        Student(int r, String n, int a, String g) {
            rollNo=r; name=n; age=a; grade=g;
        }
        public String toString() {
            return "Roll: "+rollNo+", Name: "+name+", Age: "+age+", Grade: "+grade;
        }
    }
    private Student head;

    public void addBeginning(int r, String n, int a, String g) {
        Student x=new Student(r,n,a,g); x.next=head; head=x;
    }
    public void addEnd(int r, String n, int a, String g) {
        Student x=new Student(r,n,a,g);
        if(head==null){head=x; return;}
        Student p=head; while(p.next!=null)p=p.next; p.next=x;
    }
    // Positions are 1-based. Valid insertion positions: 1 through size+1.
    public void addAtPosition(int pos,int r,String n,int a,String g) {
        if(pos<1) throw new IllegalArgumentException("Position must be >= 1");
        if(pos==1){addBeginning(r,n,a,g);return;}
        Student p=head;
        for(int i=1;p!=null && i<pos-1;i++)p=p.next;
        if(p==null) throw new IndexOutOfBoundsException("Invalid position");
        Student x=new Student(r,n,a,g); x.next=p.next; p.next=x;
    }
    public boolean deleteByRollNo(int roll) {
        if(head==null)return false;
        if(head.rollNo==roll){head=head.next;return true;}
        Student p=head;
        while(p.next!=null && p.next.rollNo!=roll)p=p.next;
        if(p.next==null)return false;
        p.next=p.next.next; return true;
    }
    public Student search(int roll) {
        for(Student p=head;p!=null;p=p.next)if(p.rollNo==roll)return p;
        return null;
    }
    public boolean updateGrade(int roll,String grade) {
        Student s=search(roll); if(s==null)return false; s.grade=grade; return true;
    }
    public void display() {
        if(head==null){System.out.println("No student records.");return;}
        for(Student p=head;p!=null;p=p.next)System.out.println(p);
    }
    public static void main(String[] args) {
        StudentRecordManagement list=new StudentRecordManagement();
        list.addEnd(101,"Aarav",19,"A");
        list.addBeginning(100,"Riya",18,"B");
        list.addAtPosition(2,102,"Kabir",20,"A+");
        list.updateGrade(102,"A");
        list.display();
        System.out.println("Search 101: "+list.search(101));
        list.deleteByRollNo(100);
        System.out.println("After deletion:"); list.display();
    }
}
