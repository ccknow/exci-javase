package cn.test006.t_io.test001;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
public class FileTest002 {
    // 用树形结构展现目录
    

    public static void main(String[] args) {
        Date startDate = new Date();
        // mavenClean();
        continueFile();
        Date endDate = new Date();
        
        // 6688 5002
        System.out.println(endDate.getTime()-startDate.getTime());
    }
    
    /**
     * 遍历指定路径下的所有目录，清除空目录
     */
    public static void mavenClean() {
        File file = new File("D:/resp");
        int time = 0;
        mc(file, time);
    }
    
    /**
     * 遍历指定路径下的所有目录和文件，缩进展示在控制台上
     */
    public static void continueFile() {
        File file = new File("D:/apache/maven/repository");
        int time = 0;
        continueFile(file, time);
    }
    
    private static void continueFile(File dir, int level) {
        // 输出文件夹的名称，用一个反斜杠来标识文件夹
        File[] files = dir.listFiles();
        //files = sort(files);
        level++;

        for (File file : files) {
            if(file.isFile()) {
                //System.out.println(file.getAbsolutePath());
                continue;
            }
            
            File[] fchild = file.listFiles();
            if(fchild == null || fchild.length == 0) {
                System.err.println(file.getAbsolutePath());
                // file.delete();
                continue;
            }else {
                //System.out.println(file.getAbsolutePath());
                continueFile(file, level);
            }
        }
        
    }

    public static void mc(File dir, int level) {
        // 输出文件夹的名称，用一个反斜杠来标识文件夹
        // System.out.println(getTabs(level) + dir.getName() + "\\");
        File[] files = dir.listFiles();
        files = sort(files);
        level++;

        for (File file : files) {
            if(file.isFile()) {
                continue;
            }
            
            File[] fchild = file.listFiles();
            if(fchild.length == 0) {
                System.out.println(file.getAbsolutePath());
                file.delete();
            }else {
                mc(file, level);
            }
        }
    }
    
    public static void testListAll(File file, int level) {
        if (file.isFile())
            System.out.println(file.getName());
        else {
            listAll(file, level);
        }
    }

    public static void listAll(File dir, int level) {
        // 输出文件夹的名称，用一个反斜杠来标识文件夹
        System.out.println(getTabs(level) + dir.getName() + "\\");
        File[] files = dir.listFiles();
        files = sort(files);
        level++;

        for (File file : files) {
            if (file.isDirectory()) {
                listAll(file, level);
            } else {
                // 输出文件的名称
                System.out.println(getTabs(level) + file.getName());
            } 
        }
    }

    // 标识在要加多少缩进的方法，leven标识目录的层次
    private static String getTabs(int leven) {
        StringBuffer sb = new StringBuffer();
        sb.append("|--");
        for (int i = 0; i < leven; i++) {
            sb.insert(0, "  ");
        }
        return sb.toString();
    }

    // 排序：将文件夹排到前面，文件排到后面
    private static File[] sort(File[] files) {
        ArrayList<File> al = new ArrayList<>();
        for (File f : files) {
            if (f.isDirectory()) {
                al.add(f); 
            }
        }

        for (File f : files) {
            if (f.isFile()) {
                al.add(f);
            }
        }
        return al.toArray(new File[files.length]);
    }
}
