import java.time.LocalDateTime;

public class TicketReservationSystem {
    static class Ticket {
        int ticketId,seatNo;String customer,movie;LocalDateTime bookingTime;Ticket next;
        Ticket(int id,String c,String m,int seat){
            ticketId=id;customer=c;movie=m;seatNo=seat;bookingTime=LocalDateTime.now();
        }
        public String toString(){return "Ticket ID: "+ticketId+", Customer: "+customer+", Movie: "+movie+
                ", Seat: "+seatNo+", Booking time: "+bookingTime;}
    }
    private Ticket head,tail;private int count;
    public void addTicket(int id,String customer,String movie,int seat){
        if(searchById(id)!=null)throw new IllegalArgumentException("Ticket ID already exists");
        Ticket x=new Ticket(id,customer,movie,seat);
        if(head==null){head=tail=x;x.next=head;}else{tail.next=x;tail=x;tail.next=head;}
        count++;
    }
    public boolean removeById(int id){
        if(head==null)return false;
        Ticket p=head,prev=tail;
        do{
            if(p.ticketId==id){
                if(p==head&&p==tail){head=tail=null;}
                else{
                    if(p==head)head=head.next;
                    if(p==tail)tail=prev;
                    prev.next=p.next;tail.next=head;
                }
                count--;return true;
            }
            prev=p;p=p.next;
        }while(p!=head);
        return false;
    }
    public Ticket searchById(int id){
        if(head==null)return null;Ticket p=head;
        do{if(p.ticketId==id)return p;p=p.next;}while(p!=head);return null;
    }
    public void searchByCustomer(String name){search(name,true);}
    public void searchByMovie(String name){search(name,false);}
    private void search(String name,boolean customer){
        if(head==null){System.out.println("No bookings.");return;}
        boolean found=false;Ticket p=head;
        do{
            String value=customer?p.customer:p.movie;
            if(value.equalsIgnoreCase(name)){System.out.println(p);found=true;}
            p=p.next;
        }while(p!=head);
        if(!found)System.out.println("No matching ticket.");
    }
    public void display(){
        if(head==null){System.out.println("No booked tickets.");return;}
        Ticket p=head;do{System.out.println(p);p=p.next;}while(p!=head);
    }
    public int totalBookedTickets(){return count;}
    public static void main(String[] args){
        TicketReservationSystem t=new TicketReservationSystem();
        t.addTicket(501,"Aarav","Interstellar",12);
        t.addTicket(502,"Riya","Inception",7);
        t.addTicket(503,"Kabir","Interstellar",13);
        t.display();
        System.out.println("Tickets booked: "+t.totalBookedTickets());
        System.out.println("Search by movie:");t.searchByMovie("Interstellar");
        t.removeById(502);System.out.println("After cancellation:");t.display();
    }
}
