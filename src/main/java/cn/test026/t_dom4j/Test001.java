package cn.test026.t_dom4j;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.SAXReader;
import org.dom4j.io.XMLWriter;

public class Test001 {
    public static void main(String[] args) throws Exception {
        //method1();
        //method2();
        //method3();
        method4();
    }

    public static void method1() throws Exception {
        // 得到Document
        SAXReader reader = new SAXReader();
        Document document = reader.read("src/main/resources/book.xml");
        // 得到根元素
        Element root = document.getRootElement();
        // 得到第二本书的作者：
        List<Element> list = root.elements("book");
        Element e = list.get(1);
        Element author = e.element("author");
        System.out.println(author.getText());
    }

    public static void method2() throws Exception {
        // 遍历所有元素节点
        SAXReader reader = new SAXReader();
        Document document = reader.read("src/main/resources/book.xml");
        Element root = document.getRootElement();
        treeWalk(root);
    }

    private static void treeWalk(Element root) {// 查找所有节点,递归
        System.out.println(root.getName());
        List<Element> es = root.elements();
        for (Element e : es) {
            treeWalk(e);
        }
    }

    public static void method3() throws Exception {
        SAXReader reader = new SAXReader();
        Document document = reader.read("src/main/resources/book.xml");
        Element root = document.getRootElement();
        // 获得节点数量
        System.out.println(root.nodeCount());
    }
    
    public static void method4() throws IOException {
        FileWriter fw = new FileWriter("src/main/resources/t001Method4.xml");
        Document document = DocumentHelper.createDocument();
        
        // 创建ImageBatch结点
        Element imageBatch = document.addElement("ImageBatch");
        
        // 生成ImageBatch的子接点policys
        Element policys = imageBatch.addElement("policys");
        
        // 生成policys的子接点policy(这里就是文件的循环了）
        for (int i = 0; i < 2; i++) {
            Element policy = policys.addElement("policy");
            Element policyNo = policy.addElement("policyNo");
            policyNo.addText("aaaaa" + i);
            Element uploadUser = policy.addElement("uploadUser");
            uploadUser.addText("app");
            Element fileType = policy.addElement("fileType");
            fileType.addText("1151");
        }

        // 设置文件编码
        OutputFormat xmlFormat = new OutputFormat();
        xmlFormat.setEncoding("UTF-8");
        
        // 设置换行
        xmlFormat.setNewlines(true);
        
        // 生成缩进
        xmlFormat.setIndent(true);
        
        // 使用4个空格进行缩进, 可以兼容文本编辑器
        xmlFormat.setIndent("\t");

        // 创建写文件方法
        XMLWriter xmlWriter = new XMLWriter(fw, xmlFormat);
        
        // 写入文件
        xmlWriter.write(document);
        
        // 关闭
        xmlWriter.close();
        
        // 输出xml
        System.out.println(fw.toString());

        // <policyNo>保单号</policyNo>
        // <uploadUser>app</uploadUser>
        // <fileType>1151</fileType>
        // <taskType>01</taskType>
        // <scanTime>20161109065244</scanTime>
        // <taskId>0021A0001555</taskId>
        // <source>2</source>
        // <fileNum>3</fileNum>
        // <ip>0:0:0:0:0:0:0:1</ip>
        // <files>
        // <filename>0765106.tiff</filename>
        // <filename>1770962.tiff</filename>
        // <filename>2776712.tiff</filename>
        // </files>
    }

}
