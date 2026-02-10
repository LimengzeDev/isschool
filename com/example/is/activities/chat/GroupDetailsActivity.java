package com.example.is.activities.chat;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alipay.sdk.sys.a;
import com.bumptech.glide.Glide;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.chat.GroupDetailsActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.chat.GroupUserInfoDomain;
import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.ChatSwitchButton;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GroupDetailsActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final String GROUP_NO_PUSH = "0";
    private static final String GROUP_PUSH = "1";
    private static final int REQUEST_CODE_ADD_USER = 0;
    private static final int REQUEST_CODE_EDIT_GROUPNAME = 5;
    private static final int REQUEST_CODE_EXIT = 1;
    private static final int REQUEST_CODE_EXIT_DELETE = 2;
    private static final String TAG = "GroupDetailsActivity";
    private List<String> NoDisturbList;
    private GridAdapter adapter;
    private TextView deleteGroupBtn;
    private TextView editGroupBtn;
    private EMGroup group;
    private String groupId;
    private RelativeLayout groupMessageLayout;
    private RelativeLayout groupMessageWhiteLayout;
    private TextView groupNameView;
    private boolean isGroupAdmin;
    private ProgressDialog progressDialog;
    private String schoolID;
    private String schoolIP;
    private ChatSwitchButton switchButton;
    private RelativeLayout totalSilenceLayout;
    private ChatSwitchButton totalSilenceSwitchButton;
    private String userChatID;
    private boolean loadAll = false;
    String st = "";
    private int personNumber = 0;
    private List<GroupUserInfoDomain> groupList = new ArrayList();
    private boolean mMsgRecFlag = true;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_group_details);
        this.groupMessageLayout = (RelativeLayout) findViewById(R.id.rl_group_message_list);
        this.groupMessageWhiteLayout = (RelativeLayout) findViewById(R.id.rl_white_total_silence);
        this.switchButton = (ChatSwitchButton) findViewById(R.id.switch_btn);
        this.deleteGroupBtn = (TextView) findViewById(R.id.btn_delete_chat_group);
        this.editGroupBtn = (TextView) findViewById(R.id.group_edit);
        this.groupNameView = (TextView) findViewById(R.id.group_name);
        this.totalSilenceLayout = (RelativeLayout) findViewById(R.id.rl_switch_total_silence);
        this.totalSilenceSwitchButton = (ChatSwitchButton) findViewById(R.id.silence_switch_btn);
        this.groupMessageLayout.setOnClickListener(this);
        this.groupMessageWhiteLayout.setOnClickListener(this);
        this.deleteGroupBtn.setOnClickListener(this);
        this.editGroupBtn.setOnClickListener(this);
        this.totalSilenceLayout.setOnClickListener(this);
        ((RelativeLayout) findViewById(R.id.rl_switch_block_groupmsg)).setOnClickListener(this);
        this.deleteGroupBtn.setVisibility(8);
        this.editGroupBtn.setVisibility(8);
        this.totalSilenceLayout.setVisibility(8);
        this.groupMessageWhiteLayout.setVisibility(8);
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userChatID = loginInfo.getChatID();
        this.schoolIP = loginInfo.getSchoolIp();
        if (bundle != null) {
            this.groupId = bundle.getString("groupId");
            this.isGroupAdmin = bundle.getBoolean("isGroupAdmin", false);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.groupId = intent.getStringExtra("groupId");
                this.isGroupAdmin = intent.getBooleanExtra("isGroupAdmin", false);
            }
        }
        if (IsStringUtil.isEmpty(this.groupId)) {
            Toast.makeText((Context) this, (int) R.string.gorup_not_found, 0).show();
            finish();
            return;
        }
        EMGroup group = EMClient.getInstance().groupManager().getGroup(this.groupId);
        this.group = group;
        if (group == null) {
            Toast.makeText((Context) this, (int) R.string.gorup_not_found, 0).show();
            finish();
            return;
        }
        this.loadAll = false;
        getGroupUsers();
        initMsgRecFlags();
        StatusBarUtil.initSystemBar(this, (RelativeLayout) findViewById(R.id.group_detail_title));
        this.st = getResources().getString(R.string.people);
        ((ProgressBar) findViewById(R.id.progressBar)).setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showGridView(List<GroupUserInfoDomain> list) {
        EMGroup eMGroup;
        if (this.personNumber <= 0 || (eMGroup = this.group) == null) {
            showToastMsg(R.string.chat_have_not_more_group_member);
            return;
        }
        if (this.userChatID.equals(eMGroup.getOwner()) || this.isGroupAdmin) {
            this.deleteGroupBtn.setVisibility(0);
            this.editGroupBtn.setVisibility(0);
            this.totalSilenceLayout.setVisibility(0);
            if (EMClient.getInstance().groupManager().getGroup(this.groupId).isAllMemberMuted()) {
                this.totalSilenceSwitchButton.openSwitch();
            } else {
                this.totalSilenceSwitchButton.closeSwitch();
            }
            this.groupMessageWhiteLayout.setVisibility(this.totalSilenceSwitchButton.isSwitchOpen() ? 0 : 8);
        } else {
            this.deleteGroupBtn.setVisibility(8);
            this.editGroupBtn.setVisibility(8);
            this.totalSilenceLayout.setVisibility(8);
            this.groupMessageWhiteLayout.setVisibility(8);
        }
        TextView textView = this.groupNameView;
        textView.setText(String.valueOf(this.group.getGroupName()) + "(" + this.personNumber + this.st);
        GridAdapter gridAdapter = new GridAdapter(this, R.layout.em_grid, list);
        this.adapter = gridAdapter;
        ((GridView) findViewById(R.id.gridview)).setAdapter((ListAdapter) gridAdapter);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("groupId", this.groupId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 35624 && i2 == -1) {
            setResult(-1);
            getGroupUsers();
            return;
        }
        String string = getResources().getString(R.string.being_added);
        String string2 = getResources().getString(R.string.is_quit_the_group_chat);
        String string3 = getResources().getString(R.string.chatting_is_dissolution);
        getResources().getString(R.string.are_empty_group_of_news);
        getResources().getString(R.string.is_modify_the_group_name);
        getResources().getString(R.string.Modify_the_group_name_successful);
        getResources().getString(R.string.change_the_group_name_failed_please);
        if (i2 == -1) {
            if (this.progressDialog == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.progressDialog = progressDialog;
                progressDialog.setMessage(string);
                this.progressDialog.setCanceledOnTouchOutside(false);
            }
            if (i == 0) {
                intent.getStringArrayExtra("newmembers");
                this.progressDialog.setMessage(string);
                this.progressDialog.show();
            } else if (i == 1) {
                this.progressDialog.setMessage(string2);
                this.progressDialog.show();
            } else if (i != 2) {
            } else {
                this.progressDialog.setMessage(string3);
                this.progressDialog.show();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_delete_chat_group /* 2131361915 */:
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
                iSAlertDialog.setTitle(getString(2131820695));
                iSAlertDialog.setMessage(getString(R.string.chat_group_delete_alert));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.chat.GroupDetailsActivity$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        GroupDetailsActivity.this.m60lambda$onClick$0$comexampleisactivitieschatGroupDetailsActivity(iSAlertDialog2, view2);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.show();
                return;
            case R.id.group_edit /* 2131362233 */:
                ISFirstWebviewActivity.startActivityForResultWithUrl((Activity) this, this.schoolIP + getString(R.string.view_create_chat_group), "groupChatId=" + this.group.getDescription(), "");
                return;
            case R.id.rl_group_message_list /* 2131362658 */:
                ISFirstWebviewActivity.startActivityWithUrl(this, this.schoolIP + ISUrlConstant.CHAT_GROUP_MESSAGE_LIST, "chatroomid=" + this.group.getGroupId(), "");
                return;
            case R.id.rl_switch_block_groupmsg /* 2131362664 */:
                toggleBlockGroup();
                return;
            case R.id.rl_switch_total_silence /* 2131362665 */:
                totalSilence(this.totalSilenceSwitchButton.isSwitchOpen());
                return;
            case R.id.rl_white_total_silence /* 2131362667 */:
                ChatSilenceWhiteActivity.startMyActivity(this, this.groupId);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onClick$0$com-example-is-activities-chat-GroupDetailsActivity  reason: not valid java name */
    public /* synthetic */ void m60lambda$onClick$0$comexampleisactivitieschatGroupDetailsActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        deleteGroup();
    }

    private void deleteGroup() {
        showLoading(R.string.chatting_is_dissolution, false);
        HashMap hashMap = new HashMap();
        hashMap.put("chatUserId", this.userChatID);
        hashMap.put("chatRoomId", this.groupId);
        ISHttpUtils.HttpStatusPostRequest(this.schoolIP + getString(R.string.method_delete_chat_group), hashMap, new ISHttpCallback() { // from class: com.example.is.activities.chat.GroupDetailsActivity.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str) {
                GroupDetailsActivity.this.hideLoading();
                GroupDetailsActivity.this.showToastMsg(R.string.chat_group_delete_success);
                GroupDetailsActivity.this.setResult(-1);
                GroupDetailsActivity.this.finish();
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str) {
                GroupDetailsActivity.this.hideLoading();
                GroupDetailsActivity.this.showToastMsg(str);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                GroupDetailsActivity.this.hideLoading();
                GroupDetailsActivity.this.showToastMsg(i);
            }
        });
    }

    private void toggleBlockGroup() {
        new Thread(new Runnable() { // from class: com.example.is.activities.chat.GroupDetailsActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GroupDetailsActivity.this.m63lambda$toggleBlockGroup$1$comexampleisactivitieschatGroupDetailsActivity();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$toggleBlockGroup$1$com-example-is-activities-chat-GroupDetailsActivity  reason: not valid java name */
    public /* synthetic */ void m63lambda$toggleBlockGroup$1$comexampleisactivitieschatGroupDetailsActivity() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.groupId);
            if (this.switchButton.isSwitchOpen()) {
                Log.d(TAG, "change to unblock group msg");
                EMClient.getInstance().pushManager().updatePushServiceForGroup(arrayList, false);
            } else {
                Log.d(TAG, "change to block group msg");
                EMClient.getInstance().pushManager().updatePushServiceForGroup(arrayList, true);
            }
            initMsgRecFlags();
        } catch (HyphenateException e) {
            e.printStackTrace();
        }
    }

    private void totalSilence(final boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("slid", this.schoolID);
        hashMap.put("groupChatId", String.valueOf(this.groupId));
        hashMap.put("userId", this.userChatID);
        hashMap.put("ConfirmCancel", Integer.valueOf(z ? 1 : 0));
        ISHttpUtils.post(this.schoolIP + getString(R.string.method_group_total_silence), null, hashMap, new CommonHttpCallback<FlagJsonBean>() { // from class: com.example.is.activities.chat.GroupDetailsActivity.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onSuccess(final FlagJsonBean flagJsonBean) {
                GroupDetailsActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.chat.GroupDetailsActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (flagJsonBean.isFlag() == z) {
                            GroupDetailsActivity.this.setSilenceSwitch(false);
                        } else {
                            GroupDetailsActivity.this.setSilenceSwitch(true);
                        }
                        if (flagJsonBean.isFlag()) {
                            return;
                        }
                        GroupDetailsActivity.this.showToastMsg(flagJsonBean.getMsg());
                    }
                });
            }

            public void onFail(String str, String str2) {
                if (z) {
                    GroupDetailsActivity.this.setSilenceSwitch(true);
                } else {
                    GroupDetailsActivity.this.setSilenceSwitch(false);
                }
                GroupDetailsActivity.this.showToastMsg(str);
            }

            public void onFail(int i, String str) {
                if (z) {
                    GroupDetailsActivity.this.setSilenceSwitch(true);
                } else {
                    GroupDetailsActivity.this.setSilenceSwitch(false);
                }
                GroupDetailsActivity.this.showToastMsg(i);
            }

            public void onProgress(double d) {
                Log.e("cjqlog", "onProgress " + d);
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSilenceSwitch(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.chat.GroupDetailsActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                GroupDetailsActivity.this.m62lambda$setSilenceSwitch$2$comexampleisactivitieschatGroupDetailsActivity(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setSilenceSwitch$2$com-example-is-activities-chat-GroupDetailsActivity  reason: not valid java name */
    public /* synthetic */ void m62lambda$setSilenceSwitch$2$comexampleisactivitieschatGroupDetailsActivity(boolean z) {
        if (z) {
            this.totalSilenceSwitchButton.openSwitch();
            this.groupMessageWhiteLayout.setVisibility(0);
            return;
        }
        this.totalSilenceSwitchButton.closeSwitch();
        this.groupMessageWhiteLayout.setVisibility(8);
    }

    private void initMsgRecFlags() {
        List<String> noPushGroups = EMClient.getInstance().pushManager().getNoPushGroups();
        this.NoDisturbList = noPushGroups;
        if (noPushGroups == null) {
            this.NoDisturbList = new ArrayList();
        }
        boolean contains = this.NoDisturbList.contains(this.groupId);
        this.mMsgRecFlag = contains;
        setMsgRecTypeLabel(contains);
    }

    private void setMsgRecTypeLabel(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.chat.GroupDetailsActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                GroupDetailsActivity.this.m61lambda$setMsgRecTypeLabel$3$comexampleisactivitieschatGroupDetailsActivity(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setMsgRecTypeLabel$3$com-example-is-activities-chat-GroupDetailsActivity  reason: not valid java name */
    public /* synthetic */ void m61lambda$setMsgRecTypeLabel$3$comexampleisactivitieschatGroupDetailsActivity(boolean z) {
        if (z) {
            this.switchButton.openSwitch();
        } else {
            this.switchButton.closeSwitch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class GridAdapter extends ArrayAdapter<GroupUserInfoDomain> {
        private Context context;
        boolean isInDeleteMode;
        private List<GroupUserInfoDomain> objects;
        private int res;

        GridAdapter(Context context, int i, List<GroupUserInfoDomain> list) {
            super(context, i, list);
            this.objects = list;
            this.context = context;
            this.res = i;
            this.isInDeleteMode = false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            ViewHolder viewHolder2;
            if (i == this.objects.size()) {
                if (view == null) {
                    viewHolder2 = new ViewHolder();
                    view = LayoutInflater.from(getContext()).inflate(this.res, (ViewGroup) null);
                    viewHolder2.imageView = (ISAvatarImageView) view.findViewById(R.id.iv_avatar);
                    viewHolder2.textView = (TextView) view.findViewById(R.id.tv_name);
                    view.setTag(viewHolder2);
                } else {
                    viewHolder2 = (ViewHolder) view.getTag();
                }
                if (GroupDetailsActivity.this.loadAll) {
                    viewHolder2.textView.setVisibility(4);
                    viewHolder2.imageView.setVisibility(4);
                } else {
                    viewHolder2.textView.setVisibility(0);
                    viewHolder2.imageView.setVisibility(0);
                    Glide.with(this.context).load(Integer.valueOf((int) R.drawable.chat_group_member_more)).centerCrop().into((ImageView) viewHolder2.imageView);
                    viewHolder2.textView.setText(R.string.chat_all_group_users);
                    viewHolder2.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.GroupDetailsActivity.GridAdapter.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            GroupDetailsActivity.this.loadAll = true;
                            GroupDetailsActivity.this.getGroupUsers();
                        }
                    });
                }
                return view;
            }
            GroupUserInfoDomain item = getItem(i);
            if (item != null) {
                if (view == null) {
                    ViewHolder viewHolder3 = new ViewHolder();
                    View inflate = LayoutInflater.from(getContext()).inflate(this.res, (ViewGroup) null);
                    viewHolder3.imageView = (ISAvatarImageView) inflate.findViewById(R.id.iv_avatar);
                    viewHolder3.textView = (TextView) inflate.findViewById(R.id.tv_name);
                    inflate.setTag(viewHolder3);
                    viewHolder = viewHolder3;
                    view = inflate;
                } else {
                    viewHolder = (ViewHolder) view.getTag();
                }
                final String userName = item.getUserName();
                final String userImg = item.getUserImg();
                final String userID = item.getUserID();
                int badgeColor = item.getBadgeColor();
                String badgeText = item.getBadgeText();
                view.setVisibility(0);
                ((LinearLayout) view.findViewById(R.id.button_avatar)).setVisibility(0);
                viewHolder.textView.setVisibility(0);
                viewHolder.imageView.setVisibility(0);
                viewHolder.textView.setText(userName);
                ImageViewSetUtil.setISUserAvater(getContext(), viewHolder.imageView, new UserHeadBean(userID, userName, userImg, badgeText, badgeColor));
                viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.chat.GroupDetailsActivity.GridAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("huanxinID", userID);
                        hashMap.put("huanxinNick", userName);
                        hashMap.put("huanxinImg", userImg);
                        hashMap.put("chatGroupId", String.valueOf(GroupDetailsActivity.this.groupId));
                        hashMap.put(a.f, "24678221");
                        ChatOperationUtil.gotoUserInfo(GroupDetailsActivity.this.schoolIP, hashMap, GroupDetailsActivity.this);
                    }
                });
            }
            return view;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            return super.getCount() + 1;
        }
    }

    public void back(View view) {
        finish();
    }

    public void onBackPressed() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super.onDestroy();
        ActivityController.finishSingleActivity(this);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        ISAvatarImageView imageView;
        TextView textView;

        private ViewHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getGroupUsers() {
        showLoading(2131821266, true);
        HashMap hashMap = new HashMap();
        boolean z = this.loadAll;
        hashMap.put("slid", this.schoolID);
        hashMap.put("chatroomid", String.valueOf(this.groupId));
        hashMap.put("pageNo", String.valueOf(z ? 1 : 0));
        hashMap.put(a.f, "24678221");
        ISHttpUtils.get(this.schoolIP + getString(R.string.method_get_group_users), null, hashMap, new CommonHttpCallback<ChatGroupDetailsJsonBean>() { // from class: com.example.is.activities.chat.GroupDetailsActivity.3
            public void onCancelled() {
            }

            public void onSuccess(ChatGroupDetailsJsonBean chatGroupDetailsJsonBean) {
                String[] split;
                String str;
                String[] split2;
                GroupDetailsActivity.this.groupList.clear();
                try {
                    int count = chatGroupDetailsJsonBean.getCount();
                    ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> list = chatGroupDetailsJsonBean.getList();
                    GroupDetailsActivity.this.personNumber = count;
                    if (count == list.size()) {
                        GroupDetailsActivity.this.loadAll = true;
                    } else if (count < list.size()) {
                        GroupDetailsActivity.this.showToastMsg(2131820918);
                        GroupDetailsActivity.this.groupNameView.setText(2131820918);
                        return;
                    }
                    int i = 0;
                    int i2 = 0;
                    while (i2 < list.size()) {
                        ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean = list.get(i2);
                        String nickname = groupUserJsonBean.getNickname();
                        String photo = groupUserJsonBean.getPhoto();
                        String reguserid = groupUserJsonBean.getReguserid();
                        String badgeColor = groupUserJsonBean.getBadgeColor();
                        String badgeText = groupUserJsonBean.getBadgeText();
                        if (nickname.lastIndexOf("(") > -1) {
                            nickname = nickname.substring(i, nickname.lastIndexOf("("));
                        }
                        if (photo.contains("/isschool/")) {
                            if (photo.split("/isschool/").length == 2) {
                                str = GroupDetailsActivity.this.schoolIP + "/" + split2[1];
                                photo = str;
                            }
                            photo = "";
                        } else if (photo.contains("/isedu/")) {
                            if (photo.split("/isedu/").length == 2) {
                                str = GroupDetailsActivity.this.schoolIP + "/" + split[1];
                                photo = str;
                            }
                            photo = "";
                        }
                        int colorByString = BaseStringUtil.getColorByString(badgeColor);
                        GroupUserInfoDomain groupUserInfoDomain = new GroupUserInfoDomain();
                        groupUserInfoDomain.setUserID(reguserid);
                        groupUserInfoDomain.setUserName(nickname);
                        groupUserInfoDomain.setUserImg(photo);
                        groupUserInfoDomain.setBadgeColor(colorByString);
                        groupUserInfoDomain.setBadgeText(badgeText);
                        GroupDetailsActivity.this.groupList.add(groupUserInfoDomain);
                        i2++;
                        i = 0;
                    }
                    new Thread(new AnonymousClass1()).start();
                    GroupDetailsActivity groupDetailsActivity = GroupDetailsActivity.this;
                    groupDetailsActivity.showGridView(groupDetailsActivity.groupList);
                } catch (Exception e) {
                    e.printStackTrace();
                    GroupDetailsActivity.this.showToastMsg(2131821470);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: com.example.is.activities.chat.GroupDetailsActivity$3$1  reason: invalid class name */
            /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
            public class AnonymousClass1 implements Runnable {
                AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GroupDetailsActivity.this.group = EMClient.getInstance().groupManager().getGroupFromServer(GroupDetailsActivity.this.groupId);
                        GroupDetailsActivity.this.groupNameView.post(new Runnable() { // from class: com.example.is.activities.chat.GroupDetailsActivity$3$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                GroupDetailsActivity.AnonymousClass3.AnonymousClass1.this.m64lambda$run$0$comexampleisactivitieschatGroupDetailsActivity$3$1();
                            }
                        });
                    } catch (HyphenateException e) {
                        e.printStackTrace();
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: lambda$run$0$com-example-is-activities-chat-GroupDetailsActivity$3$1  reason: not valid java name */
                public /* synthetic */ void m64lambda$run$0$comexampleisactivitieschatGroupDetailsActivity$3$1() {
                    TextView textView = GroupDetailsActivity.this.groupNameView;
                    textView.setText(String.valueOf(GroupDetailsActivity.this.group.getGroupName()) + "(" + GroupDetailsActivity.this.personNumber + GroupDetailsActivity.this.st);
                }
            }

            public void onFail(String str, String str2) {
                GroupDetailsActivity.this.showToastMsg(str);
            }

            public void onFail(int i, String str) {
                GroupDetailsActivity.this.showToastMsg(i);
            }

            public void onFinish() {
                GroupDetailsActivity.this.hideLoading();
            }

            public void onProgress(double d) {
                Log.e("cjqlog", "onProgress " + d);
            }
        }, new Object[0]);
    }

    public static void startGroupDetailsActivity(Activity activity, String str, boolean z) {
        Intent intent = new Intent(activity, GroupDetailsActivity.class);
        intent.putExtra("groupId", str);
        intent.putExtra("isGroupAdmin", z);
        activity.startActivityForResult(intent, 15647);
    }
}