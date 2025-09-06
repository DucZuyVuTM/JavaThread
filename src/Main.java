public class Main {
    private static final Object lock = new Object();
    private static boolean isPingTurn = true;

    public static void main(String[] args) {
        Thread pingThread = new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    while (!isPingTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            System.err.println("Ping thread interrupted");
                        }
                    }
                    System.out.print("PING ");
                    isPingTurn = false;
                    lock.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.err.println("Ping sleep interrupted");
                    }
                }
            }
        });

        Thread pongThread = new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    while (isPingTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            System.err.println("Pong thread interrupted");
                        }
                    }
                    System.out.print("PONG ");
                    isPingTurn = true;
                    lock.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.err.println("Pong sleep interrupted");
                    }
                }
            }
        });

        pingThread.start();
        pongThread.start();
    }
}