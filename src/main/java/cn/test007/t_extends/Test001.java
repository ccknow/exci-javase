package cn.test007.t_extends;
public class Test001 {
    public static void main(String[] aStrings){
        Father father = new Son();
        father.say(999);
        
        System.out.println(father.a);
        
        
    }
}


class Father{
    public int a = 123;
    public String car = "aodi";
    public void say(int a){
        System.out.println(a);
    }
}

class Son extends Father{
    public int a = 456;
    public String xxx = "xxx";
    public void say(int a){
        System.out.println(a);
    }
}
