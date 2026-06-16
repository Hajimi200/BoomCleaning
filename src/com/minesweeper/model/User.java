package com.minesweeper.model;

public class User {
    private int userID;
    private String username;
    private String password;
    private String nickname;
    private int avatarId;
    private int winCount;
    private int totalCount;
    private int clearCount;

    public User() {}

    public User(String username, String password, String nickname) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.avatarId = (int) (Math.random() * 5 + 1);
    }

    public double getWinRate() {
        if (totalCount == 0) return 0.0;
        return (double) winCount / totalCount * 100;
    }

    public int getUserID() { return userID; }
    public void setUserID(int userID) { this.userID = userID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }

    public int getAvatarId() { return avatarId; }
    public void setAvatarId(int avatarId) { this.avatarId = avatarId; }

    public int getWinCount() { return winCount; }
    public void setWinCount(int winCount) { this.winCount = winCount; }

    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }

    public int getClearCount() { return clearCount; }
    public void setClearCount(int clearCount) { this.clearCount = clearCount; }
}