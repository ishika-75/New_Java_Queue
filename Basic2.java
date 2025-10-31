// public class Basic2 {
//     static class Queue{
//         static int arr[];
//         static int rear;
//         static int front;
//         static int size;
//         public Queue(int n){
//             arr=new int[n];
//             size=n;
//             rear=-1;
//             front=-1;
//         }
//         public static boolean empty(){
//             return rear==-1 && front==-1;
//         }
//         public static boolean full(){
//             return (rear+1)%size==front;
//         }
//         public static void add(int data){
//             if(full()){
//              System.out.println("full");
//              return;   
//             }
//             // start node inserting/adding
//             if(front==-1){
//                 front=rear=0;
//             }else{
//                 rear=(rear+1)%size;
//             }
//             arr[rear]=data;
//         }
//         public static int remove(){
//             if(empty()){
//                 return -1;
//             }
//             int val=arr[front];
//             // single element
//             if(front==rear){
//                 front=rear=-1;
//             }else{
//                 front=(front+1)%size;
//             }
//             return val;
//         }
//     }
//     public static void main(String[] args) {
        
//     }
// }
