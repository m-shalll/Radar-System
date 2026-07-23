public class Fine_Checker implements IFine_Checker {
    private final Vehicle_Type vehicle_type;
    private final int max_speed;
    private final float speed_price;
    private final float belt_price;
    // we can add a boolean than changes to true if checker finds a fine that will be used in printing
    public Fine_Checker(Vehicle_Type vehicle_type, int max_speed, float speed_price, float belt_price) {
        this.vehicle_type = vehicle_type;
        this.max_speed = max_speed;
        this.speed_price = speed_price;
        this.belt_price = belt_price;
    }

    public Vehicle_Type getVehicle_type() {
        return vehicle_type;
    }

    @Override
    public Fine CheckSpeed(Radar radar) {
        if(radar.getType().equals(vehicle_type) && radar.getSpeed()>max_speed)
                return (new Fine(speed_price,"Speed of "+radar.getSpeed()+" exceeded max allowed "+max_speed+": "+speed_price )) ;

        return null;
    }

    @Override
    public Fine CheckBelt(Radar radar) {
        if(radar.getType().equals(vehicle_type) && !(radar.isSeatbelt()))
                return (new Fine(belt_price,"Seatbelt not fastened: "+belt_price));

        return null;
    }
}
