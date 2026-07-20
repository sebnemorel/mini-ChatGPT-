public class Main {
    public static void main(String[] args){
        Document document = new Document("Çift Anadal Yönetmenliği" , "Çift anadal başvurursu için gerekli ortalama en az 3.00 olmalı." , "Çift-Anadal-Yönetmeliği.pdf");
        System.out.println(document);

        DocumentReader textFileReader = new TextFileReader();
        System.out.println(textFileReader.read("belgeler/deneme.txt"));
        System.out.println(textFileReader.read("belgeler/kutuphane.txt"));
        System.out.println(textFileReader.read("belgeler/disiplin.txt"));

        DocumentReader pdfReader = new PDFReader();
        System.out.println(pdfReader.read("belgeler/ornek.pdf"));
    }
}
