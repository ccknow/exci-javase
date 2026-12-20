package cn.test006.t_io.test001.filter;
import java.io.File;
import java.io.FileFilter;

public class FilterByHidden implements FileFilter{
    @Override
    public boolean accept(File file) {
        return file.isHidden();
    }
}
