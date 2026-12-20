package cn.test028.t_proxy.jdk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class JdkProxy implements InvocationHandler {
    // 要代理的类的那个对象
    private Object obj;

    public Object newInstance(Object obj) {
        this.obj = obj;
        System.out.println(this);
        System.out.println(obj);
        System.out.println(this.obj);
        System.out.println(this.obj.getClass());
        // 最后的this是当前的"中介类对象",就是实现InvocationHandler的这个类的对象
        return Proxy.newProxyInstance(this.obj.getClass().getClassLoader(), this.obj.getClass().getInterfaces(), this);
    }

    @Override // 这个方法是自动执行，不必显式调用
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        return method.invoke(method, args);
    }
}
