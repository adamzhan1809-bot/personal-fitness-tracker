import java.util.Objects;
// Abstraction: a general workout. Each kind of workout counts calories in its own way.
public abstract class WorkoutRoutine {
    private String name;
    private int minutes;
    public WorkoutRoutine(String name, int minutes) {
        setName(name);
        setMinutes(minutes);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Workout name must not be empty");
        }
        this.name = name;
    }
    public int getMinutes() {
        return minutes;
    }
    public void setMinutes(int minutes) {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Minutes must be positive");
        }
        this.minutes = minutes;
    }
    public abstract int getCalories();
    public abstract String getType();
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WorkoutRoutine other = (WorkoutRoutine) o;
        return minutes == other.minutes && name.equals(other.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, minutes);
    }
    @Override
    public String toString() {
        return getType() + ": " + name + " (" + minutes + " min, " + getCalories() + " kcal)";
    }
}
