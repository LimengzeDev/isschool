package com.example.is.utils.chat;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.chat.GroupDetailsActivity;
import com.example.is.activities.media.AudioPlayActivity;
import com.example.is.activities.media.VideoPlayActivity;
import com.example.is.activities.myis.ISFilePreviewWebviewActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.activities.tool.BigTextActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ISChatFragmentHelper;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.WebUrlParamUtil;
import com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCustomMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.isptchat.bean.EaseAtUserBean;
import com.xckj.isptchat.ui.EaseChatFragment;
import com.xckj.isptchat.utils.EaseCommonUtils;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowCustom;
import com.xckj.isptchat.widget.chatrow.EaseChatRowFile;
import com.xckj.isptchat.widget.chatrow.EaseChatRowLinkCardMessage;
import com.xckj.isptchat.widget.chatrow.EaseChatRowLinkMessage;
import com.xckj.isptchat.widget.chatrow.EaseChatRowRovoke;
import com.xckj.isptchat.widget.chatrow.EaseCustomChatRowProvider;
import com.xckj.isptchat.widget.presenter.EaseChatRowPresenter;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.Callback;
import org.xutils.http.RequestParams;
import org.xutils.x;

public class ISChatFragmentHelper implements EaseChatFragment.EaseChatFragmentHelper {
    private ChattingActivity mContext;
    private String popupTargetMsgId = "";
    private PopupWindow popupWindow;

    public void onAvatarLongClick(String str) {
    }

    public boolean onExtendMenuItemClick(int i, View view) {
        return false;
    }

    public void onMessageBubbleClickUrl(String str) {
    }

    public void onSetMessageAttributes(EMMessage eMMessage) {
    }

    public ISChatFragmentHelper(ChattingActivity chattingActivity) {
        this.mContext = chattingActivity;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, com.example.is.activities.chat.ChattingActivity] */
    public void onEnterToChatDetails(String str) {
        ?? r0 = this.mContext;
        GroupDetailsActivity.startGroupDetailsActivity(r0, str, r0.getIsAdmin() == 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onEnterToUserDetails(final String str) {
        final String str2;
        final String str3;
        String str4;
        String str5;
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str);
        if (conversation == null) {
            ToastUtil.showToast(this.mContext, (int) R.string.chat_friend_cannot_chat);
            return;
        }
        String extField = conversation.getExtField();
        final String schoolIp = ((ISApplication) this.mContext.getApplication()).getLoginInfo().getSchoolIp();
        if (extField == null || extField.equals("")) {
            str2 = "";
            str3 = str2;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(extField);
                str5 = jSONObject.getString("toNick");
                try {
                    str2 = str5;
                    str3 = jSONObject.getString("toImg");
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                    str2 = str5;
                    str3 = "";
                    if (!EMClient.getInstance().isConnected()) {
                    }
                }
            } catch (JSONException e2) {
                e = e2;
                str5 = "";
            }
        }
        if (!EMClient.getInstance().isConnected()) {
            HashMap hashMap = new HashMap();
            hashMap.put("huanxinID", str);
            hashMap.put("huanxinNick", str2);
            hashMap.put("huanxinImg", str3);
            ChatOperationUtil.gotoUserInfo(schoolIp, hashMap, this.mContext);
            return;
        }
        String[] split = str.split("_");
        if (split.length >= 2) {
            String str6 = split[0];
            str4 = split[1];
        } else {
            str4 = "";
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("nickname", str2);
        hashMap2.put("userid", "");
        hashMap2.put("slid", str4);
        ChatOperationUtil.initChat(this.mContext, schoolIp, hashMap2, new IBaseModel.IBaseCallBack() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.1
            public void onProgress() {
            }

            public void onSuccess() {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("huanxinID", str);
                hashMap3.put("huanxinNick", str2);
                hashMap3.put("huanxinImg", str3);
                ChatOperationUtil.gotoUserInfo(schoolIp, hashMap3, ISChatFragmentHelper.this.mContext);
            }

            public void onFail() {
                ToastUtil.showToast(ISChatFragmentHelper.this.mContext, 2131821470);
            }
        });
    }

    public void onAvatarClick(EMMessage eMMessage, String str, String str2, String str3) {
        Log.e("cjqlog", "onAvatarClick ");
        LoginResultInfoBean loginInfo = ((ISApplication) this.mContext.getApplication()).getLoginInfo();
        String schoolIp = loginInfo.getSchoolIp();
        loginInfo.getSchoolID();
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", str);
        hashMap.put("huanxinNick", str2);
        hashMap.put("huanxinImg", str3);
        hashMap.put("chatGroupId", eMMessage.conversationId());
        ChatOperationUtil.gotoUserInfo(schoolIp, hashMap, this.mContext);
    }

    public boolean onMessageBubbleClick(EMMessage eMMessage) {
        if (eMMessage.getType() == EMMessage.Type.CUSTOM) {
            EMCustomMessageBody body = eMMessage.getBody();
            Map params = body.getParams();
            String event = body.event();
            event.hashCode();
            char c = 65535;
            switch (event.hashCode()) {
                case -1532822749:
                    if (event.equals("ISLinkMessage")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1441284373:
                    if (event.equals("fileMessage")) {
                        c = 1;
                        break;
                    }
                    break;
                case -442198029:
                    if (event.equals("ISLinkCardMessage")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 2:
                    gotoLinkView(eMMessage);
                    break;
                case 1:
                    openFile((String) params.get("fileUrl"), (String) params.get("localPath"), (String) params.get("fileName"));
                    break;
            }
        }
        return false;
    }

    public boolean onMessageBubbleDoubleClick(EMMessage eMMessage) {
        if (eMMessage.getType() == EMMessage.Type.TXT) {
            BigTextActivity.startBigTextActivity(this.mContext, eMMessage.getBody().getMessage());
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x01a3, code lost:
        if (r6.equals("ISLinkCardMessage") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01bc, code lost:
        if (r0.contains("email/detaillist.json") != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b6 A[Catch: Exception -> 0x01bf, TRY_LEAVE, TryCatch #0 {Exception -> 0x01bf, blocks: (B:34:0x01a8, B:36:0x01b6), top: B:50:0x01a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMessageBubbleLongClick(View view, final EMMessage eMMessage) {
        boolean z;
        String str;
        final EMConversation conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId());
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
        this.popupWindow = new PopupWindow((Context) this.mContext);
        this.popupTargetMsgId = eMMessage.getMsgId();
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.chat_long_click_bg);
        linearLayout.setGravity(16);
        if (eMMessage.getType() == EMMessage.Type.TXT) {
            TextView textView = new TextView(this.mContext);
            textView.setText(this.mContext.getString(R.string.chat_copy));
            textView.setTextColor(this.mContext.getResources().getColor(2131100174));
            textView.setPadding(UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5), UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5));
            textView.setBackgroundResource(2131100165);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ISChatFragmentHelper.this.m310lambda$onMessageBubbleLongClick$0$comexampleisutilschatISChatFragmentHelper(eMMessage, view2);
                }
            });
            linearLayout.addView(textView);
            View view2 = new View(this.mContext);
            view2.setBackgroundResource(2131100174);
            view2.setLayoutParams(new LinearLayout.LayoutParams(UIUtils.dp2px(this.mContext, 1), -1));
            linearLayout.addView(view2);
        }
        final LoginResultInfoBean loginInfo = ((ISApplication) this.mContext.getApplication()).getLoginInfo();
        if (conversation != null && (eMMessage.getFrom().toLowerCase().equals(loginInfo.getChatID().toLowerCase()) || (conversation.getType() == EMConversation.EMConversationType.GroupChat && this.mContext.getIsAdmin() == 1))) {
            TextView textView2 = new TextView(this.mContext);
            textView2.setText(this.mContext.getString(R.string.chat_recall));
            textView2.setTextColor(this.mContext.getResources().getColor(2131100174));
            textView2.setPadding(UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5), UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5));
            textView2.setBackgroundResource(2131100165);
            textView2.setGravity(17);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ISChatFragmentHelper.this.m312lambda$onMessageBubbleLongClick$2$comexampleisutilschatISChatFragmentHelper(conversation, eMMessage, loginInfo, view3);
                }
            });
            linearLayout.addView(textView2);
            View view3 = new View(this.mContext);
            view3.setBackgroundResource(2131100174);
            view3.setLayoutParams(new LinearLayout.LayoutParams(UIUtils.dp2px(this.mContext, 1), -1));
            linearLayout.addView(view3);
        }
        if (eMMessage.getType() == EMMessage.Type.TXT || eMMessage.getType() == EMMessage.Type.IMAGE) {
            z = true;
        } else {
            if (eMMessage.getType() == EMMessage.Type.CUSTOM) {
                try {
                    Map params = eMMessage.getBody().getParams();
                    String str2 = (String) params.get("customizeMessageType");
                    try {
                        if (!IsStringUtil.isEmpty(str2)) {
                            if (!str2.equals("ISLinkMessage")) {
                            }
                            z = true;
                            str = (String) params.get("linkUrl");
                            if (!IsStringUtil.isEmpty(str)) {
                            }
                        }
                        str = (String) params.get("linkUrl");
                        if (!IsStringUtil.isEmpty(str)) {
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (z) {
                        }
                        TextView textView3 = new TextView(this.mContext);
                        textView3.setText(this.mContext.getString(R.string.delete));
                        textView3.setTextColor(this.mContext.getResources().getColor(2131100174));
                        textView3.setPadding(UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5), UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5));
                        textView3.setBackgroundResource(2131100165);
                        textView3.setGravity(17);
                        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                ISChatFragmentHelper.this.m315lambda$onMessageBubbleLongClick$5$comexampleisutilschatISChatFragmentHelper(conversation, eMMessage, view4);
                            }
                        });
                        linearLayout.addView(textView3);
                        this.popupWindow.setHeight(UIUtils.dp2px(this.mContext, 50));
                        this.popupWindow.setWidth(-2);
                        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
                        this.popupWindow.setOutsideTouchable(true);
                        this.popupWindow.setFocusable(true);
                        this.popupWindow.setContentView(linearLayout);
                        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda4
                            @Override // android.widget.PopupWindow.OnDismissListener
                            public final void onDismiss() {
                                ISChatFragmentHelper.this.m316lambda$onMessageBubbleLongClick$6$comexampleisutilschatISChatFragmentHelper();
                            }
                        });
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        this.popupWindow.getContentView().measure(0, 0);
                        this.popupWindow.showAtLocation(view, 0, (iArr[0] + (view.getWidth() / 2)) - (this.popupWindow.getContentView().getMeasuredWidth() / 2), iArr[1] - this.popupWindow.getContentView().getMeasuredHeight());
                    }
                    z = false;
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                }
            }
            z = false;
        }
        if (z) {
            TextView textView4 = new TextView(this.mContext);
            textView4.setText(this.mContext.getString(2131820781));
            textView4.setTextColor(this.mContext.getResources().getColor(2131100174));
            textView4.setPadding(UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5), UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5));
            textView4.setBackgroundResource(2131100165);
            textView4.setGravity(17);
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ISChatFragmentHelper.this.m313lambda$onMessageBubbleLongClick$3$comexampleisutilschatISChatFragmentHelper(eMMessage, view4);
                }
            });
            linearLayout.addView(textView4);
            View view4 = new View(this.mContext);
            view4.setBackgroundResource(2131100174);
            view4.setLayoutParams(new LinearLayout.LayoutParams(UIUtils.dp2px(this.mContext, 1), -1));
            linearLayout.addView(view4);
        }
        TextView textView32 = new TextView(this.mContext);
        textView32.setText(this.mContext.getString(R.string.delete));
        textView32.setTextColor(this.mContext.getResources().getColor(2131100174));
        textView32.setPadding(UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5), UIUtils.dp2px(this.mContext, 10), UIUtils.dp2px(this.mContext, 5));
        textView32.setBackgroundResource(2131100165);
        textView32.setGravity(17);
        textView32.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view42) {
                ISChatFragmentHelper.this.m315lambda$onMessageBubbleLongClick$5$comexampleisutilschatISChatFragmentHelper(conversation, eMMessage, view42);
            }
        });
        linearLayout.addView(textView32);
        this.popupWindow.setHeight(UIUtils.dp2px(this.mContext, 50));
        this.popupWindow.setWidth(-2);
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(linearLayout);
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda4
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ISChatFragmentHelper.this.m316lambda$onMessageBubbleLongClick$6$comexampleisutilschatISChatFragmentHelper();
            }
        });
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        this.popupWindow.getContentView().measure(0, 0);
        this.popupWindow.showAtLocation(view, 0, (iArr2[0] + (view.getWidth() / 2)) - (this.popupWindow.getContentView().getMeasuredWidth() / 2), iArr2[1] - this.popupWindow.getContentView().getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$0$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m310lambda$onMessageBubbleLongClick$0$comexampleisutilschatISChatFragmentHelper(EMMessage eMMessage, View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        this.popupWindow.dismiss();
        ((ClipboardManager) this.mContext.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, eMMessage.getBody().getMessage()));
        ToastUtil.showToast(this.mContext, (int) R.string.copy_finish);
        this.popupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$2$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m312lambda$onMessageBubbleLongClick$2$comexampleisutilschatISChatFragmentHelper(final EMConversation eMConversation, final EMMessage eMMessage, final LoginResultInfoBean loginResultInfoBean, View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        this.popupWindow.dismiss();
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.mContext, 2131886361);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(this.mContext.getString(R.string.recall_message_confirm));
        iSAlertDialog.setCloseViewVisible(false);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda6
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                ISChatFragmentHelper.this.m311lambda$onMessageBubbleLongClick$1$comexampleisutilschatISChatFragmentHelper(eMConversation, eMMessage, loginResultInfoBean, iSAlertDialog2, view2);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$1$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m311lambda$onMessageBubbleLongClick$1$comexampleisutilschatISChatFragmentHelper(EMConversation eMConversation, EMMessage eMMessage, LoginResultInfoBean loginResultInfoBean, ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (eMConversation.getType() == EMConversation.EMConversationType.ChatRoom || eMConversation.getType() == EMConversation.EMConversationType.GroupChat) {
            createSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody("revockMessage");
        createSendMessage.setTo(eMConversation.conversationId());
        createSendMessage.setAttribute("revockUserName", eMMessage.getStringAttribute("ChatUserNick", ""));
        createSendMessage.setAttribute("revockMessageId", eMMessage.getMsgId());
        createSendMessage.addBody(eMCmdMessageBody);
        eMMessage.setAttribute("isUserRevoke", "1");
        eMConversation.updateMessage(eMMessage);
        eMConversation.markMessageAsRead(eMMessage.getMsgId());
        this.mContext.sendChatMessage(createSendMessage);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", loginResultInfoBean.getSchoolID());
        hashMap.put("fromId", loginResultInfoBean.getChatID());
        hashMap.put("toId", eMConversation.conversationId());
        hashMap.put("msgId", eMMessage.getMsgId());
        sendRevockMsgToServer(loginResultInfoBean.getSchoolIp(), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$3$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m313lambda$onMessageBubbleLongClick$3$comexampleisutilschatISChatFragmentHelper(EMMessage eMMessage, View view) {
        Platform[] platformList;
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        this.popupWindow.dismiss();
        OnekeyShare onekeyShare = new OnekeyShare();
        onekeyShare.disableSSOWhenAuthorize();
        if (eMMessage.getType() == EMMessage.Type.TXT) {
            onekeyShare.setTitle("ischool");
            onekeyShare.setText(eMMessage.getBody().getMessage());
        } else if (eMMessage.getType() == EMMessage.Type.IMAGE) {
            onekeyShare.setTitle("ischool");
            onekeyShare.setImageUrl(eMMessage.getBody().getRemoteUrl());
        } else if (eMMessage.getType() == EMMessage.Type.CUSTOM) {
            setShareLinkMessageInfo(eMMessage, onekeyShare);
        }
        for (Platform platform : ShareSDK.getPlatformList()) {
            if (!Wechat.NAME.equals(platform.getName()) && !WechatMoments.NAME.equals(platform.getName())) {
                onekeyShare.addHiddenPlatform(platform.getName());
            }
        }
        onekeyShare.show(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$5$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m315lambda$onMessageBubbleLongClick$5$comexampleisutilschatISChatFragmentHelper(final EMConversation eMConversation, final EMMessage eMMessage, View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        this.popupWindow.dismiss();
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this.mContext, 2131886361);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage(this.mContext.getString(R.string.delete_message_confirm));
        iSAlertDialog.setCloseViewVisible(false);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda5
            public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                ISChatFragmentHelper.this.m314lambda$onMessageBubbleLongClick$4$comexampleisutilschatISChatFragmentHelper(eMConversation, eMMessage, iSAlertDialog2, view2);
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$4$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m314lambda$onMessageBubbleLongClick$4$comexampleisutilschatISChatFragmentHelper(EMConversation eMConversation, EMMessage eMMessage, ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        eMConversation.removeMessage(eMMessage.getMsgId());
        ChattingActivity chattingActivity = this.mContext;
        if (chattingActivity != null) {
            chattingActivity.onMessageListInit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onMessageBubbleLongClick$6$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m316lambda$onMessageBubbleLongClick$6$comexampleisutilschatISChatFragmentHelper() {
        this.popupTargetMsgId = "";
    }

    private void sendRevockMsgToServer(String str, Map<String, Object> map) {
        ISHttpUtils.post(str + ISUrlConstant.SEND_REVOCK_TO_SERVER, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.2
            public void onCancelled() {
            }

            public void onFail(int i, String str2) {
            }

            public void onFail(String str2, String str3) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
            }
        }, new Object[0]);
    }

    public void onDismissLongClickWindow(String str) {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null && popupWindow.isShowing() && this.popupTargetMsgId.equals(str)) {
            this.mContext.runOnUiThread(new Runnable() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    ISChatFragmentHelper.this.m309lambda$onDismissLongClickWindow$7$comexampleisutilschatISChatFragmentHelper();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onDismissLongClickWindow$7$com-example-is-utils-chat-ISChatFragmentHelper  reason: not valid java name */
    public /* synthetic */ void m309lambda$onDismissLongClickWindow$7$comexampleisutilschatISChatFragmentHelper() {
        this.popupWindow.dismiss();
    }

    public EaseCustomChatRowProvider onSetCustomChatRowProvider() {
        return new EaseCustomChatRowProvider() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.3
            public int getCustomChatRowTypeCount() {
                return 8;
            }

            public int getCustomChatRowType(EMMessage eMMessage) {
                if (!"0".equals(eMMessage.getStringAttribute("isUserRevoke", "0"))) {
                    return eMMessage.direct() == EMMessage.Direct.RECEIVE ? 6 : 5;
                } else if (eMMessage.getType() != EMMessage.Type.CUSTOM) {
                    return 0;
                } else {
                    EMCustomMessageBody body = eMMessage.getBody();
                    if (IsStringUtil.isEmpty(body.event())) {
                        return 0;
                    }
                    String event = body.event();
                    event.hashCode();
                    char c = 65535;
                    switch (event.hashCode()) {
                        case -1532822749:
                            if (event.equals("ISLinkMessage")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1441284373:
                            if (event.equals("fileMessage")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -442198029:
                            if (event.equals("ISLinkCardMessage")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            return eMMessage.direct() == EMMessage.Direct.RECEIVE ? 4 : 3;
                        case 1:
                            return eMMessage.direct() == EMMessage.Direct.RECEIVE ? 2 : 1;
                        case 2:
                            return eMMessage.direct() == EMMessage.Direct.RECEIVE ? 8 : 7;
                        default:
                            return 0;
                    }
                }
            }

            public EaseChatRowPresenter getCustomChatRow(EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
                if (!"0".equals(eMMessage.getStringAttribute("isUserRevoke", "0"))) {
                    return new EaseChatRowPresenter() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.3.1
                        protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage2, int i2, BaseAdapter baseAdapter2) {
                            return new EaseChatRowRovoke(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                        }
                    };
                }
                if (eMMessage.getType() != EMMessage.Type.CUSTOM) {
                    return null;
                }
                return new EaseChatRowPresenter() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.3.2
                    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage2, int i2, BaseAdapter baseAdapter2) {
                        EMCustomMessageBody body = eMMessage2.getBody();
                        if (IsStringUtil.isEmpty(body.event())) {
                            return new EaseChatRowCustom(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                        }
                        String event = body.event();
                        event.hashCode();
                        char c = 65535;
                        switch (event.hashCode()) {
                            case -1532822749:
                                if (event.equals("ISLinkMessage")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1441284373:
                                if (event.equals("fileMessage")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case -442198029:
                                if (event.equals("ISLinkCardMessage")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 1133172408:
                                if (event.equals("ISRedpacketMessage")) {
                                    c = 3;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                return new EaseChatRowLinkMessage(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                            case 1:
                                return new EaseChatRowFile(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                            case 2:
                                return new EaseChatRowLinkCardMessage(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                            case 3:
                                return new EaseChatRowRedPacketMessage(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                            default:
                                return new EaseChatRowCustom(ISChatFragmentHelper.this.mContext, eMMessage2, i2, baseAdapter2);
                        }
                    }
                };
            }
        };
    }

    public void onAfterSendAtMessage(EMMessage eMMessage, ArrayList<EaseAtUserBean> arrayList) {
        if (eMMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return;
        }
        String str = ((ISApplication) this.mContext.getApplication()).getLoginInfo().getSchoolIp() + ISUrlConstant.METHOD_SEND_AT_MESSAGE_USER;
        StringBuilder sb = new StringBuilder();
        Iterator<EaseAtUserBean> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getUserId());
            sb.append(",");
        }
        RequestParams requestParams = new RequestParams(str);
        requestParams.addBodyParameter("fromId", eMMessage.getFrom());
        requestParams.addBodyParameter("sendId", sb.toString());
        requestParams.addBodyParameter("chatRoomId", eMMessage.conversationId());
        x.http().post(requestParams, new Callback.CommonCallback<String>() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.4
            public void onCancelled(Callback.CancelledException cancelledException) {
            }

            public void onError(Throwable th, boolean z) {
            }

            public void onFinished() {
            }

            public void onSuccess(String str2) {
            }
        });
    }

    public boolean onImageLinkClick(EMMessage eMMessage) {
        if (eMMessage.getType() == EMMessage.Type.CUSTOM) {
            String event = eMMessage.getBody().event();
            event.hashCode();
            if (event.equals("ISLinkMessage") || event.equals("ISLinkCardMessage")) {
                gotoLinkView(eMMessage);
                return true;
            }
            return false;
        }
        return false;
    }

    public void sendDarkRoomMsg(EMMessage eMMessage) {
        String[] split;
        if (eMMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return;
        }
        String str = ((ISApplication) this.mContext.getApplication()).getLoginInfo().getSchoolIp() + ISUrlConstant.METHOD_SEND_BLOCK_MESSAGE_TO_ADMIN;
        HashMap hashMap = new HashMap();
        if (!IsStringUtil.isEmpty(eMMessage.getFrom())) {
            hashMap.put("userid", eMMessage.getFrom());
        } else {
            hashMap.put("userid", EMClient.getInstance().getCurrentUser().toUpperCase());
        }
        hashMap.put("chatroomid", String.valueOf(EMClient.getInstance().groupManager().getGroup(eMMessage.conversationId()).getGroupId()));
        if (eMMessage.getType() == EMMessage.Type.TXT) {
            hashMap.put(e.p, "txt");
            hashMap.put("context", eMMessage.getBody().getMessage());
        } else if (eMMessage.getType() == EMMessage.Type.IMAGE) {
            hashMap.put(e.p, "img");
            String uriToPath = FileUtils.uriToPath(this.mContext, eMMessage.getBody().getLocalUri());
            if (!IsStringUtil.isEmpty(uriToPath)) {
                hashMap.put("suffix", uriToPath.split("\\.")[split.length - 1]);
            }
            hashMap.put("filebase64", FileUtils.file2Base64(uriToPath));
        } else if (eMMessage.getType() == EMMessage.Type.VOICE) {
            EMVoiceMessageBody body = eMMessage.getBody();
            hashMap.put(e.p, "audio");
            hashMap.put("voicelength", Integer.valueOf(body.getLength()));
            hashMap.put("filebase64", FileUtils.file2Base64(FileUtils.uriToPath(this.mContext, body.getLocalUri())));
        } else if (eMMessage.getType() != EMMessage.Type.VIDEO && eMMessage.getType() == EMMessage.Type.CUSTOM) {
            EMCustomMessageBody body2 = eMMessage.getBody();
            Map params = body2.getParams();
            String event = body2.event();
            event.hashCode();
            if (event.equals("fileMessage")) {
                hashMap.put(e.p, "file");
                hashMap.put("fileUrl", String.valueOf(params.get("fileUrl")));
                hashMap.put("iconUrl", String.valueOf(params.get("iconUrl")));
                hashMap.put("fileName", String.valueOf(params.get("fileName")));
                hashMap.put("fileType", String.valueOf(params.get("fileType")));
                hashMap.put("fileSize", String.valueOf(params.get("fileSize")));
                hashMap.put("localPath", String.valueOf(params.get("localPath")));
            }
        }
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.5
            public void onCancelled() {
            }

            public void onFail(int i, String str2) {
            }

            public void onFail(String str2, String str3) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                Log.e("cjqlog", "onSuccess" + str2);
            }
        }, new Object[0]);
    }

    public void sendMsgToIS(EMMessage eMMessage) {
        EMConversation conversation;
        String extField;
        if (eMMessage.getChatType() == EMMessage.ChatType.GroupChat || eMMessage.getChatType() == EMMessage.ChatType.Chat) {
            String str = ISUrlConstant.METHOD_SEND_MESSAGE_TO_IS;
            HashMap hashMap = new HashMap();
            LoginResultInfoBean loginInfo = ((ISApplication) this.mContext.getApplication()).getLoginInfo();
            String chatID = loginInfo.getChatID();
            String chatName = loginInfo.getChatName();
            String userImage = loginInfo.getUserImage();
            hashMap.put("fromUserId", chatID);
            hashMap.put("fromUserName", chatName);
            hashMap.put("fromUserImg", userImage);
            if (eMMessage.getChatType() == EMMessage.ChatType.GroupChat) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(eMMessage.conversationId());
                hashMap.put("toUserId", String.valueOf(group.getDescription()));
                hashMap.put("toUserName", String.valueOf(group.getGroupName()));
            } else if (eMMessage.getChatType() == EMMessage.ChatType.Chat && (extField = (conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId())).getExtField()) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(extField);
                    String string = jSONObject.getString("toNick");
                    jSONObject.getString("toImg");
                    if (!IsStringUtil.isEmpty(string)) {
                        hashMap.put("toUserId", String.valueOf(conversation.conversationId()));
                        hashMap.put("toUserName", String.valueOf(string));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            hashMap.put("conversationId", eMMessage.conversationId());
            hashMap.put("msgId", eMMessage.getMsgId());
            if (eMMessage.getType() == EMMessage.Type.TXT) {
                hashMap.put("msgType", "txt");
                hashMap.put("msgJson", "{\"text\":\"" + eMMessage.getBody().getMessage() + "\"}");
            } else if (eMMessage.getType() == EMMessage.Type.IMAGE) {
                EMImageMessageBody body = eMMessage.getBody();
                hashMap.put("msgType", "img");
                String remoteUrl = body.getRemoteUrl();
                String thumbnailUrl = body.getThumbnailUrl();
                hashMap.put("msgJson", "{\"imgurl\":\"" + remoteUrl + "\",\"thumburl\":\"" + thumbnailUrl + "\"}");
            }
            hashMap.put("proVersion", 1);
            ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.6
                public void onCancelled() {
                }

                public void onFail(int i, String str2) {
                }

                public void onFail(String str2, String str3) {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                    Log.e("cjqlog", "onSuccess" + str2);
                }
            }, new Object[0]);
        }
    }

    public void gotoLinkView(EMMessage eMMessage) {
        String str;
        if (eMMessage.getType() == EMMessage.Type.CUSTOM) {
            Map params = eMMessage.getBody().getParams();
            String str2 = (String) params.get("contentStr");
            String str3 = (String) params.get("imgUrl");
            String str4 = (String) params.get("linkUrl");
            String str5 = (String) params.get("urlParam");
            if (str5 != null && !str5.equals("")) {
                String[] split = str5.split(",");
                if (split.length > 0 && EMMessage.ChatType.Chat == eMMessage.getChatType()) {
                    ISApplication iSApplication = (ISApplication) this.mContext.getApplication();
                    if (eMMessage.getFrom().toLowerCase().endsWith(iSApplication.getLoginInfo().getChatID().toLowerCase())) {
                        Log.i("cjqlog", "setShareLinkMessageInfo");
                    } else {
                        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
                        int length = split.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                str = null;
                                break;
                            }
                            String[] split2 = split[i].split("@");
                            if (split2.length >= 2 && split2[0].toLowerCase().equals(loginInfo.getChatID().toLowerCase())) {
                                str = split2[1];
                                break;
                            }
                            i++;
                        }
                        if (str != null && str.startsWith(a.b)) {
                            if (str4.contains("?")) {
                                str4 = str4 + a.b + str.substring(1, str.length());
                            } else {
                                str4 = str4 + "?" + str.substring(1, str.length());
                            }
                        } else if (str4.contains("?")) {
                            str4 = str4 + a.b + str;
                        } else {
                            str4 = str4 + "?" + str;
                        }
                    }
                }
            }
            ISFirstWebviewActivity.startActivityWithUrl(this.mContext, str4, str5, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Activity, com.example.is.activities.chat.ChattingActivity] */
    private void openFile(String str, String str2, String str3) {
        ChattingActivity chattingActivity = this.mContext;
        if (chattingActivity == null || chattingActivity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            gotoDownload(str, str2, str3);
        } else if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ?? r0 = this.mContext;
            PermissionDialog.showPermissionDialog((Activity) r0, r0.getString(2131821568), new AnonymousClass7(str, str2, str3), (ISAlertDialog.OnClickListener) null);
        } else {
            gotoDownload(str, str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.chat.ISChatFragmentHelper$7  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass7 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ String val$localPath;
        final /* synthetic */ String val$saveFileName;

        AnonymousClass7(String str, String str2, String str3) {
            this.val$baseUrl = str;
            this.val$localPath = str2;
            this.val$saveFileName = str3;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request permission = AndPermission.with(ISChatFragmentHelper.this.mContext).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            final String str = this.val$baseUrl;
            final String str2 = this.val$localPath;
            final String str3 = this.val$saveFileName;
            permission.onGranted(new Action() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$7$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    ISChatFragmentHelper.AnonymousClass7.this.m317lambda$OnClick$0$comexampleisutilschatISChatFragmentHelper$7(str, str2, str3, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$7$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    ISChatFragmentHelper.AnonymousClass7.this.m318lambda$OnClick$3$comexampleisutilschatISChatFragmentHelper$7(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-utils-chat-ISChatFragmentHelper$7  reason: not valid java name */
        public /* synthetic */ void m317lambda$OnClick$0$comexampleisutilschatISChatFragmentHelper$7(String str, String str2, String str3, List list) {
            ISChatFragmentHelper.this.gotoDownload(str, str2, str3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-utils-chat-ISChatFragmentHelper$7  reason: not valid java name */
        public /* synthetic */ void m318lambda$OnClick$3$comexampleisutilschatISChatFragmentHelper$7(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(ISChatFragmentHelper.this.mContext, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(ISChatFragmentHelper.this.mContext);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(ISChatFragmentHelper.this.mContext, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(ISChatFragmentHelper.this.mContext.getString(2131821568));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$7$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISChatFragmentHelper.AnonymousClass7.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.chat.ISChatFragmentHelper$7$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ISChatFragmentHelper.AnonymousClass7.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(ISChatFragmentHelper.this.mContext, 2131821568);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$2(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoDownload(final String str, String str2, final String str3) {
        if (!IsStringUtil.isEmpty(str2) && new File(str2).exists()) {
            startOpen(str2, str, str3);
        } else if (IsStringUtil.isEmpty(str)) {
        } else {
            String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(str));
            if ("HUAWEI MT7-CL00".equals(Build.MODEL)) {
                Log.e("cjqlog", "openFile " + Build.MANUFACTURER + Build.MODEL);
                AppInfoUtil.getBrowserApp(this.mContext, formatEncode);
                return;
            }
            final ProgressDialog progressDialog = new ProgressDialog(this.mContext, 3);
            ChattingActivity chattingActivity = this.mContext;
            if (chattingActivity != null && !chattingActivity.isFinishing()) {
                progressDialog.setMessage(this.mContext.getString(R.string.downloading));
                progressDialog.show();
            }
            String[] split = formatEncode.split("/");
            if (IsStringUtil.isEmpty(str3)) {
                str3 = split.length > 0 ? split[split.length - 1] : formatEncode;
            }
            String str4 = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/file/";
            File file = new File(str4);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str5 = str4 + str3;
            File file2 = new File(str5);
            if (file2.isFile() && file2.exists()) {
                startOpen(str5, str, str3);
                progressDialog.dismiss();
                return;
            }
            ISHttpUtils.download(formatEncode, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.chat.ISChatFragmentHelper.8
                public void onProgress(double d) {
                }

                public void onSuccess(File file3) {
                    ISChatFragmentHelper.this.startOpen(file3.getPath(), str, str3);
                }

                public void onFail(String str6, String str7) {
                    ToastUtil.showToast(ISChatFragmentHelper.this.mContext, str6);
                }

                public void onFail(int i, String str6) {
                    ToastUtil.showToast(ISChatFragmentHelper.this.mContext, i);
                }

                public void onFinish() {
                    progressDialog.dismiss();
                }

                public void onCancelled() {
                    ToastUtil.showToast(ISChatFragmentHelper.this.mContext, (int) R.string.open_file_failed);
                    progressDialog.dismiss();
                }
            }, str5, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startOpen(String str, String str2, String str3) {
        ChattingActivity chattingActivity = this.mContext;
        if (chattingActivity == null || chattingActivity.isFinishing()) {
            return;
        }
        if (!FileUtils.isSupportFile(str)) {
            openInOtherApp(new File(str), str2);
        } else if (FileUtils.isBitmapFile(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            BigPhotoViewActivity.startActivity(this.mContext, arrayList, 0);
        } else if (FileUtils.isVideoFile(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put("needfull", false);
            hashMap.put("play_landscape", false);
            VideoPlayActivity.startActivity(this.mContext, str, "", 0, hashMap, 1234);
        } else if (FileUtils.isAudioFile(str)) {
            AudioPlayActivity.startActivity(this.mContext, "", str);
        } else {
            String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(Base64.encodeToString(str2.getBytes(), 0)));
            Intent intent = new Intent((Context) this.mContext, (Class<?>) ISFilePreviewWebviewActivity.class);
            intent.putExtra("url", "https://kkfileview.ispt.com.cn/onlinePreview?url=" + formatEncode);
            intent.putExtra("fileName", str3);
            intent.putExtra("fileUrl", str2);
            intent.putExtra("filePath", "");
            this.mContext.startActivity(intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setShareLinkMessageInfo(EMMessage eMMessage, OnekeyShare onekeyShare) {
        String str;
        String str2;
        String str3;
        String str4;
        Map params;
        String str5 = null;
        try {
            params = eMMessage.getBody().getParams();
            str = (String) params.get("imgUrl");
            try {
                str2 = (String) params.get("contentStr");
            } catch (Exception e) {
                e = e;
                str2 = "";
            }
        } catch (Exception e2) {
            e = e2;
            str = "";
            str2 = str;
        }
        try {
            str3 = (String) params.get("linkUrl");
            try {
                str4 = (String) params.get("urlParam");
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                str4 = null;
                if (str4 != null) {
                }
                str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3);
                onekeyShare.setTitle(EaseCommonUtils.getMessageDigest(eMMessage, this.mContext));
                onekeyShare.setText(str2);
                onekeyShare.setImageUrl(str);
                onekeyShare.setUrl(str3);
            }
        } catch (Exception e4) {
            e = e4;
            str3 = null;
            e.printStackTrace();
            str4 = null;
            if (str4 != null) {
            }
            str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3);
            onekeyShare.setTitle(EaseCommonUtils.getMessageDigest(eMMessage, this.mContext));
            onekeyShare.setText(str2);
            onekeyShare.setImageUrl(str);
            onekeyShare.setUrl(str3);
        }
        if (str4 != null || str4.equals("")) {
            str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3);
        } else {
            String[] split = str4.split(",");
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId());
            if (split.length > 0 && conversation.getType() == EMConversation.EMConversationType.Chat) {
                ISApplication iSApplication = (ISApplication) this.mContext.getApplication();
                if (!eMMessage.getFrom().toLowerCase().equals(iSApplication.getLoginInfo().getChatID().toLowerCase())) {
                    LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
                    int length = split.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String[] split2 = split[i].split("@");
                        if (split2.length >= 2 && split2[0].toLowerCase().equals(loginInfo.getChatID().toLowerCase())) {
                            str5 = split2[1];
                            break;
                        }
                        i++;
                    }
                    if (str5 != null && str5.startsWith(a.b)) {
                        str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3) + str5;
                    } else {
                        str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3) + a.b + str5;
                    }
                }
            } else {
                str3 = WebUrlParamUtil.generateUrlWithUrl(this.mContext, str3);
            }
        }
        onekeyShare.setTitle(EaseCommonUtils.getMessageDigest(eMMessage, this.mContext));
        onekeyShare.setText(str2);
        onekeyShare.setImageUrl(str);
        onekeyShare.setUrl(str3);
    }

    private void openInOtherApp(File file, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(FileUtils.getFileUri(this.mContext, file));
            intent.setFlags(1);
            intent.addFlags(268435456);
            if (AppInfoUtil.isIntentAvaileble(this.mContext, intent)) {
                this.mContext.startActivity(intent);
            } else {
                ToastUtil.showToast(this.mContext, 2131820715);
            }
        } catch (ActivityNotFoundException unused) {
            AppInfoUtil.getBrowserApp(this.mContext, str);
        }
    }
}