class LinkRev{
    public Node RevRec(Node head){
        if(head==null || head.next==null){
            return node;
        }
        int newnode=RevRec(head.next);
        head.next.next=head;
        head.next=null;
        return newnode;
    }
    public static void main(String args[]){
        List l=new List();
        l.head=RevRec(l.head);
    }
}
