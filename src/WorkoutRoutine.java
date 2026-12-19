public class WorkoutRoutine {
    private String name;
    private int minutes;
    private int caloriesPerMinute;
    public WorkoutRoutine() {
        name = "No name";
        minutes = 0;
        caloriesPerMinute = 0;
    }
    public WorkoutRoutine(String name, int minutes, int caloriesPerMinute) {
        this.name = name;
        this.minutes = minutes;
        this.caloriesPerMinute = caloriesPerMinute;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getMinutes() {
        return minutes;
    }
    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }
    public void setCaloriesPerMinute(int caloriesPerMinute) {
        this.caloriesPerMinute = caloriesPerMinute;
    }
    public int getCalories() {
        return minutes * caloriesPerMinute;
    }
    public boolean equals(WorkoutRoutine other) {
        return name.equals(other.name) && minutes == other.minutes && caloriesPerMinute == other.caloriesPerMinute;
    }
    public String toString() {
        return name + " (" + minutes + " min, " + getCalories() + " kcal)";
    }
}
