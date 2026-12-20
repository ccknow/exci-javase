package cn.test002.t_annotation.annt001;

import java.lang.annotation.Inherited;

public class Test005 {
    // @Deprecated
    // runtime时期。无参数.在类，接口，枚举,注解，方法，方法参数，构造方法，字段，局部变量上都可以使用

}

@SuppressWarnings("all")
@Deprecated
class Person {
    @Deprecated
    String name;

    @Deprecated
    public void say(@Deprecated int a, @Deprecated int b) {
        @Deprecated
        int c = 0;

    }

    @Deprecated
    Person() {

    }
}

@Deprecated
enum SU {

}

@Deprecated
interface Man {

}

@Inherited
@Deprecated
@interface MyAnnotation8 {

}

@MyAnnotation8
class Hello {

}

//如果某个类使用了被 @Inherited 修饰的 Annotation, 则其子类将自动具有该注解
class world extends Hello {

}
