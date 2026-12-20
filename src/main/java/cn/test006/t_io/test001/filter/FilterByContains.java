package cn.test006.t_io.test001.filter;
import java.io.File;
import java.io.FilenameFilter;
public class FilterByContains implements FilenameFilter{
    private String contains;
    public FilterByContains(String contains){
        this.contains = contains;
    }
    @Override
    public boolean accept(File dir, String name) {
        return name.contains(contains);
    }
}
