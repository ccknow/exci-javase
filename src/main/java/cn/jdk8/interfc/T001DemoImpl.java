package cn.jdk8.interfc;

public class T001DemoImpl implements T001Demo1,T001Demo2{
    @Override
    public Integer getAge(String name) {
        return 999;
    }

    @Override
    public void defaultMethod(){
        T001Demo1.super.defaultMethod();
    }
    
    public static void main(String[] args) {
        T001DemoImpl t = new T001DemoImpl();
        t.defaultMethod();
        T001Demo1.staticMethod();
        
    }
}
