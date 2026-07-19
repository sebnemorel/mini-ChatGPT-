public class Main {
    public static void main(String[] args){
        Document document = new Document("Çift Anadal Yönetmenliği" , "Çift anadal başvurursu için gerekli ortalama en az 3.00 olmalı." , "Çift-Anadal-Yönetmeliği.pdf");
        System.out.println(document);

        TextFileReader textFileReader = new TextFileReader();
        System.out.println(textFileReader.read("belgeler/deneme.txt"));
    }
}
