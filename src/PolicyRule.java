public class PolicyRule {

    public static boolean validate(UserStory story) {

        if (story.getId() == null || story.getId().isEmpty()) {
            return false;
        }

        if (story.getDescription() == null || story.getDescription().isEmpty()) {
            return false;
        }

        if (story.getPriority() == null) {
            return false;
        }

        return true;
    }
}