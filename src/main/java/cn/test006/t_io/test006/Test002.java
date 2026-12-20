package cn.test006.t_io.test006;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import cn.utils.CloseStreamUtil;

/*
 * 将对象转换为字节流保存起来，并在以后还原这个对象，这种机制叫做对象序列化。 
 * 将一个对象保存到永久存储设备上称为持久化。 
 * 一个对象要想能够实现序列化，必须实现Serializable接口或Externalizable接口。
 *         只保存对象的非静态成员变量，不能保存任何的成员方法和静态的成员变量。 
 * 如果一个对象的成员变量是一个对象，那么这个对象的数据成员也会被保存。 
 * 如果一个可序列化的对象包含对某个不可序列化的对象的引用，那么整个序列化操作将会失败，
 *         并且会抛出一个NotSerializableException。
 *         我们可以将这个引用标记为transient，那么对象仍然可以序列化 
 * 声明成transient的变量不被序列化工具存储。同样，static变量也不被存储 
 * 反序列化时不会调用对象的任何构造方法，仅仅根据所保存的对象状态信息，在内存中重新构建对象 
 */

//演示：对象的序列化
public class Test002 {
    public static void main(String[] args) throws Exception {
        test1();

    }

    // 序列化
    private static void test1() throws Exception {
        Person p1 = new Person(24, "小林桑", 55.1);
        Person p2 = new Person(25, "妞妞酱", 65.2);
        Person p3 = new Person(26, "九龙之心", 75.3);
        FileOutputStream fos = new FileOutputStream("temp/Person.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(p1);
        oos.writeObject(p2);
        oos.writeObject(p3);
        CloseStreamUtil.closeOutputStream(oos);
    }

    // 反序列化
    private static void test2() throws Exception {
        FileInputStream fos = new FileInputStream("temp/Person.txt");
        ObjectInputStream ois = new ObjectInputStream(fos);
        Person p = null;
        for (int i = 0; i < 3; i++) {
            p = (Person) ois.readObject();
            System.out.println(p.age + "  " + p.height + "  " + p.name);
        }
        CloseStreamUtil.closeInputStream(ois);
    }
}

// 要序列化的类
class Person implements Serializable {
    int age;

    String name;

    double height;

    Pid p;

    public Person(int age, String name, double height) {
        this.age = age;
        this.name = name;
        this.height = height;
    }
}

class Pid {
    int id;

    Pid(int id) {
        this.id = id;
    }
}
