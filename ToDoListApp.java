import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ToDoListApp {
    private static List<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;
    private static final String FILE_NAME = "tasks.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        System.out.println("=== To-Do List App ===");
        loadTasks();
        
        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task Complete");
            System.out.println("6. View Completed Tasks");
            System.out.println("7. View Pending Tasks");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewAllTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    markComplete();
                    break;
                case 6:
                    viewCompletedTasks();
                    break;
                case 7:
                    viewPendingTasks();
                    break;
                case 8:
                    saveTasks();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private static void addTask() {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();
        String createdAt = LocalDateTime.now().format(formatter);
        
        Task task = new Task(nextId++, description, createdAt);
        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    private static void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        System.out.println("\n=== All Tasks ===");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void updateTask() {
        System.out.print("Enter task ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found!");
            return;
        }
        
        System.out.print("Enter new description: ");
        String description = scanner.nextLine();
        task.setDescription(description);
        System.out.println("Task updated successfully!");
    }

    private static void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        int id = scanner.nextInt();
        
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found!");
            return;
        }
        
        tasks.remove(task);
        System.out.println("Task deleted successfully!");
    }

    private static void markComplete() {
        System.out.print("Enter task ID to mark complete: ");
        int id = scanner.nextInt();
        
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found!");
            return;
        }
        
        task.setCompleted(true);
        System.out.println("Task marked as complete!");
    }

    private static void viewCompletedTasks() {
        List<Task> completed = tasks.stream()
            .filter(Task::isCompleted)
            .collect(Collectors.toList());
        
        if (completed.isEmpty()) {
            System.out.println("No completed tasks!");
            return;
        }
        
        System.out.println("\n=== Completed Tasks ===");
        completed.forEach(System.out::println);
    }

    private static void viewPendingTasks() {
        List<Task> pending = tasks.stream()
            .filter(t -> !t.isCompleted())
            .collect(Collectors.toList());
        
        if (pending.isEmpty()) {
            System.out.println("No pending tasks!");
            return;
        }
        
        System.out.println("\n=== Pending Tasks ===");
        pending.forEach(System.out::println);
    }

    private static Task findTaskById(int id) {
        return tasks.stream()
            .filter(t -> t.getId() == id)
            .findFirst()
            .orElse(null);
    }

    private static void saveTasks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.println(task.getId() + "|" + 
                             task.getDescription() + "|" + 
                             task.isCompleted() + "|" + 
                             task.getCreatedAt());
            }
            System.out.println("Tasks saved to file!");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    private static void loadTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String description = parts[1];
                    boolean completed = Boolean.parseBoolean(parts[2]);
                    String createdAt = parts[3];
                    
                    Task task = new Task(id, description, createdAt);
                    task.setCompleted(completed);
                    tasks.add(task);
                    
                    if (id >= nextId) {
                        nextId = id + 1;
                    }
                }
            }
            System.out.println("Tasks loaded from file!");
        } catch (FileNotFoundException e) {
            System.out.println("No saved tasks found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}


