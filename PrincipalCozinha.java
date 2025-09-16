package view;

import java.util.concurrent.Semaphore;
import controller.ThreadPrato;

public class PrincipalCozinha {
    public static void main(String[] args) {
        Semaphore s = new Semaphore(1);
        for (int i = 1; i <= 5; i++) {
            new ThreadPrato(i, s).start();
        }
    }
}
