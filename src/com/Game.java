package com;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Board board = new Board();
        View view = new View();
        Controller controller = new Controller(board);
        Scanner sc = new Scanner(System.in);

        view.welcome();

        String current = Board.BLACK;

        while (true) {
            view.paint(board);
            view.showTurn(current);

            String line = sc.nextLine();

            // 输入 q 退出
            if (line.equalsIgnoreCase("q")) {
                view.info("游戏结束。");
                break;
            }

            // 解析坐标，失败就重来（continue 直接回到循环开头）
            int[] pos = controller.wherePut(line);
            if (pos == null) {
                view.error("格式应为 列字母+行号（如 J8），列 A~O，行 1~15。");
                continue;
            }

            int row = pos[0];
            int col = pos[1];

            // 落子前先看这个格子是不是空的
            if (!board.isEmpty(row, col)) {
                view.error("这个位置已经有棋子了。");
                continue;
            }

            // 落子：写进数组。下一轮循环开头会自动重画
            board.place(row, col, current);

            //判断win了吗
            if(controller.areYouwin(row, col, current)){
                break;
            }

            // 换手：黑变白，白变黑
            current = current.equals(Board.BLACK) ? Board.WHITE : Board.BLACK;
        }
    }
}
