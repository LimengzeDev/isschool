package com.example.is.activities.quan;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alipay.sdk.sys.a;
import com.company.NetSDK.FinalVar;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.pay.PayAllActivity;
import com.example.is.adapter.PopNoImageAdapter;
import com.example.is.adapter.quan.GiftTypeAdapter;
import com.example.is.adapter.quan.QuanListAdapter;
import com.example.is.adapter.quan.QuanUserTypeAdapter;
import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.QuanUser;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.presenter.QuanListPresenter;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.tool.DataHolder;
import com.example.is.utils.ui.AndroidBug5497Workaround;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.example.is.view.IQuanListView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.HorizontalListView;
import com.xckj.base.Utils.ui.customView.ImageTextViewUtil;
import com.xckj.base.base.BaseMVPActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class QuanActivity extends BaseMVPActivity<IQuanListView, QuanListPresenter> implements PullToRefreshBase.OnRefreshListener<ListView>, IQuanListView {
    private PopupWindow GiftPopView;
    private RelativeLayout articleReplyBox;
    private LinearLayout changeUserTypeView;
    private EditText commentEdit;
    private LinearLayout contentLayout;
    private TextView filtrateUserTypeView;
    private ArrayList<QuanGiftJsonBean> giftTypeList;
    private boolean isRefreshing;
    private String lastMsgId;
    private RelativeLayout layout;
    private QuanListAdapter listAdapter;
    private PullToRefreshListView mListView;
    private PopupWindow popupWindow;
    private QuanActivitiesJsonBean.QuanActivityBean quanActivityBean;
    private String quanListUrl;
    private String schoolID;
    private String schoolIP;
    private ImageView senComment;
    private QuanUser thisUser;
    private ImageTextViewUtil title;
    private ImageButton uploadBtn;
    private String userID;
    private String userImage;
    private String userName;
    private String userType;
    private ArrayList<QuanItem> items = new ArrayList<>();
    private boolean isInitSystemBar = false;
    public ArrayList<Map<String, Object>> oList = new ArrayList<>();
    public ArrayList<Map<String, Object>> userTypeList = new ArrayList<>();
    private String filtrateUserTypeID = "-1";
    private String cl_id = "-2";
    private int selectArea = -2;
    private String activityType = "0";
    private final int NORMAL_DIFF = FinalVar.EVENT_IVS_TRAFFIC_PARKINGSPACENOPARKING;
    private boolean inputIsShowing = false;
    private Handler handler = new Handler() { // from class: com.example.is.activities.quan.QuanActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1023) {
                int i2 = message.arg1;
                final int i3 = message.arg2;
                QuanActivity.this.inputComment((View) message.obj, i2);
                QuanActivity.this.senComment.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.5.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (FastDoubleClickUtil.fastDoubleClick()) {
                            return;
                        }
                        QuanActivity.this.sendComment(i3);
                    }
                });
            } else if (i == 1026) {
                QuanActivity quanActivity = QuanActivity.this;
                quanActivity.showPayPop(quanActivity.listAdapter.getSendGiftRequestMap());
            }
            super.handleMessage(message);
        }
    };
    private AdapterView.OnItemClickListener clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanActivity.7
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if ("-3".equals(QuanActivity.this.oList.get(i).get("cl_id"))) {
                if (QuanActivity.this.popupWindow.isShowing()) {
                    QuanActivity.this.popupWindow.dismiss();
                }
                QuanActivityFindActivity.startFindActivity(QuanActivity.this);
                return;
            }
            QuanActivity.this.title.setText((String) QuanActivity.this.oList.get(i).get("strList"));
            QuanActivity quanActivity = QuanActivity.this;
            quanActivity.cl_id = (String) quanActivity.oList.get(i).get("cl_id");
            QuanActivity.this.selectArea = i;
            QuanActivity.this.lastMsgId = "";
            QuanActivity quanActivity2 = QuanActivity.this;
            quanActivity2.activityType = (String) quanActivity2.oList.get(i).get("flag");
            PullToRefreshBase.OnRefreshListener onRefreshListener = QuanActivity.this;
            SPUtils.put(onRefreshListener, QuanActivity.this.thisUser.getUserId() + "_quan_activitytype", QuanActivity.this.activityType);
            if (!"1".equals(QuanActivity.this.activityType)) {
                QuanActivity.this.changeUserTypeView.setVisibility(0);
                QuanActivity.this.changeUserTypeView.setEnabled(true);
                QuanActivity.this.uploadBtn.setVisibility(0);
                QuanActivity.this.listAdapter.setCanOperation(true);
            } else {
                if ("1".equals(QuanActivity.this.oList.get(i).get("right"))) {
                    QuanActivity.this.uploadBtn.setVisibility(8);
                    QuanActivity.this.listAdapter.setCanOperation(false);
                } else if ("2".equals(QuanActivity.this.oList.get(i).get("right"))) {
                    QuanActivity.this.uploadBtn.setVisibility(0);
                    QuanActivity.this.listAdapter.setCanOperation(true);
                } else {
                    QuanActivity.this.uploadBtn.setVisibility(8);
                    QuanActivity.this.listAdapter.setCanOperation(true);
                }
                QuanActivity.this.filtrateUserTypeView.setText(QuanActivity.this.getString(R.string.all));
                QuanActivity.this.filtrateUserTypeID = "-1";
                PullToRefreshBase.OnRefreshListener onRefreshListener2 = QuanActivity.this;
                SPUtils.put(onRefreshListener2, QuanActivity.this.thisUser.getUserId() + "_quan_usertype", QuanActivity.this.filtrateUserTypeID);
                QuanActivity.this.changeUserTypeView.setEnabled(false);
                QuanActivity.this.changeUserTypeView.setVisibility(8);
            }
            PullToRefreshBase.OnRefreshListener onRefreshListener3 = QuanActivity.this;
            SPUtils.put(onRefreshListener3, QuanActivity.this.thisUser.getUserId() + "_quan_area", QuanActivity.this.cl_id);
            HashMap hashMap = new HashMap();
            hashMap.put("userid", QuanActivity.this.thisUser.getUserId());
            hashMap.put("area", QuanActivity.this.cl_id);
            hashMap.put("flag", QuanActivity.this.activityType);
            hashMap.put("usertype", QuanActivity.this.filtrateUserTypeID);
            ((QuanListPresenter) QuanActivity.this.p).getQuanList(QuanActivity.this.quanListUrl, hashMap);
            if (QuanActivity.this.popupWindow.isShowing()) {
                QuanActivity.this.popupWindow.dismiss();
            }
            QuanActivity.this.showLoading(2131821266, true);
        }
    };
    private AdapterView.OnItemClickListener UserTypeclickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanActivity.8
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            QuanActivity.this.filtrateUserTypeView.setText((String) QuanActivity.this.userTypeList.get(i).get("type_name"));
            QuanActivity quanActivity = QuanActivity.this;
            quanActivity.filtrateUserTypeID = (String) quanActivity.userTypeList.get(i).get("type_id");
            QuanActivity.this.lastMsgId = "";
            PullToRefreshBase.OnRefreshListener onRefreshListener = QuanActivity.this;
            SPUtils.put(onRefreshListener, QuanActivity.this.thisUser.getUserId() + "_quan_usertype", QuanActivity.this.filtrateUserTypeID);
            HashMap hashMap = new HashMap();
            hashMap.put("userid", QuanActivity.this.thisUser.getUserId());
            hashMap.put("area", QuanActivity.this.cl_id);
            hashMap.put("flag", QuanActivity.this.activityType);
            hashMap.put("usertype", QuanActivity.this.filtrateUserTypeID);
            ((QuanListPresenter) QuanActivity.this.p).getQuanList(QuanActivity.this.quanListUrl, hashMap);
            if (QuanActivity.this.popupWindow.isShowing()) {
                QuanActivity.this.popupWindow.dismiss();
            }
            QuanActivity.this.showLoading(2131821266, true);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_quan);
        findViews();
        this.mListView.setOnRefreshListener(this);
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userID = loginInfo.getUserID();
        this.userName = loginInfo.getUserName();
        String navicolor = loginInfo.getNavicolor();
        this.userType = loginInfo.getUserType();
        this.userImage = loginInfo.getUserImage();
        this.schoolIP = loginInfo.getSchoolIp();
        this.schoolID = loginInfo.getSchoolID();
        String schoolName = loginInfo.getSchoolName();
        this.quanListUrl = this.schoolIP + getString(R.string.method_get_all_quanzi_list);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        AndroidBug5497Workaround.assistActivity(this);
        this.quanActivityBean = (QuanActivitiesJsonBean.QuanActivityBean) getIntent().getSerializableExtra("activityBean");
        QuanUser quanUser = new QuanUser();
        this.thisUser = quanUser;
        quanUser.setUserId(this.schoolID + "_" + this.userID);
        this.thisUser.setHeadPath(this.userImage);
        this.thisUser.setUserName(this.userName + this.userType);
        this.thisUser.setSchoolName(schoolName);
        showLoading(2131821266, true);
        ((QuanListPresenter) this.p).getArea(this.schoolIP + getString(R.string.method_get_area), this.thisUser.getUserId());
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        ((QuanListPresenter) this.p).getGiftTypeList(this.schoolIP + getString(R.string.method_get_all_gift), hashMap);
        setHeadView();
        QuanListAdapter quanListAdapter = new QuanListAdapter(this.items, this, this.schoolIP, this.schoolID, this.thisUser, this.handler);
        this.listAdapter = quanListAdapter;
        this.mListView.setAdapter(quanListAdapter);
    }

    protected void onNewIntent(Intent intent) {
        if (intent.getBooleanExtra("isrefresh", false)) {
            this.lastMsgId = "";
            HashMap hashMap = new HashMap();
            hashMap.put("userid", this.thisUser.getUserId());
            hashMap.put("area", this.cl_id);
            hashMap.put("flag", this.activityType);
            hashMap.put("usertype", this.filtrateUserTypeID);
            ((QuanListPresenter) this.p).getQuanList(this.quanListUrl, hashMap);
        }
        super.onNewIntent(intent);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 58285) {
            QuanGiftJsonBean quanGiftJsonBean = new QuanGiftJsonBean();
            quanGiftJsonBean.setBg_num(Integer.parseInt(intent.getStringExtra("bg_num")));
            quanGiftJsonBean.setPg_id(intent.getStringExtra("pg_id"));
            quanGiftJsonBean.setSl_id(intent.getStringExtra("sl_id"));
            quanGiftJsonBean.setUserId(intent.getStringExtra("userid"));
            quanGiftJsonBean.setUserName(intent.getStringExtra("username"));
            quanGiftJsonBean.setPg_name(intent.getStringExtra("pg_name"));
            quanGiftJsonBean.setPg_img(intent.getStringExtra("pg_IMG"));
            Map<String, Object> hashMap = new HashMap<>();
            hashMap.put("talkid", intent.getStringExtra("talkid"));
            hashMap.put("gift", quanGiftJsonBean);
            sendGiftSucc(hashMap);
        }
        super.onActivityResult(i, i2, intent);
    }

    private void findViews() {
        this.title = findViewById(2131362902);
        this.layout = (RelativeLayout) findViewById(2131362912);
        this.uploadBtn = (ImageButton) findViewById(2131362559);
        this.title.setText((int) R.string.quanzi_title);
        this.contentLayout = (LinearLayout) findViewById(R.id.ll_root);
        this.mListView = findViewById(R.id.list_quanzi);
        this.commentEdit = (EditText) findViewById(R.id.et_comment);
        this.senComment = (ImageView) findViewById(R.id.btn_send_comment);
        this.articleReplyBox = (RelativeLayout) findViewById(R.id.articleReplyBox);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivity.this.finish();
            }
        });
        this.mListView.setMode(PullToRefreshBase.Mode.BOTH);
        this.mListView.getLoadingLayoutProxy(false, true).setPullLabel(getString(R.string.pull_to_load));
        this.mListView.getLoadingLayoutProxy(false, true).setRefreshingLabel(getString(2131821266));
        this.mListView.getLoadingLayoutProxy(false, true).setReleaseLabel(getString(R.string.release_to_load));
        this.uploadBtn.setImageResource(R.drawable.edit);
        this.uploadBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.2
            /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, com.example.is.activities.quan.QuanActivity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r3 = QuanActivity.this;
                QuanUploadActivity.startActivity(r3, ((QuanActivity) r3).cl_id, QuanActivity.this.activityType);
            }
        });
        ((ListView) this.mListView.getRefreshableView()).setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.activities.quan.QuanActivity.3
            /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context, com.example.is.activities.quan.QuanActivity] */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (QuanActivity.this.articleReplyBox.getVisibility() == 0) {
                    QuanActivity.this.articleReplyBox.setVisibility(8);
                    if (QuanActivity.this.inputIsShowing) {
                        ?? r1 = QuanActivity.this;
                        SoftInputUtil.hideSoftInput((Context) r1, ((QuanActivity) r1).commentEdit);
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
        this.contentLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.activities.quan.QuanActivity.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int height = QuanActivity.this.contentLayout.getRootView().getHeight() - QuanActivity.this.contentLayout.getHeight();
                QuanActivity.this.inputIsShowing = height > 300;
            }
        });
    }

    protected void onResume() {
        ArrayList<QuanItem> changeList = DataHolder.getInstance().getChangeList();
        if (changeList != null && changeList.size() > 0) {
            Iterator<QuanItem> it = changeList.iterator();
            while (it.hasNext()) {
                QuanItem next = it.next();
                int i = 0;
                while (true) {
                    if (i < this.items.size()) {
                        if (!IsStringUtil.isEmpty(next.getId()) && next.getId().equals(this.items.get(i).getId())) {
                            next.setIsAttention(this.items.get(i).getIsAttention());
                            this.items.remove(i);
                            this.items.add(i, next);
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
            }
            DataHolder.getInstance().setChangeList(new ArrayList<>());
        }
        this.listAdapter.notifyDataSetChanged();
        new Handler().postDelayed(new Runnable() { // from class: com.example.is.activities.quan.QuanActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                QuanActivity.this.m151lambda$onResume$0$comexampleisactivitiesquanQuanActivity();
            }
        }, 500L);
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$onResume$0$com-example-is-activities-quan-QuanActivity  reason: not valid java name */
    public /* synthetic */ void m151lambda$onResume$0$comexampleisactivitiesquanQuanActivity() {
        if (!this.isInitSystemBar) {
            StatusBarUtil.initSystemBar(this, this.layout);
            this.isInitSystemBar = true;
        }
        StatusBarUtil.initNaviBar(this, this.contentLayout);
    }

    public void onRefresh(PullToRefreshBase<ListView> pullToRefreshBase) {
        if (this.isRefreshing) {
            return;
        }
        this.isRefreshing = true;
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.thisUser.getUserId());
        hashMap.put("area", this.cl_id);
        hashMap.put("flag", this.activityType);
        hashMap.put("usertype", this.filtrateUserTypeID);
        if (this.mListView.isHeaderShown()) {
            this.lastMsgId = "";
            ((QuanListPresenter) this.p).getQuanList(this.quanListUrl, hashMap);
        } else if (this.mListView.isFooterShown()) {
            ArrayList<QuanItem> arrayList = this.items;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList<QuanItem> arrayList2 = this.items;
                String id = arrayList2.get(arrayList2.size() - 1).getId();
                this.lastMsgId = id;
                hashMap.put("startId", id);
            }
            ((QuanListPresenter) this.p).getQuanList(this.quanListUrl, hashMap);
        }
    }

    protected void onStop() {
        PopupWindow popupWindow = this.GiftPopView;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.GiftPopView.dismiss();
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null && popupWindow2.isShowing()) {
            this.popupWindow.dismiss();
        }
        super.onStop();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.articleReplyBox.getVisibility() == 0) {
            this.articleReplyBox.setVisibility(8);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void inputComment(View view, int i) {
        if (this.articleReplyBox.getVisibility() == 8) {
            this.articleReplyBox.setVisibility(0);
        }
        this.commentEdit.setText("");
        if (!this.inputIsShowing) {
            SoftInputUtil.showSoftInput(this, this.commentEdit);
        }
        QuanComment comment = this.listAdapter.getComment();
        if (comment == null) {
            return;
        }
        if (comment.getToUser() != null && comment.getToUser().getUserName() != null && !comment.getToUser().getUserName().equals("")) {
            this.commentEdit.setHint(getString(R.string.recover_someone, new Object[]{comment.getToUser().getUserName()}));
        } else {
            this.commentEdit.setHint(R.string.comment);
        }
        this.commentEdit.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPopupWindow(int i, int i2, float f) {
        ListView listView = new ListView(this);
        PopNoImageAdapter popNoImageAdapter = new PopNoImageAdapter(this.oList, this);
        listView.setAdapter((ListAdapter) popNoImageAdapter);
        popNoImageAdapter.setSelect(this.selectArea);
        listView.setOnItemClickListener(this.clickListener);
        listView.setOverScrollMode(2);
        listView.setBackgroundResource(R.drawable.shape_title_popup_bg);
        listView.setDividerHeight(0);
        this.popupWindow = new PopupWindow((Context) this);
        listView.measure(0, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = (int) (windowManager.getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.popupWindow.setWidth((int) (width / f));
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.quan.QuanActivity.6
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                QuanActivity.this.title.setImageInView(2, (int) R.drawable.quan_select);
            }
        });
        this.popupWindow.showAsDropDown(this.title, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showUserTypePopupWindow(int i, int i2) {
        ArrayList<Map<String, Object>> arrayList = this.userTypeList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ListView listView = new ListView(this);
        listView.setAdapter((ListAdapter) new QuanUserTypeAdapter(this.userTypeList, this));
        listView.setOnItemClickListener(this.UserTypeclickListener);
        listView.setOverScrollMode(2);
        listView.setBackgroundResource(R.drawable.shape_black_alpha_fill);
        listView.setDividerHeight(0);
        this.popupWindow = new PopupWindow((Context) this);
        listView.measure(0, 0);
        int height = (int) (((WindowManager) getSystemService("window")).getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.changeUserTypeView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.popupWindow.setWidth(this.changeUserTypeView.getMeasuredWidth());
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.showAsDropDown(this.changeUserTypeView, i, i2);
    }

    private int getListHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            View view = adapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            i += view.getMeasuredHeight();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void sendComment(int i) {
        QuanComment comment;
        String obj = this.commentEdit.getText().toString();
        if (IsStringUtil.isEmpty(obj)) {
            ToastUtil.showToast(this, (int) R.string.please_enter_comment);
            return;
        }
        QuanListAdapter quanListAdapter = this.listAdapter;
        if (quanListAdapter == null || (comment = quanListAdapter.getComment()) == null) {
            return;
        }
        comment.setContent(obj);
        comment.setSendUser(this.thisUser);
        ((QuanListPresenter) this.p).addComment(this.schoolIP + getString(R.string.method_add_comment), comment, i);
        if (this.articleReplyBox.getVisibility() == 0) {
            this.commentEdit.setText("");
            this.articleReplyBox.setVisibility(8);
            if (this.inputIsShowing) {
                SoftInputUtil.hideSoftInput(this, this.commentEdit);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public QuanListPresenter m152createPersenter() {
        return new QuanListPresenter(this);
    }

    @Override // com.example.is.view.IQuanListView
    public void refreshList(ArrayList<QuanItem> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            if (IsStringUtil.isEmpty(this.lastMsgId)) {
                this.items.clear();
            }
            this.listAdapter.notifyDataSetChanged();
            showToastMsg(R.string.no_more_data);
            return;
        }
        if (IsStringUtil.isEmpty(this.lastMsgId)) {
            this.items.clear();
        }
        this.items.addAll(arrayList);
        this.mListView.setFocusableInTouchMode(true);
        this.listAdapter.notifyDataSetChanged();
        if (IsStringUtil.isEmpty(this.lastMsgId)) {
            ((ListView) this.mListView.getRefreshableView()).setSelection(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanListView
    public void showAreaPopupWindow(ArrayList<Map<String, Object>>[] arrayListArr) {
        String valueOf = String.valueOf(SPUtils.get(this, this.thisUser.getUserId() + "_quan_area", ""));
        int i = 0;
        if (IsStringUtil.isEmpty(valueOf)) {
            Map<String, Object> map = arrayListArr[2].get(0);
            valueOf = (map == null || IsStringUtil.isEmpty(String.valueOf(map.get("default_cl_id")))) ? "-2" : String.valueOf(map.get("default_cl_id"));
        }
        this.oList = arrayListArr[0];
        int i2 = 0;
        while (true) {
            if (i2 >= this.oList.size()) {
                i2 = 0;
                break;
            } else if (valueOf.equals(this.oList.get(i2).get("cl_id"))) {
                break;
            } else {
                i2++;
            }
        }
        this.cl_id = (String) this.oList.get(i2).get("cl_id");
        this.selectArea = i2;
        this.activityType = (String) this.oList.get(i2).get("flag");
        String valueOf2 = String.valueOf(this.oList.get(i2).get("right"));
        this.title.setText((String) this.oList.get(i2).get("strList"));
        this.title.setImageInView(2, (int) R.drawable.quan_select);
        QuanActivitiesJsonBean.QuanActivityBean quanActivityBean = this.quanActivityBean;
        if (quanActivityBean != null && !IsStringUtil.isEmpty(quanActivityBean.getActivity_id()) && !this.cl_id.equals(this.quanActivityBean.getActivity_id())) {
            this.activityType = "1";
            this.cl_id = this.quanActivityBean.getActivity_id();
            valueOf2 = this.quanActivityBean.getRight();
            this.title.setText(this.quanActivityBean.getActivity_title());
        }
        SPUtils.put(this, this.thisUser.getUserId() + "_quan_area", this.cl_id);
        SPUtils.put(this, this.thisUser.getUserId() + "_quan_activitytype", this.activityType);
        if ("1".equals(this.activityType)) {
            if ("1".equals(valueOf2)) {
                this.uploadBtn.setVisibility(8);
                this.listAdapter.setCanOperation(false);
            } else if ("2".equals(valueOf2)) {
                this.uploadBtn.setVisibility(0);
                this.listAdapter.setCanOperation(true);
            } else {
                this.uploadBtn.setVisibility(8);
                this.listAdapter.setCanOperation(true);
            }
            this.filtrateUserTypeView.setText(getString(R.string.all));
            this.filtrateUserTypeID = "-1";
            SPUtils.put(this, this.thisUser.getUserId() + "_quan_usertype", this.filtrateUserTypeID);
            this.changeUserTypeView.setEnabled(false);
            this.changeUserTypeView.setVisibility(8);
        } else {
            this.changeUserTypeView.setVisibility(0);
            this.changeUserTypeView.setEnabled(true);
            this.uploadBtn.setVisibility(0);
            this.listAdapter.setCanOperation(true);
        }
        String valueOf3 = String.valueOf(SPUtils.get(this, this.thisUser.getUserId() + "_quan_usertype", "-1"));
        ArrayList<Map<String, Object>> arrayList = arrayListArr[1];
        this.userTypeList = arrayList;
        if (arrayList != null && arrayList.size() > 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.userTypeList.size()) {
                    break;
                } else if (valueOf3.equals(this.userTypeList.get(i3).get("type_id"))) {
                    i = i3;
                    break;
                } else {
                    i3++;
                }
            }
            this.filtrateUserTypeID = (String) this.userTypeList.get(i).get("type_id");
            this.filtrateUserTypeView.setText((String) this.userTypeList.get(i).get("type_name"));
            this.changeUserTypeView.setEnabled(true);
        } else {
            this.filtrateUserTypeID = "-1";
            this.filtrateUserTypeView.setText(R.string.all);
            this.changeUserTypeView.setEnabled(false);
        }
        this.title.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivity quanActivity = QuanActivity.this;
                quanActivity.showPopupWindow(quanActivity.title.getWidth() / 4, 10, 2.5f);
                QuanActivity.this.title.setImageInView(2, (int) R.drawable.quan_close);
            }
        });
        this.changeUserTypeView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanActivity.this.showUserTypePopupWindow(0, 0);
            }
        });
        this.lastMsgId = "";
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.thisUser.getUserId());
        hashMap.put("area", this.cl_id);
        hashMap.put("flag", this.activityType);
        hashMap.put("usertype", this.filtrateUserTypeID);
        ((QuanListPresenter) this.p).getQuanList(this.quanListUrl, hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanListView
    public void setHeadView() {
        ListView listView = (ListView) this.mListView.getRefreshableView();
        View inflate = View.inflate(this, R.layout.quan_list_head, null);
        ISAvatarImageView iSAvatarImageView = (ISAvatarImageView) inflate.findViewById(R.id.user_head);
        this.changeUserTypeView = (LinearLayout) inflate.findViewById(R.id.change_user_type);
        this.filtrateUserTypeView = (TextView) inflate.findViewById(R.id.text_user_type);
        ((TextView) inflate.findViewById(R.id.tv_user_name)).setText(this.thisUser.getUserName());
        ((TextView) inflate.findViewById(R.id.text_school_name)).setText(this.thisUser.getSchoolName());
        ImageViewSetUtil.setISUserAvater(this, iSAvatarImageView, new UserHeadBean(this.userID, this.userName, this.userImage, this.userType, IsStringUtil.getBadgeColorByUserType(this, this.userType)));
        iSAvatarImageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HashMap hashMap = new HashMap();
                hashMap.put("huanxinID", QuanActivity.this.thisUser.getUserId());
                hashMap.put("huanxinNick", QuanActivity.this.thisUser.getUserName());
                hashMap.put("huanxinImg", QuanActivity.this.thisUser.getHeadPath());
                hashMap.put(a.f, "24678221");
                ChatOperationUtil.gotoUserInfo(QuanActivity.this.schoolIP, hashMap, QuanActivity.this);
            }
        });
        listView.addHeaderView(inflate);
        listView.setHeaderDividersEnabled(false);
    }

    @Override // com.example.is.view.IQuanListView
    public void RefreshComplete() {
        if (this.isRefreshing) {
            this.mListView.onRefreshComplete();
            this.isRefreshing = false;
        }
    }

    @Override // com.example.is.view.IQuanListView
    public void addComment(QuanComment quanComment, int i) {
        this.items.get(i).getComments().add(quanComment);
        this.listAdapter.notifyDataSetChanged();
        this.listAdapter.setComment(null);
    }

    public static void startActivity(Context context, boolean z) {
        Intent intent = new Intent(context, QuanActivity.class);
        intent.putExtra("isrefresh", z);
        context.startActivity(intent);
    }

    public static void startActivity(Context context, QuanActivitiesJsonBean.QuanActivityBean quanActivityBean) {
        Intent intent = new Intent(context, QuanActivity.class);
        intent.putExtra("activityBean", quanActivityBean);
        context.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanListView
    public void showPayPop(final HashMap<String, Object> hashMap) {
        ArrayList<QuanGiftJsonBean> arrayList = this.giftTypeList;
        if (arrayList == null || arrayList.size() <= 0) {
            showToastMsg(R.string.no_gift_types);
            return;
        }
        this.GiftPopView = new PopupWindow((Context) this);
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_gift_type, (ViewGroup) null);
        HorizontalListView findViewById = inflate.findViewById(R.id.gift_type_list);
        findViewById.setAdapter(new GiftTypeAdapter(this, this.giftTypeList));
        findViewById.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanActivity.12
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (QuanActivity.this.GiftPopView != null && QuanActivity.this.GiftPopView.isShowing()) {
                    QuanActivity.this.GiftPopView.dismiss();
                }
                hashMap.put("pg_name", ((QuanGiftJsonBean) QuanActivity.this.giftTypeList.get(i)).getPg_name());
                hashMap.put("pg_id", ((QuanGiftJsonBean) QuanActivity.this.giftTypeList.get(i)).getPg_id());
                hashMap.put("userid", QuanActivity.this.thisUser.getUserId());
                hashMap.put("username", QuanActivity.this.thisUser.getUserName());
                hashMap.put("pg_price", ((QuanGiftJsonBean) QuanActivity.this.giftTypeList.get(i)).getPg_price());
                hashMap.put("pg_IMG", ((QuanGiftJsonBean) QuanActivity.this.giftTypeList.get(i)).getPg_img());
                QuanActivity.this.showGiftNumPop(hashMap);
            }
        });
        this.GiftPopView.setFocusable(true);
        this.GiftPopView.setContentView(inflate);
        this.GiftPopView.setWidth(getWindow().getWindowManager().getDefaultDisplay().getWidth());
        this.GiftPopView.setHeight((int) (getWindow().getWindowManager().getDefaultDisplay().getHeight() * 0.3d));
        this.GiftPopView.setBackgroundDrawable(new BitmapDrawable());
        this.GiftPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.quan.QuanActivity.13
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                WindowManager.LayoutParams attributes = QuanActivity.this.getWindow().getAttributes();
                attributes.alpha = 1.0f;
                QuanActivity.this.getWindow().setAttributes(attributes);
            }
        });
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.alpha = 0.3f;
        getWindow().setAttributes(attributes);
        this.GiftPopView.showAtLocation(getWindow().getDecorView(), 81, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGiftNumPop(final HashMap<String, Object> hashMap) {
        View inflate = getLayoutInflater().inflate(R.layout.input_phone_num, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edit_phone);
        editText.setHint(getString(R.string.hint_please_input_gift_number));
        editText.setText("1");
        editText.setSelection(1);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.quan.QuanActivity.14
            String lastStr = "";

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.lastStr = charSequence.toString();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String charSequence2 = charSequence.toString();
                if (BaseStringUtil.isNumeric(charSequence2)) {
                    if (Long.parseLong(charSequence2) > 2147483647L) {
                        editText.setText(this.lastStr);
                        editText.setSelection(this.lastStr.length() - 1);
                        QuanActivity.this.showToastMsg(R.string.out_of_max_number);
                        return;
                    }
                    return;
                }
                editText.setText(this.lastStr);
                editText.setSelection(this.lastStr.length() - 1);
                QuanActivity.this.showToastMsg(R.string.please_input_number);
            }
        });
        this.GiftPopView = new PopupWindow(inflate, -2, -2);
        ((ImageView) inflate.findViewById(R.id.img_close)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (QuanActivity.this.GiftPopView == null || !QuanActivity.this.GiftPopView.isShowing()) {
                    return;
                }
                QuanActivity.this.GiftPopView.dismiss();
            }
        });
        ((TextView) inflate.findViewById(R.id.tv_sure)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanActivity.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String obj = editText.getText().toString();
                if (BaseStringUtil.isNumeric(obj)) {
                    if (QuanActivity.this.GiftPopView != null && QuanActivity.this.GiftPopView.isShowing()) {
                        QuanActivity.this.GiftPopView.dismiss();
                    }
                    int parseInt = Integer.parseInt(obj);
                    hashMap.put("bg_num", Integer.valueOf(parseInt));
                    String valueOf = String.valueOf(hashMap.get("pg_price"));
                    double parseInt2 = ((BaseStringUtil.isNumeric(valueOf) ? Integer.parseInt(valueOf) : 0) / 100.0d) * parseInt;
                    hashMap.put("bg_price", Double.valueOf(parseInt2));
                    PullToRefreshBase.OnRefreshListener onRefreshListener = QuanActivity.this;
                    PayAllActivity.startPayActivity((Activity) onRefreshListener, parseInt + "个" + hashMap.get("pg_name") + "充值", String.valueOf(parseInt2), "", "", "永久有效", ISPayConstant.PAY_FOR_GIFT, (Map<String, Object>) hashMap);
                    return;
                }
                QuanActivity.this.showToastMsg(R.string.please_input_right_number);
            }
        });
        this.GiftPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.quan.QuanActivity.17
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                WindowManager.LayoutParams attributes = QuanActivity.this.getWindow().getAttributes();
                attributes.alpha = 1.0f;
                QuanActivity.this.getWindow().setAttributes(attributes);
            }
        });
        this.GiftPopView.setFocusable(true);
        this.GiftPopView.setOutsideTouchable(false);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.alpha = 0.3f;
        getWindow().setAttributes(attributes);
        this.GiftPopView.setAnimationStyle(R.anim.anim_popupwindow_show);
        this.GiftPopView.setSoftInputMode(16);
        this.GiftPopView.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
    }

    @Override // com.example.is.view.IQuanListView
    public void setGiftTypeList(ArrayList<QuanGiftJsonBean> arrayList) {
        this.giftTypeList = arrayList;
    }

    @Override // com.example.is.view.IQuanListView
    public void sendGiftSucc(Map<String, Object> map) {
        String valueOf = String.valueOf(map.get("talkid"));
        QuanGiftJsonBean quanGiftJsonBean = (QuanGiftJsonBean) map.get("gift");
        Iterator<QuanItem> it = this.items.iterator();
        while (it.hasNext()) {
            QuanItem next = it.next();
            if (next.getId().equals(valueOf)) {
                next.getGifts().add(quanGiftJsonBean);
                this.listAdapter.notifyDataSetChanged();
                return;
            }
        }
    }
}