public class VehicleTest{
    public static void main(String[] args){

        //creating one vehicle of each type
        Vehicle vehicle = new Vehicle("GR-1234-24", 15, 20.00);
        Trotro trotro = new Trotro("GR-2345-24", 18, 10.00, "Madina - Circle");
        Taxi taxi = new Taxi("GR-3456-24", 4, true);
        IntercityBus intercityBus = new IntercityBus("GR-4567-24", 45, 50.00, "VIP Jetour");
        VipBus vipBus = new VipBus("GR-5678-24", 40, 60.00, "STC", true);

        //storing each vehicle in one array
        Vehicle[] vehicles = { vehicle, trotro, taxi, intercityBus, vipBus};


        //displaying vehicle details for each with a fare for a 20km trip
        for (Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println();
            System.out.println("Fare for 20km: GHS" + v.calculateFare(20));
            System.out.println();
        }


    }
}
