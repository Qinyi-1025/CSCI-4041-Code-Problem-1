import java.time.LocalTime;

public class Booking {
    private final String groupName;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public Booking(String groupName, LocalTime startTime, LocalTime endTime) {
        this.groupName = groupName;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getGroupName(){
        return groupName;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    @Override
    public String toString() {
        return groupName + " | " + startTime + " - " + endTime;
    }
}