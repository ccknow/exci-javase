package cn.exrick.common.exception;

/**
 * @author Exrick
 * @date 2017/8/24
 */
public class XmallException extends RuntimeException {
    private static final long serialVersionUID = 2767034867242349903L;
    
    private String msg;

    public XmallException(String msg){
        super(msg);
        this.msg=msg;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
