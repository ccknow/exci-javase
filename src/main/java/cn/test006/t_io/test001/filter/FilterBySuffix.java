package cn.test006.t_io.test001.filter;
import java.io.File;
import java.io.FilenameFilter;
public class FilterBySuffix implements FilenameFilter {
    private String suffix;

    public FilterBySuffix(String suffix) {
        this.suffix = suffix;
    }

    @Override
    public boolean accept(File dir, String name) {
        return name.endsWith(suffix);
    }
}
