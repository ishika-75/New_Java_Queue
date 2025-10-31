public class Basic{
    // static class Queue{
    //     static int arr[];
    //     static int front;
    //     static int rear;
    //     static int size;
    //     public Queue(int n){
    //         arr=new int[n];
    //         rear=0;
    //         front=0;
    //         size=n;
    //     }
    //     public boolean isempty(){
    //         return front==rear;
    //     }
    //     public boolean isFull(){
    //         return rear==size;
    //     }
    //     public void add(int data){
    //         if(isFull()){
    //             System.out.println("full");
    //             return;
    //         }
    //         arr[rear]=data;
    //         rear++;
    //     }
    //     public int remove(){
    //         if(isempty()){
    //             System.out.println("empty");
    //             return -1;
    //         }
    //         // single
    //         int val=arr[front];
    //         front++;
    //         // If queue becomes empty, reset front & rear
    //         if(front==rear){
    //             front=0;
    //             rear=0;
    //         }
    //         return val; 
    //     }
    //     public int peek(){
    //         if(isempty()){
    //             return -1;
    //         }
    //         return arr[front];
    //     }
    // }
    // public static void main(String[] args) {
    //     Queue q=new Queue(5);
    //     q.add(8);
    //     q.add(9);
    //     q.add(5);
    //     q.add(6);
    //     q.add(0);
    //     q.add(2);
    //     while(!q.isempty()){
    //         System.out.println(q.remove());
    //     }
    // }
}