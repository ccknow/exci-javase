package cn.test002.t_annotation.annt002;

public @interface MyAnnotationx {
    String name() default "";

    int age() default 0;

//	String value(); 
    String[] value();
}
