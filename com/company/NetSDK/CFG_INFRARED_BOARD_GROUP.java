package com.company.NetSDK;

import java.io.Serializable;

public class CFG_INFRARED_BOARD_GROUP implements Serializable {
    private static final long serialVersionUID = 1;
    public int nBoardNum;
    public CFG_INFRARED_BOARD[] stuBoards = new CFG_INFRARED_BOARD[16];

    public CFG_INFRARED_BOARD_GROUP() {
        for (int i = 0; i < 16; i++) {
            this.stuBoards[i] = new CFG_INFRARED_BOARD();
        }
    }
}