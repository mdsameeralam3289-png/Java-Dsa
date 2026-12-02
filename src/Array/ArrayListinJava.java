package Array;

import java.util.ArrayList;
import java.util.Collections;
public class ArrayListinJava {
    public static void main(String[] args) {

        ArrayList<Integer> arr= new ArrayList<>();
        arr.add(25);
        arr.add(30);
        arr.add(21);
        arr.add(18);
        arr.add(10);
        arr.set(2,16);
//        arr.remove(4);
        System.out.println(arr.get(2));
        System.out.println(arr);
        Collections.reverse(arr);
        System.out.println(arr);

        int n = arr.size();
        for(int i=0;i<n;i++){
            System.out.print(arr.get(i)+" ");
        }

        for(int ele:arr){
            System.out.print(ele+" ");
        }


    }
}
