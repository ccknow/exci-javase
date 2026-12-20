package cn.test025.t_objects;

import java.lang.instrument.Instrumentation;
import java.util.ArrayList;

import org.openjdk.jol.info.ClassLayout;

public class Test007ObjectSize {
    public static void main(String []args) {
        //t1();
        t2();
    }
    
    public static void t1() {
        System.out.println("一个Integer对象大小为：" + MySizeOf.sizeOf(new Integer(1)));
        System.out.println("一个String对象大小为：" + MySizeOf.sizeOf(new String("a")));
        System.out.println("一个String对象大小（关闭指针压缩）为：" + MySizeOf.sizeOf(new String("a")));
        System.out.println("一个char对象大小为：" + MySizeOf.sizeOf(new char[1]));
        System.out.println("一个ArrayList对象大小为：" + MySizeOf.sizeOf(new ArrayList<>()));
        System.out.println("一个Object对象大小为：" + MySizeOf.sizeOf(new Object()));
        System.out.println("一个Long对象大小为：" + MySizeOf.sizeOf(new Long(10000000000L)));
    }
    
    public static void t2() {
        Object o = new Object();
        System.out.println(ClassLayout.parseInstance(o).toPrintable());

        System.out.println("一个Integer对象大小为：" + ClassLayout.parseInstance(new Integer(1)).toPrintable());
        System.out.println("一个String对象大小为：" + ClassLayout.parseInstance(new String("a")).toPrintable());
        System.out.println("一个String对象大小（关闭指针压缩）为：" + ClassLayout.parseInstance(new String("a")).toPrintable());
        System.out.println("一个char对象大小为：" + ClassLayout.parseInstance(new char[1]).toPrintable());
        System.out.println("一个空ArrayList对象大小为：" + ClassLayout.parseInstance(new ArrayList<>()).toPrintable());
        System.out.println("一个Object对象大小为：" + ClassLayout.parseInstance(new Object()).toPrintable());
        System.out.println("一个Long对象大小为：" + ClassLayout.parseInstance(new Long(10000000000L)).toPrintable());
    }
}


class MySizeOf {
    static Instrumentation inst;
    public static void premain(String agentArgs, Instrumentation instP) {
        inst = instP;
    }

    public static long sizeOf(Object o) {
        if(inst == null) {
            throw new IllegalStateException("Can not access instrumentation environment.\n" +
                    "Please check if jar file containing SizeOfAgent class is \n" +
                    "specified in the java's \"-javaagent\" command line argument.");
        }
        return inst.getObjectSize(o);
    }
}
