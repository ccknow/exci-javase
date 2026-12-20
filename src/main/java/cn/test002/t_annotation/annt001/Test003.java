package cn.test002.t_annotation.annt001;

public class Test003 {
    @MyAnnotation1(in = 10, name = "tom", e = en.Monday, clazz = Integer.class, m2 = @MyAnnotation2(degree = "A"), s = {
            "a", "b" }, c1 = { String.class, Integer.class }, en = { en.Monday,
                    en.Thursday }, m3 = { @MyAnnotation2(degree = "B"), @MyAnnotation2(degree = "C") })
    public void method1() {

    }

    @MyAnnotation3(30)
    public void method2() {

    }

    @MyAnnotation4(value = 40, name = "ok")
    public void method3() {

    }

    @MyAnnotation5({ "hello", "world" })
    public void method4() {

    }
}

enum en {
    Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
}

@SuppressWarnings("all")
@interface MyAnnotation1 {
    // default可有可没有，如果没有的话，在使用注解的时候必须显式的赋值
    int in() default 20;

    double d() default 2.3;

    String name() default "jack";

    en e() default en.Saturday;

    Class clazz() default String.class;

    MyAnnotation2 m2() default @MyAnnotation2(degree = "A");

    int[] age() default { 1, 2, 3, 4, 5 };

    String[] s() default { "one", "tow" };

    Class[] c1() default { Character.class, Boolean.class };

    en[] en() default { en.Friday, en.Wednesday };

    MyAnnotation2[] m3() default { @MyAnnotation2(degree = "B"), @MyAnnotation2(degree = "C") };
}

@interface MyAnnotation2 {
    String name() default "tom";

    String degree() default "jack";
}

@interface MyAnnotation3 {
    int value();
}

@interface MyAnnotation4 {
    int value();

    String name();
}

@interface MyAnnotation5 {
    String[] value();
}
