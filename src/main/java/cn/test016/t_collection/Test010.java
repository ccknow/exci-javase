package cn.test016.t_collection;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;

//E:\eclipse\eclipse_3_7_2_v2\workspace\test\src\cn\cn
public class Test010 {
    public static void main(String[] args) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        Comparator<Test010Person> comparator = new Comparator<Test010Person>(){
            public int compare(Test010Person p1, Test010Person p2) {
                if(p1.date.getTime() >= p2.date.getTime()) {
                    return 1;
                }else {
                   return 0; 
                }  
            }
        };

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        String s1 = "2003年08月22日";
        String s2 = "2001年06月21日";
        String s3 = "2005年09月12日"; 
        Date d1 = simpleDateFormat.parse(s1);
        Date d2 = simpleDateFormat.parse(s2);
        Date d3 = simpleDateFormat.parse(s3);
        
        Test010Person stu1 = new Test010Person(d1,"zhangsan","9");
        Test010Person stu2 = new Test010Person(d2,"lisi","5");
        Test010Person stu3 = new Test010Person(d3,"wangwu","7");

        ArrayList<Test010Person> List = new ArrayList<>();
        List.add(stu1);
        List.add(stu2);
        List.add(stu3);
        //这里就会自动根据规则进行排序
        Collections.sort(List,comparator);
        display(List);
    }
    
    static void display(ArrayList<Test010Person> lst){
        for(Test010Person s:lst)
            System.out.println(s);
    }
}

class Test010Person{
    Date date;
    String name;
    String cs;
    Test010Person(Date date ,String name,String cs){
        this.date=date;
        this.name=name;
        this.cs=cs;
    }
    public String toString(){
        return date+"  "+name+"  "+cs;
    }
    public Date getDate() {
        return date;
    }
    public String getName() {
        return name;
    }
    public String getCs() {
        return cs;
    }
}