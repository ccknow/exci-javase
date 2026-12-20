package cn.test004.t_generic.t003;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class MyGeneric<T, E, X, Y> {
    private T tValue;
    private E eValue;
    private X xValue;
    private Y yValue;
    public X getxValue() {
        return xValue;
    }
    public void setxValue(X xValue) {
        this.xValue = xValue;
    }
    public Y getyValue() {
        return yValue;
    }
    public void setyValue(Y yValue) {
        this.yValue = yValue;
    }
    public T gettValue() {
        return tValue;
    }
    public void settValue(T tValue) {
        this.tValue = tValue;
    }
    public E geteValue() {
        return eValue;
    }
    public void seteValue(E eValue) {
        this.eValue = eValue;
    }
    void printCollection(Collection<?> c) {
        Iterator<?> i = c.iterator();
        for (int k = 0; k < c.size(); k++) {
            System.out.println(i.next());
        }
    }
    void printCollection2(Collection<? extends Map<Integer, String>> c) {
        Iterator<?> i = c.iterator();
        for (int k = 0; k < c.size(); k++) {
            System.out.println(i.next());
        }
    }
    public void printCollection3(ArrayList<? extends Date> li) {
        // Iterator<?> i = li.iterator();

        for (Object x : li) {
            System.out.println(x);
        }
    }
    public void printCollection5(List<? super Integer> li) {
        for (Object x : li) {
            System.out.println(x);
        }
    }
    public void printCollection6(List<T> li) {
        T[] t;
        for (T x : li) {
            System.out.println(x);
        }
        String[] s = new String[10];
    }
    void printCollection7(Collection<HashMap> c) {
        Iterator<?> i = c.iterator();
        for (int k = 0; k < c.size(); k++) {
            System.out.println(i.next());
        }
    }
    void printCollection8(Collection<? extends Map> c) {
        Iterator<?> i = c.iterator();
        for (int k = 0; k < c.size(); k++) {
            System.out.println(i.next());
        }
    }
    void printCollection9(Collection<? super String> c) {
        c.add("ssf");
    }
    public static void main(String args[]) {
        MyGeneric<Integer, String, Date, Number> my = new MyGeneric<Integer, String, Date, Number>();

        List<String> li = new ArrayList<String>();
        List<Integer> li2 = new ArrayList<Integer>();
        my.printCollection(li);
        my.printCollection(li2);

        List<HashMap<Integer, String>> li3 = new ArrayList<HashMap<Integer, String>>();
        my.printCollection2(li3);

        ArrayList<java.sql.Date> li4 = new ArrayList<java.sql.Date>();
        my.printCollection3(li4);

        List<Number> li5 = new ArrayList<Number>();
        my.printCollection(li5);

        List<HashMap> li6 = new LinkedList<HashMap>();
        my.printCollection7(li6);
        my.printCollection8(li6);
    }
}
class Test<S> {
    private S ss;

    public S printCollection(S[] s, Collection<S> c) {
        for (S o : s) {
            c.add(o);
        }
        return ss;
    }
    public static void main() {
        Test t = new Test();
        LinkedList<String> li7 = new LinkedList<String>();
        String[] s = new String[5];
        t.printCollection(s, li7);
    }
}
