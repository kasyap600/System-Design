package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

// Observer Interface
interface Observer{
    void update(String videoTitle);
}

// Concrete Observer
class Subscriber implements Observer{
    private String name;
    public Subscriber(String name){
        this.name=name;
    }
    // Defines how this subscriber reacts to an update
    @Override 
    public void update(String videoTitle){
        System.out.println(name + "received notification of " + videoTitle);
    }
}



// Create channel
class YoutubeChannel implements Observer{
    private  List<Observer> subscribers=new ArrayList<>();
   
    public  void subscribe(Observer observer){
        subscribers.add(observer);
    }

    public  void unsubscribe(Observer observer){
        subscribers.remove(observer);
    }

    // Notify all registered observers
    private  void notifySubscribers(String videoTitle){
        for(Observer observer:subscribers){
            observer.update(videoTitle);
        }
    }

    // Channel uploads a video
    @Override 
    public void update(String videoTitle){
        System.out.println("\n new video uploaded: " +videoTitle);
        // Notify all subscribers about the new video
        notifySubscribers(videoTitle);
    }
    
}

class withObserver{
    public static void main(String[] args){
        YoutubeChannel channel=new YoutubeChannel();

        Subscriber s1=new Subscriber("Kasyap");
        Subscriber s2=new Subscriber("Rahul");
        Subscriber s3=new Subscriber("Karun");

        channel.subscribe(s1);
        channel.subscribe(s2);
        channel.subscribe(s3);

        // Channel uploads a video
        channel.update("Observer Pattern Explained");

        // Rahul unsubscribes
        channel.unsubscribe(s2);

        // Channel uploads a video
        channel.update("Factory Pattern Explained");
    }
}


/*
Difference between the two approaches

Without Observer	                                With Observer
Channel knows specific subscribers	            Channel knows only the Observer interface
Manually calls each subscriber	                Loops through registered observers
Difficult to add subscribers	                Easily add new subscribers
No proper subscribe/unsubscribe mechanism	    Supports subscribe/unsubscribe
Tightly coupled	                                Loosely coupled


Observer Pattern: When one object changes or produces an event, it automatically notifies all objects that are subscribed to it.
 */