package com.controller;

import com.view.View;
import com.model.Board;

public class Controller {
    private Board board;
    //传入board方便判断
    public Controller(Board board) {
        this.board = board;
    }

    public int[] wherePut(String raw) {
        if (raw == null) {
            return null;
        }

        String s = raw.trim().toUpperCase();//去掉空格提高容错，全大写可以减少判断

        if (s.length() < 2 || s.length() > 3) {
            return null;//长度不达标就直接打回
        }

        char colChar = s.charAt(0);//JAVA居然还能直接取出第一个字母，好高级
        if (colChar < 'A' || colChar > 'O') {
            return null;//坐标不对就打回（但是我已经转换了，似乎多余
        }
        //行号必须是数字
        int rowNumber;
        try {
            rowNumber = Integer.parseInt(s.substring(1));//居然还能自动截取东西，这不问ai谁知道
        } catch (NumberFormatException e) {
            return null;
        }

        //越界了也打回
        if (rowNumber < 1 || rowNumber > Board.SIZE) {
            return null;
        }

        //返回坐标
        //JAVA居然还能直接传数组回去！！！
        return new int[]{rowNumber - 1, colChar - 'A'};
    }

    public boolean areYouwin(int row, int col, String chess, View view) {

        //计算已连棋子个数
        int count = 1;
        //判断右边是否五子
        for(int i = 1; i < 5; i++) {
            if(col + i >= Board.SIZE)
                break;
            if(chess.equals(board.getChess(row, col + i))) {
                count++;
            } else{
                break;
            }

        }
        //判断左边是否五子
        for(int i = 1; i < 5; i++) {
            if(col - i < 0)
                break;
            if(chess.equals(board.getChess(row, col - i))) {
                count++;
            } else {
                break;
            }
        }
        if(checkWin(count, chess, view)){
            return true;
        }
        //判断不成功，重置
        count = 1;

        //判断上边是否五子
        for(int i = 1; i < 5; i++) {
            if(row - i < 0)
                break;
            if(chess.equals(board.getChess(row - i, col))) {
                count++;
            } else{
                break;
            }

        }
        //判断下边是否五子
        for(int i = 1; i < 5; i++) {
            if(row + i >= Board.SIZE)
                break;
            if(chess.equals(board.getChess(row + i, col))) {
                count++;
            } else {
                break;
            }
        }
        if(checkWin(count, chess, view)){
            return true;
        }
        //判断不成功，重置
        count = 1;

        //判断左下
        for (int i = 1; i < 5; i++) {
            //左边界
            if(col - i < 0)
                break;
            //下边界
            if(row + i >= Board.SIZE)
                break;
            if(chess.equals(board.getChess(row + i, col - i))) {
                count++;
            } else {
                break;
            }
        }
        //判断右上
        for (int i = 1; i < 5; i++) {
            //右边界
            if(col + i >= Board.SIZE)
                break;
            //上边界
            if(row - i < 0)
                break;
            if(chess.equals(board.getChess(row - i, col + i))) {
                count++;
            } else {
                break;
            }
        }
        if(checkWin(count, chess, view)){
            return true;
        }
        //判断不成功，重置
        count = 1;

        //判断左上
        for (int i = 1; i < 5; i++) {
            //左边界
            if(col - i < 0)
                break;
            //上边界
            if(row - i < 0)
                break;
            if(chess.equals(board.getChess(row - i, col - i))) {
                count++;
            } else {
                break;
            }
        }
        //判断右下
        for (int i = 1; i < 5; i++) {
            //右边界
            if(col + i >= Board.SIZE)
                break;
            //下边界
            if(row + i >= Board.SIZE)
                break;
            if(chess.equals(board.getChess(row + i, col + i))) {
                count++;
            } else {
                break;
            }
        }
        if(checkWin(count, chess, view)){
            return true;
        }
        //判断不成功，重置
        count = 1;
        return false;
    }

    public boolean checkWin(int count, String chess, View view) {
        if(count>=5) {//五子相连
            if (chess.equals(Board.BLACK)){
                view.paint(board);
                System.out.println("黑方胜出!!!!!!");
                return true;
            }
            if (chess.equals(Board.WHITE)){
                view.paint(board);
                System.out.println("白方胜出!!!!!!");
                return true;
            }
        }
        return false;
    }
}
