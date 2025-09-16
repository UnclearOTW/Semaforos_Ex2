package controller;

import java.util.concurrent.Semaphore;

public class ThreadPrato extends Thread {
    private int id;
    private Semaphore semaforo;
    private double tempoTotal;

    public ThreadPrato(int id, Semaphore semaforo) {
        this.id = id;
        this.semaforo = semaforo;
        if (id % 2 == 1) {
            tempoTotal = Math.random() * (0.8 - 0.5) + 0.5;
        } else {
            tempoTotal = Math.random() * (1.2 - 0.6) + 0.6;
        }
    }

    @Override
    public void run() {
        System.out.printf("Prato %d cozimento %.3fs%n", id, tempoTotal);
        double elapsed = 0;
        while (elapsed < tempoTotal) {
            try { sleep(100); } catch (Exception e) { }
            elapsed += 0.1;
            double perc = Math.min(100, (elapsed / tempoTotal) * 100);
            System.out.printf("Prato %d %.1f%%%n", id, perc);
        }
        try {
            semaforo.acquire();
            System.out.printf("Prato %d entregando%n", id);
            sleep(500);
            System.out.printf("Prato %d entregue%n", id);
        } catch (Exception e) { }
        finally { semaforo.release(); }
    }
}
