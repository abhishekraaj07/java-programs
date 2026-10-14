// 17. Multithreading - Do kaam ek sath chalana (Concurrency)
public class P17_Multithreading {
    public static void main(String[] args) {
        MyTask t1 = new MyTask();
        t1.start(); // Start background thread

        System.out.println("Main Thread running on: " + Thread.currentThread().getName());
    }
}

class MyTask extends Thread {
    public void run() {
        System.out.println("Background Task running on: " + Thread.currentThread().getName());
    }
}
