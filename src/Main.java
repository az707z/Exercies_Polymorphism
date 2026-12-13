void main() {
    Scanner input = new Scanner(System.in);
    List<Vehicle> rentedVehicles = new ArrayList<>();
    int choice = 0;

    while (choice != 5) {

        System.out.println("Choos from the list: ");
        System.out.println("1. Rent a Car");
        System.out.println("2. Rent a Bike");
        System.out.println("3. Rent a Truck");
        System.out.println("4. View Rented Vehicles");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
        choice = input.nextInt();
        input.nextLine();

        Vehicle vehicle;

        if (choice == 1) {

            Car car = new Car();

            System.out.print("Enter Car Model: ");
            car.setModel(input.nextLine());

            System.out.print("Enter Rental Days: ");
            car.setDay(input.nextInt());

            vehicle = car;

        } else if (choice == 2) {

            Bike bike = new Bike();

            System.out.print("Enter Bike Brand: ");
            bike.setBrand(input.nextLine());

            System.out.print("Enter Rental Hours: ");
            bike.setHour(input.nextInt());

            vehicle = bike;

        } else if (choice == 3) {

            Truck truck = new Truck();

            System.out.print("Enter Truck Type: ");
            truck.setType(input.nextLine());

            System.out.print("Enter Rental Weeks: ");
            truck.setWeek(input.nextInt());

            vehicle = truck;

        } else if (choice == 4) {

            for (Vehicle v : rentedVehicles) {
                v.displayDetails();
                System.out.println(" $");
            }

            continue;

        } else {
            continue;
        }

        rentedVehicles.add(vehicle);

        System.out.println("\nRental Details:");
        vehicle.displayDetails();
        System.out.println(" $");
    }
}