package cn.test016.t_collection.test009;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Test009 {
    public static void main(String[] argS) throws Exception {
        t1();
    }
    
    public static void t1() throws Exception {
        DateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        String s1 = "2003年08月22日";
        String s2 = "2001年06月21日";
        String s3 = "2005年09月12日";
        Date d1 = simpleDateFormat.parse(s1);
        Date d2 = simpleDateFormat.parse(s2);;
        Date d3 = simpleDateFormat.parse(s3);;

        Test009Student stu1 = new Test009Student();
        stu1.setDate(d1);
        stu1.setS1("张明");
        stu1.setS2("是个好学生");

        Test009Student stu2 = new Test009Student();
        stu2.setDate(d2);
        stu2.setS1("李磊");
        stu2.setS2("学习一般般");

        Test009Student stu3 = new Test009Student();
        stu3.setDate(d3);
        stu3.setS1("张宁");
        stu3.setS2("是个捣蛋鬼");

        List<Test009Student> students = new ArrayList<>();
        students.add(stu1);
        students.add(stu2);
        students.add(stu3);
        Test009ComparatorAsAsc ca = new Test009ComparatorAsAsc();
        Collections.sort(students, ca);

        for (Test009Student s : students) {
            System.out.println(s.getDate());
        }
    }
}
