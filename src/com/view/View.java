package com.view;

import com.model.Board;

public class View {
    private String[][] board = new String[15][15];

    //进入游戏初始化
    public void welcome() {
        System.out.println("控制台五子棋V0.114514");
        System.out.println("棋盘 15x15, 行号 1~15， 列标 A~O\n落子格式：列字母 + 行号\n例如：J8");
        System.out.println("_________________________________________________");
    }

    //画棋盘
    public void paint(Board board) {
        System.out.print("   ");
        //列标号
        for (int i = 0; i < Board.SIZE; i++) {
            System.out.printf(" %c ", (char) ('A' + i));
        }
        System.out.printf("\n");

        //行标号与画棋盘
        //双重循环遍历数据
        for (int i = 0; i < Board.SIZE; i++) {
            System.out.printf(" %2d ", i + 1);
            for (int j = 0; j < Board.SIZE; j++) {
                System.out.printf("%s  ", board.getChess(i, j));
            }
            System.out.printf("\n");
        }
        System.out.println();
    }
        // 轮到谁了
        public void showTurn(String stone) {
        String name = stone.equals(Board.BLACK) ? "黑棋" : "白棋";
        System.out.print("请 " + name + "（" + stone + "）落子，输入 q 退出 > ");
    }

        // 错误提示
        public void error(String message) {
        System.out.println("  [无效输入] " + message);
    }

        // 普通提示
        public void info(String message) {
        System.out.println("  " + message);
    }
}
