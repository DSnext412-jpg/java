class Concept93 {
    public static void main(String[] args) throws InterruptedException {
        Thread daemon = new Thread(new Runnable() {
            @Override
            public void run() {
                int beats = 0;
                while (true) {
                    try {
                        Thread.sleep(100);
                        System.out.println("Daemon heartbeat " + (++beats));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }, "DaemonWorker");
        daemon.setDaemon(true);
        daemon.start();
        Thread.sleep(350);
        System.out.println("Is daemon: " + daemon.isDaemon());
        System.out.println("Main finished; JVM need not wait for the daemon thread");
    }
}
