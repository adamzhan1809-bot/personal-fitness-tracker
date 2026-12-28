import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
// Data pool: stores workouts of any type. Filtering and sorting return new lists,
// so the pool itself is never changed by them.
public class WorkoutPool {
    private final List<WorkoutRoutine> workouts = new ArrayList<>();
    public void add(WorkoutRoutine workout) {
        if (workout == null) {
            throw new IllegalArgumentException("Workout must not be null");
        }
        workouts.add(workout);
    }
    public List<WorkoutRoutine> getAll() {
        return Collections.unmodifiableList(workouts);
    }
    public int getTotalCalories() {
        int total = 0;
        for (WorkoutRoutine w : workouts) {
            total += w.getCalories();
        }
        return total;
    }
    // --- Filtering ---
    public List<WorkoutRoutine> filterByType(String type) {
        List<WorkoutRoutine> result = new ArrayList<>();
        for (WorkoutRoutine w : workouts) {
            if (w.getType().equalsIgnoreCase(type)) {
                result.add(w);
            }
        }
        return result;
    }
    public List<WorkoutRoutine> filterByMinCalories(int minCalories) {
        List<WorkoutRoutine> result = new ArrayList<>();
        for (WorkoutRoutine w : workouts) {
            if (w.getCalories() >= minCalories) {
                result.add(w);
            }
        }
        return result;
    }
    // --- Searching ---
    public List<WorkoutRoutine> searchByName(String text) {
        List<WorkoutRoutine> result = new ArrayList<>();
        for (WorkoutRoutine w : workouts) {
            if (w.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(w);
            }
        }
        return result;
    }
    // Uses the overridden equals()
    public boolean contains(WorkoutRoutine workout) {
        return workouts.contains(workout);
    }
    // --- Sorting ---
    public List<WorkoutRoutine> sortByCalories() {
        return sort(Comparator.comparingInt(WorkoutRoutine::getCalories).reversed());
    }
    public List<WorkoutRoutine> sortByMinutes() {
        return sort(Comparator.comparingInt(WorkoutRoutine::getMinutes));
    }
    public List<WorkoutRoutine> sortByName() {
        return sort(Comparator.comparing(WorkoutRoutine::getName, String.CASE_INSENSITIVE_ORDER));
    }
    private List<WorkoutRoutine> sort(Comparator<WorkoutRoutine> comparator) {
        List<WorkoutRoutine> sorted = new ArrayList<>(workouts);
        sorted.sort(comparator);
        return sorted;
    }
    @Override
    public String toString() {
        return "WorkoutPool: " + workouts.size() + " workouts, " + getTotalCalories() + " kcal";
    }
}
