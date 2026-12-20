package cn.jdk8.lambda;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class T002 {
    private interface Defaulable {
        // Interfaces now allow default methods, the implementer may or
        // may not implement (override) them.
        default String notRequired() {
            return "Default implementation";
        }
    }

    private static class DefaultableImpl implements Defaulable {
        private DefaultableImpl() {}
    }

    private static class OverridableImpl implements Defaulable {
        @Override
        public String notRequired() {
            return "Overridden implementation";
        }
    }
    
    private interface DefaulableFactory {
        static Defaulable create(Supplier<Defaulable> supplier) {
            return supplier.get();
        }
    }
    
    public static void main(String[] args) {
        Defaulable d1 = DefaulableFactory.create(DefaultableImpl::new);
        System.out.println(d1.notRequired());
        
        Defaulable d2 = DefaulableFactory.create(OverridableImpl::new);
        d2.notRequired();
        System.out.println(d2.notRequired());

        Consumer<Object> consumer = System.out::println;
    }
    
    public static void t1() {
        
    }
}
