public class Truck implements Vehicle {
    private String type;
    private int week;
    final double weeklyRate = 500;

    Truck() {

    }

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setWeek(int week) {
        this.week = week;
    }


    public String getType() {
        return type;
    }

    public int getWeek() {
        return week;
    }

    public double getWeeklyRate() {
        return weeklyRate;
    }

    @Override
    public double calculateRentalCost() {
        double mul = week * weeklyRate;
        return mul;
    }

    @Override
    public void displayDetails() {
        System.out.println("Vehicle: Truck");
        System.out.println("Type: " + type);
        System.out.println("Rental weeks: " + week);
        System.out.printf("Rental cost: " + calculateRentalCost());
    }

}


