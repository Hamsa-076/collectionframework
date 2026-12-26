class Order implements Runnable {
    int orderId;
    String foodName;
    Order(int orderId, String foodName) {
        this.orderId = orderId;
        this.foodName = foodName;
    }
    public void run() {
        try {
            System.out.println("Order " + orderId + " (" + foodName + "): Order accepted");
            Thread.sleep(1000);
            System.out.println("Order " + orderId + " (" + foodName + "): Preparing food");
            Thread.sleep(2000);
            System.out.println("Order " + orderId + " (" + foodName + "): Packing food");
            Thread.sleep(3000);
            System.out.println("Order " + orderId + " (" + foodName + "): Ready for delivery");
        } catch (InterruptedException e) {
            System.out.println("Order " + orderId + ": Process interrupted");
        }
    }
}
public class foodordering {
    public static void main(String[] args) {
        Order o1 = new Order(701, "Pizza");
        Order o2 = new Order(702, "Burger");
        Order o3 = new Order(703, "Biryani");
        Thread t1 = new Thread(o1);
        Thread t2 = new Thread(o2);
        Thread t3 = new Thread(o3);
        t1.start();
        t2.start();
        t3.start();
    }
}