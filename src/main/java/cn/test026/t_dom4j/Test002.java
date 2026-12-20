package cn.test026.t_dom4j;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Test002 {
    public static void main(String[] args) throws Exception {

        // 获得document对文件进行解析
        // 获得解析工厂
        // 获得解析器
        // 获得文档对象document
        // 通过文档对象获得跟元素
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(new File("src/main/resources/schema/books.xml"));
        
        Element root = document.getDocumentElement();
        System.out.println(root);
        NodeList allBooksNode = root.getElementsByTagName("book");
        for (int i = 0; i < allBooksNode.getLength(); i++) {
            System.out.println(allBooksNode.item(i));
            // 将book节点转为book元素
            Node bookNode = allBooksNode.item(i);
            Element bookElement = (Element) bookNode;

        }
    }
}
