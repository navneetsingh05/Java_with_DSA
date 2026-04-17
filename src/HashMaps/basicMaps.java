package HashMaps;

import java.util.HashMap;

public class basicMaps {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("amit",76);
        map.put("raj",66);
        map.put("nandni",86);
        map.put("sameer",72);
        map.put("parachi",77);

        for(String key : map.keySet()){
            int val = map.get(key);
            System.out.println(key+" "+val);
        }

    }
}
