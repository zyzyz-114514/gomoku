package com.model;

public class Board {
    // gpt说要把棋盘数据和绘制棋盘分开
    public static final int SIZE = 15;//让棋盘更容易更改尺寸

    //棋盘网格数据
    private final String[][] grid = new String[SIZE][SIZE];

    //三种显示符号，更加易于理解
    public static final String EMPTY = "+";
    public static final String BLACK = "●";
    public static final String WHITE = "○";

    //绘制棋盘
    public Board() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = EMPTY;
            }
        }
    }

    //获取棋子位置
    public String getChess(int row, int col) {
        return grid[row][col];
    }

    // 能不能下棋
    public boolean isEmpty(int row, int col) {
        return EMPTY.equals(grid[row][col]);
    }

    // 落子
    public void place(int row, int col, String chess) {
        grid[row][col] = chess;
    }

    // Board 里加
    public boolean isFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (EMPTY.equals(grid[i][j])) {
                    return false;    // 还有一个空位就不算满
                }
            }
        }
        return true;
    }
}
