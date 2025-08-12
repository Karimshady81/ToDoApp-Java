package Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class InputHelper {
    private static Scanner scanner = new Scanner(System.in);

    public static String getValidInput(String prompt){
        String input;
        while(true){
            System.out.print(prompt);
            input = scanner.nextLine();
            if(input.isEmpty()){
                System.out.println("Field cannot be empty");
            }
            else if(!input.matches("[a-zA-Z0-9 ]+")){
                System.out.println("Invalid input");
            }
            else{
                return input.trim();
            }
        }
    }

    public static Integer getValidPriority(String prompt){
        while(true){
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if(input.isEmpty()){
                return null;
            }

            try{
                int priority = Integer.parseInt(input);
                if (priority >= 1 && priority <= 3) {
                    return priority;
                } else {
                    System.out.println("Priority must be 1 OR 2 OR 3");
                }
            }
            catch (NumberFormatException e){
                System.out.println("Invalid input");
            }
        }
    }

    public static int getValidId(String prompt){
        System.out.print(prompt);
        int id = scanner.nextInt();
        scanner.nextLine();
        return id;
    }

    public static List<String> getValidTags(String prompt){
        System.out.print(prompt);
        String tags = scanner.nextLine();

        if (tags.isEmpty()){
            return new ArrayList<>();
        }

        return Arrays.asList(tags.split(" , "));
    }
}
