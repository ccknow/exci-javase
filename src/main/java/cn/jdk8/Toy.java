package cn.jdk8;


public class Toy {
    public void play() {
     System.out.print("play-");
    }
    public void finalize() {
     System.out.print("clean-");
    }
    public static void main(String[] fun) throws InterruptedException {
     Toy car = new Toy();

     car.play();
     System.gc();
     Toy doll = new Toy();
     Thread.sleep(1000L);
     doll.play();
     Thread.sleep(5000L);
    }
  }