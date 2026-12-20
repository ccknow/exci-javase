package cn.test007.t_extends.test003;

public class Test003Parent {
    public void init(){
        System.out.println("1 parent init");
        this.demo();
    }
    public void demo(){
        System.out.println("2 parent demo");
    }
    
    public static void main(String[] args) {
//        Parent p = new Parent();
//        p.init();//1  2 
//        Son s = new Son();
//        s.init();//1  4  3  4
        Test003Parent p1  = new Test003Parent();
        p1.init();
        //p1.demo();//4
    }
}
