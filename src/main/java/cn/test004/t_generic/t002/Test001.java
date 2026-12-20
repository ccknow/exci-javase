package cn.test004.t_generic.t002;

import java.util.ArrayList;
import java.util.List;

public class Test001 {
    ArrayList list = new ArrayList<String>();

    public static <T> void doSome(T t) {

    }

    public <T> T getSome(T t) {
        return t;
    }

    Test001 t = new Test001();

    Person<People> p = new Person<People>();

    ;
}

class Person<T> {
    public T getT(Class<T> cls) throws Exception {
        T t = cls.newInstance();
        return t;

    }
}

class People {
    public void method() {
        List<Integer> intList = new ArrayList<Integer>();
        List<? extends Integer> numList1 = intList;
        // 如果使用了“? extends T”，一般情况下，只get元素。
        numList1.get(9);

        // 使用了“? super T”，一般情况下，只put元素 .
        List<? super Integer> numList2 = intList;
        numList2.add(3);
    }
}
