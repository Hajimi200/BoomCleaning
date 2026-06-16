package com.minesweeper.service;
import com.minesweeper.model.GameResult;
import com.minesweeper.model.MineCell;

import java.util.Random;

public class GameBoard {
    public static final int BOARD_SIZE = 10;
    public static final int Mine_TOTAL = 15;
    private MineCell[][] board;
    private int remainMineCount;
    private boolean gameOver;
    private boolean gameWin;

    public GameBoard() {
        board = new MineCell[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = new MineCell();
            }
        }
        this.remainMineCount = Mine_TOTAL;
        this.gameOver = false;
        this.gameWin = false;
        randomPlaceMines();
        calculateArroundMineCount();
    }

    private void randomPlaceMines() {
        Random random = new Random();
        int placed = 0;
        while (placed < Mine_TOTAL) {
            int X = random.nextInt(BOARD_SIZE);
            int Y = random.nextInt(BOARD_SIZE);
            if (!board[X][Y].isMine()) {
                board[X][Y].setMine(true);
                placed++;
            }
        }
    }

    private void calculateArroundMineCount() {
        int[][] dir = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                MineCell cell = board[i][j];
                if (cell.isMine()) {
                    cell.setArroundMineNum(-1);
                    continue;
                }
                int count = 0;
                for (int[] d : dir) {
                    int nx = i + d[0];
                    int ny = j + d[1];
                    if (nx >= 0 && nx < BOARD_SIZE && ny >= 0 && ny < BOARD_SIZE) {
                        if (board[nx][ny].isMine()) count++;
                    }
                }
                cell.setArroundMineNum(count);
            }
        }
    }

    private int parsePos(String s) throws Exception {
        s = s.trim().toUpperCase();
        if (s.equals("O")) return 9;
        int num = Integer.parseInt(s);
        if (num < 1 || num > 10) throw new Exception("坐标必须是1-9或O");
        return num - 1;
    }

    public String executeCommand(String cmd) {
        if (gameOver) return "游戏已结束，无法操作";
        String[] parts = cmd.trim().split("\\s+");
        if (parts.length != 3) return "命令格式错误：b x y 或 p x y";
        String type = parts[0].toLowerCase();
        int x, y;

        try {
            x = parsePos(parts[1]);
            y = parsePos(parts[2]);
        } catch (NumberFormatException e) {
            return "坐标必须是数字或O";
        } catch (Exception e) {
            return e.getMessage();
        }

        if (x < 0 || x >= BOARD_SIZE || y < 0 || y >= BOARD_SIZE) return "坐标超出范围";

        switch (type) {
            case "b": return handleFlagCommand(x, y);
            case "p": return handleOpenCommand(x, y);
            default: return "仅支持 b / p 命令";
        }
    }

    private String handleFlagCommand(int x, int y) {
        MineCell cell = board[y][x];
        if (cell.isOpen()) return "该位置已翻开，无法标记";
        if (cell.isFlag()) {
            cell.setFlag(false);
            remainMineCount++;
            return "取消标记成功，剩余地雷" + remainMineCount;
        } else {
            cell.setFlag(true);
            remainMineCount--;
            checkWinByFlag();
            return "标记成功，剩余地雷" + remainMineCount;
        }
    }

    private String handleOpenCommand(int x, int y) {
        MineCell cell = board[y][x];
        if (cell.isOpen()) return "该位置已翻开";
        if (cell.isFlag()) return "该位置已标记，请先取消标记";
        cell.setOpen(true);

        if (cell.isMine()) {
            gameOver = true;
            gameWin = false;
            return "💥 踩到地雷，游戏失败";
        }
        if (cell.getArroundMineNum() == 0) {
            expandEmptyArea(x, y);
        }
        return "已翻开，周围地雷数：" + cell.getArroundMineNum();
    }

    private void expandEmptyArea(int x, int y) {
        int[][] dir = {{-1,-1},{-1,0},{-1,1},
                {0,-1},        {0,1},
                {1,-1},{1,0},{1,1}};

        for (int[] d : dir) {
            int nx = x + d[1];
            int ny = y + d[0];
            if (nx >= 0 && nx < BOARD_SIZE && ny >= 0 && ny < BOARD_SIZE) {
                MineCell cell = board[ny][nx];
                if (!cell.isOpen() && !cell.isFlag() && !cell.isMine()) {
                    cell.setOpen(true);
                    if (cell.getArroundMineNum() == 0) {
                        expandEmptyArea(nx, ny);
                    }
                }
            }
        }
    }

    private void checkWinByFlag() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                MineCell cell = board[i][j];
                if (cell.isMine() && !cell.isFlag()) return;
                if (!cell.isMine() && cell.isFlag()) return;
            }
        }
        gameOver = true;
        gameWin = true;
    }

    public String getCellText(int x, int y) {
        MineCell cell = board[y][x];
        if (!cell.isOpen()) {
            if (cell.isFlag()) return "@";
            return "";
        }
        if (cell.isMine()) return "-1";
        int num = cell.getArroundMineNum();
        return num == 0 ? "" : String.valueOf(num);
    }

    public int calculateScore() {
        int correct = 0;
        int wrong = 0;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                MineCell cell = board[i][j];
                if (cell.isFlag()) {
                    if (cell.isMine()) correct++;
                    else wrong++;
                }
            }
        }
        return correct - wrong;
    }

    public GameResult buildResult(int usedTime) {
        GameResult result = new GameResult();
        result.setWin(gameWin);
        result.setUsedTime(usedTime);
        result.setScore(calculateScore());

        int correct = 0, wrong = 0;
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                MineCell cell = board[i][j];
                if (cell.isFlag()) {
                    if (cell.isMine()) correct++;
                    else wrong++;
                }
            }
        }
        result.setCorrectFlag(correct);
        result.setWrongFlag(wrong);
        return result;
    }

    public void reset() {
        gameOver = false;
        gameWin = false;
        remainMineCount = Mine_TOTAL;

        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j].setOpen(false);
                board[i][j].setFlag(false);
                board[i][j].setMine(false);
            }
        }

        randomPlaceMines();
        calculateArroundMineCount();
    }

    public MineCell[][] getBoard() { return board; }
    public boolean isGameOver() { return gameOver; }
    public boolean isGameWin() { return gameWin; }
    public int getRemainMineCount() { return remainMineCount; }
}