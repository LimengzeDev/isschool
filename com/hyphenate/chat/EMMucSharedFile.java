package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMAMucShareFile;

public class EMMucSharedFile extends EMBase<EMAMucShareFile> {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.hyphenate.chat.adapter.EMAMucShareFile, T] */
    public EMMucSharedFile() {
        this.emaObject = new EMAMucShareFile();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hyphenate.chat.adapter.EMAMucShareFile, T] */
    public EMMucSharedFile(EMAMucShareFile eMAMucShareFile) {
        this.emaObject = new EMAMucShareFile(eMAMucShareFile);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public String getFileId() {
        return ((EMAMucShareFile) this.emaObject).getFileId();
    }

    public String getFileName() {
        return ((EMAMucShareFile) this.emaObject).getFileName();
    }

    public String getFileOwner() {
        return ((EMAMucShareFile) this.emaObject).getFileOwner();
    }

    public long getFileSize() {
        return ((EMAMucShareFile) this.emaObject).getFileSize();
    }

    public long getFileUpdateTime() {
        return ((EMAMucShareFile) this.emaObject).getUpdateTime();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}