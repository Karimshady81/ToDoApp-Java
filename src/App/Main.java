package App;

import Services.ToDoList;
import Utils.InputHelper;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static ToDoList list = new ToDoList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        boolean running = true;
        while(running){
            System.out.println("\n=== To-Do-list ===");
            System.out.println("1.Add Task \n2.List all Tasks \n3.Mark Task Done \n4.Delete Task \n5.List Completed Tasks \n6.Exit");
            int choice = scanner.nextInt();

            switch(choice){
                case 1:
                    String task = InputHelper.getValidInput("Enter Task: ");
                    Integer priority = InputHelper.getValidPriority("Enter Priority: ");
                    List<String> tags = InputHelper.getValidTags("Enter Tags: ");

                    list.addTasks(task, priority, tags);
                    break;
                case 2:
                    list.listAllTasks();
                    break;
                case 3:
                    int listDoneId = InputHelper.getValidId("Enter Task Id: ");
                    list.markTaskDone(listDoneId);
                    break;
                case 4:
                    int listDeleteId = InputHelper.getValidId("Enter Task Id: ");
                    list.removeTask(listDeleteId);
                    break;
                case 5:
                    list.listCompletedTasks();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}
