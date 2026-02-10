package com.tencent.tbs.logger.file.naming;

import com.tencent.tbs.logger.e;

public class c implements d {
    @Override // com.tencent.tbs.logger.file.naming.d
    public String a(com.tencent.tbs.logger.d dVar) {
        e eVar;
        return (dVar == null || (eVar = dVar.b) == null) ? "" : eVar.name();
    }

    @Override // com.tencent.tbs.logger.file.naming.d
    public boolean a() {
        return true;
    }
}