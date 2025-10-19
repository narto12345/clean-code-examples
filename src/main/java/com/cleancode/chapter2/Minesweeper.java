package com.cleancode.chapter2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//  Usar nombres que revelen las intenciones
public class Minesweeper {

    List<int[]> theList = Arrays.asList(
            new int[] { 4, 5, 6 },
            new int[] { 1, 2, 3 },
            new int[] { 4, 7, 8 },
            new int[] { 9, 0, 4 });

    List<int[]> gameBoard1 = Arrays.asList(
            new int[] { 4, 5, 6 },
            new int[] { 1, 2, 3 },
            new int[] { 4, 7, 8 },
            new int[] { 9, 0, 4 });

    List<Cell> gameBoard2 = Arrays.asList(
            new Cell(1, 0, 0),
            new Cell(3, 0, 1),
            new Cell(4, 0, 2),
            new Cell(1, 1, 0),
            new Cell(4, 1, 1),
            new Cell(4, 1, 2),
            new Cell(1, 2, 0),
            new Cell(4, 2, 1),
            new Cell(4, 2, 2));

    final int STATUS_VALUE = 0;
    final int FLAGGED = 4;

    // VERSION 1
    // Code with bad names
    public List<int[]> getThem() {
        List<int[]> list1 = new ArrayList<int[]>();
        for (int[] x : theList)
            if (x[0] == 4)
                list1.add(x);
        return list1;
    }

    // VERSION 2
    // Improved code
    public List<int[]> getFlaggedCells1() {
        List<int[]> flaggedCells = new ArrayList<int[]>();
        for (int[] cell : gameBoard1)
            if (cell[STATUS_VALUE] == FLAGGED)
                flaggedCells.add(cell);
        return flaggedCells;
    }

    // VERSION 3
    // Improved code
    public List<Cell> getFlaggedCells2() {
        List<Cell> flaggedCells = new ArrayList<Cell>();
        for (Cell cell : gameBoard2)
            if (cell.isFlagged())
                flaggedCells.add(cell);
        return flaggedCells;
    }

    public class Cell {

        public int pointX;
        public int pointY;
        private int status;

        public Cell(int status, int pointX, int pointY) {
            this.status = status;
            this.pointX = pointX;
            this.pointY = pointY;
        }

        public boolean isFlagged() {
            if (status == 4) {
                return true;
            } else {
                return false;
            }
        }

        @Override
        public String toString() {
            return "Cell [pointX=" + pointX + ", pointY=" + pointY + "]";
        }

    }
}