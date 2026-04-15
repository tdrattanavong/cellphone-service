import java.util.Scanner;

public class CellPhone_Application {
    static void main(String[] args) {

        CellPhone phone = new CellPhone();

        Scanner tm = new Scanner(System.in);
        System.out.print("Please enter your serial number: ");
        phone.setSerialNumber(tm.nextInt());

        System.out.print("Please enter your model of phone: ");
        phone.setModel(tm.nextLine());


        System.out.print("Please enter your carrier: ");
        phone.setCarrier(tm.nextLine());

        System.out.print("Please enter your phone number: ");
        phone.setPhoneNumber(tm.nextLine());

        System.out.print("Please enter the owner of the phone: ");
        phone.setOwner(tm.nextLine());

        System.out.println();

        System.out.println("Serial number: " + phone.getSerialNumber());

        System.out.println("Phone Model: " + phone.getModel());

        System.out.println("Carrier: " + phone.getCarrier());

        System.out.println("Phone number: " + phone.getPhoneNumber());

        System.out.println("Owner: " + phone.getOwner());



    }
}
