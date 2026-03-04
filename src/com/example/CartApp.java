package com.example;

import java.util.*;

public class CartApp {

    static class Item {
        String name; 
        double price; 
        int qty;
        
        Item(String n, double p, int q){ 
        	name=n;
        	price=p; 
        	qty=q; }
        public String toString(){ return name+" | "+price+" x "+qty+" = "+(price*qty); }
    }

    static ArrayList<Item> cart = new ArrayList<>();
    static HashMap<String, Integer> qtyMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
        	System.out.println("\n====PRODUCT DETAILS=====");
            System.out.println("\n1.Add \n2.Update  \n3.Show  \n4.Total  \n5.Remove \n6.Exit");
            int c = sc.nextInt(); sc.nextLine();

            if (c == 1) {  
                System.out.print("Product: ");
                String p = sc.nextLine();
                System.out.print("Price: "); 
                double pr = sc.nextDouble();
                System.out.print("Qty: ");
                int q = sc.nextInt(); 
                sc.nextLine();

                qtyMap.put(p, qtyMap.getOrDefault(p, 0)+q);

                boolean found=false;
                for (Item i : cart) {
                    if (i.name.equalsIgnoreCase(p)) {
                        i.qty = qtyMap.get(p);
                        found=true; break;
                    }
                }
                if (!found) cart.add(new Item(p, pr, q));
                System.out.println("Added ✔");
            }

            else if (c == 2) {
                System.out.print("Product: "); String p = sc.nextLine();
                if (!qtyMap.containsKey(p)) { System.out.println("Not found"); continue; }
                System.out.print("New Qty: "); int q = sc.nextInt(); sc.nextLine();
                qtyMap.put(p, q);
                cart.forEach(i -> { if (i.name.equalsIgnoreCase(p)) i.qty=q; });
                System.out.println("Updated ✔");
            }

            else if (c == 3) cart.forEach(System.out::println);

            else if (c == 4) {
                double total = 0;
                for (Item i : cart) total += i.price * i.qty;
                System.out.println("Total = " + total);
            }

            else if (c == 5) {
                System.out.print("Product: "); String p = sc.nextLine();
                qtyMap.remove(p);
                cart.removeIf(i -> i.name.equalsIgnoreCase(p));
                System.out.println("Removed ✔");
            }

            else if (c == 6) break;
        }
    }
}
