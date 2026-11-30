package ObserverPattern.StockProblem;

import java.util.ArrayList;
import java.util.List;

/*
Problem: Stock Price Notification System
Design a stock notification system.

A stock exchange updates the price of a stock. Multiple investors subscribe to that stock and should be notified whenever its price changes.
Requirements
1. Create an Observer interface.
2. Create an Investor class implementing Observer.
3. Create a Stock class that acts as the Subject.
4. Stock should maintain a list of investors.
5. Implement subscribe() to add investors.
6. Implement unsubscribe() to remove investors.
7. Implement updatePrice() to change the stock price.
8. Whenever the price changes, notify all subscribed investors.
9. Each investor should receive the stock name and its latest price.

Example Output:
Investor Kasyap subscribed to TCS
Investor Rahul subscribed to TCS
Investor Priya subscribed to TCS

TCS price updated to ₹3500

Kasyap received update: TCS = ₹3500
Rahul received update: TCS = ₹3500
Priya received update: TCS = ₹3500

Rahul unsubscribed

TCS price updated to ₹3550

Kasyap received update: TCS = ₹3550
Priya received update: TCS = ₹3550
 */


interface Observer{
    public void updatePrice(String Cname,int amount);
}

class Investor implements Observer{
    private String name;

    public  Investor(String name){
        this.name=name;
    }
     // Called by Stock whenever the price changes
    @Override 
    public  void updatePrice(String companyName, int price){
        System.out.println("Investor " + name + " received update: " + companyName + " =$ " + price);
    }
}

//Subject
class Stock {
    private List<Observer> investors=new ArrayList<>();

    public  void subscribe(Observer observer){
        investors.add(observer);
    }

    public  void unsubscribe(Observer observer){
        investors.remove(observer);
    }

    public void updatePrice(String companyName,int price){
        System.out.println("\n" + companyName + " price updated to ₹" + price);

        for(Observer observer: investors){
            observer.updatePrice(companyName,price);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Stock stock=new Stock();

        Investor I1=new Investor("Kasyap");
        Investor I2=new Investor("Karun");
        Investor I3=new Investor("Kavya");


        stock.subscribe(I1);
        stock.subscribe(I2);
        stock.subscribe(I3);

        stock.updatePrice("TCS", 3500);

        // Karun unsubscribes
        stock.unsubscribe(I2);

        // New price update
        stock.updatePrice("TCS", 3550);

    }
    
}
