
import loader.FileLoader;
import models.Document;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        FileLoader loader = new FileLoader();

        List<Document> documents = loader.loadDocuments();

        for (Document doc : documents) {
            System.out.println(doc);
        }
    }
}