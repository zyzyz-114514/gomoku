package com;

class Controller {

    public int[] parseCoordinate(String raw) {
        //空
        if (raw == null) {
            return null;
        }

        String s = raw.trim().toUpperCase();

        if (s.length() < 2 || s.length() > 3) {
            return null;
        }

        char colChar = s.charAt(0);
        if (colChar < 'A' || colChar > 'O') {
            return null;
        }
        //行号必须是数字
        int rowNumber;
        try {
            rowNumber = Integer.parseInt(s.substring(1));
        } catch (NumberFormatException e) {
            return null;
        }

        if (rowNumber < 1 || rowNumber > Board.SIZE) {
            return null;
        }

        return new int[]{rowNumber - 1, colChar - 'A'};
    }
}
