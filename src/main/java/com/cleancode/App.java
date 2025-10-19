package com.cleancode;

import com.cleancode.chapter2.Minesweeper;

public class App {

    public static void main(String[] args) {
        new Minesweeper().getFlaggedCells2().forEach(System.out::println);
    }
}