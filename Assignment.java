public class Assignment {
    private String title;
    private String courseName;
    private String dueDate;
    public Assignment(String title, String courseName, String dueDate) {
        this.title = title;
        this.courseName = courseName;
        this.dueDate = dueDate;
    }
    public String getTitle() {
        return title;
    }
    public String getCourseName() {
        return courseName;
    }
    public String getDueDate() {
        return dueDate;
    }
    public String toString() {
        return "Assignment Title: " + title + ", Course: " + courseName + ", Due Date: " + dueDate;
    }
}
