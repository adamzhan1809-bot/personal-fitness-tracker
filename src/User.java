import java.util.List;
import java.util.Objects;
public class User {
    private String name;
    private int age;
    private double weight;
    private final WorkoutPool workouts = new WorkoutPool();
    public User() {
        this("Guest", 18, 70);
    }
    public User(String name, int age, double weight) {
        setName(name);
        setAge(age);
        setWeight(weight);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name must not be empty");
        }
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.age = age;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        this.weight = weight;
    }
    public List<WorkoutRoutine> getWorkouts() {
        return workouts.getAll();
    }
    public void addWorkout(WorkoutRoutine workout) {
        workouts.add(workout);
    }
    public int getTotalCalories() {
        return workouts.getTotalCalories();
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        User other = (User) o;
        return age == other.age && Double.compare(weight, other.weight) == 0 && name.equals(other.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, age, weight);
    }
    @Override
    public String toString() {
        return name + ", " + age + " years, " + weight + " kg, burned " + getTotalCalories() + " kcal";
    }
}
