package com.pluralsight;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        StringBuilder addressBuilder = new StringBuilder();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please provide the following information: ");
        System.out.print("Full name: ");
        String name = scanner.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = scanner.nextLine();
        System.out.print("Billing City: ");
        String billingCity = scanner.nextLine();
        System.out.print("Billing State: ");
        String billingState = scanner.nextLine();
        System.out.print("Billing Zip: ");
        String billingZip = scanner.nextLine();

        System.out.print("\nShipping Street: ");
        String shippingStreet = scanner.nextLine();
        System.out.print("Shipping City: ");
        String shippingCity = scanner.nextLine();
        System.out.print("Shipping State: ");
        String shippingState = scanner.nextLine();
        System.out.print("Shipping Zip: ");
        String shippingZip = scanner.nextLine();

        addressBuilder.append("\n").append(name).append("\n").append("\n")
                .append("Billing Address:").append("\n")
                .append(billingStreet).append("\n")
                .append(billingCity + ", " + billingState + " " + billingZip).append("\n").append("\n")
                .append("Shipping Address:").append("\n")
                .append(shippingStreet).append("\n")
                .append(shippingCity + ", " + shippingState + " " + shippingZip);

        System.out.println(addressBuilder);
    }
}
