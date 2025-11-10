package homework4;

public class LiveLockExample {

    static class Resource {
        private Worker owner;

        public Resource(Worker owner) {
            this.owner = owner;
        }

        public Worker getOwner() {
            return owner;
        }

        public void setOwner(Worker owner) {
            this.owner = owner;
        }
    }

    static class Worker {
        private final String name;
        private final boolean active;

        public Worker(String name, boolean active) {
            this.name = name;
            this.active = active;
        }

        public void work(Resource shared, Worker otherWorker) {
            while (active) {
                // Если ресурс принадлежит текущему работнику, уступаем его другому
                if (shared.getOwner() == this) {
                    System.out.println(name + ": уступаю ресурс " + otherWorker.name);
                    shared.setOwner(otherWorker);
                    continue;
                }

                // Ждём, пока ресурс освободится
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ex) {
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        final Worker worker1 = new Worker("Worker 1", true);
        final Worker worker2 = new Worker("Worker 2", true);
        final Resource sharedResource = new Resource(worker1);

        new Thread(() -> worker1.work(sharedResource, worker2)).start();
        new Thread(() -> worker2.work(sharedResource, worker1)).start();
    }
}
