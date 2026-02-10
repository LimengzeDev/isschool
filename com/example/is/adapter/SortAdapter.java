package com.example.is.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.SectionIndexer;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.adapter.SortAdapter;
import com.example.is.adapter.quan.IconImageAdapter;
import com.example.is.bean.jsonbean.SuccessJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.setting.PersonBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.SettingService;
import java.util.HashMap;
import java.util.List;

public class SortAdapter extends BaseAdapter implements SectionIndexer {
    private String chatType;
    private List<PersonBean> list;
    private Activity mContext;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String userType;
    private final String TARGET_CALL = "target_call";
    private final String TARGET_SMS = "target_sms";
    private final String TARGET_COPY = "target_copy";

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return null;
    }

    public SortAdapter(Activity activity, List<PersonBean> list, String str) {
        this.list = list;
        this.mContext = activity;
        this.schoolIP = str;
    }

    public void updateListView(List<PersonBean> list) {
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
        final ViewHolder viewHolder;
        final PersonBean personBean = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.contacts_list_item, (ViewGroup) null);
            viewHolder.freiendItemView = (RelativeLayout) view2.findViewById(R.id.rl_friend_item);
            viewHolder.tv_phoneNumber = (TextView) view2.findViewById(R.id.txt_user_phone_number);
            viewHolder.tvName = (TextView) view2.findViewById(R.id.txt_user_name);
            viewHolder.tvLetter = (TextView) view2.findViewById(R.id.txt_catalog);
            viewHolder.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head_img_text);
            viewHolder.addFriendLayout = (RelativeLayout) view2.findViewById(R.id.layout_add_friend);
            viewHolder.addFriendBtn = view2.findViewById(R.id.id_add_friend);
            viewHolder.moreBtn = view2.findViewById(R.id.id_more);
            viewHolder.sendPhoneBtn = view2.findViewById(R.id.id_send_phone);
            viewHolder.sendMessageBtn = view2.findViewById(R.id.id_send_message);
            viewHolder.iconGrid = (GridView) view2.findViewById(R.id.grid_icons);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        LoginResultInfoBean loginInfo = ((ISApplication) this.mContext.getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.chatType = loginInfo.getChatType();
        this.userType = loginInfo.getUserType();
        this.userID = loginInfo.getUserID();
        if (i == getPositionForSection(getSectionForPosition(i))) {
            viewHolder.tvLetter.setVisibility(0);
            viewHolder.tvLetter.setText(personBean.getSortLetters());
        } else {
            viewHolder.tvLetter.setVisibility(8);
        }
        viewHolder.tvName.setText(personBean.getName());
        viewHolder.tv_phoneNumber.setVisibility(0);
        if (personBean.getShowNumber() == 1) {
            viewHolder.tv_phoneNumber.setText(BaseStringUtil.getUnNullString(personBean.getPhone1()));
        } else if (personBean.getShowNumber() == 2) {
            viewHolder.tv_phoneNumber.setText(BaseStringUtil.getUnNullString(personBean.getPhone2()));
        } else if (personBean.getShowNumber() == 3) {
            viewHolder.tv_phoneNumber.setText(BaseStringUtil.getUnNullString(personBean.getShortPhone()));
        } else if (personBean.getNotShowNumberApp() == 1) {
            viewHolder.tv_phoneNumber.setVisibility(8);
        } else if (!IsStringUtil.isEmpty(personBean.getPhone1())) {
            viewHolder.tv_phoneNumber.setText(personBean.getPhone1());
        } else if (!IsStringUtil.isEmpty(personBean.getPhone2())) {
            viewHolder.tv_phoneNumber.setText(personBean.getPhone2());
        } else if (!IsStringUtil.isEmpty(personBean.getShortPhone())) {
            viewHolder.tv_phoneNumber.setText(personBean.getShortPhone());
        } else {
            viewHolder.tv_phoneNumber.setText("");
        }
        if ((!"1".equals(this.chatType) && !PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType)) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && !"教师".equals(this.userType))) {
            viewHolder.sendMessageBtn.setVisibility(4);
        }
        viewHolder.iconGrid.setAdapter((ListAdapter) new IconImageAdapter(personBean.getIconList(), this.mContext, 10));
        final String userType = IsStringUtil.getUserType(personBean.getId());
        ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(personBean.getId(), personBean.getName(), personBean.getPhoto(), userType, IsStringUtil.getBadgeColorByUserType(this.mContext, userType)));
        viewHolder.addFriendLayout.setVisibility(8);
        viewHolder.addFriendBtn.setVisibility(8);
        viewHolder.addFriendBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SortAdapter.this.m266lambda$getView$0$comexampleisadapterSortAdapter(personBean, viewHolder, view3);
            }
        });
        viewHolder.moreBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                SortAdapter.this.showMoreBtn(viewHolder.moreBtn, personBean);
            }
        });
        viewHolder.sendPhoneBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SortAdapter.this.m267lambda$getView$1$comexampleisadapterSortAdapter(personBean, view3);
            }
        });
        viewHolder.sendMessageBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SortAdapter.this.m268lambda$getView$2$comexampleisadapterSortAdapter(userType, personBean, view3);
            }
        });
        viewHolder.freiendItemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.adapter.SortAdapter.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view3) {
                SortAdapter.this.showDialog("target_copy", personBean);
                return true;
            }
        });
        viewHolder.freiendItemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SortAdapter.this.m269lambda$getView$3$comexampleisadapterSortAdapter(personBean, view3);
            }
        });
        return view2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$0$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m266lambda$getView$0$comexampleisadapterSortAdapter(final PersonBean personBean, final ViewHolder viewHolder, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", personBean.getSchoolId() + "_" + personBean.getId());
        hashMap.put("userid", this.userID);
        hashMap.put("sl_id", this.schoolID);
        ISHttpUtils.post(this.schoolIP + this.mContext.getString(R.string.method_add_friend), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.adapter.SortAdapter.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                SuccessJsonBean successJsonBean = (SuccessJsonBean) new Gson().fromJson(str, SuccessJsonBean.class);
                if (!successJsonBean.isSuccess()) {
                    ToastUtil.showToast(SortAdapter.this.mContext, SortAdapter.this.mContext.getString(R.string.add_friend_failure, new Object[]{successJsonBean.getMessage()}));
                    return;
                }
                personBean.setFriend(true);
                viewHolder.addFriendLayout.setVisibility(8);
                viewHolder.addFriendBtn.setVisibility(8);
                ToastUtil.showToast(SortAdapter.this.mContext, (int) R.string.add_friend_success);
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(SortAdapter.this.mContext, 2131821470);
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(SortAdapter.this.mContext, 2131821470);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.adapter.SortAdapter$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass3 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ PersonBean val$mContent;

        AnonymousClass3(PersonBean personBean) {
            this.val$mContent = personBean;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request permission = AndPermission.with(SortAdapter.this.mContext).permission(new String[]{"android.permission.CALL_PHONE"});
            final PersonBean personBean = this.val$mContent;
            permission.onGranted(new Action() { // from class: com.example.is.adapter.SortAdapter$3$$ExternalSyntheticLambda0
                public final void onAction(List list) {
                    SortAdapter.AnonymousClass3.this.m272lambda$OnClick$0$comexampleisadapterSortAdapter$3(personBean, list);
                }
            }).onDenied(new AnonymousClass1()).start();
        }

        /* renamed from: com.example.is.adapter.SortAdapter$3$1  reason: invalid class name */
        /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
        class AnonymousClass1 implements Action {
            AnonymousClass1() {
            }

            public void onAction(List<String> list) {
                if (AndPermission.hasAlwaysDeniedPermission(SortAdapter.this.mContext, new String[]{"android.permission.CALL_PHONE"})) {
                    final SettingService permissionSetting = AndPermission.permissionSetting(SortAdapter.this.mContext);
                    ISAlertDialog.createDialog(SortAdapter.this.mContext, 2131820695, SortAdapter.this.mContext.getString(2131821552), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$3$1$$ExternalSyntheticLambda0
                        public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            SortAdapter.AnonymousClass3.AnonymousClass1.lambda$onAction$0(permissionSetting, iSAlertDialog, view);
                        }
                    }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$3$1$$ExternalSyntheticLambda1
                        public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                            SortAdapter.AnonymousClass3.AnonymousClass1.lambda$onAction$1(permissionSetting, iSAlertDialog, view);
                        }
                    }).show();
                    return;
                }
                ToastUtil.showToast(SortAdapter.this.mContext, 2131821552);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$onAction$0(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
                settingService.execute();
                iSAlertDialog.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$onAction$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
                settingService.cancel();
                iSAlertDialog.dismiss();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-adapter-SortAdapter$3  reason: not valid java name */
        public /* synthetic */ void m272lambda$OnClick$0$comexampleisadapterSortAdapter$3(PersonBean personBean, List list) {
            SortAdapter.this.showDialog("target_call", personBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$1$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m267lambda$getView$1$comexampleisadapterSortAdapter(PersonBean personBean, View view) {
        if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.CALL_PHONE") != 0) {
            Activity activity = this.mContext;
            PermissionDialog.showPermissionDialog(activity, activity.getString(2131821552), new AnonymousClass3(personBean), (ISAlertDialog.OnClickListener) null);
            return;
        }
        showDialog("target_call", personBean);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$2$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m268lambda$getView$2$comexampleisadapterSortAdapter(String str, PersonBean personBean, View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        if ("1".equals(this.chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && "教师".equals(str))) {
            gotoHxSingleChat(personBean.getSchoolId() + "_" + personBean.getId(), personBean.getName(), personBean.getSchoolId(), personBean.getPhoto());
        } else if ("2".equals(this.chatType)) {
            ToastUtil.showToast(this.mContext, (int) R.string.no_pay_for_chat);
        } else {
            ToastUtil.showToast(this.mContext, "未知的类型");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$3$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m269lambda$getView$3$comexampleisadapterSortAdapter(PersonBean personBean, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", personBean.getSchoolId() + "_" + personBean.getId());
        hashMap.put("huanxinNick", personBean.getName());
        hashMap.put("huanxinImg", personBean.getPhoto());
        hashMap.put(a.f, "24678221");
        ChatOperationUtil.gotoUserInfo(this.schoolIP, hashMap, this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class ViewHolder {
        IconFontTextView addFriendBtn;
        RelativeLayout addFriendLayout;
        RelativeLayout freiendItemView;
        GridView iconGrid;
        IconFontTextView moreBtn;
        IconFontTextView sendMessageBtn;
        IconFontTextView sendPhoneBtn;
        TextView tvLetter;
        TextView tvName;
        TextView tv_phoneNumber;
        ISAvatarImageView userHeadView;

        ViewHolder() {
        }
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        for (int i2 = 0; i2 < getCount(); i2++) {
            if (this.list.get(i2).getSortLetters().toUpperCase().charAt(0) == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        return this.list.get(i).getSortLetters().charAt(0);
    }

    private boolean isPhoneNumber(String str) {
        return BaseStringUtil.isNumeric(str) && str.length() == 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog(final String str, PersonBean personBean) {
        final String string;
        final String[] strArr;
        final String replaceAll = personBean.getPhone1().replaceAll("\\s*", "");
        final String replaceAll2 = personBean.getShortPhone() == null ? "" : personBean.getShortPhone().replaceAll("\\s*", "");
        if (!IsStringUtil.isEmpty(replaceAll)) {
            if ((personBean.getPhone2() != null && !personBean.getPhone2().equals("")) || (personBean.getShortPhone() != null && !personBean.getShortPhone().equals(""))) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
                str.hashCode();
                if (str.equals("target_copy")) {
                    builder.setTitle(R.string.alert_select_phone_to_copy);
                    string = this.mContext.getString(R.string.copy);
                } else if (str.equals("target_sms")) {
                    builder.setTitle(R.string.alert_select_phone_to_email);
                    string = this.mContext.getString(R.string.alert_message);
                } else {
                    builder.setTitle(R.string.alert_select_phone_to_call);
                    string = this.mContext.getString(R.string.alert_call);
                }
                if (personBean.getPhone2() == null || personBean.getPhone2().equals("")) {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getShortPhone()};
                } else if (personBean.getShortPhone() == null || personBean.getShortPhone().equals("")) {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getPhone2()};
                } else {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getPhone2(), string + personBean.getShortPhone()};
                }
                builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.example.is.adapter.SortAdapter.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        String replace = strArr[i].replace(string, "");
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_copy")) {
                            SortAdapter.this.copyPhoneNum(replace);
                        } else if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replace));
                            if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent)) {
                                SortAdapter.this.mContext.startActivity(intent);
                            } else {
                                ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                            }
                        } else {
                            Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replace));
                            if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent2)) {
                                SortAdapter.this.mContext.startActivity(intent2);
                            } else {
                                ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                            }
                        }
                    }
                });
                builder.setCancelable(true);
                builder.create().show();
            } else if (isPhoneNumber(replaceAll)) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this.mContext, 2131886361);
                str.hashCode();
                if (str.equals("target_copy")) {
                    copyPhoneNum(replaceAll);
                    return;
                }
                if (str.equals("target_sms")) {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_message) + replaceAll);
                } else {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_dial) + replaceAll);
                }
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.SortAdapter.6
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replaceAll));
                            if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent)) {
                                SortAdapter.this.mContext.startActivity(intent);
                                return;
                            } else {
                                ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                                return;
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replaceAll));
                        if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent2)) {
                            SortAdapter.this.mContext.startActivity(intent2);
                        } else {
                            ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setCancelable(true);
                iSAlertDialog.show();
            } else {
                ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
            }
        } else if (!IsStringUtil.isEmpty(replaceAll2)) {
            if (BaseStringUtil.isNumeric(replaceAll2)) {
                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this.mContext, 2131886361);
                str.hashCode();
                if (str.equals("target_copy")) {
                    copyPhoneNum(replaceAll2);
                } else if (str.equals("target_sms")) {
                    iSAlertDialog2.setMessage(this.mContext.getString(R.string.alert_message) + replaceAll2);
                } else {
                    iSAlertDialog2.setMessage(this.mContext.getString(R.string.alert_dial) + replaceAll2);
                }
                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.SortAdapter.7
                    public void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                        iSAlertDialog3.dismiss();
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replaceAll2));
                            if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent)) {
                                SortAdapter.this.mContext.startActivity(intent);
                                return;
                            } else {
                                ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                                return;
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replaceAll2));
                        if (AppInfoUtil.isIntentAvaileble(SortAdapter.this.mContext, intent2)) {
                            SortAdapter.this.mContext.startActivity(intent2);
                        } else {
                            ToastUtil.showToast(SortAdapter.this.mContext, 2131820715);
                        }
                    }
                });
                iSAlertDialog2.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog2.setCancelable(true);
                iSAlertDialog2.show();
                return;
            }
            ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
        } else {
            ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMoreBtn(View view, final PersonBean personBean) {
        final PopupWindow popupWindow = new PopupWindow(this.mContext);
        View inflate = ((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(R.layout.getphoto, (ViewGroup) null);
        Button button = (Button) inflate.findViewById(R.id.btn_take_photo);
        Button button2 = (Button) inflate.findViewById(R.id.btn_pick_photo);
        ((Button) inflate.findViewById(R.id.btn_pick_file)).setVisibility(8);
        button.setText(R.string.alert_sms);
        button2.setText(R.string.alert_copy_number);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SortAdapter.this.m270lambda$showMoreBtn$4$comexampleisadapterSortAdapter(personBean, popupWindow, view2);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SortAdapter.this.m271lambda$showMoreBtn$5$comexampleisadapterSortAdapter(personBean, popupWindow, view2);
            }
        });
        ((Button) inflate.findViewById(2131361909)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.SortAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                popupWindow.dismiss();
            }
        });
        popupWindow.setContentView(inflate);
        popupWindow.setWidth(-1);
        popupWindow.setHeight(-2);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.showAtLocation(view, 81, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showMoreBtn$4$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m270lambda$showMoreBtn$4$comexampleisadapterSortAdapter(PersonBean personBean, PopupWindow popupWindow, View view) {
        showDialog("target_sms", personBean);
        popupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showMoreBtn$5$com-example-is-adapter-SortAdapter  reason: not valid java name */
    public /* synthetic */ void m271lambda$showMoreBtn$5$comexampleisadapterSortAdapter(PersonBean personBean, PopupWindow popupWindow, View view) {
        showDialog("target_copy", personBean);
        popupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void copyPhoneNum(String str) {
        ((ClipboardManager) this.mContext.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        ToastUtil.showToast(this.mContext, (int) R.string.copy_finish);
    }

    private void gotoHxSingleChat(final String str, final String str2, String str3, final String str4) {
        if (EMClient.getInstance().isConnected()) {
            ChattingActivity.startSignChat(this.mContext, str, str2, str4);
            return;
        }
        final ProgressDialog progressDialog = new ProgressDialog(this.mContext);
        progressDialog.setMessage(this.mContext.getString(R.string.chat_init_loading));
        progressDialog.setCancelable(true);
        progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", str2);
        hashMap.put("userid", str);
        hashMap.put("slid", str3);
        ChatOperationUtil.initChat(this.mContext, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.adapter.SortAdapter.8
            public void onProgress() {
            }

            public void onSuccess() {
                progressDialog.dismiss();
                ChattingActivity.startSignChat(SortAdapter.this.mContext, str, str2, str4);
            }

            public void onFail() {
                progressDialog.dismiss();
                ToastUtil.showToast(SortAdapter.this.mContext, 2131821470);
            }
        });
    }
}