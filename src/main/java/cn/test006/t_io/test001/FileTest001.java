package cn.test006.t_io.test001;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.junit.Test;

import cn.test006.t_io.test001.filter.FilterByContains;
import cn.test006.t_io.test001.filter.FilterByHidden;
import cn.test006.t_io.test001.filter.FilterBySuffix;

public class FileTest001 {
    // File类难点：递归，rename方法、遍历某目录下所有的子目录及子文件
    public static void main(String args[]) throws Exception {
        // test14("H:/myapp");
        // test1_001();
        test13_1("D:\\resp\\org\\apache\\apache");
        // testRename();

        // testJianqie();
    }

    // 建立一个文件,文件路径默认在项目ioTest下
    public static void test1() {
        File file = new File("d:/temp.txt");
        // 当文件还没真实创建的时候，已经可以使用file对象了,此文件属性是对应着这个字符串
        // 绝对路径
        System.out.println(file.getAbsolutePath());
        // 相对路径，相对于本项目的路径
        System.out.println(file.getPath());
        // 文件所在的父目录
        System.out.println("getParent:" + file.getParent());
        // 文件名
        System.out.println("getName:" + file.getName());
        // 得到最后一次修改此文件的时间
        long time = file.lastModified();
        System.out.println("lastModified:" + time);
        Date date = new Date(time);
        String str_time = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG).format(date);
        System.out.println(str_time);

        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void test1_001() throws IOException {
        System.out.println(System.getProperty("line.separator"));// 与系统无关的换行符
        System.out.println(File.pathSeparator);
        System.out.println(File.pathSeparatorChar);
        System.out.println(File.separator);
        System.out.println(File.separatorChar);
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // File类重写了toString方法，调用的是file.getPath()方法
        File file = new File("D:/Ruanmei/PCMaster/Backup/Registry/temp.txt");
        // File file = new File("E:/LETVdownload/temp.txt");
        System.out.println(file.canExecute());
        System.out.println(file.getAbsolutePath());// 绝对路径，String表示
        System.out.println(file.getAbsoluteFile());// 绝对路径，File表示
        System.out.println(file.getPath());// 相对路径
        System.out.println(file.getParent());// 文件所在的父目录
        System.out.println(file.getName());// 文件名
        System.out.println(file.lastModified());// 最后一次修改此文件的时间，是long类型，若要得到具体时间还得转换一下
        System.out.println(df.format(new Date(file.lastModified())));// 最后一次修改此文件的时间,string表示
        System.out.println(file.canRead());// 是否能读
        System.out.println(file.canWrite());// 是否能写
        // 比较两个文件名，如果相同则返回0，注意：在windwos中，不区分大小写。而在linux中，区分大小写
        System.out.println(file.compareTo(new File("D:/Ruanmei/PCMaster/Backup/Registry/temp.txt")));
        System.out.println(file.createNewFile());// 创建文件，会抛异常
        // 默认文件路径：C:\Users\ADMINI~1\AppData\Local\Temp\tmep8361872742768316141java
        // System.out.println(File.createTempFile("tmep",
        // "java"));//在默认的文件路径创建一个空文件文件，会抛异常
        File f = new File("D:/Ruanmei/PCMaster/Backup/Registry/");
        // File deleteFile = new
        // File("D:/Ruanmei/PCMaster/Backup/Registry/temp5526434294171560133java.txt");
        File deleteFile = File.createTempFile("temp", "java.txt", f);// 在指定的文件路径创建一个空文件文件，会抛异常,前缀不能少于3个字符
        System.out.println(deleteFile.delete());// 删除文件或目录。
        deleteFile.deleteOnExit();// 虚拟机停止的时候删除文件或目录。
        System.out.println(file.exists());// 判断文件或文件夹是否存在
        System.out.println(file.getCanonicalFile());// 和绝对路径一样
        System.out.println(file.isDirectory());// 是否为一个目录
        System.out.println(file.isFile());// 是否为一个文件
        System.out.println(file.isAbsolute());// 判断路径名是否为绝对路径名。
        System.out.println(file.isHidden());// 判断此文件是否是隐藏文件
        System.out.println(file.length());// 文件内容的长度。英文1个字符为1，中文1个字符为2。用于文件，不要用于文件夹
        file = new File("D:/Ruanmei/PCMaster/Backup/Registry/");
        String[] fileList_String = file.list();// 返回此目录下的所有文件和文件夹：注意，只是此目录，不包括下面的子目录
        for (String s : fileList_String) {
            System.out.println(s);// 此处打印的是文件名，不包含路径
        }
        File[] fileList_2 = file.listFiles();
        for (File ff2 : fileList_2) {
            System.out.println(ff2);// 此处打印的是绝对路径
        }

        File[] fileList_3 = file.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                if (name.endsWith(".txt") || dir.isDirectory()) {
                    return true;
                }
                return false;
            }
        });
        for (File ff3 : fileList_3) {
            System.out.println("ff3==" + ff3);
        }

        File[] fileList_4 = file.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                if (pathname.toString().contains("flash")) {
                    return true;
                }
                return false;
            }
        });
        for (File ff4 : fileList_4) {
            System.out.println("ff4==" + ff4);
        }

        File[] fileList_5 = File.listRoots();
        for (File ff5 : fileList_5) {
            System.out.println("ff5==" + ff5);// 将系统可以用的根目录打印出来。window系统将所有盘符打印，linux系统只打印/代表root根目录
        }
        file = new File("D:/Ruanmei/PCMaster/Backup/Registry/hello/world");
        System.out.println(file.mkdir());// 创建对应的文件夹，要求上一层文件夹必须存在
        System.out.println(file.mkdirs());// 创建对应的文件夹，如果父文件夹不存在，则创建
        // file = new File(new
        // File(File.separator),"tttt.txt");//当前盘符，就是FileTest001.java所在的路径
        file = new File("tttt.txt");// D:\eclipse\eclipse_3_7_2_v2\workspace\j2se\
        System.out.println(file.getAbsolutePath());
        // file.createNewFile();
    }

    // 在C盘建立一个文件，一般用/做路径符，因为只有window采用\，并且需要用两个\\，第一个是转义。用/所有系统都通用
    public static void test2() {
        File file = new File("c:/abc.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void test3() {
        // 注意：test文件夹必须要存在才可以
        File file = new File("c:/test/abc.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 用父目录下创建文件，父目录必须存在
    public static void test4() {
        File file1 = new File("c:/ABC");
        File file2 = new File(file1, "xyz.bom");
        try {
            file2.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 用mkdir创建路径，如果上一层路径不存在，那么失败.可以用mkdirs来替代
    // mkdirs创建的只是目录
    public static void test5() {
        File file = new File("c:/cn/itcast/io");
        System.out.println(file.mkdir());// false
        System.out.println(file.mkdirs());
        System.out.println(file.isFile());
    }

    // list目录只打印本目录下的文件或文件夹名称
    public static void test6() {
        File file = new File("D:/apache-tomcat-6.0.35");
        String[] names = file.list();
        for (String n : names) {
            System.out.println(n);
        }
    }

    // list目录的第二种写法
    public static void test7() {
        File file = new File("D:/apache-tomcat-6.0.35");
        File[] files = file.listFiles();
        for (File f : files) {
            System.out.println(f.getName());
        }
    }

    // 如果此目录下有其他文件或文件夹，则无法删除
    public static void test8() {
        File file = new File("C:/sss");
        System.out.println(file.delete());
    }

    // 找出指定路径下的.zip文件
    public static void test9() {
        File file = new File("c:/cn");
        String[] name = file.list();
        for (String n : name) {
            if (n.endsWith(".zip"))
                System.out.println(n);
        }
    }

    // 用过滤接口来过滤文件
    public static void test10() {
        File file = new File("c:/cn");
        String[] names = file.list(new FilenameFilter() {
            public boolean accept(File dir, String name) {
                // System.out.print(dir.getName());
                if (name.endsWith(".jpg"))
                    return true;
                return false;
            }
        });

        for (String n : names) {
            System.out.println(n);
        }
    }

    // 过滤出.java文件 过滤的意思就是得到.java文件
    public static void test101() {
        File file = new File("F:/笔记demo/毕向东/day05");
        FilenameFilter ff = new FilterBySuffix(".java");
        File[] files = file.listFiles(ff);
        for (File f : files) {
            System.out.println(f.getName());
        }
    }

    // 找到 包涵Demo内容的文件
    public static void test102() {
        File file = new File("F:/笔记demo/毕向东/day05");
        FilenameFilter ff = new FilterByContains("Demo");
        File[] files = file.listFiles(ff);
        for (File f : files) {
            System.out.println(f.getName());
        }
    }

    // 找到隐藏的文件名，用的是FilterByHidden
    // 如果不加过滤器，则会列出所有文件，包含隐藏文件
    public static void test103() {
        File file = new File("c:/");
        FileFilter ff = new FilterByHidden();
        File[] files = file.listFiles(ff);
        for (File f : files) {
            System.out.println(f.getName());
        }
    }

    // 与平台无关的分隔符
    public static void test11() {
        File file = new File("c:" + File.separator + "okok");
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 在当前.java文件存在盘符下创建test.txt
    public static void test12() {
        File file1 = new File(File.separator);
        File file2 = new File(file1, "test.txt");
        try {
            System.out.println(file2.createNewFile());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // 用递归遍历目录
    public static void test13(File file) {
        File[] f = file.listFiles();
        for (File fi : f) {
            if (fi.isDirectory()) {
                System.out.println(fi.getName());
                test13(fi);
            } else {
                System.out.println(fi.getName());
            }
        }
    }

    public static void test13_1(String path) {
        if (path == null) {
            path = "D:\\resp\\org\\apache\\apache";
        }
        File file = new File(path);
        File[] files = file.listFiles();
        for (File f : files) {
            if (f.isDirectory()) {
                System.out.println(f);
                test13_1(f.toString());
            } else {
                System.out.println(f);
            }
        }
    }

    // 这个用递归可以真正的删除所有文件或文件夹
    public static void test16(File file) {
        if (file.isFile()) {
            file.delete();
        } else {
            File[] files = file.listFiles();
            for (File ss : files) {
                test16(ss);
                ss.delete();
            }
        }
        file.delete();
    }

    // 相当于剪切
    // 将c:/temp下的所有文件改名，然后将新文件输出到c:/rename文件夹下
    public static void testFuck() {
        File file = new File("c:/temp");
        File[] files = file.listFiles();
        for (int i = 0; i < files.length; i++) {
            String s = "c:/rename/" + files[i].getName() + ".xml";
            // System.out.println(s);
            File buffer = new File(s);
            System.out.println(files[i].renameTo(buffer));
        }
    }

    // 相当于剪切
    // 将c:/temp下的所有文件改名，然后将新文件输出到c:/rename文件夹下
    // 在windows中，原文件路径和目标文件路径如果在同盘符中。无论目录下是否有文件，此方法会将所有的文件一同移动到新文件夹中。
    // 在window中，原文件路径和目标文件路径如果不在同盘符中，则只会剪切文件，不会剪切文件夹
    public static void testJianqie() {
        File startFile = new File("F:/baiduyundownload/JAVASCRIPT");// 原文件夹
        File[] startFileArray = startFile.listFiles();
        for (File sfa : startFileArray) {
            String fileName = sfa.getName();
            File endFile = new File("D:/baiduyundownload/jianqie/" + fileName);// 将要移动到的文件夹
            // System.out.println(sfa+" "+fileName);
            sfa.renameTo(endFile);
        }
    }

    // F:\1\javaweb
    public static void testRename() {
        File file = new File("F:/1/javaweb");
        File[] files = file.listFiles();
        for (File f : files) {
            File temp = new File(f.getName() + ".xml");
            f.renameTo(temp);
        }
    }
}
