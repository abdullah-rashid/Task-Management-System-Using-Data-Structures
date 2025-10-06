public class Task {
    String title;
    int dueDay;
    int dueMonth;
    int dueYear;
    boolean urgent;
    boolean completed = false;
    String category;

    public Task(String title, int dueDay, int dueMonth, int dueYear, boolean urgent, String category) {
        this.title = title;
        this.dueDay = dueDay;
        this.dueMonth = dueMonth;
        this.dueYear = dueYear;
        this.urgent = urgent;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Task: " + title + ", Due: " + dueDay + "/" + dueMonth + "/" + dueYear + ", Urgency: " +
                (urgent ? "Urgent" : "Normal") + ", Category: " + category + ", Completed: " +
                (completed ? "Yes" : "No");
    }

    public String getCategory() {
        return category;
    }
}
