package cn.test016.t_collection.test009;

import java.util.Comparator;

public class Test009ComparatorAsAsc implements Comparator<Test009Student>{

    @Override
    public int compare(Test009Student s1, Test009Student s2) {
        if(s1.getDate().getTime()<=s2.getDate().getTime()) {
            return 1;
        }else {
            return 0;
        }
    }  
}
