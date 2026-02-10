package com.company.NetSDK;

import java.io.Serializable;

public class CFG_EVENT_TITLE implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szText = new byte[64];
    public CFG_POLYGON stuPoint = new CFG_POLYGON();
    public CFG_SIZE stuSize = new CFG_SIZE();
    public CFG_RGBA stuFrontColor = new CFG_RGBA();
    public CFG_RGBA stuBackColor = new CFG_RGBA();
}