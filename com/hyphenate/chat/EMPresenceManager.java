package com.hyphenate.chat;

import com.hyphenate.EMCallBack;
import com.hyphenate.EMPresenceListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAPresence;
import com.hyphenate.chat.adapter.EMAPresenceManager;
import com.hyphenate.chat.adapter.EMAPresenceManagerListener;
import com.hyphenate.util.EMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class EMPresenceManager {
    EMAPresenceManager emaObject;
    private EMAPresenceManagerListener listenerImpl;
    private final String TAG = getClass().getSimpleName();
    private List<EMPresenceListener> listeners = new CopyOnWriteArrayList();

    public EMPresenceManager(EMAPresenceManager eMAPresenceManager) {
        EMAPresenceManagerListener eMAPresenceManagerListener = new EMAPresenceManagerListener() { // from class: com.hyphenate.chat.EMPresenceManager.1
            @Override // com.hyphenate.chat.adapter.EMAPresenceManagerListener, com.hyphenate.chat.adapter.EMAPresenceManagerListenerInterface
            public void onPresenceUpdated(List<EMAPresence> list) {
                synchronized (EMPresenceManager.this.listeners) {
                    for (EMPresenceListener eMPresenceListener : EMPresenceManager.this.listeners) {
                        try {
                            eMPresenceListener.onPresenceUpdated(EMPresenceManager.this.convertToEMPresence(list));
                        } catch (Exception e) {
                            e.printStackTrace();
                            String str = EMPresenceManager.this.TAG;
                            EMLog.e(str, "EMPresenceManager->listenerImpl:onPresenceUpdated() Error:" + e.getMessage());
                        }
                    }
                }
            }
        };
        this.listenerImpl = eMAPresenceManagerListener;
        this.emaObject = eMAPresenceManager;
        eMAPresenceManager.addListener(eMAPresenceManagerListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<EMPresence> convertToEMPresence(List<EMAPresence> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new EMPresence(list.get(i)));
        }
        return arrayList;
    }

    public void addListener(EMPresenceListener eMPresenceListener) {
        if (this.listeners.contains(eMPresenceListener)) {
            return;
        }
        this.listeners.add(eMPresenceListener);
    }

    public void clearListeners() {
        this.listeners.clear();
    }

    public void fetchPresenceStatus(final List<String> list, final EMValueCallBack<List<EMPresence>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.6
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                List<EMAPresence> fetchPresenceStatus = EMPresenceManager.this.emaObject.fetchPresenceStatus(list, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(EMPresenceManager.this.convertToEMPresence(fetchPresenceStatus));
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public void fetchSubscribedMembers(final int i, final int i2, final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.5
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                List<String> fetchSubscribedMembers = EMPresenceManager.this.emaObject.fetchSubscribedMembers(i, i2, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(fetchSubscribedMembers);
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public void publishPresence(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.2
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                EMPresenceManager.this.emaObject.publishPresence(str, eMAError);
                if (eMAError.errCode() == 0) {
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public void removeListener(EMPresenceListener eMPresenceListener) {
        if (eMPresenceListener != null) {
            this.listeners.remove(eMPresenceListener);
        }
    }

    public void subscribePresences(final List<String> list, final long j, final EMValueCallBack<List<EMPresence>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.3
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                List<EMAPresence> subscribePresences = EMPresenceManager.this.emaObject.subscribePresences(list, j, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(EMPresenceManager.this.convertToEMPresence(subscribePresences));
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }

    public void unsubscribePresences(final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.4
            @Override // java.lang.Runnable
            public void run() {
                EMAError eMAError = new EMAError();
                EMPresenceManager.this.emaObject.unsubscribePresences(list, eMAError);
                if (eMAError.errCode() == 0) {
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
            }
        });
    }
}