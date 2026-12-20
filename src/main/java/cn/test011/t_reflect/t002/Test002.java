package cn.test011.t_reflect.t002;

public class Test002 {
    public Object copy(Object obj) {
        Class<?> type = obj.getClass();
        System.out.println(type);
        return null;
    }

    public static void main(String[] args) {
        Test002 r2 = new Test002();
        r2.copy(new Customer());
    }
}
