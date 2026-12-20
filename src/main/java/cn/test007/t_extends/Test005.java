package cn.test007.t_extends;

public class Test005 {
    public static void main(String[] args) {


    }
}

class Test005Fu {
    private String message;

    Test005Fu(String message) {
        this.message = message;
    }

    String get() {
        return message;
    }
}

class Test005Zi extends Test005Fu {
    // private String message;
    Test005Zi(String message) {
        super(message);
    }
}