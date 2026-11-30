import java.util.*;

public class SocialMediaFriendConnections {
    static class User {
        int id,age;String name;ArrayList<Integer> friends=new ArrayList<>();User next;
        User(int i,String n,int a){id=i;name=n;age=a;}
        public String toString(){return "ID: "+id+", Name: "+name+", Age: "+age+", Friends: "+friends;}
    }
    private User head;
    public void addUser(int id,String name,int age){
        if(findById(id)!=null)throw new IllegalArgumentException("User ID already exists");
        User x=new User(id,name,age);if(head==null)head=x;else{User p=head;while(p.next!=null)p=p.next;p.next=x;}
    }
    public User findById(int id){for(User p=head;p!=null;p=p.next)if(p.id==id)return p;return null;}
    public User findByName(String name){for(User p=head;p!=null;p=p.next)if(p.name.equalsIgnoreCase(name))return p;return null;}
    public boolean addFriend(int id1,int id2){
        User a=findById(id1),b=findById(id2);
        if(a==null||b==null||a==b)return false;
        if(!a.friends.contains(id2))a.friends.add(id2);
        if(!b.friends.contains(id1))b.friends.add(id1);
        return true;
    }
    public boolean removeFriend(int id1,int id2){
        User a=findById(id1),b=findById(id2);if(a==null||b==null)return false;
        a.friends.remove(Integer.valueOf(id2));b.friends.remove(Integer.valueOf(id1));return true;
    }
    public Set<Integer> mutualFriends(int id1,int id2){
        User a=findById(id1),b=findById(id2);Set<Integer> mutual=new LinkedHashSet<>();
        if(a!=null&&b!=null)for(int id:a.friends)if(b.friends.contains(id))mutual.add(id);
        return mutual;
    }
    public void displayFriends(int id){
        User u=findById(id);if(u==null){System.out.println("User not found.");return;}
        for(int friendId:u.friends){User f=findById(friendId);if(f!=null)System.out.println(f.name+" (ID "+f.id+")");}
    }
    public void displayFriendCounts(){for(User p=head;p!=null;p=p.next)System.out.println(p.name+": "+p.friends.size()+" friends");}
    public void displayUsers(){for(User p=head;p!=null;p=p.next)System.out.println(p);}
    public static void main(String[] args){
        SocialMediaFriendConnections s=new SocialMediaFriendConnections();
        s.addUser(1,"Asha",20);s.addUser(2,"Rohan",21);s.addUser(3,"Meera",20);s.addUser(4,"Dev",22);
        s.addFriend(1,2);s.addFriend(1,3);s.addFriend(2,3);s.addFriend(2,4);
        System.out.println("Mutual friends of 1 and 2: "+s.mutualFriends(1,2));
        System.out.println("Friends of Asha:");s.displayFriends(1);
        s.displayFriendCounts();
    }
}
