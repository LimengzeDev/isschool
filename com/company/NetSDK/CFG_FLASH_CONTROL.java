package com.company.NetSDK;

import java.io.Serializable;

public class CFG_FLASH_CONTROL implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byDutyCycle;
    public byte byFreqMultiple;
    public byte byMode;
    public byte byPole;
    public byte byPreValue;
    public byte byValue;
}