import java.util.Objects;
public class CardioWorkout extends WorkoutRoutine {
    private int caloriesPerMinute;
    private double distanceKm;
    public CardioWorkout(String name, int minutes, int caloriesPerMinute, double distanceKm) {
        super(name, minutes);
        setCaloriesPerMinute(caloriesPerMinute);
        setDistanceKm(distanceKm);
    }
    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }
    public void setCaloriesPerMinute(int caloriesPerMinute) {
        if (caloriesPerMinute <= 0) {
            throw new IllegalArgumentException("Calories per minute must be positive");
        }
        this.caloriesPerMinute = caloriesPerMinute;
    }
    public double getDistanceKm() {
        return distanceKm;
    }
    public void setDistanceKm(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance must not be negative");
        }
        this.distanceKm = distanceKm;
    }
    @Override
    public int getCalories() {
        return getMinutes() * caloriesPerMinute;
    }
    @Override
    public String getType() {
        return "Cardio";
    }
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        CardioWorkout other = (CardioWorkout) o;
        return caloriesPerMinute == other.caloriesPerMinute
                && Double.compare(distanceKm, other.distanceKm) == 0;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), caloriesPerMinute, distanceKm);
    }
    @Override
    public String toString() {
        return super.toString() + ", " + distanceKm + " km";
    }
}
