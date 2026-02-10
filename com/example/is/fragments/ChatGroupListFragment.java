package com.example.is.fragments;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.example.is.ISApplication;
import com.example.is.ISUrlConstant;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.adapter.ChatGroupAdapter;
import com.example.is.bean.jsonbean.ChatFileJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.fragments.ChatFragment;
import com.example.is.fragments.ChatGroupListFragment;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.pinyin.ChatGroupComparator;
import com.example.is.utils.pinyin.PinYinKit;
import com.google.gson.Gson;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCustomMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.base.BaseFragmentSimple;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.isptchat.ui.EaseGroupListener;
import com.xckj.isptchat.utils.EaseCommonUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.json.JSONException;
import org.json.JSONObject;

public class ChatGroupListFragment extends BaseFragmentSimple {
    private ChatGroupAdapter adapter;
    private ListView groupListView;
    private View groutListView;
    private int multipleState;
    private ISSwipeRefreshLayout refreshView;
    private String schoolId;
    private String schoolIp;
    private ChatFragment.OnMultipleGroupListener titleChangeListener;
    private String userHead;
    private String userId;
    private String userName;
    private ArrayList<EMGroup> groupList = new ArrayList<>();
    public ChatGroupComparator comparator = new ChatGroupComparator();
    protected EaseGroupListener easeGroupListener = new EaseGroupListener() { // from class: com.example.is.fragments.ChatGroupListFragment.7
        public void onUserRemoved(String str, String str2) {
        }

        public void onGroupDestroyed(String str, String str2) {
            ChatGroupListFragment.this.initData();
        }
    };

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.groutListView = layoutInflater.inflate(R.layout.fragment_chat_all_group, viewGroup, false);
        inintViews();
        initData();
        EMClient.getInstance().groupManager().addGroupChangeListener(this.easeGroupListener);
        return this.groutListView;
    }

    public void onDestroy() {
        super.onDestroy();
        EMClient.getInstance().groupManager().removeGroupChangeListener(this.easeGroupListener);
    }

    private void inintViews() {
        EdittextWithClearBtn findViewById = this.groutListView.findViewById(R.id.input_filter_edit);
        this.groupListView = (ListView) this.groutListView.findViewById(R.id.listview_group_list);
        ISSwipeRefreshLayout findViewById2 = this.groutListView.findViewById(R.id.swipe_fresh);
        this.refreshView = findViewById2;
        findViewById2.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.ChatGroupListFragment.1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return ChatGroupListFragment.this.groupListView.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.ChatGroupListFragment.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                ChatGroupListFragment.this.initData();
            }
        });
        this.groupListView.setSelector(new ColorDrawable(0));
        ChatGroupAdapter chatGroupAdapter = new ChatGroupAdapter(getActivity(), this.groupList, new ChatGroupAdapter.OnLayoutClickListener() { // from class: com.example.is.fragments.ChatGroupListFragment$$ExternalSyntheticLambda0
            @Override // com.example.is.adapter.ChatGroupAdapter.OnLayoutClickListener
            public final void onClick(View view, int i) {
                ChatGroupListFragment.this.m287lambda$inintViews$0$comexampleisfragmentsChatGroupListFragment(view, i);
            }
        });
        this.adapter = chatGroupAdapter;
        this.groupListView.setAdapter((ListAdapter) chatGroupAdapter);
        this.groupListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.example.is.fragments.ChatGroupListFragment.3
            private int firstVisibleItem;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (i != 0 || this.firstVisibleItem != 0) {
                    ChatGroupListFragment.this.refreshView.setEnabled(false);
                } else {
                    ChatGroupListFragment.this.refreshView.setEnabled(true);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                this.firstVisibleItem = i;
            }
        });
        findViewById.addTextChangedListener(new TextWatcher() { // from class: com.example.is.fragments.ChatGroupListFragment.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    ChatGroupListFragment.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$inintViews$0$com-example-is-fragments-ChatGroupListFragment  reason: not valid java name */
    public /* synthetic */ void m287lambda$inintViews$0$comexampleisfragmentsChatGroupListFragment(View view, int i) {
        EMGroup eMGroup = this.groupList.get(i);
        if (ChatShareUtil.NEED_SEND_TO_CHAT) {
            int i2 = this.multipleState;
            if (i2 == 0) {
                this.adapter.clean();
                this.adapter.add(eMGroup);
                uploadFile();
                return;
            } else if (i2 == 1 || i2 == 2) {
                if (this.adapter.getSelectList().contains(eMGroup)) {
                    this.adapter.remove(eMGroup);
                } else {
                    this.adapter.add(eMGroup);
                }
                if (this.adapter.getSelectList() != null && this.adapter.getSelectList().size() > 0) {
                    this.multipleState = 2;
                } else {
                    this.multipleState = 1;
                }
                ChatFragment.OnMultipleGroupListener onMultipleGroupListener = this.titleChangeListener;
                if (onMultipleGroupListener != null) {
                    onMultipleGroupListener.changeBtnText(this.multipleState);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        try {
            ChattingActivity.startGroupChat(this, eMGroup.getGroupId(), eMGroup.getGroupName());
        } catch (Exception e) {
            e.printStackTrace();
            showToastMsg(R.string.chat_friend_cannot_chat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        if (getActivity() != null) {
            LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
            this.schoolIp = loginInfo.getSchoolIp();
            this.schoolId = loginInfo.getSchoolID();
            this.userId = loginInfo.getUserID();
            this.userName = loginInfo.getUserName();
            this.userHead = loginInfo.getChatPhoto();
        }
        showLoading(R.string.chat_init_chat_group, false);
        new Thread(new Runnable() { // from class: com.example.is.fragments.ChatGroupListFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ChatGroupListFragment.this.m290lambda$initData$3$comexampleisfragmentsChatGroupListFragment();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$3$com-example-is-fragments-ChatGroupListFragment  reason: not valid java name */
    public /* synthetic */ void m290lambda$initData$3$comexampleisfragmentsChatGroupListFragment() {
        Log.e("cjqlog", "run ");
        try {
            List<EMGroup> joinedGroupsFromServer = EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
            this.groupList.clear();
            for (EMGroup eMGroup : joinedGroupsFromServer) {
                this.groupList.add(EMClient.getInstance().groupManager().getGroupFromServer(eMGroup.getGroupId()));
            }
            if (getActivity() == null || !isAdded()) {
                return;
            }
            getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.ChatGroupListFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ChatGroupListFragment.this.m288lambda$initData$1$comexampleisfragmentsChatGroupListFragment();
                }
            });
        } catch (Exception e) {
            if (getActivity() != null && isAdded()) {
                getActivity().runOnUiThread(new Runnable() { // from class: com.example.is.fragments.ChatGroupListFragment$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatGroupListFragment.this.m289lambda$initData$2$comexampleisfragmentsChatGroupListFragment();
                    }
                });
            }
            e.printStackTrace();
            Log.e("cjqlog", "initData " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$1$com-example-is-fragments-ChatGroupListFragment  reason: not valid java name */
    public /* synthetic */ void m288lambda$initData$1$comexampleisfragmentsChatGroupListFragment() {
        hideLoading();
        this.refreshView.setRefreshing(false);
        Collections.sort(this.groupList, this.comparator);
        this.adapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$2$com-example-is-fragments-ChatGroupListFragment  reason: not valid java name */
    public /* synthetic */ void m289lambda$initData$2$comexampleisfragmentsChatGroupListFragment() {
        hideLoading();
        this.refreshView.setRefreshing(false);
        showToastMsg(2131821470);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 23519 && i2 == -1) {
            refresh();
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        ArrayList<EMGroup> arrayList = new ArrayList<>();
        if (IsStringUtil.isEmpty(str)) {
            arrayList = this.groupList;
        } else {
            arrayList.clear();
            Iterator<EMGroup> it = this.groupList.iterator();
            while (it.hasNext()) {
                EMGroup next = it.next();
                String groupName = next.getGroupName();
                if (groupName.contains(str) || PinYinKit.getPingYin(groupName).startsWith(str) || PinYinKit.getPingYin(groupName).startsWith(str.toUpperCase()) || PinYinKit.getFirstPingYin(groupName).startsWith(str) || PinYinKit.getFirstPingYin(groupName).startsWith(str.toUpperCase())) {
                    arrayList.add(next);
                }
            }
        }
        Collections.sort(arrayList, this.comparator);
        this.adapter.updateListView(arrayList);
    }

    public void refresh() {
        initData();
    }

    public void clickChangeState(int i) {
        if (i == 0) {
            this.multipleState = 1;
            this.adapter.changeSelectState(1);
            ChatFragment.OnMultipleGroupListener onMultipleGroupListener = this.titleChangeListener;
            if (onMultipleGroupListener != null) {
                onMultipleGroupListener.changeBtnText(this.multipleState);
            }
        } else if (i == 1) {
            this.multipleState = 0;
            this.adapter.changeSelectState(0);
            ChatFragment.OnMultipleGroupListener onMultipleGroupListener2 = this.titleChangeListener;
            if (onMultipleGroupListener2 != null) {
                onMultipleGroupListener2.changeBtnText(this.multipleState);
            }
        } else if (i != 2) {
        } else {
            this.multipleState = 0;
            this.adapter.changeSelectState(0);
            ChatFragment.OnMultipleGroupListener onMultipleGroupListener3 = this.titleChangeListener;
            if (onMultipleGroupListener3 != null) {
                onMultipleGroupListener3.changeBtnText(this.multipleState);
            }
            uploadFile();
        }
    }

    private void uploadFile() {
        File file = new File(ChatShareUtil.MSG_DATA_NEED_SEND);
        if (getActivity() == null) {
            return;
        }
        ChatGroupAdapter chatGroupAdapter = this.adapter;
        if (chatGroupAdapter == null || chatGroupAdapter.getSelectList() == null || this.adapter.getSelectList().size() <= 0 || !file.exists() || !file.isFile()) {
            showToastMsg(R.string.toast_no_data);
        } else if (file.length() > 104857600) {
            showToastMsg(R.string.chat_upload_file_too_big);
        } else {
            showLoading(R.string.uploading, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new KeyValue("uploadfile", file));
            arrayList.add(new KeyValue("sl_id", this.schoolId));
            arrayList.add(new KeyValue("userid", this.userId));
            arrayList.add(new KeyValue("conversationId", ArrayList2String(this.adapter.getSelectList())));
            arrayList.add(new KeyValue("version", AppInfoUtil.getVersionName(getActivity())));
            ISHttpUtils.upload(this.schoolIp + ISUrlConstant.CHAT_UPLOAD_FILE_URL_WITH_SCHOOL_IP, null, arrayList, new AnonymousClass5(file), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.fragments.ChatGroupListFragment$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 extends CommonHttpCallback<String> {
        final /* synthetic */ File val$mFile;

        public void onCancelled() {
        }

        public void onProgress(double d) {
        }

        AnonymousClass5(File file) {
            this.val$mFile = file;
        }

        public void onSuccess(String str) {
            ChatFileJsonBean chatFileJsonBean = (ChatFileJsonBean) new Gson().fromJson(str, ChatFileJsonBean.class);
            if (chatFileJsonBean != null && chatFileJsonBean.getResult().equals("success")) {
                int i = 0;
                while (i < chatFileJsonBean.getNoXHW().size()) {
                    ChatGroupListFragment.this.sendChatMessage(chatFileJsonBean.getNoXHW().get(i), chatFileJsonBean, this.val$mFile, chatFileJsonBean.getNoXHWFileTmpId().size() > i ? chatFileJsonBean.getNoXHWFileTmpId().get(i) : "", true);
                    i++;
                }
                Iterator<String> it = chatFileJsonBean.getIsXHW().iterator();
                while (it.hasNext()) {
                    ChatGroupListFragment.this.sendChatMessage(it.next(), chatFileJsonBean, this.val$mFile, "", false);
                }
                ISAlertDialog iSAlertDialog = new ISAlertDialog(ChatGroupListFragment.this.getActivity(), 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(ChatGroupListFragment.this.getString(R.string.chat_transmit_message_success));
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.fragments.ChatGroupListFragment$5$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        ChatGroupListFragment.AnonymousClass5.this.m291lambda$onSuccess$0$comexampleisfragmentsChatGroupListFragment$5(iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
            } else if (chatFileJsonBean != null && chatFileJsonBean.getResult().equals("error")) {
                ChatGroupListFragment.this.showToastMsg(R.string.register_fail);
            } else {
                ChatGroupListFragment.this.showToastMsg(R.string.chat_send_upload_file_fail);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onSuccess$0$com-example-is-fragments-ChatGroupListFragment$5  reason: not valid java name */
        public /* synthetic */ void m291lambda$onSuccess$0$comexampleisfragmentsChatGroupListFragment$5(ISAlertDialog iSAlertDialog, View view) {
            if (ChatGroupListFragment.this.getActivity() != null) {
                iSAlertDialog.dismiss();
                ChatGroupListFragment.this.getActivity().finish();
            }
        }

        public void onFail(String str, String str2) {
            ChatGroupListFragment.this.showToastMsg(str);
        }

        public void onFail(int i, String str) {
            ChatGroupListFragment.this.showToastMsg(i);
        }

        public void onFinish() {
            ChatGroupListFragment.this.hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendChatMessage(String str, ChatFileJsonBean chatFileJsonBean, File file, String str2, boolean z) {
        final EMMessage createSendMessage = EMMessage.createSendMessage(EMMessage.Type.CUSTOM);
        EMCustomMessageBody eMCustomMessageBody = new EMCustomMessageBody("fileMessage");
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("customizeMessageType", "fileMessage");
            hashMap.put("summary", "[文件]");
            hashMap.put("iconUrl", String.valueOf(chatFileJsonBean.getIconUrl()));
            hashMap.put("fileUrl", String.valueOf(chatFileJsonBean.getFileUrl()));
            hashMap.put("fileName", String.valueOf(chatFileJsonBean.getFileName()));
            hashMap.put("fileType", String.valueOf(chatFileJsonBean.getFileType()));
            hashMap.put("fileSize", String.valueOf(chatFileJsonBean.getFileSize()));
            hashMap.put("localPath", String.valueOf(file.getAbsoluteFile()));
            hashMap.put("gcf_tmp_id", String.valueOf(str2));
            eMCustomMessageBody.setParams(hashMap);
            createSendMessage.addBody(eMCustomMessageBody);
            createSendMessage.setTo(str);
            createSendMessage.setChatType(EMMessage.ChatType.GroupChat);
            createSendMessage.setAttribute("ChatUserId", this.userId);
            createSendMessage.setAttribute("ChatUserNick", this.userName);
            createSendMessage.setAttribute("ChatUserPic", this.userHead);
            JSONObject jSONObject = new JSONObject();
            try {
                String messageDigest = EaseCommonUtils.getMessageDigest(createSendMessage, getContext());
                jSONObject.put("em_push_name", "新消息");
                jSONObject.put("em_push_content", this.userName + ":" + messageDigest);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            createSendMessage.setAttribute("em_apns_ext", jSONObject);
            if (z) {
                EMClient.getInstance().chatManager().sendMessage(createSendMessage);
                createSendMessage.setMessageStatusCallback(new EMCallBack() { // from class: com.example.is.fragments.ChatGroupListFragment.6
                    public void onError(int i, String str3) {
                    }

                    public void onProgress(int i, String str3) {
                    }

                    public void onSuccess() {
                        Map params = createSendMessage.getBody().getParams();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("sl_id", ChatGroupListFragment.this.schoolId);
                        hashMap2.put("gcf_tmp_id", params.get("gcf_tmp_id"));
                        hashMap2.put(JThirdPlatFormInterface.KEY_MSG_ID, createSendMessage.getMsgId());
                        ISHttpUtils.post(ChatGroupListFragment.this.schoolIp + ISUrlConstant.CHAT_SEND_FILE_AND_BIND_MESSAGE_WITH_SCHOOL_IP, null, hashMap2, new CommonHttpCallback<String>() { // from class: com.example.is.fragments.ChatGroupListFragment.6.1
                            public void onCancelled() {
                            }

                            public void onFail(int i, String str3) {
                            }

                            public void onFail(String str3, String str4) {
                            }

                            public void onFinish() {
                            }

                            public void onProgress(double d) {
                            }

                            public void onSuccess(String str3) {
                            }
                        }, new Object[0]);
                    }
                });
                return;
            }
            createSendMessage.setStatus(EMMessage.Status.SUCCESS);
            EMClient.getInstance().chatManager().saveMessage(createSendMessage);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setOnTitleChangeListener(ChatFragment.OnMultipleGroupListener onMultipleGroupListener) {
        this.titleChangeListener = onMultipleGroupListener;
    }

    public int getMultipleState() {
        return this.multipleState;
    }

    private String ArrayList2String(ArrayList<EMGroup> arrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator<EMGroup> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getGroupId());
            sb.append(",");
        }
        return sb.toString();
    }

    private ArrayList<String> String2ArrayList(String str) {
        return new ArrayList<>(Arrays.asList(str.split(",")));
    }
}