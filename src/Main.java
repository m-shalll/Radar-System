import java.util.ArrayList;
import java.util.Date;

public class Main {
    public static void main(String[] args){
        Radar radar = new Radar(
                "ABC1234",
                60,
                true,
                new Date(),
                Vehicle_Type.Private
        );
        Fine_Checker private_checker = new Fine_Checker(Vehicle_Type.Private, 80, 300.0f, 100.0f);
        Fine_Checker truck_checker = new Fine_Checker(Vehicle_Type.Truck, 60, 300.0f, 100.0f);
        ArrayList<Fine> fines=new ArrayList<>();
        ArrayList<Fine_Checker> checkers=new ArrayList<>();
        checkers.add(private_checker);
        checkers.add(truck_checker);
        Fine fine_belt;
        Fine fine_speed;
        float total_fines=0;
        for(Fine_Checker checker:checkers){
            if(checker.getVehicle_type().equals(radar.getType())){
                fine_belt=checker.CheckBelt(radar);
                fine_speed=checker.CheckSpeed(radar);

                if(fine_speed!=null){
                    fines.add(fine_speed);
                    total_fines+=fine_speed.price;

                }

                if(fine_belt!=null){
                    fines.add(fine_belt);
                    total_fines+=fine_belt.price;
                }
                break;
            }
        }
        System.out.println("Traffic for car "+radar.getPlate_number());
        System.out.println("Total amount: "+total_fines);
        if(total_fines!=0){
            for(Fine fine: fines){
                System.out.println(fine.message);
            }
        }
    }
}
