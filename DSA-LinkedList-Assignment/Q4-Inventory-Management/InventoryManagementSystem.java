public class InventoryManagementSystem {
    static class Item {
        String name;int id,quantity;double price;Item next;
        Item(String n,int i,int q,double p){name=n;id=i;quantity=q;price=p;}
        public String toString(){return "ID: "+id+", "+name+", Qty: "+quantity+", Price: "+price;}
    }
    private Item head;
    public void addBeginning(String n,int id,int q,double p){Item x=new Item(n,id,q,p);x.next=head;head=x;}
    public void addEnd(String n,int id,int q,double p){
        Item x=new Item(n,id,q,p);if(head==null){head=x;return;}
        Item t=head;while(t.next!=null)t=t.next;t.next=x;
    }
    public void addAtPosition(int pos,String n,int id,int q,double p){
        if(pos<1)throw new IllegalArgumentException("Position must be >= 1");
        if(pos==1){addBeginning(n,id,q,p);return;}
        Item t=head;for(int i=1;t!=null&&i<pos-1;i++)t=t.next;
        if(t==null)throw new IndexOutOfBoundsException("Invalid position");
        Item x=new Item(n,id,q,p);x.next=t.next;t.next=x;
    }
    public boolean removeById(int id){
        if(head==null)return false;if(head.id==id){head=head.next;return true;}
        Item p=head;while(p.next!=null&&p.next.id!=id)p=p.next;
        if(p.next==null)return false;p.next=p.next.next;return true;
    }
    public boolean updateQuantity(int id,int q){
        for(Item p=head;p!=null;p=p.next)if(p.id==id){p.quantity=q;return true;}return false;
    }
    public Item searchById(int id){for(Item p=head;p!=null;p=p.next)if(p.id==id)return p;return null;}
    public void searchByName(String name){
        boolean found=false;for(Item p=head;p!=null;p=p.next)if(p.name.equalsIgnoreCase(name)){System.out.println(p);found=true;}
        if(!found)System.out.println("Item not found.");
    }
    public double totalValue(){double total=0;for(Item p=head;p!=null;p=p.next)total+=p.price*p.quantity;return total;}
    // Bubble sort by swapping item data; ascending/descending supported.
    public void sortByName(boolean ascending){
        for(Item i=head;i!=null;i=i.next)for(Item j=i.next;j!=null;j=j.next){
            int c=i.name.compareToIgnoreCase(j.name);
            if(ascending?c>0:c<0)swap(i,j);
        }
    }
    public void sortByPrice(boolean ascending){
        for(Item i=head;i!=null;i=i.next)for(Item j=i.next;j!=null;j=j.next)
            if(ascending?i.price>j.price:i.price<j.price)swap(i,j);
    }
    private void swap(Item a,Item b){
        String n=a.name;a.name=b.name;b.name=n;
        int id=a.id;a.id=b.id;b.id=id;
        int q=a.quantity;a.quantity=b.quantity;b.quantity=q;
        double p=a.price;a.price=b.price;b.price=p;
    }
    public void display(){if(head==null)System.out.println("Inventory empty.");for(Item p=head;p!=null;p=p.next)System.out.println(p);}
    public static void main(String[] args){
        InventoryManagementSystem inv=new InventoryManagementSystem();
        inv.addEnd("Keyboard",11,5,800);inv.addBeginning("Mouse",10,10,400);
        inv.addAtPosition(2,"Monitor",12,2,7500);
        inv.updateQuantity(10,12);System.out.println("Inventory:");inv.display();
        System.out.println("Total inventory value: "+inv.totalValue());
        inv.sortByPrice(true);System.out.println("Sorted by price:");inv.display();
    }
}
