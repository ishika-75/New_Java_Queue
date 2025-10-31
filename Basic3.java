public class Basic3 {
    static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class Queue{
        
        public static Node head=null;
        public static Node tail=null;
        public static boolean empty(){
            return head==null && tail==null;
        }
        public static void add(int val){
            Node newnode=new Node(val);
            // first time
            if(head==null){
                head=tail=newnode;
            }else{
                tail.next=newnode;
                tail=newnode;
            }

        }
        public static int remove(){
            if(empty()){
                return -1;
            }
            int val=head.data;
            // single node
            if(head==tail){
                head=tail=null;
            }else{
                head=head.next;
            }
            return val;

        }
    


    }
        public static void main(String[] args) {
        
    }
}
