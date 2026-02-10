package com.hyphenate.chat;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.chat.adapter.EMAMessageReaction;
import com.hyphenate.chat.adapter.EMAThreadInfo;
import com.hyphenate.chat.adapter.message.EMACmdMessageBody;
import com.hyphenate.chat.adapter.message.EMACustomMessageBody;
import com.hyphenate.chat.adapter.message.EMAFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAImageMessageBody;
import com.hyphenate.chat.adapter.message.EMALocationMessageBody;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessageBody;
import com.hyphenate.chat.adapter.message.EMATextMessageBody;
import com.hyphenate.chat.adapter.message.EMAVideoMessageBody;
import com.hyphenate.chat.adapter.message.EMAVoiceMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EMMessage extends EMBase<EMAMessage> implements Parcelable, Cloneable {
    static final String ATTR_ENCRYPTED = "isencrypted";
    public static final Parcelable.Creator<EMMessage> CREATOR = new Parcelable.Creator<EMMessage>() { // from class: com.hyphenate.chat.EMMessage.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMMessage createFromParcel(Parcel parcel) {
            try {
                return new EMMessage(parcel);
            } catch (HyphenateException e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMMessage[] newArray(int i) {
            return new EMMessage[i];
        }
    };
    private static final String TAG = "msg";
    EMMessageBody body;
    EMCallbackHolder messageStatusCallBack;

    /* renamed from: com.hyphenate.chat.EMMessage$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$Status;
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$Status = iArr;
            try {
                iArr[Status.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[Status.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[Status.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[Status.INPROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EMAMessage.EMAMessageStatus.values().length];
            $SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus = iArr2;
            try {
                iArr2[EMAMessage.EMAMessageStatus.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus[EMAMessage.EMAMessageStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus[EMAMessage.EMAMessageStatus.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus[EMAMessage.EMAMessageStatus.DELIVERING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum ChatType {
        Chat,
        GroupChat,
        ChatRoom
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum Direct {
        SEND,
        RECEIVE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class EMCallbackHolder implements EMCallBack {
        EMCallBack innerCallback = null;
        private EMCallBack strong;
        private WeakReference<EMCallBack> weak;

        EMCallbackHolder(EMCallBack eMCallBack) {
            this.weak = new WeakReference<>(eMCallBack);
        }

        synchronized EMCallBack getRef() {
            EMCallBack eMCallBack = this.strong;
            if (eMCallBack != null) {
                return eMCallBack;
            }
            WeakReference<EMCallBack> weakReference = this.weak;
            if (weakReference != null) {
                EMCallBack eMCallBack2 = weakReference.get();
                if (eMCallBack2 == null) {
                    EMLog.d("msg", "getRef weak:" + eMCallBack2);
                }
                return eMCallBack2;
            }
            return null;
        }

        synchronized void makeItStrong() {
            if (this.strong != null) {
                return;
            }
            WeakReference<EMCallBack> weakReference = this.weak;
            if (weakReference != null && weakReference.get() != null) {
                this.strong = this.weak.get();
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i, String str) {
            EMCallBack eMCallBack = this.innerCallback;
            if (eMCallBack != null) {
                eMCallBack.onError(i, str);
            }
            EMCallBack ref = getRef();
            if (ref == null) {
                EMLog.d("msg", "CallbackHolder getRef: null");
                return;
            }
            ref.onError(i, str);
            release();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i, String str) {
            EMCallBack eMCallBack = this.innerCallback;
            if (eMCallBack != null) {
                eMCallBack.onProgress(i, str);
            }
            EMCallBack ref = getRef();
            if (ref != null) {
                ref.onProgress(i, str);
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            EMCallBack eMCallBack = this.innerCallback;
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
            EMCallBack ref = getRef();
            if (ref == null) {
                EMLog.d("msg", "CallbackHolder getRef: null");
                return;
            }
            ref.onSuccess();
            release();
        }

        synchronized void release() {
            if (this.strong == null) {
                return;
            }
            this.weak = new WeakReference<>(this.strong);
            this.strong = null;
        }

        synchronized void update(EMCallBack eMCallBack) {
            if (this.strong != null) {
                this.strong = eMCallBack;
            } else {
                this.weak = new WeakReference<>(eMCallBack);
            }
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum Status {
        SUCCESS,
        FAIL,
        INPROGRESS,
        CREATE
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public enum Type {
        TXT,
        IMAGE,
        VIDEO,
        LOCATION,
        VOICE,
        FILE,
        CMD,
        CUSTOM
    }

    private EMMessage(Parcel parcel) throws HyphenateException {
        EMMessage message = EMClient.getInstance().chatManager().getMessage(parcel.readString());
        if (message == null) {
            throw new HyphenateException("EMMessage constructed from parcel failed");
        }
        this.emaObject = message.emaObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessage(EMAMessage eMAMessage) {
        this.emaObject = eMAMessage;
    }

    public static EMMessage createFileSendMessage(Uri uri, String str) {
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            EMLog.e("msg", "file does not exist");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.FILE);
        createSendMessage.setTo(str);
        createSendMessage.addBody(new EMNormalFileMessageBody(uri));
        return createSendMessage;
    }

    public static EMMessage createFileSendMessage(String str, String str2) {
        return createFileSendMessage(EMFileHelper.getInstance().formatInUri(str), str2);
    }

    public static EMMessage createImageSendMessage(Uri uri, boolean z, String str) {
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            EMLog.e("msg", "image file does not exsit");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.IMAGE);
        createSendMessage.setTo(str);
        EMImageMessageBody eMImageMessageBody = new EMImageMessageBody(uri);
        eMImageMessageBody.setSendOriginalImage(z);
        createSendMessage.addBody(eMImageMessageBody);
        return createSendMessage;
    }

    public static EMMessage createImageSendMessage(String str, boolean z, String str2) {
        return createImageSendMessage(EMFileHelper.getInstance().formatInUri(str), z, str2);
    }

    public static EMMessage createLocationSendMessage(double d, double d2, String str, String str2) {
        EMMessage createSendMessage = createSendMessage(Type.LOCATION);
        createSendMessage.addBody(new EMLocationMessageBody(str, d, d2));
        createSendMessage.setTo(str2);
        return createSendMessage;
    }

    public static EMMessage createLocationSendMessage(double d, double d2, String str, String str2, String str3) {
        EMMessage createSendMessage = createSendMessage(Type.LOCATION);
        createSendMessage.addBody(new EMLocationMessageBody(str, d, d2, str2));
        createSendMessage.setTo(str3);
        return createSendMessage;
    }

    public static EMMessage createReceiveMessage(Type type) {
        EMMessage eMMessage = new EMMessage(EMAMessage.createReceiveMessage("", self(), null, ChatType.Chat.ordinal()));
        eMMessage.setTo(EMSessionManager.getInstance().currentUser.getUsername());
        return eMMessage;
    }

    public static EMMessage createSendMessage(Type type) {
        return new EMMessage(EMAMessage.createSendMessage(self(), "", null, ChatType.Chat.ordinal()));
    }

    public static EMMessage createTextSendMessage(String str, String str2) {
        if (str.length() <= 0) {
            EMLog.e("msg", "text content size must be greater than 0");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.TXT);
        createSendMessage.addBody(new EMTextMessageBody(str));
        createSendMessage.setTo(str2);
        return createSendMessage;
    }

    @Deprecated
    public static EMMessage createTxtSendMessage(String str, String str2) {
        if (str.length() <= 0) {
            EMLog.e("msg", "text content size must be greater than 0");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.TXT);
        createSendMessage.addBody(new EMTextMessageBody(str));
        createSendMessage.setTo(str2);
        return createSendMessage;
    }

    public static EMMessage createVideoSendMessage(Uri uri, Uri uri2, int i, String str) {
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            EMLog.e("msg", "video file does not exist");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.VIDEO);
        createSendMessage.setTo(str);
        createSendMessage.addBody(new EMVideoMessageBody(uri, uri2, i, EMFileHelper.getInstance().getFileLength(uri)));
        return createSendMessage;
    }

    public static EMMessage createVideoSendMessage(Uri uri, String str, int i, String str2) {
        return createVideoSendMessage(uri, EMFileHelper.getInstance().formatInUri(str), i, str2);
    }

    public static EMMessage createVideoSendMessage(String str, String str2, int i, String str3) {
        return createVideoSendMessage(EMFileHelper.getInstance().formatInUri(str), EMFileHelper.getInstance().formatInUri(str2), i, str3);
    }

    public static EMMessage createVoiceSendMessage(Uri uri, int i, String str) {
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            EMLog.e("msg", "voice file does not exsit");
            return null;
        }
        EMMessage createSendMessage = createSendMessage(Type.VOICE);
        createSendMessage.addBody(new EMVoiceMessageBody(uri, i));
        createSendMessage.setTo(str);
        return createSendMessage;
    }

    public static EMMessage createVoiceSendMessage(String str, int i, String str2) {
        return createVoiceSendMessage(EMFileHelper.getInstance().formatInUri(str), i, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String self() {
        String currentUser = EMClient.getInstance().getCurrentUser();
        return currentUser == null ? EMSessionManager.getInstance().getLastLoginUser() : currentUser;
    }

    public void addBody(EMMessageBody eMMessageBody) {
        this.body = eMMessageBody;
        ((EMAMessage) this.emaObject).addBody((EMAMessageBody) eMMessageBody.emaObject);
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

    public String conversationId() {
        return ((EMAMessage) this.emaObject).conversationId();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Direct direct() {
        return ((EMAMessage) this.emaObject).direction() == EMAMessage.EMADirection.SEND ? Direct.SEND : Direct.RECEIVE;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Map<String, Object> ext() {
        return ((EMAMessage) this.emaObject).ext();
    }

    public EMMessageBody getBody() {
        EMMessageBody eMCustomMessageBody;
        EMMessageBody eMMessageBody = this.body;
        if (eMMessageBody != null) {
            return eMMessageBody;
        }
        List<EMAMessageBody> bodies = ((EMAMessage) this.emaObject).bodies();
        if (bodies.size() > 0) {
            EMAMessageBody eMAMessageBody = bodies.get(0);
            if (eMAMessageBody instanceof EMATextMessageBody) {
                eMCustomMessageBody = new EMTextMessageBody((EMATextMessageBody) eMAMessageBody);
            } else if (eMAMessageBody instanceof EMACmdMessageBody) {
                eMCustomMessageBody = new EMCmdMessageBody((EMACmdMessageBody) eMAMessageBody);
            } else if (eMAMessageBody instanceof EMAVideoMessageBody) {
                eMCustomMessageBody = new EMVideoMessageBody((EMAVideoMessageBody) eMAMessageBody);
            } else if (eMAMessageBody instanceof EMAVoiceMessageBody) {
                eMCustomMessageBody = new EMVoiceMessageBody((EMAVoiceMessageBody) eMAMessageBody);
            } else if (eMAMessageBody instanceof EMAImageMessageBody) {
                eMCustomMessageBody = new EMImageMessageBody((EMAImageMessageBody) eMAMessageBody);
            } else if (eMAMessageBody instanceof EMALocationMessageBody) {
                eMCustomMessageBody = new EMLocationMessageBody((EMALocationMessageBody) eMAMessageBody);
            } else if (!(eMAMessageBody instanceof EMAFileMessageBody)) {
                if (eMAMessageBody instanceof EMACustomMessageBody) {
                    eMCustomMessageBody = new EMCustomMessageBody((EMACustomMessageBody) eMAMessageBody);
                }
                return this.body;
            } else {
                eMCustomMessageBody = new EMNormalFileMessageBody((EMAFileMessageBody) eMAMessageBody);
            }
            this.body = eMCustomMessageBody;
            return this.body;
        }
        return null;
    }

    public boolean getBooleanAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        if (((EMAMessage) this.emaObject).getBooleanAttribute(str, false, atomicBoolean)) {
            return atomicBoolean.get();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public boolean getBooleanAttribute(String str, boolean z) {
        if (str == null || str.equals("")) {
            return z;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        return !((EMAMessage) this.emaObject).getBooleanAttribute(str, false, atomicBoolean) ? z : atomicBoolean.get();
    }

    public EMChatThread getChatThread() {
        EMAThreadInfo chatThread = ((EMAMessage) this.emaObject).getChatThread();
        if (chatThread == null) {
            return null;
        }
        return new EMChatThread(chatThread);
    }

    public ChatType getChatType() {
        EMAMessage.EMAChatType chatType = ((EMAMessage) this.emaObject).chatType();
        ChatType chatType2 = ChatType.Chat;
        return chatType == EMAMessage.EMAChatType.SINGLE ? ChatType.Chat : chatType == EMAMessage.EMAChatType.GROUP ? ChatType.GroupChat : ChatType.ChatRoom;
    }

    public double getDoubleAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        AtomicReference atomicReference = new AtomicReference();
        if (((EMAMessage) this.emaObject).getDoubleAttribute(str, -1.0d, atomicReference)) {
            return ((Double) atomicReference.get()).doubleValue();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public double getDoubleAttribute(String str, double d) {
        if (str == null || str.equals("")) {
            return d;
        }
        AtomicReference atomicReference = new AtomicReference();
        return !((EMAMessage) this.emaObject).getDoubleAttribute(str, d, atomicReference) ? d : ((Double) atomicReference.get()).doubleValue();
    }

    public float getFloatAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        AtomicReference atomicReference = new AtomicReference();
        if (((EMAMessage) this.emaObject).getFloatAttribute(str, -1.0f, atomicReference)) {
            return ((Float) atomicReference.get()).floatValue();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public float getFloatAttribute(String str, float f) {
        if (str == null || str.equals("")) {
            return f;
        }
        AtomicReference atomicReference = new AtomicReference();
        return !((EMAMessage) this.emaObject).getFloatAttribute(str, f, atomicReference) ? f : ((Float) atomicReference.get()).floatValue();
    }

    public String getFrom() {
        return ((EMAMessage) this.emaObject).from();
    }

    public int getIntAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        if (((EMAMessage) this.emaObject).getIntAttribute(str, -1, atomicInteger)) {
            return atomicInteger.intValue();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public int getIntAttribute(String str, int i) {
        if (str == null || str.equals("")) {
            return i;
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        return !((EMAMessage) this.emaObject).getIntAttribute(str, -1, atomicInteger) ? i : atomicInteger.intValue();
    }

    public JSONArray getJSONArrayAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (((EMAMessage) this.emaObject).getJsonAttribute(str, "[]", sb)) {
            try {
                return new JSONArray(sb.toString());
            } catch (JSONException unused) {
            }
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public JSONObject getJSONObjectAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (((EMAMessage) this.emaObject).getJsonAttribute(str, "{}", sb)) {
            try {
                return new JSONObject(sb.toString());
            } catch (JSONException unused) {
            }
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public long getLongAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        AtomicLong atomicLong = new AtomicLong();
        if (((EMAMessage) this.emaObject).getLongAttribute(str, -1L, atomicLong)) {
            return atomicLong.longValue();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public long getLongAttribute(String str, long j) {
        if (str == null || str.equals("")) {
            return j;
        }
        AtomicLong atomicLong = new AtomicLong();
        return !((EMAMessage) this.emaObject).getLongAttribute(str, -1L, atomicLong) ? j : atomicLong.longValue();
    }

    public List<EMMessageReaction> getMessageReaction() {
        List<EMAMessageReaction> reactionList = ((EMAMessage) this.emaObject).reactionList();
        if (reactionList.size() > 0) {
            ArrayList arrayList = new ArrayList(reactionList.size());
            for (EMAMessageReaction eMAMessageReaction : reactionList) {
                arrayList.add(new EMMessageReaction(eMAMessageReaction));
            }
            return arrayList;
        }
        return null;
    }

    public String getMsgId() {
        return ((EMAMessage) this.emaObject).msgId();
    }

    public long getMsgTime() {
        return ((EMAMessage) this.emaObject).timeStamp();
    }

    public String getRecaller() {
        return ((EMAMessage) this.emaObject).getRecaller();
    }

    public String getStringAttribute(String str) throws HyphenateException {
        if (str == null || str.equals("")) {
            throw new HyphenateException("attribute " + str + " can not be null or empty");
        }
        StringBuilder sb = new StringBuilder();
        if (((EMAMessage) this.emaObject).getStringAttribute(str, "", sb)) {
            return sb.toString();
        }
        throw new HyphenateException("attribute " + str + " not found");
    }

    public String getStringAttribute(String str, String str2) {
        if (str == null || str.equals("")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        return !((EMAMessage) this.emaObject).getStringAttribute(str, "", sb) ? str2 : sb.toString();
    }

    public String getTo() {
        return ((EMAMessage) this.emaObject).to();
    }

    public Type getType() {
        List<EMAMessageBody> bodies = ((EMAMessage) this.emaObject).bodies();
        if (bodies.size() > 0) {
            int type = bodies.get(0).type();
            if (type == Type.TXT.ordinal()) {
                return Type.TXT;
            }
            if (type == Type.IMAGE.ordinal()) {
                return Type.IMAGE;
            }
            if (type == Type.CMD.ordinal()) {
                return Type.CMD;
            }
            if (type == Type.FILE.ordinal()) {
                return Type.FILE;
            }
            if (type == Type.VIDEO.ordinal()) {
                return Type.VIDEO;
            }
            if (type == Type.VOICE.ordinal()) {
                return Type.VOICE;
            }
            if (type == Type.LOCATION.ordinal()) {
                return Type.LOCATION;
            }
            if (type == Type.CUSTOM.ordinal()) {
                return Type.CUSTOM;
            }
        }
        return Type.TXT;
    }

    public String getUserName() {
        return (getFrom() == null || !getFrom().equals(EMClient.getInstance().getCurrentUser())) ? getFrom() : getTo();
    }

    public int groupAckCount() {
        return ((EMAMessage) this.emaObject).groupAckCount();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isAcked() {
        return ((EMAMessage) this.emaObject).isAcked();
    }

    public boolean isChatThreadMessage() {
        return ((EMAMessage) this.emaObject).isChatThreadMessage();
    }

    public boolean isDelivered() {
        return ((EMAMessage) this.emaObject).isDeliverAcked();
    }

    public boolean isListened() {
        return ((EMAMessage) this.emaObject).isListened();
    }

    public boolean isNeedGroupAck() {
        return ((EMAMessage) this.emaObject).isNeedGroupAck();
    }

    public boolean isOnlineState() {
        return ((EMAMessage) this.emaObject).isOnlineState();
    }

    public boolean isUnread() {
        return !((EMAMessage) this.emaObject).isRead();
    }

    public long localTime() {
        return ((EMAMessage) this.emaObject).getLocalTime();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void makeCallbackStrong() {
        EMCallbackHolder eMCallbackHolder = this.messageStatusCallBack;
        if (eMCallbackHolder != null) {
            eMCallbackHolder.makeItStrong();
        }
    }

    public int progress() {
        return ((EMAMessage) this.emaObject).progress();
    }

    public void setAcked(boolean z) {
        ((EMAMessage) this.emaObject).setIsAcked(z);
    }

    public void setAttribute(String str, double d) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, d);
    }

    public void setAttribute(String str, float f) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, f);
    }

    public void setAttribute(String str, int i) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, i);
    }

    public void setAttribute(String str, long j) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, j);
    }

    public void setAttribute(String str, String str2) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, str2);
    }

    public void setAttribute(String str, JSONArray jSONArray) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setJsonAttribute(str, jSONArray.toString());
    }

    public void setAttribute(String str, JSONObject jSONObject) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setJsonAttribute(str, jSONObject.toString());
    }

    public void setAttribute(String str, boolean z) {
        if (str == null || str.equals("")) {
            return;
        }
        ((EMAMessage) this.emaObject).setAttribute(str, z);
    }

    public void setBody(EMMessageBody eMMessageBody) {
        if (this.body != eMMessageBody) {
            this.body = eMMessageBody;
            ((EMAMessage) this.emaObject).clearBodies();
            ((EMAMessage) this.emaObject).addBody((EMAMessageBody) eMMessageBody.emaObject);
        }
    }

    void setCallback(final EMCallbackHolder eMCallbackHolder) {
        ((EMAMessage) this.emaObject).setCallback(new EMACallback(new EMCallBack() { // from class: com.hyphenate.chat.EMMessage.1
            @Override // com.hyphenate.EMCallBack
            public void onError(int i, String str) {
                EMCallbackHolder eMCallbackHolder2 = eMCallbackHolder;
                if (eMCallbackHolder2 != null) {
                    eMCallbackHolder2.onError(i, str);
                }
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i, String str) {
                EMCallbackHolder eMCallbackHolder2 = eMCallbackHolder;
                if (eMCallbackHolder2 != null) {
                    eMCallbackHolder2.onProgress(i, str);
                }
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                EMCallbackHolder eMCallbackHolder2 = eMCallbackHolder;
                if (eMCallbackHolder2 != null) {
                    eMCallbackHolder2.onSuccess();
                }
            }
        }));
    }

    public void setChatType(ChatType chatType) {
        EMAMessage.EMAChatType eMAChatType = EMAMessage.EMAChatType.SINGLE;
        ((EMAMessage) this.emaObject).setChatType(chatType == ChatType.Chat ? EMAMessage.EMAChatType.SINGLE : chatType == ChatType.GroupChat ? EMAMessage.EMAChatType.GROUP : EMAMessage.EMAChatType.CHATROOM);
    }

    public void setDeliverAcked(boolean z) {
        ((EMAMessage) this.emaObject).setIsDeliverAcked(z);
    }

    public void setDelivered(boolean z) {
        ((EMAMessage) this.emaObject).setIsDeliverAcked(z);
    }

    public void setDirection(Direct direct) {
        ((EMAMessage) this.emaObject).setDirection(direct.ordinal());
    }

    public void setFrom(String str) {
        ((EMAMessage) this.emaObject).setFrom(str);
        if (self().equals(str) || getTo() == null || getTo() == "" || !getTo().equals(self())) {
            return;
        }
        ((EMAMessage) this.emaObject).setConversationId(str);
    }

    public void setGroupAckCount(int i) {
        ((EMAMessage) this.emaObject).setGroupAckCount(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setInnerCallback(EMCallBack eMCallBack) {
        EMCallbackHolder eMCallbackHolder = this.messageStatusCallBack;
        if (eMCallbackHolder == null) {
            eMCallbackHolder = new EMCallbackHolder(null);
            this.messageStatusCallBack = eMCallbackHolder;
        }
        eMCallbackHolder.innerCallback = eMCallBack;
        setCallback(this.messageStatusCallBack);
    }

    public void setIsChatThreadMessage(boolean z) {
        ((EMAMessage) this.emaObject).setIsChatThreadMessage(z);
    }

    public void setIsNeedGroupAck(boolean z) {
        ((EMAMessage) this.emaObject).setIsNeedGroupAck(z);
    }

    public void setListened(boolean z) {
        ((EMAMessage) this.emaObject).setListened(z);
    }

    public void setLocalTime(long j) {
        ((EMAMessage) this.emaObject).setLocalTime(j);
    }

    public synchronized void setMessageStatusCallback(EMCallBack eMCallBack) {
        EMCallbackHolder eMCallbackHolder = this.messageStatusCallBack;
        if (eMCallbackHolder != null) {
            eMCallbackHolder.update(eMCallBack);
        } else {
            this.messageStatusCallBack = new EMCallbackHolder(eMCallBack);
        }
        setCallback(this.messageStatusCallBack);
    }

    public void setMsgId(String str) {
        ((EMAMessage) this.emaObject).setMsgId(str);
    }

    public void setMsgTime(long j) {
        ((EMAMessage) this.emaObject).setTimeStamp(j);
    }

    public void setProgress(int i) {
        ((EMAMessage) this.emaObject).setProgress(i);
    }

    public void setStatus(Status status) {
        EMAMessage.EMAMessageStatus eMAMessageStatus = EMAMessage.EMAMessageStatus.SUCCESS;
        int i = AnonymousClass3.$SwitchMap$com$hyphenate$chat$EMMessage$Status[status.ordinal()];
        if (i == 1) {
            eMAMessageStatus = EMAMessage.EMAMessageStatus.NEW;
        } else if (i == 2) {
            eMAMessageStatus = EMAMessage.EMAMessageStatus.SUCCESS;
        } else if (i == 3) {
            eMAMessageStatus = EMAMessage.EMAMessageStatus.FAIL;
        } else if (i == 4) {
            eMAMessageStatus = EMAMessage.EMAMessageStatus.DELIVERING;
        }
        ((EMAMessage) this.emaObject).setStatus(eMAMessageStatus.ordinal());
    }

    public void setTo(String str) {
        ((EMAMessage) this.emaObject).setTo(str);
        ((EMAMessage) this.emaObject).setConversationId(str);
    }

    public void setUnread(boolean z) {
        ((EMAMessage) this.emaObject).setIsRead(!z);
    }

    public Status status() {
        EMAMessage.EMAMessageStatus _status = ((EMAMessage) this.emaObject)._status();
        Status status = Status.CREATE;
        int i = AnonymousClass3.$SwitchMap$com$hyphenate$chat$adapter$message$EMAMessage$EMAMessageStatus[_status.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? status : Status.INPROGRESS : Status.FAIL : Status.SUCCESS : Status.CREATE;
    }

    public String toString() {
        return "msg{from:" + getFrom() + ", to:" + getTo() + " body:" + getBody();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getMsgId());
    }
}