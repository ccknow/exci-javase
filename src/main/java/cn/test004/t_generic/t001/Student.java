package cn.test004.t_generic.t001;

import java.io.Serializable;

public class Student<T extends Person<?> & Serializable> {

}
