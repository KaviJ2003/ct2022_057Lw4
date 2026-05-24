package Q4;

public class Main {
    public static void main(String[] args) {

        Bicycle myBike = new Bicycle("Kamal", "0771234567");


        System.out.println("Bicycle Owner: " + myBike.getOwnerName());
        System.out.println("Contact Number: " + myBike.getPhoneNo());


        myBike.setOwnerName("Kamal Perera");
        System.out.println("Updated Owner: " + myBike.getOwnerName());
    }
}