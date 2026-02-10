package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NET_AUTO_ADAPT_ENCODE implements Serializable {
    private static final long serialVersionUID = 1;
    public CFG_ADAPT_ENCODE_INFO[] stuMainStream = new CFG_ADAPT_ENCODE_INFO[4];
    public CFG_ADAPT_ENCODE_INFO[] stuExtraStream = new CFG_ADAPT_ENCODE_INFO[4];

    public CFG_NET_AUTO_ADAPT_ENCODE() {
        for (int i = 0; i < this.stuMainStream.length; i++) {
            this.stuExtraStream[i] = new CFG_ADAPT_ENCODE_INFO();
            this.stuMainStream[i] = new CFG_ADAPT_ENCODE_INFO();
        }
    }
}