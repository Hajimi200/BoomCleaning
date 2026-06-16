package com.minesweeper.model;

public class GameResult {
    private boolean isWin = false;
    private int usedTime;
    private int correctFlag;
    private int wrongFlag;
    private int score;

    public GameResult() {}

    public boolean getIsWin() { return isWin; }
    public void setWin(boolean win) { this.isWin = win; }

    public int getUsedTime() { return usedTime; }
    public void setUsedTime(int usedTime) { this.usedTime = usedTime; }

    public int getCorrectFlag() { return correctFlag; }
    public void setCorrectFlag(int correctFlag) { this.correctFlag = correctFlag; }

    public int getWrongFlag() { return wrongFlag; }
    public void setWrongFlag(int wrongFlag) { this.wrongFlag = wrongFlag; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}