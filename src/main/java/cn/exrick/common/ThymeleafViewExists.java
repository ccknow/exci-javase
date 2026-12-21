package cn.exrick.common;

import java.io.File;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.thymeleaf.spring5.view.AbstractThymeleafView;

public class ThymeleafViewExists extends AbstractThymeleafView{

    @Override
    public void render(Map<String, ?> model, HttpServletRequest request, HttpServletResponse response)throws Exception {
        // TODO Auto-generated method stub
        //https://www.cnblogs.com/luzhanshi/p/10925851.html
        File file = new File(request.getServletContext().getRealPath("/") );
//        model.
//        request.getServletContext()
//        //判断页面是否存在
//        return file.exists();
    }

}
