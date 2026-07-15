public class UserStory {

    private String id;
    private String description;
    private MoscowPriority priority;

    public UserStory(String id, String description, MoscowPriority priority) {
        this.id = id;
        this.description = description;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public MoscowPriority getPriority() {
        return priority;
    }

    public void displayStory() {
        System.out.println(
            id + " - " + description +
            " [" + priority + "]"
        );
    }
}