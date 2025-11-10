package homework4;

public class DeadLockExample {
    // Объекты для синхронизации
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        // Поток 1 пытается захватить lock1, затем lock2
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Поток 1: захватил lock1");
                try  {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (lock2) {
                    System.out.println("Поток 1: захватил lock2");
                }
            }
        });

        // Поток 2 пытается захватить lock2, затем lock1
        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Поток 2: захватил lock2");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (lock1) {
                    System.out.println("Поток 2: захватил lock1");
                }
            }
        });

        // Запуск потоков - приведет к DeadLock
        thread1.start();
        thread2.start();

        // Даем потокам время для выполнения
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Проверяем состояние потоков (BLOCKED)
        System.out.println("Состояние потока 1: " + thread1.getState());
        System.out.println("Состояние потока 2: " + thread2.getState());
    }
}
