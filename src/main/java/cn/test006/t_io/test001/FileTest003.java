package cn.test006.t_io.test001;

import java.io.File;
import org.codehaus.plexus.util.StringUtils;
import cn.hutool.core.io.FileUtil;

public class FileTest003 {
    public static void main(String[] args) {
        // mavenClean();
        // continueFile();
        mergeDirectory();
    }
    
    /**
     * 合并两个目录
     */
    private static void mergeDirectory() {
        String sourceBootPath = "f:/resp";
        String targetBootPath = "d:/resp";
        String copyDir = sourceBootPath;
        processFile(sourceBootPath, targetBootPath, copyDir);
        
    }

    public static void processFile(String sourceBootPath, String targetBootPath, String copyDir) {
        File sourceBootFile = new File(sourceBootPath);
        File targetBootFile = new File(targetBootPath);
        File file = new File(sourceBootPath);
        continueFile(sourceBootFile, targetBootFile, file);
    }
    
    private static void continueFile(File sourceBootPath, File targetBootPath, File dir) {
        if(dir == null || !dir.exists()) {
            return;
        }
        if(dir.isFile()) {
            createFile(sourceBootPath, targetBootPath, dir);
            return;
        }
        
        // 输出文件夹的名称，用一个反斜杠来标识文件夹
        File[] files = dir.listFiles();
        if(files == null || files.length == 0) {
            createFile(sourceBootPath, targetBootPath, dir);
            return;
        }

        for (File file : files) {
            if(file.isFile()) {
                createFile(sourceBootPath, targetBootPath, file);
                continue;
            }
            
            File[] fchild = file.listFiles();
            if(fchild == null || fchild.length == 0) {
                System.err.println(file.getAbsolutePath());
                //file.delete();
                continue;
            }else {
                createFile(sourceBootPath, targetBootPath, file);
                continueFile(sourceBootPath, targetBootPath, file);
            }
        }
    }
    
    private static void createFile(File sourceBootPath, File targetBootPath, File file) {
        if(file == null || !file.exists()) {
            return;
        }
        
        String targetPath = getTargetPath(sourceBootPath, targetBootPath, file);
        File targetFile = new File(targetPath);
        if(file.isDirectory()) {
            if(targetFile.exists()) {
                if(targetFile.isDirectory()) {
                    return;
                }
                if(targetFile.isFile()) {
                    throw new RuntimeException("文件错误，期望复制目录，但目标路径存在同名文件：" + targetFile.getAbsolutePath());
                }
            }
            System.out.println(targetFile.getAbsolutePath());
            targetFile.mkdirs();
            return;
        }
        
        if(file.isFile()) {
            if(targetFile.exists()) {
                if(targetFile.isDirectory()) {
                    throw new RuntimeException("文件错误，期望复制文件，但目标路径存在同名目录：" + targetFile.getAbsolutePath());
                }
                if(targetFile.isFile()) {
                    return;
                }
            }
            System.out.println(targetFile.getAbsolutePath());
            FileUtil.copy(file, targetFile, true);
            return;
        }
    }
    
    // 获取目标路径
    private static String getTargetPath(File sourceBootPath, File targetBootPath, File file){
        String sourceAbsolutePath = file.getAbsolutePath();
        String tempPath = StringUtils.replaceOnce(sourceAbsolutePath, sourceBootPath.getAbsolutePath(), "");
        String targetAbsolutePath = targetBootPath + tempPath;
        return targetAbsolutePath;
    }
    

    
}
