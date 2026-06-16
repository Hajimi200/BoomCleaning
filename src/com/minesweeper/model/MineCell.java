package com.minesweeper.model;

//格子实体类，三种状态，翻开，没翻开，标记
public class MineCell {
    private boolean isMine = false;
    private boolean isOpen = false;
    private boolean isFlag = false;
    private int arroundMineNum = 0;

    public MineCell() {
        this.isMine = false;
        this.isOpen = false;
        this.isFlag = false;
        this.arroundMineNum = 0;
    }

    public boolean isMine() { return isMine; }
    public void setMine(boolean mine) { isMine = mine; }

    public boolean isOpen() { return isOpen; }
    public void setOpen(boolean open) { isOpen = open; }

    public boolean isFlag() { return isFlag; }
    public void setFlag(boolean flag) { isFlag = flag; }

    public int getArroundMineNum() { return arroundMineNum; }
    public void setArroundMineNum(int arroundMineNum) { this.arroundMineNum = arroundMineNum; }
}