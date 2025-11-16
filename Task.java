public class Task {
    private int id;
    private String description;
    private boolean completed;
    private String createdAt;

    public Task(int id, String description, String createdAt) {
        this.id = id;
        this.description = description;
        this.completed = false;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        String status = completed ? "[✓]" : "[ ]";
        return String.format("%s ID: %d | %s | Created: %s", 
                           status, id, description, createdAt);
    }
}


