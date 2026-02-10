package com.example.is.fragments;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.FriendsAdapter;
import com.example.is.bean.chat.ChatFriend;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.FriendListPresenter;
import com.example.is.utils.pinyin.ChatFriendComparator;
import com.example.is.utils.pinyin.PinYinKit;
import com.example.is.utils.ui.SideBar;
import com.example.is.view.IFriendListView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.EdittextWithClearBtn;
import com.xckj.base.Utils.ui.customView.ISSwipeRefreshLayout;
import com.xckj.base.base.BaseMVPFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class FriendListFragment extends BaseMVPFragment<IFriendListView, FriendListPresenter> implements IFriendListView {
    private List<ChatFriend> PersonList;
    private FriendsAdapter adapter;
    private String chatID;
    private String chatType;
    private View fragmentView;
    private ISSwipeRefreshLayout refreshView;
    private String schoolId;
    private String schoolIp;
    private SideBar sideBar;
    private ListView sortListView;
    public ChatFriendComparator comparator = new ChatFriendComparator();
    String friendListUrl = "";
    private boolean isNewData = false;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.fragmentView = layoutInflater.inflate(R.layout.fragment_chat_friend, viewGroup, false);
        inintViews();
        initData();
        return this.fragmentView;
    }

    private void inintViews() {
        this.sideBar = (SideBar) this.fragmentView.findViewById(R.id.sild_bar);
        EdittextWithClearBtn findViewById = this.fragmentView.findViewById(R.id.input_filter_edit);
        this.sortListView = (ListView) this.fragmentView.findViewById(R.id.listview_user_list);
        ISSwipeRefreshLayout findViewById2 = this.fragmentView.findViewById(R.id.swipe_fresh);
        this.refreshView = findViewById2;
        findViewById2.setOnChildScrollUpCallback(new SwipeRefreshLayout.OnChildScrollUpCallback() { // from class: com.example.is.fragments.FriendListFragment.1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnChildScrollUpCallback
            public boolean canChildScrollUp(SwipeRefreshLayout swipeRefreshLayout, View view) {
                return FriendListFragment.this.sortListView.getScrollY() > 0;
            }
        });
        this.refreshView.setColorSchemeResources(new int[]{R.color.zhuangtailan});
        this.refreshView.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.example.is.fragments.FriendListFragment.2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                HashMap hashMap = new HashMap();
                hashMap.put("huanxinID", FriendListFragment.this.chatID);
                hashMap.put(a.f, "24678221");
                ((FriendListPresenter) FriendListFragment.this.p).getFriendList(FriendListFragment.this.friendListUrl, hashMap);
            }
        });
        this.sideBar.setOnTouchingLetterChangedListener(new SideBar.OnTouchingLetterChangedListener() { // from class: com.example.is.fragments.FriendListFragment.3
            @Override // com.example.is.utils.ui.SideBar.OnTouchingLetterChangedListener
            public void onTouchingLetterChanged(String str) {
                int positionForSection = FriendListFragment.this.adapter.getPositionForSection(str.charAt(0));
                if (positionForSection != -1) {
                    FriendListFragment.this.sortListView.setSelection(positionForSection);
                }
            }
        });
        this.sortListView.setSelector(new ColorDrawable(0));
        this.sortListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.example.is.fragments.FriendListFragment.4
            private int firstVisibleItem;

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
                if (i != 0 || this.firstVisibleItem != 0) {
                    FriendListFragment.this.refreshView.setEnabled(false);
                } else {
                    FriendListFragment.this.refreshView.setEnabled(true);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                this.firstVisibleItem = i;
            }
        });
        findViewById.setHint(getString(R.string.bt_find_by_user_name));
        findViewById.addTextChangedListener(new TextWatcher() { // from class: com.example.is.fragments.FriendListFragment.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    FriendListFragment.this.filerData(charSequence.toString());
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getActivity().getApplication()).getLoginInfo();
        if (loginInfo != null) {
            this.schoolIp = loginInfo.getSchoolIp();
            this.schoolId = loginInfo.getSchoolID();
            this.chatID = loginInfo.getChatID();
            this.chatType = loginInfo.getChatType();
        }
    }

    private void getFriendList() {
        this.friendListUrl = this.schoolIp + getString(R.string.method_get_friends);
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", this.chatID);
        hashMap.put(a.f, "24678221");
        ((FriendListPresenter) this.p).getFriendList(this.friendListUrl, hashMap);
    }

    public void onResume() {
        if (!this.isNewData) {
            this.isNewData = true;
            showLoading(2131821266, false);
            getFriendList();
        }
        super.onResume();
    }

    public void onPause() {
        this.isNewData = false;
        super.onPause();
    }

    public void onHiddenChanged(boolean z) {
        if (!z) {
            if (!this.isNewData) {
                this.isNewData = true;
                showLoading(2131821266, false);
                getFriendList();
            }
        } else {
            this.isNewData = false;
        }
        super.onHiddenChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filerData(String str) throws BadHanyuPinyinOutputFormatCombination {
        List<ChatFriend> list = this.PersonList;
        if (list == null || list.size() <= 0) {
            return;
        }
        List<ChatFriend> arrayList = new ArrayList<>();
        if (IsStringUtil.isEmpty(str)) {
            arrayList = this.PersonList;
            this.sideBar.setVisibility(0);
        } else {
            arrayList.clear();
            for (ChatFriend chatFriend : this.PersonList) {
                String userName = chatFriend.getUserName();
                if (userName.contains(str) || PinYinKit.getPingYin(userName).startsWith(str) || PinYinKit.getPingYin(userName).startsWith(str.toUpperCase()) || PinYinKit.getFirstPingYin(userName).startsWith(str) || PinYinKit.getFirstPingYin(userName).startsWith(str.toUpperCase())) {
                    arrayList.add(chatFriend);
                }
            }
            this.sideBar.setVisibility(4);
        }
        Collections.sort(arrayList, this.comparator);
        this.adapter.updateListView(arrayList);
    }

    public void changeDatas(List<ChatFriend> list, String str) {
        Collections.sort(list, this.comparator);
        this.adapter.updateListView(list);
    }

    /* renamed from: createPersenter */
    public FriendListPresenter m306createPersenter() {
        return new FriendListPresenter();
    }

    @Override // com.example.is.view.IFriendListView
    public void setPhonePersonList(ArrayList<ChatFriend> arrayList) {
        if (getActivity() == null) {
            return;
        }
        this.PersonList = arrayList;
        Collections.sort(arrayList, this.comparator);
        FriendsAdapter friendsAdapter = new FriendsAdapter(getActivity(), this.PersonList);
        this.adapter = friendsAdapter;
        this.sortListView.setAdapter((ListAdapter) friendsAdapter);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Character ch = null;
        Iterator<ChatFriend> it = arrayList.iterator();
        while (it.hasNext()) {
            Character valueOf = Character.valueOf(it.next().getInitialLetter().charAt(0));
            if (ch == null || !valueOf.equals(ch)) {
                arrayList2.add(String.valueOf(valueOf));
                ch = valueOf;
            }
        }
        this.sideBar.setListData(arrayList2);
        this.sideBar.invalidate();
    }

    @Override // com.example.is.view.IFriendListView
    public void finishRefreshing() {
        this.refreshView.setRefreshing(false);
    }
}