package com.xckj.isptchat;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroupReadAck;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMOptions;
import com.xckj.base.Constant.ISConstant;
import com.xckj.isptchat.domain.EaseAvatarOptions;
import com.xckj.isptchat.domain.EaseEmojicon;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.model.EaseDingMessageHelper;
import com.xckj.isptchat.model.EaseNotifier;
import com.xckj.isptchat.utils.EaseCommonUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class EaseUI {
    private static final String TAG = "EaseUI";
    private static EaseUI instance;
    private EaseAvatarOptions avatarOptions;
    private EaseEmojiconInfoProvider emojiconInfoProvider;
    private EaseSettingsProvider settingsProvider;
    private Context appContext = null;
    private boolean sdkInited = false;
    private EaseNotifier notifier = null;
    private List<Activity> activityList = new ArrayList();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseEmojiconInfoProvider {
        EaseEmojicon getEmojiconInfo(String str);

        Map<String, Object> getTextEmojiconMapping();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseSettingsProvider {
        boolean isMsgNotifyAllowed(EMMessage eMMessage);

        boolean isMsgSoundAllowed(EMMessage eMMessage);

        boolean isMsgVibrateAllowed(EMMessage eMMessage);

        boolean isSpeakerOpened();
    }

    public void pushActivity(Activity activity) {
        if (this.activityList.contains(activity)) {
            return;
        }
        this.activityList.add(0, activity);
    }

    public void popActivity(Activity activity) {
        this.activityList.remove(activity);
    }

    public Activity getTopActivity() {
        return this.activityList.get(0);
    }

    private EaseUI() {
    }

    public static synchronized EaseUI getInstance() {
        EaseUI easeUI;
        synchronized (EaseUI.class) {
            if (instance == null) {
                instance = new EaseUI();
            }
            easeUI = instance;
        }
        return easeUI;
    }

    public synchronized boolean init(Context context, EMOptions eMOptions) {
        if (this.sdkInited) {
            return true;
        }
        this.appContext = context;
        if (!isMainProcess(context)) {
            Log.e(TAG, "enter the service process!");
            return false;
        }
        if (eMOptions == null) {
            EMClient.getInstance().init(context, initChatOptions());
        } else {
            EMClient.getInstance().init(context, eMOptions);
        }
        initNotifier();
        registerMessageListener(context);
        if (this.settingsProvider == null) {
            this.settingsProvider = new DefaultSettingsProvider();
        }
        this.sdkInited = true;
        return true;
    }

    protected EMOptions initChatOptions() {
        Log.d(TAG, "init HuanXin Options");
        EMOptions eMOptions = new EMOptions();
        eMOptions.setAcceptInvitationAlways(false);
        eMOptions.setRequireAck(true);
        eMOptions.setRequireDeliveryAck(false);
        return eMOptions;
    }

    void initNotifier() {
        this.notifier = new EaseNotifier(this.appContext);
    }

    private void registerMessageListener(final Context context) {
        EMClient.getInstance().chatManager().addMessageListener(new EMMessageListener() { // from class: com.xckj.isptchat.EaseUI.1
            public void onMessageChanged(EMMessage eMMessage, Object obj) {
            }

            public void onMessageDelivered(List<EMMessage> list) {
            }

            public void onMessageRead(List<EMMessage> list) {
            }

            public void onMessageRecalled(List<EMMessage> list) {
            }

            public /* synthetic */ void onReactionChanged(List list) {
                EMMessageListener.-CC.$default$onReactionChanged(this, list);
            }

            public /* synthetic */ void onReadAckForGroupMessageUpdated() {
                EMMessageListener.-CC.$default$onReadAckForGroupMessageUpdated(this);
            }

            public void onMessageReceived(List<EMMessage> list) {
                EaseAtMessageHelper.get(context).parseMessages(list);
                try {
                    EMClient.getInstance().pushManager().getPushConfigsFromServer();
                    List noPushGroups = EMClient.getInstance().pushManager().getNoPushGroups();
                    boolean z = false;
                    for (EMMessage eMMessage : list) {
                        if (noPushGroups == null || !noPushGroups.contains(eMMessage.conversationId())) {
                            z = true;
                        }
                    }
                    if (z) {
                        EaseUI.getInstance().getNotifier().vibrateAndPlayTone(list.get(list.size() - 1));
                        EaseUI.this.notifier.setNotificationInfoProvider(new EaseNotifier.EaseNotificationInfoProvider() { // from class: com.xckj.isptchat.EaseUI.1.1
                            @Override // com.xckj.isptchat.model.EaseNotifier.EaseNotificationInfoProvider
                            public int getSmallIcon(EMMessage eMMessage2) {
                                return 0;
                            }

                            @Override // com.xckj.isptchat.model.EaseNotifier.EaseNotificationInfoProvider
                            public String getTitle(EMMessage eMMessage2) {
                                return "新消息";
                            }

                            @Override // com.xckj.isptchat.model.EaseNotifier.EaseNotificationInfoProvider
                            public String getDisplayedText(EMMessage eMMessage2) {
                                try {
                                    String stringAttribute = eMMessage2.getStringAttribute(EaseConstant.IS_USER_NAME);
                                    String messageDigest = EaseCommonUtils.getMessageDigest(eMMessage2, context);
                                    return stringAttribute + ": " + messageDigest;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return null;
                                }
                            }

                            @Override // com.xckj.isptchat.model.EaseNotifier.EaseNotificationInfoProvider
                            public String getLatestText(EMMessage eMMessage2, int i, int i2) {
                                return i + "个联系人发来" + i2 + "条消息";
                            }

                            @Override // com.xckj.isptchat.model.EaseNotifier.EaseNotificationInfoProvider
                            public Intent getLaunchIntent(EMMessage eMMessage2) {
                                Intent intent = new Intent("com.xctec.startAPP");
                                intent.putExtra(ISConstant.LAUNCHER_TARGET, "com.xckj.ChatHome");
                                return intent;
                            }
                        });
                        EaseUI.this.notifier.notify(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                EaseUI.this.getContext().sendBroadcast(new Intent(EaseConstant.ACTION_UPDATE_UNREAD));
            }

            public void onCmdMessageReceived(List<EMMessage> list) {
                for (EMMessage eMMessage : list) {
                    EMCmdMessageBody body = eMMessage.getBody();
                    if ((body instanceof EMCmdMessageBody) && "revockMessage".equals(body.action())) {
                        String stringAttribute = eMMessage.getStringAttribute("revockMessageId", "");
                        eMMessage.getStringAttribute(EaseConstant.IS_USER_NAME, "");
                        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId());
                        EMMessage message = EMClient.getInstance().chatManager().getMessage(stringAttribute);
                        message.setAttribute(EaseConstant.IS_USER_REVOKE, "1");
                        conversation.updateMessage(message);
                        conversation.markMessageAsRead(stringAttribute);
                        try {
                            if (Arrays.binarySearch(message.getStringAttribute(EaseConstant.IS_AT_USER_LIST).split(Constants.ACCEPT_TIME_SEPARATOR_SP), EMClient.getInstance().getCurrentUser().toUpperCase()) >= 0) {
                                EaseAtMessageHelper.get(EaseUI.this.getContext()).removeOneAtMeGroup(eMMessage.conversationId());
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                EaseUI.this.getContext().sendBroadcast(new Intent(EaseConstant.ACTION_UPDATE_UNREAD));
            }

            public void onGroupMessageRead(List<EMGroupReadAck> list) {
                for (EMGroupReadAck eMGroupReadAck : list) {
                    EaseDingMessageHelper.get().handleGroupReadAck(eMGroupReadAck);
                }
            }
        });
    }

    public EaseNotifier getNotifier() {
        return this.notifier;
    }

    public boolean hasForegroundActivies() {
        return this.activityList.size() != 0;
    }

    public void setAvatarOptions(EaseAvatarOptions easeAvatarOptions) {
        this.avatarOptions = easeAvatarOptions;
    }

    public EaseAvatarOptions getAvatarOptions() {
        return this.avatarOptions;
    }

    public void setSettingsProvider(EaseSettingsProvider easeSettingsProvider) {
        this.settingsProvider = easeSettingsProvider;
    }

    public EaseSettingsProvider getSettingsProvider() {
        return this.settingsProvider;
    }

    public boolean isMainProcess(Context context) {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return context.getApplicationInfo().packageName.equals(runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    public EaseEmojiconInfoProvider getEmojiconInfoProvider() {
        return this.emojiconInfoProvider;
    }

    public void setEmojiconInfoProvider(EaseEmojiconInfoProvider easeEmojiconInfoProvider) {
        this.emojiconInfoProvider = easeEmojiconInfoProvider;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    protected class DefaultSettingsProvider implements EaseSettingsProvider {
        @Override // com.xckj.isptchat.EaseUI.EaseSettingsProvider
        public boolean isMsgNotifyAllowed(EMMessage eMMessage) {
            return true;
        }

        @Override // com.xckj.isptchat.EaseUI.EaseSettingsProvider
        public boolean isMsgSoundAllowed(EMMessage eMMessage) {
            return true;
        }

        @Override // com.xckj.isptchat.EaseUI.EaseSettingsProvider
        public boolean isMsgVibrateAllowed(EMMessage eMMessage) {
            return true;
        }

        @Override // com.xckj.isptchat.EaseUI.EaseSettingsProvider
        public boolean isSpeakerOpened() {
            return true;
        }

        protected DefaultSettingsProvider() {
        }
    }

    public Context getContext() {
        return this.appContext;
    }
}