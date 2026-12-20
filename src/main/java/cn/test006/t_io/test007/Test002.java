package cn.test006.t_io.test007;

/*
 * 装饰设计模式：基于已有的功能的基础上创建新功能
 * 当想要对已有的对象进行功能增强时：
 * 定义一个类，将已有对象传入，基于已有的功能，并提供加强功能。
 * 这时自定义的类称为装饰类
 * 
 * 简单的一个装饰模式例子：
 * Person只有简单的chifan()功能
 * SuperPerson类基于Person的chifan()功能，
 * 并将其加强
 * 注意：Person和SuperPerson都得同属于一个接口或同一个类
 * 
 * 装饰类通常会通过构造方法接收被装饰的对象，并基于被装饰的功能提供更强的功能
 * 
 */
public class Test002 {
    // 演示装饰模式
    public static void main(String[] args) {
        SuperPerson p = new SuperPerson(new Person());
        p.superChifan();
    }
}

class Person {
    public void chifan() {
        System.out.println("吃饭");
    }
}

class SuperPerson {
    private Person p;

    SuperPerson(Person p) {
        this.p = p;
    }

    public void superChifan() {
        System.out.println("瓜子");
        p.chifan();
        System.out.println("雪碧");
        System.out.println("橙汁");
    }
}

/*
 * 装饰模式和继承的区别： 继承： Reader |--MyTextReader |--MyBufferTextReader |--MyMediaReader
 * |--MyBufferMeidaReader |--MyDataReader |--MyBufferDataReader ………………………………
 * class MyBufferReader { MyBufferTextReader(MyBufferTextReader text){}
 * MyBufferMeidaReader(MyBufferMeidaReader Media){}
 * MyBufferDataReader(MyBufferDataReader data){} } ………………………………
 * 每一个类都有自己增强的功能，如果分支越来越多，这样就不合适了
 * 
 * 所以，单独抽取出缓冲功能，如果想使用增强功能，将其他类的对象传入构造方法 这样，就必须让增强功能作为Reader这个系列的一个子类。用多态的方式将
 * 需要增强的类的对象传入 Reader |--MyTextReader |--MyMediaReader |--MyDataReader
 * |--MyBufferReader ………………………………
 * 
 * class MyBufferReader { MyBufferTextReader(Reader read){} }
 * 
 * 装饰模式比继承灵活，避免了继承体系的臃肿 降低了类与类之间的关系
 * 
 * 装饰类因为增强已有对象，具备的功能和已有对象相同，只不过是提供了 更强的功能 所以装饰类和被装饰类都是属于一个体系中的
 * 
 * 在实际编程中，应避免过于复杂的继承体系，而采取装饰设计模式。 将被装饰的对象传入构造方法，编写新方法。 一旦自己的方法觉得不合适，可以直接使用被装饰类
 * 原有的方法，很灵活。
 */
