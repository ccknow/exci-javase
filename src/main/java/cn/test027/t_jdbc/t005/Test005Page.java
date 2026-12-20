package cn.test027.t_jdbc.t005;

import java.util.List;

public class Test005Page {
    private List records;// 每页显示的内容
    private int pagesize = 10;// 每页显示记录条数
    private int pagenum;// 用户要看的当前页码
    private int totalpage;// 总页数
    private int startIndex;// 每页开始记录的索引
    private int totalrecords;// 总记录数

    public Test005Page(int pagenum, int totalrecords) {
        this.pagenum = pagenum;
        this.totalrecords = totalrecords;
        // 计算每页开始记录的索引
        startIndex = (pagenum - 1) * pagesize;
        // 计算总页数
        totalpage = totalrecords % pagesize == 0 ? totalrecords / pagesize : totalrecords / pagesize + 1;
    }

    public List getRecords() {
        return records;
    }

    public void setRecords(List records) {
        this.records = records;
    }

    public int pgetAgesize() {
        return pagesize;
    }

    public void setAgesize(int pagesize) {
        this.pagesize = pagesize;
    }

    public int getPagenum() {
        return pagenum;
    }

    public void setPagenum(int pagenum) {
        this.pagenum = pagenum;
    }

    public int getTotalpage() {
        return totalpage;
    }

    public void setTotalpage(int totalpage) {
        this.totalpage = totalpage;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public int getTotalrecords() {
        return totalrecords;
    }

    public void setTotalrecords(int totalrecords) {
        this.totalrecords = totalrecords;
    }
}
