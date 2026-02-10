package com.xckj.isptchat.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenu;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuCreator;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuItem;
import com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuListView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.widget.EaseConversationList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class EaseConversationListFragment extends EaseBaseFragment {
    private static final int MSG_REFRESH = 2;
    private EaseConversationExtAddInter conversationInter;
    protected EaseConversationList conversationListView;
    protected FrameLayout errorItemContainer;
    protected boolean hidden;
    protected boolean isConflict;
    private EaseConversationListItemClickListener listItemClickListener;
    private UpdateUIBroadcastReceiver updateUIBroadReceiver;
    protected List<EMConversation> conversationList = new ArrayList();
    protected EMConversationListener convListener = new EMConversationListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.1
        public void onConversationRead(String str, String str2) {
        }

        public void onCoversationUpdate() {
            EaseConversationListFragment.this.refresh();
        }
    };
    protected EMMessageListener messageListener = new EMMessageListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.2
        public /* synthetic */ void onGroupMessageRead(List list) {
            EMMessageListener.-CC.$default$onGroupMessageRead(this, list);
        }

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
            EaseConversationListFragment.this.refresh();
        }

        public void onCmdMessageReceived(List<EMMessage> list) {
            EaseConversationListFragment.this.refresh();
        }
    };
    protected EaseGroupListener easeGroupListener = new EaseGroupListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.3
        public void onUserRemoved(String str, String str2) {
        }

        public void onGroupDestroyed(String str, String str2) {
            EaseConversationListFragment.this.refresh();
        }
    };
    protected EMConnectionListener connectionListener = new EMConnectionListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.8
        public /* synthetic */ void onLogout(int i) {
            EMConnectionListener.-CC.$default$onLogout(this, i);
        }

        public /* synthetic */ void onTokenExpired() {
            EMConnectionListener.-CC.$default$onTokenExpired(this);
        }

        public /* synthetic */ void onTokenWillExpire() {
            EMConnectionListener.-CC.$default$onTokenWillExpire(this);
        }

        public void onDisconnected(int i) {
            if (i == 207 || i == 206 || i == 305 || i == 216 || i == 217) {
                EaseConversationListFragment.this.isConflict = true;
            } else {
                EaseConversationListFragment.this.handler.sendEmptyMessage(0);
            }
        }

        public void onConnected() {
            EaseConversationListFragment.this.handler.sendEmptyMessage(1);
        }
    };
    protected Handler handler = new Handler() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.9
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                EaseConversationListFragment.this.onConnectionDisconnected();
            } else if (i == 1) {
                EaseConversationListFragment.this.onConnectionConnected();
            } else if (i == 2) {
                EaseConversationListFragment.this.conversationList.clear();
                EaseConversationListFragment.this.conversationList.addAll(EaseConversationListFragment.this.loadConversationList());
                for (EMConversation eMConversation : EaseConversationListFragment.this.conversationList) {
                    if (eMConversation.getType() == EMConversation.EMConversationType.Chat && IsStringUtil.isEmpty(eMConversation.getExtField())) {
                        EMMessage lastMessage = eMConversation.getLastMessage();
                        String stringAttribute = lastMessage.getStringAttribute(EaseConstant.IS_USER_ID, "");
                        String stringAttribute2 = lastMessage.getStringAttribute(EaseConstant.IS_USER_NAME, "");
                        String stringAttribute3 = lastMessage.getStringAttribute(EaseConstant.IS_USER_PIC, "");
                        if (stringAttribute.equals(eMConversation.conversationId())) {
                            eMConversation.setExtField("{\"to\":\"" + stringAttribute + "\",\"toNick\":\"" + stringAttribute2 + "\",\"toImg\":\"" + stringAttribute3 + "\"}");
                        }
                    }
                }
                EaseConversationListFragment.this.conversationListView.refresh();
            }
        }
    };

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseConversationExtAddInter {
        List<EMConversation> addExt(List<EMConversation> list);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseConversationListItemClickListener {
        void onListItemClicked(EMConversation eMConversation);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class UpdateUIBroadcastReceiver extends BroadcastReceiver {
        private UpdateUIBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            EaseConversationListFragment.this.handler.sendEmptyMessage(2);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.ease_fragment_conversation_list, viewGroup, false);
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    public void onActivityCreated(Bundle bundle) {
        if (bundle == null || !bundle.getBoolean("isConflict", false)) {
            super.onActivityCreated(bundle);
        }
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    protected void initView() {
        this.inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        this.conversationListView = (EaseConversationList) getView().findViewById(R.id.list);
        this.errorItemContainer = (FrameLayout) getView().findViewById(R.id.fl_error_item);
        initSwipeListView();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (getActivity() == null || !isAdded()) {
            return;
        }
        getActivity().unregisterReceiver(this.updateUIBroadReceiver);
    }

    private void initSwipeListView() {
        SwipeMenuCreator swipeMenuCreator = new SwipeMenuCreator() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.4
            @Override // com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuCreator
            public void create(SwipeMenu swipeMenu) {
                if (EaseConversationListFragment.this.getActivity() != null && swipeMenu.getViewType() == 2) {
                    SwipeMenuItem swipeMenuItem = new SwipeMenuItem(EaseConversationListFragment.this.getActivity());
                    swipeMenuItem.setBackground(new ColorDrawable(Color.rgb(249, 63, 37)));
                    swipeMenuItem.setWidth(UIUtils.dp2px(EaseConversationListFragment.this.getActivity(), 90));
                    swipeMenuItem.setTitle(R.string.delete);
                    swipeMenuItem.setTitleSize(18);
                    swipeMenuItem.setTitleColor(-1);
                    swipeMenu.addMenuItem(swipeMenuItem);
                }
            }
        };
        this.conversationListView.setSwipeDirection(1);
        this.conversationListView.setMenuCreator(swipeMenuCreator);
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    protected void setUpView() {
        this.conversationList.clear();
        this.conversationList.addAll(loadConversationList());
        EaseConversationExtAddInter easeConversationExtAddInter = this.conversationInter;
        if (easeConversationExtAddInter != null) {
            this.conversationList = easeConversationExtAddInter.addExt(this.conversationList);
        }
        this.conversationListView.init(this.conversationList);
        if (this.listItemClickListener != null) {
            this.conversationListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.5
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    if (EaseConversationListFragment.this.getActivity() != null) {
                        EaseConversationListFragment.this.listItemClickListener.onListItemClicked(EaseConversationListFragment.this.conversationListView.getItem(i));
                    }
                }
            });
            this.conversationListView.setOnMenuItemClickListener(new SwipeMenuListView.OnMenuItemClickListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.6
                @Override // com.xckj.base.Utils.thirdparty.swipemenulistview.SwipeMenuListView.OnMenuItemClickListener
                public boolean onMenuItemClick(int i, SwipeMenu swipeMenu, int i2) {
                    EaseConversationListFragment.this.conversationListView.CloseMenu();
                    EMConversation item = EaseConversationListFragment.this.conversationListView.getItem(i);
                    EMClient.getInstance().chatManager().deleteConversation(item.conversationId(), true);
                    if (EMConversation.EMConversationType.GroupChat == item.getType()) {
                        EaseAtMessageHelper.get(EaseConversationListFragment.this.getContext()).removeAtMeGroup(EMClient.getInstance().groupManager().getGroup(item.conversationId()).getGroupId());
                    }
                    EaseConversationListFragment.this.getContext().sendBroadcast(new Intent(EaseConstant.ACTION_UPDATE_UNREAD));
                    EaseConversationListFragment.this.conversationList.remove(item);
                    EaseConversationListFragment.this.conversationListView.refresh();
                    return false;
                }
            });
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EaseConstant.ACTION_UPDATE_UNREAD);
        this.updateUIBroadReceiver = new UpdateUIBroadcastReceiver();
        if (getActivity() != null) {
            getActivity().registerReceiver(this.updateUIBroadReceiver, intentFilter);
        }
        EMClient.getInstance().addConnectionListener(this.connectionListener);
        EMClient.getInstance().chatManager().addMessageListener(this.messageListener);
        EMClient.getInstance().groupManager().addGroupChangeListener(this.easeGroupListener);
        this.conversationListView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                EaseConversationListFragment.this.hideSoftKeyboard();
                return false;
            }
        });
    }

    protected void onConnectionConnected() {
        this.errorItemContainer.setVisibility(8);
    }

    protected void onConnectionDisconnected() {
        this.errorItemContainer.setVisibility(0);
    }

    public void refresh() {
        if (this.handler.hasMessages(2)) {
            return;
        }
        this.handler.sendEmptyMessage(2);
    }

    protected List<EMConversation> loadConversationList() {
        Map allConversations = EMClient.getInstance().chatManager().getAllConversations();
        ArrayList<Pair<Long, EMConversation>> arrayList = new ArrayList();
        synchronized (allConversations) {
            for (EMConversation eMConversation : allConversations.values()) {
                if (eMConversation.getAllMessages().size() != 0) {
                    arrayList.add(new Pair<>(Long.valueOf(eMConversation.getLastMessage().getMsgTime()), eMConversation));
                }
            }
        }
        try {
            sortConversationByLastChatTime(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair<Long, EMConversation> pair : arrayList) {
            arrayList2.add((EMConversation) pair.second);
        }
        return arrayList2;
    }

    private void sortConversationByLastChatTime(List<Pair<Long, EMConversation>> list) {
        Collections.sort(list, new Comparator<Pair<Long, EMConversation>>() { // from class: com.xckj.isptchat.ui.EaseConversationListFragment.10
            @Override // java.util.Comparator
            public int compare(Pair<Long, EMConversation> pair, Pair<Long, EMConversation> pair2) {
                if (((Long) pair.first).equals(pair2.first)) {
                    return 0;
                }
                return ((Long) pair2.first).longValue() > ((Long) pair.first).longValue() ? 1 : -1;
            }
        });
    }

    @Override // com.xckj.isptchat.ui.EaseBaseFragment
    protected void hideSoftKeyboard() {
        if (getActivity().getWindow().getAttributes().softInputMode == 2 || getActivity().getCurrentFocus() == null) {
            return;
        }
        this.inputMethodManager.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 2);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.hidden = z;
        if (z || this.isConflict) {
            return;
        }
        refresh();
    }

    public void onResume() {
        super.onResume();
        if (this.hidden) {
            return;
        }
        refresh();
    }

    public void onPause() {
        super.onPause();
    }

    public void onDestroy() {
        super.onDestroy();
        EMClient.getInstance().removeConnectionListener(this.connectionListener);
        EMClient.getInstance().chatManager().removeMessageListener(this.messageListener);
        EMClient.getInstance().groupManager().removeGroupChangeListener(this.easeGroupListener);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.isConflict) {
            bundle.putBoolean("isConflict", true);
        }
    }

    public void deleteAllConversation() {
        for (EMConversation eMConversation : this.conversationList) {
            EMClient.getInstance().chatManager().deleteConversation(eMConversation.conversationId(), true);
        }
    }

    public void setConversationListItemClickListener(EaseConversationListItemClickListener easeConversationListItemClickListener) {
        this.listItemClickListener = easeConversationListItemClickListener;
    }

    public void setConversationInter(EaseConversationExtAddInter easeConversationExtAddInter) {
        this.conversationInter = easeConversationExtAddInter;
    }
}