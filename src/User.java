import java.util.ArrayList;
public class User {
    private String name;
    private int age;
    private double weight;
    private ArrayList<WorkoutRoutine> workouts = new ArrayList<>();
    public User() {
        name = "Guest";
        age = 18;
        weight = 70;
    }
    public User(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
    public ArrayList<WorkoutRoutine> getWorkouts() {
        return workouts;
    }
    public void addWorkout(WorkoutRoutine workout) {
        workouts.add(workout);
    }
    public int getTotalCalories() {
        int total = 0;
        for (WorkoutRoutine w : workouts) {
            total += w.getCalories();
        }
        return total;
    }
    public String toString() {
        return name + ", " + age + " years, " + weight + " kg, burned " + getTotalCalories() + " kcal";
    }
}
