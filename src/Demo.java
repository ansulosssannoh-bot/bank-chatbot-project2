import java.util.ArrayList;
import java.util.Comparator;

public class Demo {

    public static void main(String[] args) {

        ArrayList<UserStory> backlog = new ArrayList<>();

        backlog.add(new UserStory(
                "US-001",
                "Create a bank account",
                MoscowPriority.MUST_HAVE
        ));

        backlog.add(new UserStory(
                "US-002",
                "Secure user login",
                MoscowPriority.MUST_HAVE
        ));

        backlog.add(new UserStory(
                "US-003",
                "Chat with bank chatbot",
                MoscowPriority.MUST_HAVE
        ));

        backlog.add(new UserStory(
                "US-004",
                "View account types",
                MoscowPriority.SHOULD_HAVE
        ));

        backlog.add(new UserStory(
                "US-005",
                "Contact customer support",
                MoscowPriority.COULD_HAVE
        ));


        System.out.println("BANK CHATBOT PRIORITISED BACKLOG");
        System.out.println("--------------------------------");


        backlog.sort(
            Comparator.comparing(UserStory::getPriority)
        );


        for(UserStory story : backlog) {
            story.displayStory();
        }


        System.out.println();
        System.out.println("ACCEPTANCE CHECKS");
        System.out.println("-----------------");


        for(UserStory story : backlog) {

            if(PolicyRule.validate(story)) {
                System.out.println(
                    story.getId() + " : PASS"
                );
            }
            else {
                System.out.println(
                    story.getId() + " : FAIL"
                );
            }
        }
    }
}