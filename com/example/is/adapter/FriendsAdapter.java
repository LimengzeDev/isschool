package com.example.is.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.RelativeLayout;
import android.widget.SectionIndexer;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.bean.chat.ChatFriend;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.IBaseModel;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

public class FriendsAdapter extends BaseAdapter implements SectionIndexer {
    private static final int ALERT_TYPE_DIAL = 0;
    private static final int ALERT_TYPE_MESSAGE = 1;
    private String chatType;
    private List<ChatFriend> list;
    private Activity mContext;
    private String thisChatName;
    private String thisSchoolID;
    private String thisSchoolIP;
    private String thisUserID;
    private String thisUserImage;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return null;
    }

    public FriendsAdapter(Activity activity, List<ChatFriend> list) {
        this.list = list;
        this.mContext = activity;
        LoginResultInfoBean loginInfo = ((ISApplication) activity.getApplication()).getLoginInfo();
        this.thisSchoolID = loginInfo.getSchoolID();
        this.thisSchoolIP = loginInfo.getSchoolIp();
        this.thisUserID = loginInfo.getUserID();
        this.thisUserImage = loginInfo.getUserImage();
        this.thisChatName = loginInfo.getChatName();
        this.chatType = loginInfo.getChatType();
    }

    public void updateListView(List<ChatFriend> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        final ChatFriend chatFriend = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.user_list_item, (ViewGroup) null);
            viewHolder.freiendItemView = (RelativeLayout) view2.findViewById(R.id.rl_friend_item);
            viewHolder.tv_schoolName = (TextView) view2.findViewById(R.id.txt_user_phone_number);
            viewHolder.tvName = (TextView) view2.findViewById(R.id.txt_user_name);
            viewHolder.tvLetter = (TextView) view2.findViewById(R.id.txt_catalog);
            viewHolder.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head);
            viewHolder.userHeadTextView = (TextView) view2.findViewById(R.id.text_user_head);
            viewHolder.sendSmsBtn = view2.findViewById(R.id.id_send_sms);
            viewHolder.sendPhoneBtn = view2.findViewById(R.id.id_send_phone);
            viewHolder.sendMessageBtn = view2.findViewById(R.id.id_send_message);
            viewHolder.sendMessageLayout = (RelativeLayout) view2.findViewById(R.id.layout_send_message);
            viewHolder.iconGrid = (GridView) view2.findViewById(R.id.grid_icons);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (i == getPositionForSection(getSectionForPosition(i))) {
            viewHolder.tvLetter.setVisibility(0);
            viewHolder.tvLetter.setText(chatFriend.getInitialLetter());
        } else {
            viewHolder.tvLetter.setVisibility(8);
        }
        viewHolder.tvName.setText(chatFriend.getUserName());
        viewHolder.tv_schoolName.setText(chatFriend.getSchoolName());
        String huanxinID = chatFriend.getHuanxinID();
        String userName = chatFriend.getUserName();
        final String userType = IsStringUtil.getUserType(chatFriend.getHuanxinID());
        ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(huanxinID, userName, chatFriend.getUserImg(), userType, IsStringUtil.getBadgeColorByUserType(this.mContext, userType)));
        viewHolder.iconGrid.setVisibility(8);
        final String userPhone = chatFriend.getUserPhone();
        if (!this.thisSchoolID.equals(chatFriend.getHuanxinID().split("_")[0])) {
            viewHolder.sendSmsBtn.setTextColor(UIUtils.getColor(this.mContext, 2131099882));
            viewHolder.sendPhoneBtn.setTextColor(UIUtils.getColor(this.mContext, 2131099882));
            viewHolder.sendSmsBtn.setOnClickListener((View.OnClickListener) null);
            viewHolder.sendPhoneBtn.setOnClickListener((View.OnClickListener) null);
        } else {
            viewHolder.sendSmsBtn.setTextColor(UIUtils.getColor(this.mContext, 2131099773));
            viewHolder.sendPhoneBtn.setTextColor(UIUtils.getColor(this.mContext, 2131099773));
            viewHolder.sendSmsBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    FriendsAdapter.this.showDialog(userPhone, 1);
                }
            });
            viewHolder.sendPhoneBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    FriendsAdapter.this.showDialog(userPhone, 0);
                }
            });
        }
        viewHolder.sendMessageLayout.setVisibility(0);
        if (IsStringUtil.isEmpty(this.chatType) || "0".equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && !"教师".equals(userType))) {
            viewHolder.sendMessageLayout.setVisibility(8);
        }
        viewHolder.sendMessageBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                if ("1".equals(FriendsAdapter.this.chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(FriendsAdapter.this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(FriendsAdapter.this.chatType) && "教师".equals(userType))) {
                    FriendsAdapter.this.startYWSignalChat(chatFriend);
                } else if ("2".equals(FriendsAdapter.this.chatType)) {
                    ToastUtil.showToast(FriendsAdapter.this.mContext, (int) R.string.no_pay_for_chat);
                } else {
                    ToastUtil.showToast(FriendsAdapter.this.mContext, "未知的类型");
                }
            }
        });
        viewHolder.freiendItemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                HashMap hashMap = new HashMap();
                hashMap.put("huanxinID", chatFriend.getHuanxinID());
                hashMap.put("huanxinNick", chatFriend.getUserName());
                hashMap.put("huanxinImg", chatFriend.getUserImg());
                hashMap.put(a.f, "24678221");
                ChatOperationUtil.gotoUserInfo(FriendsAdapter.this.thisSchoolIP, hashMap, FriendsAdapter.this.mContext);
            }
        });
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static final class ViewHolder {
        RelativeLayout freiendItemView;
        GridView iconGrid;
        IconFontTextView sendMessageBtn;
        RelativeLayout sendMessageLayout;
        IconFontTextView sendPhoneBtn;
        IconFontTextView sendSmsBtn;
        TextView tvLetter;
        TextView tvName;
        TextView tv_schoolName;
        TextView userHeadTextView;
        ISAvatarImageView userHeadView;

        ViewHolder() {
        }
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        for (int i2 = 0; i2 < getCount(); i2++) {
            if (this.list.get(i2).getInitialLetter().toUpperCase().charAt(0) == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        return this.list.get(i).getInitialLetter().charAt(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog(String str, int i) {
        String replaceAll = str.replaceAll("\\s*", "");
        if (replaceAll != null) {
            if (replaceAll.contains(",")) {
                String[] split = replaceAll.split(",");
                AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
                builder.setTitle(2131820861);
                String[] strArr = new String[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    if (i == 0) {
                        strArr[i2] = this.mContext.getString(R.string.alert_dial) + split[i2];
                    } else if (i == 1) {
                        strArr[i2] = this.mContext.getString(R.string.alert_message) + split[i2];
                    }
                }
                builder.setItems(strArr, new AnonymousClass5(split, i));
                builder.create();
                builder.show();
                return;
            } else if (isPhoneNumber(replaceAll)) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this.mContext, 2131886361);
                if (i == 0) {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_dial) + replaceAll);
                } else if (i == 1) {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_message) + replaceAll);
                }
                iSAlertDialog.setPositiveButton(2131820897, new AnonymousClass6(i, replaceAll));
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.show();
                return;
            } else {
                ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
                return;
            }
        }
        ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.adapter.FriendsAdapter$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 implements DialogInterface.OnClickListener {
        final /* synthetic */ String[] val$phoneArrays;
        final /* synthetic */ int val$type;

        AnonymousClass5(String[] strArr, int i) {
            this.val$phoneArrays = strArr;
            this.val$type = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String str = this.val$phoneArrays[i];
            int i2 = this.val$type;
            if (i2 != 0) {
                if (i2 != 1) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
                if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent)) {
                    FriendsAdapter.this.mContext.startActivity(intent);
                    return;
                } else {
                    ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
                    return;
                }
            }
            final Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + str));
            if (ContextCompat.checkSelfPermission(FriendsAdapter.this.mContext, "android.permission.CALL_PHONE") != 0) {
                PermissionDialog.showPermissionDialog(FriendsAdapter.this.mContext, FriendsAdapter.this.mContext.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.5.1
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        AndPermission.with(FriendsAdapter.this.mContext).permission(new String[]{"android.permission.CALL_PHONE"}).rationale(new Rationale() { // from class: com.example.is.adapter.FriendsAdapter.5.1.3
                            public void showRationale(Context context, List<String> list, RequestExecutor requestExecutor) {
                                PermissionDialog.showPermissionDialog(FriendsAdapter.this.mContext, FriendsAdapter.this.mContext.getString(2131821552), requestExecutor, (ISAlertDialog.OnClickListener) null);
                            }
                        }).onGranted(new Action() { // from class: com.example.is.adapter.FriendsAdapter.5.1.2
                            public void onAction(List<String> list) {
                                if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent2)) {
                                    FriendsAdapter.this.mContext.startActivity(intent2);
                                } else {
                                    ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
                                }
                            }
                        }).onDenied(new Action() { // from class: com.example.is.adapter.FriendsAdapter.5.1.1
                            public void onAction(List<String> list) {
                                if (AndPermission.hasAlwaysDeniedPermission(FriendsAdapter.this.mContext, new String[]{"android.permission.CALL_PHONE"})) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(FriendsAdapter.this.mContext);
                                    ISAlertDialog.createDialog(FriendsAdapter.this.mContext, 2131820695, FriendsAdapter.this.mContext.getString(2131821552), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.5.1.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                            permissionSetting.execute();
                                            iSAlertDialog2.dismiss();
                                        }
                                    }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.5.1.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                                            permissionSetting.cancel();
                                            iSAlertDialog2.dismiss();
                                        }
                                    }).show();
                                    return;
                                }
                                ToastUtil.showToast(FriendsAdapter.this.mContext, 2131821552);
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent2)) {
                FriendsAdapter.this.mContext.startActivity(intent2);
            } else {
                ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.adapter.FriendsAdapter$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$finalPhone;
        final /* synthetic */ int val$type;

        AnonymousClass6(int i, String str) {
            this.val$type = i;
            this.val$finalPhone = str;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            int i = this.val$type;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + this.val$finalPhone));
                if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent)) {
                    FriendsAdapter.this.mContext.startActivity(intent);
                    return;
                } else {
                    ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
                    return;
                }
            }
            final Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + this.val$finalPhone));
            if (ContextCompat.checkSelfPermission(FriendsAdapter.this.mContext, "android.permission.CALL_PHONE") != 0) {
                PermissionDialog.showPermissionDialog(FriendsAdapter.this.mContext, FriendsAdapter.this.mContext.getString(2131821552), new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.6.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        iSAlertDialog2.dismiss();
                        AndPermission.with(FriendsAdapter.this.mContext).permission(new String[]{"android.permission.CALL_PHONE"}).onGranted(new Action() { // from class: com.example.is.adapter.FriendsAdapter.6.1.2
                            public void onAction(List<String> list) {
                                if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent2)) {
                                    FriendsAdapter.this.mContext.startActivity(intent2);
                                } else {
                                    ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
                                }
                            }
                        }).onDenied(new Action() { // from class: com.example.is.adapter.FriendsAdapter.6.1.1
                            public void onAction(List<String> list) {
                                if (AndPermission.hasAlwaysDeniedPermission(FriendsAdapter.this.mContext, new String[]{"android.permission.CALL_PHONE"})) {
                                    final SettingService permissionSetting = AndPermission.permissionSetting(FriendsAdapter.this.mContext);
                                    ISAlertDialog iSAlertDialog3 = new ISAlertDialog(FriendsAdapter.this.mContext, 2131886361);
                                    iSAlertDialog3.setTitle(2131822020);
                                    iSAlertDialog3.setMessage(FriendsAdapter.this.mContext.getString(2131821552));
                                    iSAlertDialog3.setCancelable(false);
                                    iSAlertDialog3.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.6.1.1.1
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting.execute();
                                        }
                                    });
                                    iSAlertDialog3.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.FriendsAdapter.6.1.1.2
                                        public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                            iSAlertDialog4.dismiss();
                                            permissionSetting.cancel();
                                        }
                                    });
                                    iSAlertDialog3.show();
                                    return;
                                }
                                ToastUtil.showToast(FriendsAdapter.this.mContext, 2131821552);
                            }
                        }).start();
                    }
                }, (ISAlertDialog.OnClickListener) null);
            } else if (AppInfoUtil.isIntentAvaileble(FriendsAdapter.this.mContext, intent2)) {
                FriendsAdapter.this.mContext.startActivity(intent2);
            } else {
                ToastUtil.showToast(FriendsAdapter.this.mContext, 2131820715);
            }
        }
    }

    private boolean isPhoneNumber(String str) {
        return Pattern.compile("^[1]([3-8][0-9])[0-9]{8}$").matcher(str).find();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startYWSignalChat(final ChatFriend chatFriend) {
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.thisChatName);
        hashMap.put("userid", this.thisUserID);
        hashMap.put("slid", this.thisSchoolID);
        ChatOperationUtil.initChat(this.mContext, this.thisSchoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.adapter.FriendsAdapter.7
            public void onProgress() {
            }

            public void onSuccess() {
                ChattingActivity.startSignChat(FriendsAdapter.this.mContext, chatFriend.getHuanxinID(), chatFriend.getUserName(), chatFriend.getUserImg());
            }

            public void onFail() {
                ToastUtil.showToast(FriendsAdapter.this.mContext, 2131821470);
            }
        });
    }
}