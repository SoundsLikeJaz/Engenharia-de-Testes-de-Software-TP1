package br.com.infnet.io;

import java.util.Scanner;

public class ConsoleIO implements IO {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public String lerLinha() {
        return scanner.nextLine();
    }

    @Override
    public void escrever(String msg) {
        System.out.println(msg);
    }
}

