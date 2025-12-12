package h2;

public class SimpleList {
    public Node head;

    public SimpleList(){
        head = new Node(Integer.MIN_VALUE);
    }
    public Node getFirst(){
        return head.next;
    }

    public Node getLast(){
        if (head.next == null){
            return null;
        }
        Node AktuellerKnoten = head;
        while (AktuellerKnoten.next != null){
            AktuellerKnoten = AktuellerKnoten.next;
        }
        return AktuellerKnoten;
    }

    public void append(int newValue){
        Node neuerKnoten = new Node(newValue);
        if(head.next == null){
            head.next = neuerKnoten;
            return;
        }

        getLast().next = neuerKnoten;
    }
    public Node findFirst(int value){
        Node AktuellerKnoten = head.next;

        while (AktuellerKnoten != null){
            if (AktuellerKnoten.value == value){
                return AktuellerKnoten;
            }
            AktuellerKnoten = AktuellerKnoten.next;
        }
        return null;
    }
    public boolean insertAfter(int preValue, int newValue){
        Node Knoten = findFirst(preValue);

        if (Knoten == null){
            return false;
        }
        Node neuerKnoten = new Node(newValue);
        neuerKnoten.next = Knoten.next;
        Knoten.next = neuerKnoten;

        return true;
    }

    public boolean delete(int value){
        Node geradeK = head;
        while (geradeK.next != null) {
            if (geradeK.next.value == value) {
                geradeK.next = geradeK.next.next;
                return true;
            }
            geradeK = geradeK.next;
        }
        return false;
    }

}
