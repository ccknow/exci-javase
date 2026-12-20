package cn.test007.t_extends;

public class Test003 {
    public static void main(String args[]) {
        Test003A a1 = new Test003A();
        Test003A a2 = new Test003B();
        Test003B b = new Test003B();
        Test003C c = new Test003C();
        Test003D d = new Test003D();

        System.out.println(a2.show(c)); // 1
        System.out.println(a2.show(d)); // 2
        System.out.println(b.show(b)); // 3
        System.out.println(b.show(c)); // 4
        System.out.println(b.show(d)); // 5
    }
}

class Test003A {
    public String show(Test003D obj) {
        return ("A and D");
    }

    public String show(Test003A obj) {
        return ("A and A");
    }
}

class Test003B extends Test003A {
    public String show(Test003B obj) {
        return ("B and B");
    }

    public String show(Test003A obj) {
        return ("B and A");
    }
}

class Test003C extends Test003B {
}

class Test003D extends Test003B {
}
