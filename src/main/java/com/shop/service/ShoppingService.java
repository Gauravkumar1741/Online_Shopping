package com.shop.service;

import com.shop.entity.*;
import com.shop.util.JPAUtil;

import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingService {

    public void addCustomer(String name, String email) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Customer c = new Customer();
        c.setName(name);
        c.setEmail(email);

        em.persist(c);
        em.getTransaction().commit();
        em.close();
    }

    public void addProduct(String name, double price) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Product p = new Product();
        p.setName(name);
        p.setPrice(price);

        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public void placeOrder(int customerId, Scanner sc) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Customer customer = em.find(Customer.class, customerId);

        if (customer == null) {
            System.out.println("Customer not found!");
            em.getTransaction().rollback();
            em.close();
            return;
        }

        System.out.print("How many products: ");
        int count = sc.nextInt();

        List<Product> productList = new ArrayList<>();
        double total = 0;

        for (int i = 0; i < count; i++) {

            System.out.print("Enter Product ID: ");
            int pid = sc.nextInt();

            Product product = em.find(Product.class, pid);

            if (product == null) {
                System.out.println("Product not found! Try again.");
                i--;
                continue;
            }

            productList.add(product);
            total += product.getPrice();
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setProducts(productList);
        order.setTotalAmount(total);

        em.persist(order);
        em.getTransaction().commit();
        em.close();

        System.out.println("Order placed successfully. Total: " + total);
    }

    public void viewOrderHistory(int customerId) {

        EntityManager em = JPAUtil.getEntityManager();

        List<Order> orders = em.createQuery(
                "from Order where customer.customerId = :id",
                Order.class)
            .setParameter("id", customerId)
            .getResultList();

        for (Order o : orders) {
            System.out.println("\nOrder ID: " + o.getOrderId());
            System.out.println("Total: " + o.getTotalAmount());

            for (Product p : o.getProducts()) {
                System.out.println(" - " + p.getName());
            }
        }

        em.close();
    }
}