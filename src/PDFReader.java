import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.File;

import java.io.IOException;

public class PDFReader implements DocumentReader{
    @Override
    public Document read(String filePath){
        PDDocument pdfDocument = null;
        String content = " ";
        try{
            pdfDocument = Loader.loadPDF(new File(filePath));
        } catch(IOException exception){
            System.out.println("PDF dosyası bulunamadı");
        }

        PDFTextStripper pdfTextStripper = new PDFTextStripper();
        try{
            content = pdfTextStripper.getText(pdfDocument);
        }catch(IOException exception){
            System.out.println("PDF metni okunamadı");
        }

        if(pdfDocument!= null){
            try{
               pdfDocument.close();
            }catch (IOException exception){
                System.out.println("Dosya bulunamadı");
            }

        }

        return new Document(filePath ,content,filePath);

    }
}
