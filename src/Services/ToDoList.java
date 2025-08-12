package Services;

import Model.TaskStore;
import Model.ToDo;

import java.util.ArrayList;
import java.util.List;

public class ToDoList {
    private final TaskStore store = new TaskStore("tasks.json");
    private List<ToDo> tasks = new ArrayList<>();
    private int nextId = 1;

    public ToDoList() {
        tasks = store.load();
        for(ToDo task : tasks){
            nextId = Math.max(nextId, task.getId() + 1);
        }
    }

    public void addTasks(String title, Integer priority, List<String> tags){
        ToDo task = new ToDo(nextId++, title);
        if (priority != null){
            task.setPriorities(priority);
        }
        if (tags != null){
            task.setTags(tags);
        }
        tasks.add(task);
        store.save(tasks);
    }

    public void listAllTasks(){
        if (tasks.isEmpty()){
            System.out.println("No tasks");
            return;
        }

        int index = 1;
        for(ToDo task : tasks){
            String status = task.isDone() ? "[✔️]" : "[✖️]";
            String pr = task.getPriorities() == null ? "-" :  task.getPriorities().toString();
            String tags = (task.getTags() == null || task.getTags().isEmpty()) ? "-" : String.join(", ", task.getTags());
            System.out.println("Index: "+index++);
            System.out.println("ID: "+ task.getId());
            System.out.println("Status: "+ status);
            System.out.println("Title: "+ task.getTitle());
            System.out.println("Priority: "+ pr);
            System.out.println("Tags: "+ tags);
            System.out.println("Created At: "+ task.getCreatedAt());
            System.out.println("====================================");
        }
    }

    public void listCompletedTasks(){
        if (tasks.isEmpty()){
            System.out.println("No tasks");
            return;
        }

        boolean foundTask = false;
        int index = 1;

        for(ToDo task : tasks){
            if(task.isDone()){
                String status = task.isDone() ? "[✔️]" : "[✖️]";
                String pr = task.getPriorities() == null ? "-" :  task.getPriorities().toString();
                String tags = (task.getTags() == null || task.getTags().isEmpty()) ? "-" : String.join(", ", task.getTags());
                System.out.println("Index: "+index++);
                System.out.println("ID: "+ task.getId());
                System.out.println("Status: "+ status);
                System.out.println("Title: "+ task.getTitle());
                System.out.println("Priority: "+ pr);
                System.out.println("Tags: "+ tags);
                System.out.println("Created At: "+ task.getCreatedAt());
                System.out.println("==================================");
                foundTask = true;
            }
        }

        if(!foundTask){
            System.out.println("No completed tasks found");
        }
    }

    public void markTaskDone(int id){
        ToDo task = findTaskById(id);
        if (task != null) {
            task.setDone(true);
            store.save(tasks);
            System.out.println("Done");
        }else{
            System.out.println("No Task found with id: " + id);
        }
    }

    public void removeTask(int id){
        ToDo task = findTaskById(id);
        if(task != null){
            tasks.remove(task);
            store.save(tasks);
            System.out.println("Removed");
        } else {
            System.out.println("No Task found with id: " + id);
        }
    }

    private ToDo findTaskById(int id){
        for (ToDo task : tasks){
            if (task.getId() == id){
                return task;
            }
        }
        return null;
    }
}
