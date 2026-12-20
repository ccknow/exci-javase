package cn.test006.t_io.test004;

//包装模式
public class Test001 {
    public static void main(String[] args) {
        XiangMuZhengTi xmt = new XiangMuZhengTi(new XiangMu());
        xmt.start();
    }
}

class XiangMuZhengTi {
    private XiangMu xm;

    XiangMuZhengTi(XiangMu xm) {
        this.xm = xm;
    }

    public void start() {
        System.out.println("项目投标");
        System.out.println("项目需求分析");
        xm.xiangMuDaiMa();
        System.out.println("项目测试找bug");
        System.out.println("项目交付");
        System.out.println("项目售后维护");
    }
}

class XiangMu {
    // 项目写代码
    void xiangMuDaiMa() {
        System.out.println("外包的项目写代码");
    }
}
