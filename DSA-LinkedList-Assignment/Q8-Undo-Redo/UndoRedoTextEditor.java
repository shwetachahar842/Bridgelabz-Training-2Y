public class UndoRedoTextEditor {
    static class State {
        String text;State prev,next;
        State(String text){this.text=text;}
    }
    private State head,tail,current;private final int limit;private int size;
    public UndoRedoTextEditor(int limit){
        if(limit<1)throw new IllegalArgumentException("History limit must be at least 1");
        this.limit=limit;State initial=new State("");head=tail=current=initial;size=1;
    }
    public void performAction(String newText){
        // A new edit discards the redo branch.
        current.next=null;tail=current;
        State x=new State(newText);x.prev=current;current.next=x;current=x;tail=x;size++;
        while(size>limit){head=head.next;head.prev=null;size--;}
    }
    public String undo(){if(current.prev!=null)current=current.prev;return current.text;}
    public String redo(){if(current.next!=null)current=current.next;return current.text;}
    public String currentText(){return current.text;}
    public void displayHistory(){
        System.out.println("History (oldest to newest):");
        for(State p=head;p!=null;p=p.next)
            System.out.println((p==current?"-> ":"   ")+p.text);
    }
    public static void main(String[] args){
        UndoRedoTextEditor editor=new UndoRedoTextEditor(10);
        editor.performAction("Hello");
        editor.performAction("Hello world");
        editor.performAction("Hello world!");
        System.out.println("Current: "+editor.currentText());
        System.out.println("Undo: "+editor.undo());
        System.out.println("Redo: "+editor.redo());
        editor.displayHistory();
    }
}
