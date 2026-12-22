public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi=hasWifi;
    }

    @Override
    public double calculateFare(double km){
        double fare= super.calculateFare(km);
        fare = fare*1.5;
        return fare;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Has WIFI: " + (hasWifi ? "Yes" : "No");
    }
}
