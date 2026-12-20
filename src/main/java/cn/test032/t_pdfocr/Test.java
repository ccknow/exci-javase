package cn.test032.t_pdfocr;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.codehaus.plexus.util.StringUtils;

public class Test {
    public static void main(String[] as) throws Exception {
        t1();
    }
    

    
    public static void t1() throws Exception{
        Map<String, String> map = getMap();
        String path = "E:/vvv/pdfocr/9#_17#拆分0/a17/";
        File file = new File(path);
        File[] files = file.listFiles();
        for(File f : files) {
            String ocrTxtPath = ExtractTextFromScannedPDF.getOcrTxtPath(f.getAbsolutePath());
            String value = jiexiTXT(ocrTxtPath, map);
            if(StringUtils.isNotEmpty(value)) {
                File newFile = new File(f.getAbsoluteFile()+ "_" + value + ".pdf");
                f.renameTo(newFile);
            }
        }
        
        
        
    }
    
    public static String jiexiTXT(String ocrTxtPath, Map<String, String> map) throws Exception{
        FileReader fr = new FileReader(ocrTxtPath);
        
        BufferedReader br = new BufferedReader(fr);
        String line = null;
        while((line=br.readLine()) != null) {
            String value = map.get(line);
            if(StringUtils.isNotEmpty(value)) {
                System.out.println(value);
                return value;
            }
        }
        br.close();
        fr.close();
        return line;
    }
    
    public static Map<String, String> getMap() throws Exception {
        Map<String, String> map = new HashMap<>();

        FileReader fr = new FileReader("E:\\vvv\\pdfocr\\9#_17#拆分0\\领秀城楼盘表2024.12.25向南发来/17.txt");
        
        BufferedReader br = new BufferedReader(fr);
        String line = null;
        while((line=br.readLine()) != null) {
            String[] arr = line.split("\t");
            map.put(arr[1], arr[0]);
        }
        
        System.out.println(map.size());
        
        br.close();
        fr.close();
        return map;
    }
    
    public static Map<String, String> getMap2() throws Exception {
        Map<String, String> map = new LinkedHashMap<>();

        FileReader fr = new FileReader("E:\\vvv\\pdfocr\\9#_17#拆分0\\领秀城楼盘表2024.12.25向南发来/17.txt");
        
        BufferedReader br = new BufferedReader(fr);
        String line = null;
        while((line=br.readLine()) != null) {
            String[] arr = line.split("\t");
            map.put(arr[0], arr[1]);
        }
        
        System.out.println(map.size());
        
        br.close();
        fr.close();
        return map;
    }
    
    public static void t2() throws Exception{
        Map<String, String> map = getMap2();
        System.out.println(map.size());
        String path = "E:/vvv/pdfocr/9#_17#拆分0/17#_拆分/新建文件夹";
        File file = new File(path);
        File[] files = file.listFiles();
        for(File f : files) {
            String name = f.getName().replaceAll(".pdf", "");
            System.out.println(name);
            if(StringUtils.isNotEmpty(map.get(name))) {
                map.remove(name);
            }
        }
        System.out.println(map);
        System.out.println(map.size());
    }
}
