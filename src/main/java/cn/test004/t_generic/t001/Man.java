package cn.test004.t_generic.t001;

import java.io.Serializable;

public class Man implements Serializable, Person<String> {
    private static final long serialVersionUID = 1755233130206325265L;

    @Override
    public void eat() {

    }

    @Override
    public String say() {

        return null;
    }
}
