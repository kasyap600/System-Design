package ObserverPattern;

// Subscriber classes
class Kasyap {
    public void receiveNotification(String video) {
        System.out.println("Kasyap received: " + video);
    }
}

class Rahul {
    public void receiveNotification(String video) {
        System.out.println("Rahul received: " + video);
    }
}

class Priya {
    public void receiveNotification(String video) {
        System.out.println("Priya received: " + video);
    }
}


// YouTube Channel
class YouTubeChannel {

    public void uploadVideo(String video) {

        // Channel directly knows every subscriber
        Kasyap kasyap = new Kasyap();
        Rahul rahul = new Rahul();
        Priya priya = new Priya();

        // Manually notify each subscriber
        kasyap.receiveNotification(video);
        rahul.receiveNotification(video);
        priya.receiveNotification(video);
    }
}

public class withoutObserver {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel();
        channel.uploadVideo("Observer Pattern Explained");
    }
}



/*
What's wrong with this approach?
Imagine we now have 1,000 subscribers.

Our channel would need to know about and notify every subscriber individually.

Problems:
- Tightly coupled: The channel knows specific subscriber classes.
- Hard to maintain: Adding a new subscriber type requires changing channel code.
- No flexibility: Subscribers cannot easily subscribe or unsubscribe.
- Violates Open/Closed Principle: We keep modifying the channel whenever subscribers change.
The channel should not care who the subscribers are. It should just notify whoever subscribed.

That's exactly what Observer Pattern solves.
 */