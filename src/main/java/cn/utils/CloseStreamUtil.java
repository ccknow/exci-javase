package cn.utils;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CloseStreamUtil {
    private static Logger log = LoggerFactory.getLogger(CloseStreamUtil.class);

    // 关闭输入流
    public static void closeInputStream(InputStream is) {
        if (is == null) {
            return;
        }
        try {
            is.close();
        } catch (Exception e) {
            log.info("closeInputStreamException", e);
            is = null;
        }
    }

    // 关闭输出流
    public static void closeOutputStream(OutputStream os) {
        if (os == null) {
            return;
        }
        try {
            os.close();
        } catch (Exception e) {
            log.info("closeOutputStreamException", e);
            os = null;
        }
    }

    // 关闭读
    public static void closeReader(Reader reader) {
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (Exception e) {
            log.info("closeReaderException", e);
            reader = null;
        }
    }

    // 关闭写
    public static void closeWriter(Writer writer) {
        if (writer == null) {
            return;
        }
        try {
            writer.close();
        } catch (Exception e) {
            log.info("closeWriterException", e);
            writer = null;
        }
    }
    
    public static void resultSetClose(ResultSet rs) {
        if(rs == null) {
            return;
        }
        try {
            rs.close();
        } catch (Exception e) {
            log.info("resultSetCloseException", e);
            rs = null;
        }
    }
    
    public static void statementClose(Statement st) {
        if(st == null) {
            return;
        }
        try {
            st.close();
        } catch (Exception e) {
            log.info("statementCloseException", e);
            st = null;
        }
    }
    
    public static void connectionClose(Connection conn) {
        if(conn == null) {
            return;
        }
        try {
            conn.close();
        } catch (Exception e) {
            log.info("connectionCloseException", e);
            conn = null;
        }
    }
    
    public static void autoClose(Closeable ca) {
        if (ca == null) {
            return;
        }
        try {
            ca.close();
        } catch (Exception e) {
            log.info("autoCloseException", e);
            ca = null;
        }
    }
    
    /**
     * 将文件转换成byte数组
     * 
     * @param filePath
     * @return
     */
    public static byte[] file2byte(File tradeFile) {
        byte[] buffer = null;
        FileInputStream fis = null;
        ByteArrayOutputStream bos = null;
        try {
            fis = new FileInputStream(tradeFile);
            bos = new ByteArrayOutputStream();
            byte[] b = new byte[1024];
            int n;
            while ((n = fis.read(b)) != -1) {
                bos.write(b, 0, n);
                bos.flush();
            }
            buffer = bos.toByteArray();
            fis.close();
            bos.close();
        } catch (Exception e) {
            log.info("file2byteException", e);
        } finally {
            closeInputStream(fis);
            closeOutputStream(bos);
        }
        return buffer;
    }
}
