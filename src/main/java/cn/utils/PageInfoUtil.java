package cn.utils;

import java.io.Serializable;

//oracle数据库分页信息
public class PageInfoUtil implements Serializable {
    private static final long serialVersionUID = 3567280348830439345L;

    private Integer current;// 第几页
    private Integer countPage;// 总页数
    private Integer rows;// 每页多少条数据
    private Integer total;// 数据总数
    private Integer startPage;// oracle分页参数
    private Integer endPage;// oracle分页参数

    // 默认第1页，总共0条数据，每页10条
    public PageInfoUtil() {
        super();
        this.configPageInfo(1, 0, 10);
    }

    // 初始化第1页
    public PageInfoUtil(Integer total, Integer rows) {
        super();
        this.configPageInfo(1, total, rows);
    }

    // 初始化第N页
    public PageInfoUtil(Integer current, Integer total, Integer rows) {
        super();
        this.configPageInfo(current, total, rows);
    }

    private void configPageInfo(Integer current, Integer total, Integer rows) {
        this.rows = rows;

        // 如果每页展示条数为空或0，则默认每页展示10条数据
        if (this.rows == null || this.rows <= 0) {
            this.rows = 10;
        }

        // 如果当前页码为空或0，则默认为第一页
        this.current = current;
        if (this.current == null || this.current <= 0) {
            this.current = 1;
        }

        // 如果数据总数为空，则将数据总数置为0，并且将总页数默认为1
        this.total = total;
        if (this.total == null || this.total <= 0) {
            this.total = 0;
            this.countPage = 1;
            this.current = 1;
            this.startPage = 1;
            this.endPage = 1;
        } else {
            this.countPage = (this.total + this.rows - 1) / this.rows;
        }

        // 如果当前页码大于总页数，默认为最后一页
        if (this.current > this.countPage) {
            this.current = this.countPage;
        }

        if (countPage == 1) {
            this.startPage = 1;
            this.endPage = total;
        } else {
            this.startPage = this.rows * (this.current - 1) + 1;
            this.endPage = this.rows * this.current;
        }
    }

    public static void main(String[] args) {
        // PageInfo(Integer current, Integer total, Integer rows, String sort)
        PageInfoUtil p = new PageInfoUtil();
        System.out.println(p);
        p = new PageInfoUtil(26, 52, 10);
        System.err.println(p);
    }

    public Integer getCurrent() {
        return current;
    }

    public Integer getTotal() {
        return total;
    }

    public Integer getCountPage() {
        return countPage;
    }

    public Integer getRows() {
        return rows;
    }

    public Integer getStartPage() {
        return startPage;
    }

    public Integer getEndPage() {
        return endPage;
    }
}