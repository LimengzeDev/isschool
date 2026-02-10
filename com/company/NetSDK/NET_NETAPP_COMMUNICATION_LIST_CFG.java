package com.company.NetSDK;

import java.io.Serializable;

public class NET_NETAPP_COMMUNICATION_LIST_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public int nConmmunicationListNum;
    public NET_NETAPP_COMMUNICATION_LIST[] stuCommunication = new NET_NETAPP_COMMUNICATION_LIST[10];

    public NET_NETAPP_COMMUNICATION_LIST_CFG() {
        for (int i = 0; i < 10; i++) {
            this.stuCommunication[i] = new NET_NETAPP_COMMUNICATION_LIST();
        }
    }
}