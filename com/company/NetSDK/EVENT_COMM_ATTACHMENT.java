package com.company.NetSDK;

import java.io.Serializable;

public class EVENT_COMM_ATTACHMENT implements Serializable {
    private static final long serialVersionUID = 1;
    public int emAttachmentType;
    public NET_RECT stuRect = new NET_RECT();
}