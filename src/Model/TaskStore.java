package Model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TaskStore {
    private static final Type LIST_TYPE = new TypeToken<List<ToDo>>(){}.getType();
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final File file;

    public TaskStore(String path) {
        this.file = new File(path);
    }

    public List<ToDo> load(){
        if(!file.exists())
            return new ArrayList<>();

        try (Reader r = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)){
            List<ToDo> data = gson.fromJson(r, LIST_TYPE);
            return (data == null) ? new ArrayList<>() : data;
        } catch (IOException e){
            System.out.println("Could not read tasks.json, starting empty");
            return new ArrayList<>();
        }
    }

    public void save(List<ToDo> tasks){
        try (Writer w = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            gson.toJson(tasks, LIST_TYPE, w);
        } catch (IOException e) {
            System.out.println("Failed to save tasks: " + e.getMessage());
        }
    }
}
