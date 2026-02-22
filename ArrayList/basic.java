package ArrayList;

import java.util.ArrayList;

public class basic {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2); 
        arr.add(3);
        arr.add(1,80);
       // System.out.println(arr.size());
        System.out.println(arr.get(0));
        arr.set(0,100);
        System.out.println(arr);
    }
}
