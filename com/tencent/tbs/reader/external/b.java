package com.tencent.tbs.reader.external;

public class b implements ITbsReaderAtom {
    private final ITbsReaderAtom a;

    public b(ITbsReaderAtom iTbsReaderAtom) {
        this.a = iTbsReaderAtom;
    }

    @Override // com.tencent.tbs.reader.external.ITbsReaderAtom
    public int getAtomType() {
        return 1;
    }

    @Override // com.tencent.tbs.reader.external.ITbsReaderAtom
    public int init(Object obj) {
        ITbsReaderAtom iTbsReaderAtom = this.a;
        if (iTbsReaderAtom != null) {
            return iTbsReaderAtom.init(obj);
        }
        return -1;
    }
}