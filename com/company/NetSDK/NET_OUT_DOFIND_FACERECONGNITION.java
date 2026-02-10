package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_DOFIND_FACERECONGNITION implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bUseCandidatesEx;
    public int nCadidateExNum;
    public int nCadidateNum;
    public String pBuffer;
    public CANDIDATE_INFO[] stCadidateInfo = new CANDIDATE_INFO[20];
    public CANDIDATE_INFOEX[] stuCandidatesEx = new CANDIDATE_INFOEX[20];

    public NET_OUT_DOFIND_FACERECONGNITION() {
        for (int i = 0; i < 20; i++) {
            this.stCadidateInfo[i] = new CANDIDATE_INFO();
            this.stuCandidatesEx[i] = new CANDIDATE_INFOEX();
        }
    }
}