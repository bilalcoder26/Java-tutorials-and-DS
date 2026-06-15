package concepts.InterviewQuestion.codingQuestion.DesignPattern.proxyPattern;

public class UserServiceImpl implements UserService {

    @Override
    public void saveUser() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("User Saved");
    }

    @Override
    public void deleteUser() {
        System.out.println("User Deleted");
    }
}
