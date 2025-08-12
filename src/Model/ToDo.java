package Model;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ToDo {
    private int id;
    private String title;
    private boolean done;
    private String createdAt;
    private Integer priorities;
    private List<String> tags;

    public ToDo(int id, String title){
        this.id = id;
        this.title = title;
        this.done = false;
        this.createdAt = DateTimeFormatter
                        .ofPattern("dd-MM-yyyy HH:mm:ss a")
                        .withZone(ZoneId.systemDefault())
                        .format(Instant.now());
        this.priorities = null;
        this.tags = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getPriorities() {
        return priorities;
    }

    public void setPriorities(Integer priorities) {
        this.priorities = priorities;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}
