package HashMaps;

import java.util.HashSet;

public class basicSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(40);
        set.add(60);
        set.add(60);
        set.add(80);
        System.out.println(set);
        // serach : true/false
        System.out.println(set.size());
        System.out.println(set.contains(90));
        set.remove(40);
        System.out.println(set);
        System.out.print(set.size());

    }
}
