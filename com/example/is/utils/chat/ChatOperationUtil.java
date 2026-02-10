package com.example.is.utils.chat;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.appUtil.AppAboutConstant;
import com.example.is.bean.jsonbean.IniitChatUserJsonBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.heytap.msp.push.HeytapPushManager;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class ChatOperationUtil {
    /* JADX INFO: Access modifiers changed from: private */
    public static void sendInitUserRequest(final Context context, final Map<String, Object> map, String str, final EMCallBack eMCallBack) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.utils.chat.ChatOperationUtil.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                IniitChatUserJsonBean iniitChatUserJsonBean = (IniitChatUserJsonBean) new Gson().fromJson(str2, IniitChatUserJsonBean.class);
                if (iniitChatUserJsonBean.getSuccess()) {
                    String[] split = iniitChatUserJsonBean.getMessage().split("@ispt@");
                    if (split.length >= 2) {
                        String str3 = split[0];
                        String str4 = split[1];
                        map.put("huanxinID", str3);
                        map.put("password", str4);
                        ChatOperationUtil.loginEaseChat(context, map, eMCallBack);
                        return;
                    }
                    eMCallBack.onError(-200, "init user error");
                    return;
                }
                eMCallBack.onError(-200, "init user error");
            }

            public void onFail(String str2, String str3) {
                eMCallBack.onError(-200, "init user error");
            }

            public void onFail(int i, String str2) {
                eMCallBack.onError(-200, "init user error");
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendInitGroupRequest(Map<String, Object> map, String str, IBaseModel.IBaseCallBack iBaseCallBack) {
        String lowerCase = String.valueOf(map.get("userid")).toLowerCase();
        String lowerCase2 = String.valueOf(map.get("slid")).toLowerCase();
        map.put("userid", lowerCase);
        map.put("slid", lowerCase2);
        ISHttpUtils.post(str, null, map, new AnonymousClass2(iBaseCallBack), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.chat.ChatOperationUtil$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass2 extends CommonHttpCallback<String> {
        final /* synthetic */ IBaseModel.IBaseCallBack val$callBack;

        public void onCancelled() {
        }

        public void onFinish() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass2(IBaseModel.IBaseCallBack iBaseCallBack) {
            this.val$callBack = iBaseCallBack;
        }

        public void onSuccess(String str) {
            if (((IniitChatUserJsonBean) new Gson().fromJson(str, IniitChatUserJsonBean.class)).getSuccess()) {
                this.val$callBack.onSuccess();
                new Thread(new Runnable() { // from class: com.example.is.utils.chat.ChatOperationUtil$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatOperationUtil.AnonymousClass2.lambda$onSuccess$0();
                    }
                });
                return;
            }
            this.val$callBack.onFail();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onSuccess$0() {
            try {
                EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
            } catch (HyphenateException e) {
                e.printStackTrace();
            }
        }

        public void onFail(String str, String str2) {
            this.val$callBack.onFail();
        }

        public void onFail(int i, String str) {
            this.val$callBack.onFail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loginEaseChat(Context context, Map<String, Object> map, final EMCallBack eMCallBack) {
        EMClient.getInstance().login(String.valueOf(map.get("huanxinID")), String.valueOf(map.get("password")), new EMCallBack() { // from class: com.example.is.utils.chat.ChatOperationUtil.3
            public void onSuccess() {
                EMClient.getInstance().groupManager().loadAllGroups();
                EMClient.getInstance().chatManager().loadAllConversations();
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onSuccess();
                }
                if (Build.MANUFACTURER.toUpperCase().contains("OPPO") || Build.MANUFACTURER.toUpperCase().contains("ONEPLUS") || Build.MANUFACTURER.toUpperCase().contains("REALME")) {
                    EMClient.getInstance().pushManager().bindDeviceToken(AppAboutConstant.OPPOPushAppKey, HeytapPushManager.getRegisterID(), new EMCallBack() { // from class: com.example.is.utils.chat.ChatOperationUtil.3.1
                        public /* synthetic */ void onProgress(int i, String str) {
                            EMCallBack.-CC.$default$onProgress(this, i, str);
                        }

                        public void onSuccess() {
                            Log.e("register", "success = " + HeytapPushManager.getRegisterID());
                        }

                        public void onError(int i, String str) {
                            Log.e("register", "error: " + str);
                        }
                    });
                }
            }

            public void onError(int i, String str) {
                if (i == 200) {
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                        return;
                    }
                    return;
                }
                EMCallBack eMCallBack3 = eMCallBack;
                if (eMCallBack3 != null) {
                    eMCallBack3.onError(i, str);
                }
            }

            public void onProgress(int i, String str) {
                EMCallBack eMCallBack2 = eMCallBack;
                if (eMCallBack2 != null) {
                    eMCallBack2.onProgress(i, str);
                }
            }
        });
    }

    public static void gotoUserInfo(String str, Map<String, String> map, Context context) {
        String valueOf = String.valueOf(map.get("huanxinID"));
        String valueOf2 = String.valueOf(map.get("huanxinNick"));
        String valueOf3 = String.valueOf(map.get("huanxinImg"));
        String valueOf4 = String.valueOf(map.get("chatGroupId"));
        Intent intent = new Intent(context, ISFirstWebviewActivity.class);
        intent.putExtra("url", str + context.getString(R.string.method_goto_user_info));
        intent.putExtra("param", "&huanxinID=" + valueOf + "&huanxinNick=" + valueOf2 + "&huanxinImg=" + valueOf3 + "&chatroomid=" + valueOf4);
        context.startActivity(intent);
    }

    public static void initChat(final Context context, final String str, final Map<String, Object> map, final IBaseModel.IBaseCallBack iBaseCallBack) {
        final HashMap hashMap = new HashMap();
        String str2 = String.valueOf(map.get("slid")) + "_" + String.valueOf(map.get("userid"));
        hashMap.put("nickname", String.valueOf(map.get("nickname")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("slid", String.valueOf(map.get("slid")));
        if (EMClient.getInstance().isConnected()) {
            if (!str2.toUpperCase().equals(EMClient.getInstance().getCurrentUser())) {
                EMClient.getInstance().logout(true, new EMCallBack() { // from class: com.example.is.utils.chat.ChatOperationUtil.4
                    public void onProgress(int i, String str3) {
                    }

                    public void onSuccess() {
                        Context context2 = context;
                        Map map2 = hashMap;
                        ChatOperationUtil.sendInitUserRequest(context2, map2, str + "/data/phone/chat/huanxinUserInit.json", new EMCallBack() { // from class: com.example.is.utils.chat.ChatOperationUtil.4.1
                            public void onProgress(int i, String str3) {
                            }

                            public void onSuccess() {
                                HashMap hashMap2 = new HashMap();
                                hashMap2.put("userid", String.valueOf(map.get("userid")));
                                hashMap2.put("slid", String.valueOf(map.get("slid")));
                                ChatOperationUtil.sendInitGroupRequest(hashMap2, str + ISUrlConstant.INIT_CHAT_GROUP, iBaseCallBack);
                            }

                            public void onError(int i, String str3) {
                                if (iBaseCallBack != null) {
                                    iBaseCallBack.onFail();
                                }
                            }
                        });
                    }

                    public void onError(int i, String str3) {
                        IBaseModel.IBaseCallBack iBaseCallBack2 = iBaseCallBack;
                        if (iBaseCallBack2 != null) {
                            iBaseCallBack2.onFail();
                        }
                    }
                });
                return;
            } else if (iBaseCallBack != null) {
                iBaseCallBack.onSuccess();
                return;
            } else {
                return;
            }
        }
        sendInitUserRequest(context, hashMap, str + "/data/phone/chat/huanxinUserInit.json", new EMCallBack() { // from class: com.example.is.utils.chat.ChatOperationUtil.5
            public void onProgress(int i, String str3) {
            }

            public void onSuccess() {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("userid", String.valueOf(map.get("userid")));
                hashMap2.put("slid", String.valueOf(map.get("slid")));
                ChatOperationUtil.sendInitGroupRequest(hashMap2, str + ISUrlConstant.INIT_CHAT_GROUP, iBaseCallBack);
            }

            public void onError(int i, String str3) {
                IBaseModel.IBaseCallBack iBaseCallBack2 = iBaseCallBack;
                if (iBaseCallBack2 != null) {
                    iBaseCallBack2.onFail();
                }
            }
        });
    }
}