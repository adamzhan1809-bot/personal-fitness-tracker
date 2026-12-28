import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class FitnessApp {
    private String appName;
    private final List<User> users = new ArrayList<>();
    public FitnessApp() {
        this("Fitness App");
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
    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }
    public void addUser(User user) {
        users.add(user);
    }
    // Returns null if there are no users
    public User getMostActiveUser() {
        User best = null;
        for (User u : users) {
            if (best == null || u.getTotalCalories() > best.getTotalCalories()) {
                best = u;
            }
        }
        return best;
    }
    // Collects the workouts of all users into one data pool
    public WorkoutPool getAllWorkouts() {
        WorkoutPool pool = new WorkoutPool();
        for (User u : users) {
            for (WorkoutRoutine w : u.getWorkouts()) {
                pool.add(w);
            }
        }
        return pool;
    }
    public void printUsers() {
        System.out.println("=== " + appName + " ===");
        for (User u : users) {
            System.out.println(u);
            printList(u.getWorkouts());
        }
    }
    private static void printList(List<WorkoutRoutine> list) {
        if (list.isEmpty()) {
            System.out.println("  (nothing found)");
        }
        for (WorkoutRoutine w : list) {
            System.out.println("  - " + w);
        }
    }
    private static void printList(String title, List<WorkoutRoutine> list) {
        System.out.println("\n" + title);
        printList(list);
    }
    public static void main(String[] args) {
        // Polymorphism: different workouts are stored as WorkoutRoutine
        WorkoutRoutine run = new CardioWorkout("Running", 30, 10, 5.0);
        WorkoutRoutine run2 = new CardioWorkout("Running", 30, 10, 5.0);
        WorkoutRoutine bike = new CardioWorkout("Cycling", 50, 8, 18.5);
        WorkoutRoutine gym = new StrengthWorkout("Bench press", 45, 5, 10);
        WorkoutRoutine squats = new StrengthWorkout("Squats", 20, 4, 12);
        WorkoutRoutine yoga = new YogaWorkout("Morning yoga", 60, 1);

        User adam = new User("Adam", 19, 72.5);
        User aliya = new User("Aliya", 20, 55);
        User guest = new User();
        guest.setName("Timur");
        adam.addWorkout(run);
        adam.addWorkout(gym);
        aliya.addWorkout(yoga);
        aliya.addWorkout(bike);
        guest.addWorkout(run2);
        guest.addWorkout(squats);

        FitnessApp app = new FitnessApp("Personal Fitness Tracker");
        app.addUser(adam);
        app.addUser(aliya);
        app.addUser(guest);
        app.printUsers();
        System.out.println("Most active user: " + app.getMostActiveUser().getName());

        WorkoutPool pool = app.getAllWorkouts();
        System.out.println("\n" + pool);
        printList("Filter: only Cardio", pool.filterByType("Cardio"));
        printList("Filter: at least 250 kcal", pool.filterByMinCalories(250));
        printList("Search by name: \"run\"", pool.searchByName("run"));
        printList("Search by name: \"swim\"", pool.searchByName("swim"));
        printList("Sort by calories (most first)", pool.sortByCalories());
        printList("Sort by minutes (shortest first)", pool.sortByMinutes());
        printList("Sort by name", pool.sortByName());

        System.out.println("\nequals() and hashCode()");
        System.out.println("run == run2: " + (run == run2));
        System.out.println("run equals run2: " + run.equals(run2));
        System.out.println("same hashCode: " + (run.hashCode() == run2.hashCode()));
        System.out.println("run equals yoga: " + run.equals(yoga));
        Set<WorkoutRoutine> unique = new HashSet<>(pool.getAll());
        System.out.println("Workouts in pool: " + pool.getAll().size() + ", unique: " + unique.size());
    }
}
