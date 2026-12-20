package cn.test020.t_sort;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.utils.JacksonUtil;
import cn.utils.PageInfoUtil;

public class T000 {
    private static Logger logger = LoggerFactory.getLogger(T000.class);
    public static void main(String[] args) {
        aaa();
    }

    // 1022个元素，将其循环22次，每次取得50个元素。将其放置大桶，桶内容纳70个元素，应该存放15个桶
    public static void aaa() {
        // 模拟数据库的数据
        List<String> dbs = new ArrayList<>();
        for(int i=1; i<1023; i++) {
            dbs.add(i + "");
        }

        // 总数据量
        System.out.println("dbssize   " + dbs.size());

        // 模拟分页查询，每次查询50条数据，计算出总页数，即需要查询的次数
        int rows = 50;
        PageInfoUtil p = new PageInfoUtil(dbs.size(), rows);

        // 总页数
        Integer countPage = p.getCountPage();
        System.out.println("countPage   " + countPage);

        // 每70条数据存放一个集合，dbmap是这些集合的汇总
        Map<Integer, List<String>> dbmap = new LinkedHashMap<>();

        // dbmap的key值，模拟文件的页码
        int mapi = 0;

        // 计数器，每处理一条数据，累加1次
        int count = 0;

        // 每条数据存放在buffer里面，存满70条则放入dbmap，然后再换一个新的buffer继续存放
        List<String> buffer = new ArrayList<>();

        // 根据需要查询的总次数循环
        for(int i =1; i<=countPage; i++) {
            // 1个桶70个元素
            List<String> t = null;

            // 模拟分页查询
            if(i < countPage) {
                t = dbs.subList(50*(i-1), 50*i);
            }else {
                t = dbs.subList(50*(i-1), dbs.size());
            }
            //System.out.println(t.size());

            // 遍历每次查询的数据，将其存放在buffer里面，
            // 当buffer存满70个元素，则放置在dbmap里面，再new一个新的buffer继续存放
            for(int it=0; it<=t.size()-1; it++, count++) {
                int index = count / 70;
                if(mapi == index) {
                    buffer.add(t.get(it));
                }else {
                    dbmap.put(mapi+1, buffer);
                    buffer = new ArrayList<String>();
                    buffer.add(t.get(it));
                    mapi = index;
                }

                // 当循环至最后一页，要存放在dbmap里面
                if(i == countPage) {
                    dbmap.put(mapi+1, buffer);
                }
            }
        }

        System.out.println("dbmap :  " + dbmap.size());
        Set<Map.Entry<Integer, List<String>>> set = dbmap.entrySet();
        for(Map.Entry<Integer, List<String>> en : set) {
           System.out.println(en.getKey() + "   " + en.getValue().size()); 
        }
        System.err.println(JacksonUtil.toJsonString(dbmap));
        logger.info(JacksonUtil.toJsonString(dbmap));
    }
}
