package cn.test004.t_generic.t002;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Parent1 {
    List<Map> list = new ArrayList<Map>();

    public void run() {
        Map map1 = new HashMap();
        map1.put("a", "1");
        Map map2 = new HashMap();
        map2.put("b", "2");
        list.add(map1);
        list.add(map2);
        doMapHander(map1);
        System.out.println("map:" + map1);

    }

    public void doMapHander(Map map) {
        // map = new HashMap();
        map.put("c", "1");
    }

    public static void main(String[] args) {
        Parent1 p = new Parent1();
        p.run();
    }
}
