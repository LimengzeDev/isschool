package com.example.is.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.activities.chat.ChatAddFriendActivity;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.myis.ISFirstWebviewActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatShareUtil;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseFragmentSimple;
import com.xckj.base.base.IBaseView;
import com.xckj.base.bean.dbbean.DBUserInfo;
import com.xckj.base.db.UserInfoDao;
import com.xckj.isptchat.ui.EaseConversationListFragment;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONObject;

public class ChatFragment extends BaseFragmentSimple {
    private static final int PHOTO = 1;
    private static final int TAKE_PICTURE = 2;
    ImageButton backButton;
    private String chatId;
    private String chatImage;
    private String chatName;
    LinearLayout contentView;
    private EaseConversationListFragment conversationFragment;
    private Fragment friendListFragment;
    private ChatGroupListFragment groupListFragment;
    RelativeLayout layout;
    RelativeLayout layoutConversation;
    FrameLayout layoutConversationList;
    RelativeLayout layoutFriend;
    RelativeLayout layoutGroup;
    RelativeLayout layoutPhoneContact;
    private LoginResultInfoBean loginInfo;
    private String navicolor;
    private Fragment phoneContactsFragment;
    RelativeLayout rightButton2;
    TextView rightButton2Content;
    RelativeLayout rightButton3;
    RelativeLayout rightButton4;
    private String schoolID;
    private String schoolIP;
    TextView title;
    private String userID;
    private String userType;
    private View view;
    private boolean contactVisibile = true;
    private String localTempImgFileName = System.currentTimeMillis() + ".jpg";
    private View.OnClickListener mClickListener = new AnonymousClass3();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface OnMultipleGroupListener {
        void changeBtnText(int i);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = layoutInflater.inflate(R.layout.fragment_chat, viewGroup, false);
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        this.loginInfo = loginInfo;
        this.navicolor = loginInfo.getNavicolor();
        this.schoolID = this.loginInfo.getSchoolID();
        this.userID = this.loginInfo.getUserID();
        this.chatName = this.loginInfo.getChatName();
        this.chatId = this.loginInfo.getChatID();
        this.chatImage = this.loginInfo.getUserImage();
        this.userType = this.loginInfo.getUserType();
        this.schoolIP = this.loginInfo.getSchoolIp();
        this.contactVisibile = this.loginInfo.getContactVisibility();
        findViews();
        initViews();
        setFragment(0);
        return this.view;
    }

    private void initViews() {
        if (!(getActivity() instanceof ChatActivity)) {
            this.backButton.setVisibility(8);
        }
        if (this.contactVisibile) {
            this.layoutPhoneContact.setVisibility(0);
        } else {
            this.layoutPhoneContact.setVisibility(8);
        }
        if (this.userType.equals("教师")) {
            this.rightButton3.setVisibility(0);
        } else {
            this.rightButton3.setVisibility(8);
        }
        this.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.ChatFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatFragment.this.getActivity().finish();
            }
        });
        this.rightButton2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.ChatFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ChatFragment.this.groupListFragment == null || ChatFragment.this.groupListFragment.isHidden()) {
                    return;
                }
                ChatFragment.this.groupListFragment.clickChangeState(ChatFragment.this.groupListFragment.getMultipleState());
            }
        });
        this.rightButton3.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.ChatFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatFragment.this.m282lambda$initViews$0$comexampleisfragmentsChatFragment(view);
            }
        });
        this.rightButton4.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.fragments.ChatFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatFragment.this.m283lambda$initViews$1$comexampleisfragmentsChatFragment(view);
            }
        });
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
        }
        StatusBarUtil.initSystemBar(getActivity(), this.layout);
        if (getActivity() != null && (getActivity() instanceof TabActivity)) {
            ((TabActivity) getActivity()).changeTabColor();
        }
        this.layoutConversation.setOnClickListener(this.mClickListener);
        this.layoutFriend.setOnClickListener(this.mClickListener);
        this.layoutGroup.setOnClickListener(this.mClickListener);
        this.layoutPhoneContact.setOnClickListener(this.mClickListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initViews$0$com-example-is-fragments-ChatFragment  reason: not valid java name */
    public /* synthetic */ void m282lambda$initViews$0$comexampleisfragmentsChatFragment(View view) {
        ISFirstWebviewActivity.startActivityForResultWithUrl((Fragment) this, this.schoolIP + getString(R.string.view_create_chat_group), "", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-fragments-ChatFragment  reason: not valid java name */
    public /* synthetic */ void m283lambda$initViews$1$comexampleisfragmentsChatFragment(View view) {
        startActivity(new Intent(getActivity(), ChatAddFriendActivity.class));
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            String navicolor = this.loginInfo.getNavicolor();
            this.navicolor = navicolor;
            if (navicolor != null && navicolor.contains("0x")) {
                this.navicolor = this.navicolor.replace("0x", "#");
            } else {
                this.layout.setBackgroundColor(UIUtils.getColor(getContext(), (int) R.color.zhuangtailan));
            }
            if (getActivity() != null && (getActivity() instanceof TabActivity)) {
                ((TabActivity) getActivity()).changeTabColor();
            }
        }
        super.onHiddenChanged(z);
    }

    private void findViews() {
        this.backButton = (ImageButton) this.view.findViewById(2131362903);
        this.title = (TextView) this.view.findViewById(R.id.title_txt);
        this.rightButton2 = (RelativeLayout) this.view.findViewById(R.id.right_button2);
        this.rightButton3 = (RelativeLayout) this.view.findViewById(R.id.right_button3);
        this.rightButton4 = (RelativeLayout) this.view.findViewById(R.id.right_button4);
        this.rightButton2Content = (TextView) this.view.findViewById(R.id.right_button2_btn);
        this.contentView = (LinearLayout) this.view.findViewById(R.id.layout_chat);
        this.layout = (RelativeLayout) this.view.findViewById(R.id.custom_title_bar);
        this.layoutConversationList = (FrameLayout) this.view.findViewById(R.id.layout_frame);
        this.layoutConversation = (RelativeLayout) this.view.findViewById(R.id.layout_conversation);
        this.layoutFriend = (RelativeLayout) this.view.findViewById(R.id.layout_friend);
        this.layoutGroup = (RelativeLayout) this.view.findViewById(R.id.layout_group);
        this.layoutPhoneContact = (RelativeLayout) this.view.findViewById(R.id.layout_phone_contact);
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r7v27, types: [androidx.fragment.app.Fragment, com.example.is.fragments.ChatGroupListFragment] */
    public void setFragment(int i) {
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        hideFragment(beginTransaction);
        if (i == 0) {
            if (this.userType.equals("教师")) {
                this.rightButton3.setVisibility(0);
            } else {
                this.rightButton3.setVisibility(8);
            }
            this.rightButton4.setVisibility(8);
            this.rightButton2.setVisibility(8);
            Fragment fragment = this.conversationFragment;
            if (fragment == null) {
                this.conversationFragment = new EaseConversationListFragment();
                initConversationFragment();
                beginTransaction.add(R.id.layout_frame, this.conversationFragment);
            } else {
                beginTransaction.show(fragment);
            }
            this.conversationFragment.setConversationListItemClickListener(new EaseConversationListFragment.EaseConversationListItemClickListener() { // from class: com.example.is.fragments.ChatFragment$$ExternalSyntheticLambda3
                public final void onListItemClicked(EMConversation eMConversation) {
                    ChatFragment.this.m284lambda$setFragment$2$comexampleisfragmentsChatFragment(eMConversation);
                }
            });
            this.title.setText(getString(R.string.chat_title_conversation));
        } else if (i == 1) {
            this.rightButton3.setVisibility(8);
            this.rightButton4.setVisibility(0);
            this.rightButton2.setVisibility(8);
            Fragment fragment2 = this.friendListFragment;
            if (fragment2 == null) {
                IBaseView friendListFragment = new FriendListFragment();
                this.friendListFragment = friendListFragment;
                beginTransaction.add(R.id.layout_frame, (Fragment) friendListFragment);
            } else {
                beginTransaction.show(fragment2);
            }
            this.title.setText(getString(R.string.chat_title_friend));
        } else if (i == 2) {
            if (ChatShareUtil.NEED_SEND_TO_CHAT) {
                this.rightButton3.setVisibility(8);
                this.rightButton2.setVisibility(0);
            } else {
                this.rightButton2.setVisibility(8);
                if (this.userType.equals("教师")) {
                    this.rightButton3.setVisibility(0);
                } else {
                    this.rightButton3.setVisibility(8);
                }
            }
            this.rightButton4.setVisibility(8);
            BaseFragmentSimple baseFragmentSimple = this.groupListFragment;
            if (baseFragmentSimple == null) {
                ?? chatGroupListFragment = new ChatGroupListFragment();
                this.groupListFragment = chatGroupListFragment;
                beginTransaction.add(R.id.layout_frame, (Fragment) chatGroupListFragment);
                this.groupListFragment.setOnTitleChangeListener(new OnMultipleGroupListener() { // from class: com.example.is.fragments.ChatFragment$$ExternalSyntheticLambda2
                    @Override // com.example.is.fragments.ChatFragment.OnMultipleGroupListener
                    public final void changeBtnText(int i2) {
                        ChatFragment.this.m286lambda$setFragment$4$comexampleisfragmentsChatFragment(i2);
                    }
                });
            } else {
                beginTransaction.show(baseFragmentSimple);
            }
            this.title.setText(getString(R.string.chat_title_group));
        } else if (i == 3) {
            this.rightButton3.setVisibility(8);
            this.rightButton4.setVisibility(8);
            this.rightButton2.setVisibility(8);
            Fragment fragment3 = this.phoneContactsFragment;
            if (fragment3 == null) {
                IBaseView phoneContactFragment = new PhoneContactFragment();
                this.phoneContactsFragment = phoneContactFragment;
                beginTransaction.add((int) R.id.layout_frame, (Fragment) phoneContactFragment);
                Bundle bundle = new Bundle();
                bundle.putBoolean("needTitle", false);
                bundle.putBoolean("needBack", false);
                this.phoneContactsFragment.setArguments(bundle);
            } else {
                beginTransaction.show(fragment3);
            }
            this.title.setText(getString(R.string.chat_title_phone_contact));
        }
        beginTransaction.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$setFragment$2$com-example-is-fragments-ChatFragment  reason: not valid java name */
    public /* synthetic */ void m284lambda$setFragment$2$comexampleisfragmentsChatFragment(EMConversation eMConversation) {
        if (eMConversation.getType() == EMConversation.EMConversationType.GroupChat) {
            try {
                ChattingActivity.startGroupChat(this, eMConversation.conversationId(), EMClient.getInstance().groupManager().getGroup(eMConversation.conversationId()).getGroupName());
            } catch (Exception e) {
                e.printStackTrace();
                showToastMsg(R.string.chat_friend_cannot_chat);
            }
        } else {
            String extField = eMConversation.getExtField();
            if (TextUtils.isEmpty(extField)) {
                ChattingActivity.startSignChat(getActivity(), eMConversation.conversationId(), eMConversation.conversationId(), "");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(extField);
                    String string = jSONObject.getString("toNick");
                    String string2 = jSONObject.getString("toImg");
                    if (!IsStringUtil.isEmpty(string)) {
                        ChattingActivity.startSignChat(getActivity(), eMConversation.conversationId(), string, string2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    showToastMsg(R.string.chat_friend_cannot_chat);
                }
            }
        }
        Log.e("cjqlog", "onListItemClicked ");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setFragment$4$com-example-is-fragments-ChatFragment  reason: not valid java name */
    public /* synthetic */ void m286lambda$setFragment$4$comexampleisfragmentsChatFragment(final int i) {
        if (getActivity() == null || !isAdded()) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.ChatFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                ChatFragment.this.m285lambda$setFragment$3$comexampleisfragmentsChatFragment(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setFragment$3$com-example-is-fragments-ChatFragment  reason: not valid java name */
    public /* synthetic */ void m285lambda$setFragment$3$comexampleisfragmentsChatFragment(int i) {
        if (i == 0) {
            this.rightButton2Content.setText(R.string.multiple);
        } else if (i == 1) {
            this.rightButton2Content.setText(R.string.radio);
        } else if (i != 2) {
        } else {
            this.rightButton2Content.setText(R.string.send);
        }
    }

    private void hideFragment(FragmentTransaction fragmentTransaction) {
        Fragment fragment = this.conversationFragment;
        if (fragment != null) {
            fragmentTransaction.hide(fragment);
        }
        Fragment fragment2 = this.friendListFragment;
        if (fragment2 != null) {
            fragmentTransaction.hide(fragment2);
        }
        BaseFragmentSimple baseFragmentSimple = this.groupListFragment;
        if (baseFragmentSimple != null) {
            fragmentTransaction.hide(baseFragmentSimple);
        }
        Fragment fragment3 = this.phoneContactsFragment;
        if (fragment3 != null) {
            fragmentTransaction.hide(fragment3);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ChatGroupListFragment chatGroupListFragment;
        ChatGroupListFragment chatGroupListFragment2;
        if (i != 23519) {
            if (i == 35624 && i2 == -1 && (chatGroupListFragment2 = this.groupListFragment) != null) {
                chatGroupListFragment2.refresh();
            }
        } else if (i2 == -1 && (chatGroupListFragment = this.groupListFragment) != null) {
            chatGroupListFragment.refresh();
        }
        super.onActivityResult(i, i2, intent);
    }

    /* renamed from: com.example.is.fragments.ChatFragment$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass3 implements View.OnClickListener {
        AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btn_take_photo /* 2131361945 */:
                    if (ContextCompat.checkSelfPermission(ChatFragment.this.getActivity(), "android.permission.CAMERA") != 0 || ContextCompat.checkSelfPermission(ChatFragment.this.getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        PermissionDialog.showPermissionDialog(ChatFragment.this.getActivity(), ChatFragment.this.getString(2131821555), new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ChatFragment.3.1
                            public void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                                iSAlertDialog.dismiss();
                                AndPermission.with(ChatFragment.this.getContext()).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}).onGranted(new Action() { // from class: com.example.is.fragments.ChatFragment.3.1.2
                                    public void onAction(List<String> list) {
                                        ChatFragment.this.photo();
                                    }
                                }).onDenied(new Action() { // from class: com.example.is.fragments.ChatFragment.3.1.1
                                    public void onAction(List<String> list) {
                                        if (AndPermission.hasAlwaysDeniedPermission(ChatFragment.this.getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})) {
                                            final SettingService permissionSetting = AndPermission.permissionSetting(ChatFragment.this.getContext());
                                            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(ChatFragment.this.getContext(), 2131886361);
                                            iSAlertDialog2.setTitle(2131822020);
                                            iSAlertDialog2.setMessage(ChatFragment.this.getContext().getString(2131821555));
                                            iSAlertDialog2.setCancelable(false);
                                            iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ChatFragment.3.1.1.1
                                                public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                    iSAlertDialog3.dismiss();
                                                    permissionSetting.execute();
                                                }
                                            });
                                            iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ChatFragment.3.1.1.2
                                                public void OnClick(ISAlertDialog iSAlertDialog3, View view3) {
                                                    iSAlertDialog3.dismiss();
                                                    permissionSetting.cancel();
                                                }
                                            });
                                            iSAlertDialog2.show();
                                            return;
                                        }
                                        ToastUtil.showToast(ChatFragment.this.getContext(), 2131821555);
                                    }
                                }).start();
                            }
                        }, (ISAlertDialog.OnClickListener) null);
                        return;
                    } else {
                        ChatFragment.this.photo();
                        return;
                    }
                case R.id.layout_conversation /* 2131362377 */:
                    ChatFragment.this.setFragment(0);
                    return;
                case R.id.layout_friend /* 2131362380 */:
                    ChatFragment.this.setFragment(1);
                    return;
                case R.id.layout_group /* 2131362384 */:
                    ChatFragment.this.setFragment(2);
                    return;
                case R.id.layout_phone_contact /* 2131362398 */:
                    ChatFragment.this.setFragment(3);
                    return;
                default:
                    return;
            }
        }
    }

    public void photo() {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/");
                if (!file.exists()) {
                    file.mkdirs();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                intent.putExtra("orientation", 0);
                intent.putExtra("android.intent.extra.videoQuality", 1);
                intent.putExtra("output", FileUtils.getFileUri(getContext(), new File(file, this.localTempImgFileName)));
                startActivityForResult(intent, 1);
                return;
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                showToastMsg(R.string.toast_not_mulv);
                return;
            }
        }
        showToastMsg(R.string.toast_not_neicun);
    }

    private void initConversationFragment() {
        EaseConversationListFragment easeConversationListFragment = this.conversationFragment;
        if (easeConversationListFragment == null) {
            return;
        }
        easeConversationListFragment.setConversationInter(new EaseConversationListFragment.EaseConversationExtAddInter() { // from class: com.example.is.fragments.ChatFragment.4
            public List<EMConversation> addExt(List<EMConversation> list) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    EMConversation eMConversation = list.get(i);
                    if (!eMConversation.isGroup()) {
                        String extField = eMConversation.getExtField();
                        if (extField == null) {
                            ChatFragment.this.setConversationExtFromDb(eMConversation);
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(extField);
                                String string = jSONObject.getString("toNick");
                                String string2 = jSONObject.getString("toImg");
                                if (IsStringUtil.isEmpty(string) || string.equals("null") || IsStringUtil.isEmpty(string2) || string2.equals("null")) {
                                    ChatFragment.this.setConversationExtFromDb(eMConversation);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                ChatFragment.this.setConversationExtFromDb(eMConversation);
                            }
                        }
                        arrayList.add(eMConversation);
                    }
                }
                return arrayList;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConversationExtFromDb(EMConversation eMConversation) {
        DBUserInfo dBUserInfo = (DBUserInfo) ISApplication.getDaoSession(getContext()).queryBuilder(DBUserInfo.class).where(UserInfoDao.Properties.userID.eq(eMConversation.conversationId().toUpperCase()), new WhereCondition[0]).unique();
        if (dBUserInfo != null) {
            eMConversation.setExtField("{\"to\":\"" + dBUserInfo.getUserid() + "\",\"toNick\":\"" + dBUserInfo.getUsername() + "\",\"toImg\":\"" + dBUserInfo.getUserimage() + "\"}");
            return;
        }
        List searchMsgFromDB = eMConversation.searchMsgFromDB(eMConversation.getLastMessage().getMsgTime(), (int) ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, EMConversation.EMSearchDirection.UP);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(searchMsgFromDB);
        arrayList.add(eMConversation.getLastMessage());
        for (int i = 0; i < arrayList.size(); i++) {
            EMMessage eMMessage = (EMMessage) arrayList.get(i);
            String stringAttribute = eMMessage.getStringAttribute("ChatUserId", "");
            if (!stringAttribute.equals(this.chatId)) {
                String stringAttribute2 = eMMessage.getStringAttribute("ChatUserNick", "");
                String stringAttribute3 = eMMessage.getStringAttribute("ChatUserPic", "");
                eMConversation.setExtField("{\"to\":\"" + stringAttribute + "\",\"toNick\":\"" + stringAttribute2 + "\",\"toImg\":\"" + stringAttribute3 + "\"}");
                return;
            }
        }
    }
}