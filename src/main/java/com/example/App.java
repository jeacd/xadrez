package com.example;

import java.util.Scanner;

import com.example.Game.Game;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do jogador das peças brancas: ");
        String whiteName = scanner.nextLine();

        System.out.print("Digite o nome do jogador das peças pretas: ");
        String blackName = scanner.nextLine();
        System.out.println();


        Game game = new Game(whiteName, blackName);
        game.play();
        scanner.close();
    }
}
