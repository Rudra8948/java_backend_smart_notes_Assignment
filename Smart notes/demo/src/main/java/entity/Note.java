package entity;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="notes")
public class Note {
    @Id
    private String id;

    public String title;
    public String content;

    //default constructor
    public Note() {
    }


    // parameterized construction
    public Note(String id, String title, String content) {
        this.title = title;
        this.content = content;

    }
    //gettar and settar

    public String getId(String id) {
        return this.id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
}
