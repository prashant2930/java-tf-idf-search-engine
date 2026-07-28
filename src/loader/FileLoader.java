package loader;

import java.util.List;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import models.Document;
import java.nio.file.Files;
import java.nio.file.DirectoryStream;
import java.io.IOException;
public class FileLoader {

   public List<Document> loadDocuments() {
   
       List<Document> documents = new ArrayList<>();
   
       Path folderPath = Paths.get("../documents");
   
       try (DirectoryStream<Path> stream = Files.newDirectoryStream(folderPath, "*.txt")) {
   
            for (Path file : stream) {

            String content = Files.readString(file);
            Document document = new Document(
                    documents.size() + 1,
                    file.getFileName().toString(),
                    content
            );

            documents.add(document);

           
        }
   
       } catch (IOException e) {
           e.printStackTrace();
       }
   
       return documents;
   }
}