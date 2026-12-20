package cn.test032.t_pdfocr;

import com.spire.ocr.ConfigureOptions;
import com.spire.ocr.OCRImageFormat;
import com.spire.ocr.OcrException;
import com.spire.ocr.OcrScanner;
import com.spire.pdf.PdfDocument;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;

public class ExtractTextFromScannedPDF {

    public static void main(String[] args) throws Exception {
        getOcrTxtPath("E:\\vvv\\pdfocr\\9#_17#拆分0\\9#_拆分/9#(1-1).pdf");
    }
    
    public static String getOcrTxtPath(String pdfPath) throws Exception {
     // 打开扫描PDF文档
        PdfDocument pdf = new PdfDocument();
        pdf.loadFromFile(pdfPath);

        // 从扫描PDF文档中识别文字并将结果保存到文本文件
        String txtPath = null;
        for (int pageIndex = 0; pageIndex < pdf.getPages().getCount(); pageIndex++) {
            BufferedImage image = convertPdfPageToImage(pdf, pageIndex);
            String scannedText = recognizeTextFromImage(image, "Chinese", "D:/ProgramFiles/pdfocr/win-x64");

            // 将识别出的文本保存到文件
            File f = new File(pdfPath);
            txtPath = "E:/vvv/pdfocr/9#_17#拆分0\\temp9/" + f.getName() + ".txt";
            saveTextToFile(scannedText, txtPath);
            // System.err.println(scannedText);
        }
        pdf.clone();
        return txtPath;
    }

    /**
     * 方法：将PDF页面转换为图片
     * 
     * @param pdf       PDF文档对象
     * @param pageIndex 页码索引，从0开始
     * @return 转换后的BufferedImage对象
     * @throws IOException 如果转换过程中发生I/O错误
     */
    private static BufferedImage convertPdfPageToImage(PdfDocument pdf, int pageIndex) throws IOException {
        return pdf.saveAsImage(pageIndex);
    }

    /**
     * 方法：从图片中识别文字
     * 
     * @param image     要识别的BufferedImage对象
     * @param language  OCR语言，支持语言包括 English, Chinese, Chinesetraditional, French,
     *                  German, Japanese 和 Korean
     * @param modelPath OCR模型路径
     * @return 识别出的文字
     * @throws OcrException 如果OCR识别过程中发生错误
     * @throws IOException  如果转换BufferedImage为InputStream时发生I/O错误
     */
    private static String recognizeTextFromImage(BufferedImage image, String language, String modelPath)
            throws OcrException, IOException {
        // 将BufferedImage转换为InputStream
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(image, "PNG", os);
        InputStream inputStream = new ByteArrayInputStream(os.toByteArray());

        // 配置并初始化OCR扫描器
        OcrScanner scanner = new OcrScanner();
        ConfigureOptions configureOptions = new ConfigureOptions();
        configureOptions.setLanguage(language); // 设置OCR识别语言
        configureOptions.setModelPath(modelPath); // 设置OCR模型路径
        scanner.ConfigureDependencies(configureOptions); // 应用配置

        // 识别文本
        scanner.Scan(inputStream, OCRImageFormat.Png);
        return scanner.getText().toString(); // 返回识别出的文本
    }

    /**
     * 方法：将识别出的文本保存到文件
     * 
     * @param text     识别出的文字
     * @param filePath 保存文件的路径
     */
    private static void saveTextToFile(String text, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(text);
            System.out.println("文本已成功保存到 " + filePath);
        } catch (IOException e) {
            System.out.println("保存文本文件时发生错误。");
            e.printStackTrace();
        }
    }

}