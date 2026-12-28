import java.util.Objects;
public class StrengthWorkout extends WorkoutRoutine {
    private static final int CALORIES_PER_MINUTE = 4;
    private static final int CALORIES_PER_SET = 5;
    private int sets;
    private int reps;
    public StrengthWorkout(String name, int minutes, int sets, int reps) {
        super(name, minutes);
        setSets(sets);
        setReps(reps);
    }
    public int getSets() {
        return sets;
    }
    public void setSets(int sets) {
        if (sets <= 0) {
            throw new IllegalArgumentException("Sets must be positive");
        }
        this.sets = sets;
    }
    public int getReps() {
        return reps;
    }
    public void setReps(int reps) {
        if (reps <= 0) {
            throw new IllegalArgumentException("Reps must be positive");
        }
        this.reps = reps;
    }
    // Simplified formula: time + number of sets
    @Override
    public int getCalories() {
        return getMinutes() * CALORIES_PER_MINUTE + sets * CALORIES_PER_SET;
    }
    @Override
    public String getType() {
        return "Strength";
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        StrengthWorkout other = (StrengthWorkout) o;
        return sets == other.sets && reps == other.reps;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sets, reps);
    }
    @Override
    public String toString() {
        return super.toString() + ", " + sets + "x" + reps;
    }
}
