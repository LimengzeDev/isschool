package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMATranslateResult;

@Deprecated
public class EMTranslationResult extends EMBase<EMATranslateResult> {
    /* JADX WARN: Multi-variable type inference failed */
    public EMTranslationResult(EMATranslateResult eMATranslateResult) {
        this.emaObject = eMATranslateResult;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hyphenate.chat.adapter.EMATranslateResult, T] */
    public EMTranslationResult(String str) {
        this.emaObject = new EMATranslateResult(str);
    }

    public String conversationId() {
        return ((EMATranslateResult) this.emaObject).conversationId();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public String msgId() {
        return ((EMATranslateResult) this.emaObject).msgId();
    }

    public void setConversationId(String str) {
        ((EMATranslateResult) this.emaObject).setConversationId(str);
    }

    public void setShowTranslation(boolean z) {
        ((EMATranslateResult) this.emaObject).setShowTranslation(z);
    }

    public void setTranslateCount(int i) {
        ((EMATranslateResult) this.emaObject).setTranslateTime(i);
    }

    public void setTranslatedText(String str) {
        ((EMATranslateResult) this.emaObject).setTranslations(str);
    }

    public boolean showTranslation() {
        return ((EMATranslateResult) this.emaObject).showTranslation();
    }

    public int translateCount() {
        return ((EMATranslateResult) this.emaObject).translateTime();
    }

    public String translatedText() {
        return ((EMATranslateResult) this.emaObject).translations();
    }
}