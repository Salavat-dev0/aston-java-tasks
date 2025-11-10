package homework4;

public class SequentialPrint {

    private static final Object lock = new Object();
    private static volatile boolean printOne = true;

    public static void main(String[] args) {
        Thread threadPrint1 = new Thread(() -> {
           while (true) {
               synchronized (lock) {
                   while (!printOne) {
                       try {
                           lock.wait();
                       } catch (InterruptedException e) {
                           Thread.currentThread().interrupt();
                       }
                   }

                   System.out.print("1 ");
                   printOne = false;
                   lock.notifyAll();
               }
           }
        });

        Thread threadPrint2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (printOne) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }

                    System.out.print("2 ");
                    printOne = true;
                    lock.notifyAll();
                }
            }
        });

        threadPrint1.start();
        threadPrint2.start();
    }
}
