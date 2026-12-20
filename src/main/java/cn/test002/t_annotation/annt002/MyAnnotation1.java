package cn.test002.t_annotation.annt002;

public @interface MyAnnotation1 {
    String name();

    int age();

    Class clazz();

    String[] s();

    MyAnnotation2 m2();
}
