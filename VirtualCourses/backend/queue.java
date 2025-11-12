import java.util.*;
Class queue {
    public static void main(String[] args )int[] arr =new = pq = new PriorityQueue<>(Collection.reverseOrder());
    for(int i=0; i<4; i++) {
        pq.add(arr[i]);
    }
    int pointer =4;
    while(pointer <arr.length){
        if(arr[pointer] <pq.peek()) {
            pq.poll;
            pq.add(arr[pointer]);
            
        pointer++;
    }
    System.out.println(" ")
    }
}