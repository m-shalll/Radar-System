import java.util.Date;

public class Radar {
    private final String plate_number;
    private final int speed;
    private final boolean seatbelt;
    private Date date;
    private Vehicle_Type type;

    public Radar(String plate_number, int speed, boolean seatbelt, Date date, Vehicle_Type type) {
        this.plate_number = plate_number;
        this.speed = speed;
        this.seatbelt = seatbelt;
        this.date = date;
        this.type = type;
    }

    public String getPlate_number() {
        return plate_number;
    }

    public int getSpeed() {
        return speed;
    }

    public Date getDate() {
        return date;
    }

    public boolean isSeatbelt() {
        return seatbelt;
    }

    public Vehicle_Type getType() {
        return type;
    }
}
