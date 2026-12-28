import java.util.Objects;
public class YogaWorkout extends WorkoutRoutine {
    private int level;
    public YogaWorkout(String name, int minutes, int level) {
        super(name, minutes);
        setLevel(level);
    }
    public int getLevel() {
        return level;
    }
    public void setLevel(int level) {
        if (level < 1 || level > 3) {
            throw new IllegalArgumentException("Level must be from 1 to 3");
        }
        this.level = level;
    }
    // Simplified formula: a harder level burns more calories per minute
    @Override
    public int getCalories() {
        return getMinutes() * (2 + level);
    }
    @Override
    public String getType() {
        return "Yoga";
    }
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && level == ((YogaWorkout) o).level;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), level);
    }
    @Override
    public String toString() {
        return super.toString() + ", level " + level;
    }
}
