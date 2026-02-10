package com.hikvision.netsdk;

public class NET_VCA_SINGLE_FACESNAPCFG {
    public byte byActive;
    public byte byAutoROIEnable;
    public byte[] byRes = new byte[2];
    public NET_VCA_SIZE_FILTER struSizeFilter = new NET_VCA_SIZE_FILTER();
    public NET_VCA_POLYGON struVcaPolygon = new NET_VCA_POLYGON();
}