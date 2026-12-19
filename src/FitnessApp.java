import java.util.ArrayList;
public class FitnessApp {
    private String appName;
    private ArrayList<User> users = new ArrayList<>();
    public FitnessApp() {
        appName = "Fitness App";
    }
    public FitnessApp(String appName) {
        this.appName = appName;
    }
    public String getAppName() {
        return appName;
    }
    public void setAppName(String appName) {
        this.appName = appName;
    }
    public ArrayList<User> getUsers() {
        return users;
    }
    public void addUser(User user) {
        users.add(user);
    }
    public User getMostActiveUser() {
        User best = users.get(0);
        for (User u : users) {
            if (u.getTotalCalories() > best.getTotalCalories()) {
                best = u;
            }
        }
        return best;
    }
    public void printUsers() {
        System.out.println("=== " + appName + " ===");
        for (User u : users) {
            System.out.println(u);
            for (WorkoutRoutine w : u.getWorkouts()) {
                System.out.println("  - " + w);
            }
        }
    }
    public static void main(String[] args) {
        WorkoutRoutine run = new WorkoutRoutine("Running", 30, 10);
        WorkoutRoutine gym = new WorkoutRoutine("Gym", 45, 6);
        WorkoutRoutine yoga = new WorkoutRoutine("Yoga", 60, 3);
        WorkoutRoutine run2 = new WorkoutRoutine("Running", 30, 10);
        User adam = new User("Adam", 19, 72.5);
        User aliya = new User("Aliya", 20, 55);
        User guest = new User();
        guest.setName("Timur");
        adam.addWorkout(run);
        adam.addWorkout(gym);
        aliya.addWorkout(yoga);
        guest.addWorkout(run2);
        FitnessApp app = new FitnessApp("Personal Fitness Tracker");
        app.addUser(adam);
        app.addUser(aliya);
        app.addUser(guest);
        app.printUsers();
        System.out.println();
        System.out.println("run equals run2: " + run.equals(run2));
        System.out.println("run equals yoga: " + run.equals(yoga));
        System.out.println("run == run2: " + (run == run2));
        System.out.println("Gym burns more than yoga: " + (gym.getCalories() > yoga.getCalories()));
        System.out.println("Adam is older than Aliya: " + (adam.getAge() > aliya.getAge()));
        System.out.println("Most active user: " + app.getMostActiveUser().getName());
    }
}
