package cn.test032.t_pdfocr;

import com.spire.ocr.ConfigureOptions;
import com.spire.ocr.OcrException;
import com.spire.ocr.OcrScanner;
 
import java.io.FileWriter;
import java.io.IOException;
 
public class ExtractTextFromImage {
 
    public static void main(String[] args) {
        // 从图片中识别文字
        String scannedText = scanTextFromImage("测试.png", "Chinese", "D:/ProgramFiles/pdfocr/win-x64");
 
        // 保存识别出的文字到文件
        saveTextToFile(scannedText, "图片文字.txt");
    }
 
    /**
     * 方法：从图片中识别文字
     * @param imagePath 图片路径
     * @param language OCR语言，支持语言包括 English, Chinese, Chinesetraditional, French, German, Japanese 和 Korean
     * @param modelPath OCR模型路径
     * @return 识别出的文字
     */
    private static String scanTextFromImage(String imagePath, String language, String modelPath) {
        try {
            // 创建OcrScanner类的对象
            OcrScanner scanner = new OcrScanner();
            // 设置扫描器配置
            ConfigureOptions configureOptions = new ConfigureOptions();
            // 指定文本识别的语言
            configureOptions.setLanguage(language);
            // 指定模型的路径
            configureOptions.setModelPath(modelPath);
            // 将配置应用于扫描器
            scanner.ConfigureDependencies(configureOptions);
 
            // 识别图片中的文本
            scanner.scan(imagePath);
            // 获取识别出的文本
            return scanner.getText().toString();
        } catch (OcrException e) {
            System.out.println("OCR 文字识别时发生错误。");
            e.printStackTrace();
            return "";
        }
    }
 
    /**
     * 方法：将识别出的文字保存到文件
     * @param text 识别出的文字
     * @param filePath 保存文件路径
     */
    private static void saveTextToFile(String text, String filePath) {
        // 将获取的文本写入文本文件
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(text);
            System.out.println("文本已成功保存到 " + filePath);
        } catch (IOException e) {
            System.out.println("保存文本文件时发生错误。");
            e.printStackTrace();
        }
    }
}