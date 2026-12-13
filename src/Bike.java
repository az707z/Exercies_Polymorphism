public class Bike implements Vehicle {
    private String brand;
    private int hour;
    final double hourlyRate = 10;

    public Bike() {

    }

    Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public int getHour() {
        return hour;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculateRentalCost() {
        double mul = hour * hourlyRate;
        return mul;
    }


    @Override
    public void displayDetails() {
        System.out.println("Vehicle: Bike");
        System.out.println("Brand: " + brand);
        System.out.println("Rental hours: " + hour);
        System.out.printf("Rental cost: " + calculateRentalCost());

    }
}
