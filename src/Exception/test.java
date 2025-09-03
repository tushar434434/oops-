package Exception;

interface Book {
    void schedule();
    void cancel();
}

abstract class Booking implements Book {
    int id;
    int price;

    Booking(int id, int price) {
        this.id = id;
        this.price = price;
    }

    public void schedule() {
        System.out.println("Cab/Train/Bus ID: " + id +
                " is scheduled for a ride for " + price +
                " rupees. At 10:00AM");
    }

    public void cancel() {
        int newPrice = price - 200;
        System.out.println("ID: " + id +
                " ride is canceled. Refund is " + newPrice + " rupees.");
    }
}

class cab extends Booking {
    cab(int id, int price) {
        super(id, price);
    }
}

class train extends Booking {
    train(int id, int price) {
        super(id, price);
    }
}

class bus extends Booking {
    bus(int id, int price) {
        super(id, price);
    }
}

class Quickride {
    public static void main(String[] args) {
        cab c = new cab(101, 500);
        train t = new train(202, 1200);
        bus b = new bus(300, 200);

        c.schedule();
        t.schedule();
        b.schedule();

        c.cancel();
        t.cancel();
        b.cancel();
    }
}
