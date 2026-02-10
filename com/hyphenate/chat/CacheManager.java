package com.hyphenate.chat;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Deprecated
class CacheManager {
    private Set<Integer> mIdCache = new HashSet();
    private TranslationCache mTranslationCache;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheManager(int i) {
        this.mTranslationCache = new TranslationCache(i);
    }

    private int id2Value(String str) {
        return (int) ((Long.parseLong(str) >> 22) & (-1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(EMTranslationResult eMTranslationResult) {
        synchronized (CacheManager.class) {
            String msgId = eMTranslationResult.msgId();
            this.mTranslationCache.put(msgId, eMTranslationResult);
            this.mIdCache.add(Integer.valueOf(id2Value(msgId)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean check(String str) {
        boolean contains;
        synchronized (CacheManager.class) {
            contains = this.mIdCache.contains(Integer.valueOf(id2Value(str)));
        }
        return contains;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clear() {
        synchronized (CacheManager.class) {
            this.mTranslationCache.clear();
            this.mIdCache.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EMTranslationResult get(String str) {
        EMTranslationResult eMTranslationResult;
        synchronized (CacheManager.class) {
            eMTranslationResult = this.mTranslationCache.get(str);
        }
        return eMTranslationResult;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeByConversationId(String str) {
        this.mTranslationCache.removeByConversationId(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeByMsgIds(List<String> list) {
        synchronized (CacheManager.class) {
            for (String str : list) {
                this.mTranslationCache.remove(str);
                this.mIdCache.remove(Integer.valueOf(id2Value(str)));
            }
        }
    }
}