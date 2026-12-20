package cn.test025.t_objects.classLoader.test001;

class Singleton {

    public static int counter1 = 1;
    public static int counter2 = 0;
    private static Singleton s = new Singleton();

    public Singleton() {
        counter1++;
        counter2++;
    }

    public static Singleton getInstance() {
        return s;
    }
}

class MyTest {
    public static void main(String args[]) {
        Singleton singleton = Singleton.getInstance();
        System.out.println("counter1= " + singleton.counter1);
        System.out.println("counter2= " + singleton.counter2);
    }
}
