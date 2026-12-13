public class Car implements Vehicle {
    final double dailyRate = 50;
    private String model;
    private int day;

    Car() {

    }

    public Car(String model, int day) {
        this.model = model;
        this.day = day;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getModel() {
        return model;
    }

    public int getDay() {
        return day;
    }

    @Override
    public double calculateRentalCost() {
        double mul = day * dailyRate;
        return mul;
    }

    @Override
    public void displayDetails() {
        System.out.println("Vehicle: Car");
        System.out.println("Model: " + model);
        System.out.println("Rental days: " + day);
        System.out.printf("Rental cost:" + calculateRentalCost());
    }
}
