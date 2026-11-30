import java.util.*;

public class RoundRobinScheduling {
    static class Process {
        int id,burst,remaining,priority,waiting,turnaround;Process next;
        Process(int id,int burst,int priority){this.id=id;this.burst=burst;this.remaining=burst;this.priority=priority;}
    }
    private Process head,tail;
    public void addProcess(int id,int burst,int priority){
        if(burst<=0)throw new IllegalArgumentException("Burst time must be positive");
        Process p=new Process(id,burst,priority);
        if(head==null){head=tail=p;p.next=head;}else{tail.next=p;tail=p;tail.next=head;}
    }
    private void remove(Process target){
        if(head==null)return;
        Process p=head,prev=tail;
        do{
            if(p==target){
                if(p==head&&p==tail){head=tail=null;return;}
                if(p==head)head=head.next;
                if(p==tail)tail=prev;
                prev.next=p.next;
                tail.next=head;return;
            }
            prev=p;p=p.next;
        }while(p!=head);
    }
    public void simulate(int quantum){
        if(quantum<=0)throw new IllegalArgumentException("Quantum must be positive");
        if(head==null){System.out.println("No processes.");return;}
        int time=0,completed=0;
        ArrayList<Process> all=new ArrayList<>();
        Process p=head;do{all.add(p);p=p.next;}while(p!=head);
        Process current=head;
        while(head!=null){
            Process next=current.next;
            int run=Math.min(quantum,current.remaining);
            current.remaining-=run;time+=run;
            if(current.remaining==0){
                current.turnaround=time;
                current.waiting=current.turnaround-current.burst;
                System.out.println("P"+current.id+" completed at time "+time);
                completed++;remove(current);
            }
            if(head==null)break;
            // Print the active circular queue after each process turn.
            System.out.print("Queue: ");
            Process q=head;do{System.out.print("P"+q.id+"(remaining="+q.remaining+") ");q=q.next;}while(q!=head);
            System.out.println();
            current=(current==next && head==null)?null:next;
            if(current==null)current=head;
            // If the previously selected next process was removed, restart at head.
            boolean present=false;q=head;do{if(q==current)present=true;q=q.next;}while(q!=head);
            if(!present)current=head;
        }
        double totalW=0,totalT=0;
        for(Process x:all){totalW+=x.waiting;totalT+=x.turnaround;}
        System.out.printf("Average waiting time: %.2f%n",totalW/all.size());
        System.out.printf("Average turnaround time: %.2f%n",totalT/all.size());
    }
    public static void main(String[] args){
        RoundRobinScheduling rr=new RoundRobinScheduling();
        rr.addProcess(1,5,1);rr.addProcess(2,4,2);rr.addProcess(3,2,1);
        rr.simulate(2);
    }
}
