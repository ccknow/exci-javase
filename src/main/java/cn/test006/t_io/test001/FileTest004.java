package cn.test006.t_io.test001;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.plexus.util.StringUtils;

public class FileTest004 {
    public static void main(String[] args) {
        cleanEmptyFolder();
        File path = new File("E:/");
       
       // System.out.println(path.getParent());
    }

    /**
     * 清除空目录
     */
    private static void cleanEmptyFolder() {
        // 存放目录是否是空目录
        Set<String> set = new LinkedHashSet<>();
        
        // 需要清理的路径
        File path = new File("G:/Download/aaa");
        continueFile(path, set, path);
        System.out.println(set);
    }
    
    public static void continueFile(File file, Set<String> set, File finalPath) {
        if(file == null || !file.exists()) {
            return;
        }
        if(file.isFile()) {
            return;
        }
        
        File[] files = file.listFiles();
        if(files.length == 0) {
            file.delete();
            set.remove(file.getAbsolutePath());
            //setPath(file, finalPath, set);
            set.add(file.getParent());
            System.err.println(file.getAbsolutePath());
            return;
        }
        for (File f : files) {
           // System.out.println(f.getAbsolutePath());
            if(f.isFile()) {
                set.remove(f.getParent());
                continue;
            }
            deleteEmpty(f, set, finalPath);
            continueFile(f, set, finalPath);
        }
        
        if(CollectionUtils.isEmpty(set)) {
            return;
        }
        continueFile(file, set, finalPath);
    }
    
    private static void deleteEmpty(File file, Set<String> set, File finalPath){
        if(file == null || file.isFile()) {
            return;
        }
        File[] files = file.listFiles();
        if(files == null || files.length > 0) {
            return;
        }
        
        String path = file.getAbsolutePath();
        System.out.println(file.getAbsolutePath());
        file.delete();
        set.remove(path);
        set.add(file.getParent());
        //setPath(file, finalPath, set);
    }
    
    private static void setPath(File file, File finalPath, Set<String> set){
        String parentPath = file.getParent();
        if(StringUtils.isEmpty(parentPath)) {
            return;
        }
        if(parentPath.equals(finalPath.getParent())){
            return;
        }
        set.add(parentPath);
        System.out.println(set);
    }
}
