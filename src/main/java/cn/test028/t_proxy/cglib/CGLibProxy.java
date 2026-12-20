package cn.test028.t_proxy.cglib;

import java.lang.reflect.Method;
import net.sf.cglib.proxy.Enhancer;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

public class CGLibProxy implements MethodInterceptor {
    private Object obj;

    public Object newInstance(Object obj) {
        this.obj = obj;
        Enhancer en = new Enhancer();
        en.setSuperclass(this.obj.getClass());
        en.setCallback(this);
        return en.create();
    }

    @Override
    public Object intercept(Object proxy, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
        Object result = null;
        System.out.println("before");
        result = methodProxy.invoke(obj, args);
        System.out.println("after");
        return result;
    }

}
