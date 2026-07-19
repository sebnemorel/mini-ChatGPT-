public class Document {
    private String title ;
    private String content;
    private String fileName;

    public Document(String title ,String content ,String fileName){
        this.title = title;
        this.content = content;
        this.fileName = fileName;
    }
    public String getTitle(){
        return title;
    }
    public String getContent(){
        return content;
    }
    public String getFileName(){
        return fileName;
    }

    @Override
    public String toString(){
        return "Document: title=" + title + " content=" + content + " file=" + fileName;
    }
}
