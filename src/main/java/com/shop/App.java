package com.shop;

import com.shop.service.ShoppingService;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        ShoppingService service = new ShoppingService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Add Customer");
            System.out.println("2.Add Product");
            System.out.println("3.Place Order");
            System.out.println("4.View Order History");
            System.out.println("5.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    service.addCustomer(name, email);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Product Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    service.addProduct(pname, price);
                    break;

                case 3:
                    System.out.print("Customer ID: ");
                    service.placeOrder(sc.nextInt(), sc);
                    break;

                case 4:
                    System.out.print("Customer ID: ");
                    service.viewOrderHistory(sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}