import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class TextFileReader implements DocumentReader {

    @Override
    public Document read(String filePath){
       Path path = Path.of(filePath);
        String content= "";
       try{
            content = Files.readString(path);
       }catch(IOException exception){
           System.out.println("Text dosyası bulunamadı");
        }

       return new Document(filePath, content ,filePath);

    }

}
