package cn;

import java.io.File;
import java.io.FileInputStream;

import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.codehaus.plexus.util.StringUtils;

import cn.utils.JacksonUtil;

public class ZTestAll {
    public static void main(String[] args) throws Exception {
        t2();
    }

    public static void t2() throws Exception {
        FileInputStream fis = new FileInputStream(new File("pom.xml"));
        MavenXpp3Reader reader = new MavenXpp3Reader();
        Model model = reader.read(fis);
        System.out.println(JacksonUtil.toJsonString(model));
        fis.close();
    }
    
    // https://blog.csdn.net/weixin_42555014/article/details/122576947
    public static String delhtmlTag(String htmlStr) {
        if (StringUtils.isBlank(htmlStr)) {
            return "";
        }
        String regEx_script = "<script[^>]*?>[\\s\\S]*?<\\/script>"; // 定义script的正则表达式String
                                                                     // regEx_style="<style[^>]*?>[\\s\\S]*?<\\/style>";
                                                                     // //定义style的正则表达式String
                                                                     // regEx_html="<img[^>]+src\\s*=\\s*['\"]([^'\"]+)['\"][^>]*>";
                                                                     // //定义HTML标签的正则表达式Pattern
                                                                     // p_script=Pattern.pile(regEx_script,Pattern.CASE_INSENSITIVE);Matcher
                                                                     // m_script=p_script.matcher(htmlStr);htmlStr=m_script.replaceAll("");
                                                                     // //过滤Pattern
                                                                     // p_style=Pattern.pile(regEx_style,Pattern.CASE_INSENSITIVE);Matcher
                                                                     // m_style=p_style.matcher(htmlStr);htmlStr=m_style.replaceAll("");
                                                                     // //过滤style标签Pattern
                                                                     // p_html=Pattern.pile(regEx_html,Pattern.CASE_INSENSITIVE);Matcher
                                                                     // m_html=p_html.matcher(htmlStr);htmlStr=m_html.replaceAll("");
                                                                     // //过滤html标签htmlStr.replace("\\/n","");return
                                                                     // htmlStr.trim(); //返回文本字符串
   
        return "";
    }

    public static void t1() {
        System.out.println("now all threads have finished");
        Th1 t1 = new Th1();
        Thread thread1 = new Thread(t1);
        thread1.start();
        new Thread(new Th2(thread1)).start();

        System.out.println("111");
    }
}

class Th1 implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().isInterrupted());
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().isInterrupted());
            e.printStackTrace();
        }
    }

}


class Th2 implements Runnable {
    private Thread t1;

    public Th2(Thread t1) {
        this.t1 = t1;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
            t1.interrupt();
            System.out.println(t1.isInterrupted());
            System.out.println(Thread.interrupted());
        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }
// shiro升级
// https://www.rstk.cn/news/119113.html?action=onClick
//    <bean id="sessionManager" class="org.apache.shiro.web.session.mgt.DefaultWebSessionManager"><property name="sessionIdUrlRewritingEnabled" value="false" /><!--这个参数，默认为true，改为false--><property name="globalSessionTimeout" value="1800000" />   </bean><!-- securityManager安全管理器 -->  <bean id="securityManager" class="org.apache.shiro.web.mgt.DefaultWebSecurityManager">  <property name="realm" ref="userAuthorizingRealm" /><property name="sessionManager" ref="sessionManager" /></bean> 
}
