package com.example.is.activities.quan;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.onekeyshare.ShareContentCustomizeCallback;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.QZone;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.media.VideoPlayActivity;
import com.example.is.activities.pay.PayAllActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.adapter.quan.DeatilsCommentListAdapter;
import com.example.is.adapter.quan.DetailGiftsAdapter;
import com.example.is.adapter.quan.GiftTypeAdapter;
import com.example.is.adapter.quan.GridAdapter;
import com.example.is.adapter.quan.ZanListAdapter;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.ImageBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.QuanUser;
import com.example.is.bean.quan.ZanEntity;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.presenter.QuanDeatilPresenter;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.tool.DataHolder;
import com.example.is.utils.tool.UserInfoUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.example.is.view.IQuanDeatilView;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.GridViewInListUtil;
import com.xckj.base.Utils.ui.customView.HorizontalListView;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.NoScrollListViewUtil;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.base.IBaseView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class QuanItemDeatilsActivity extends BaseMVPActivity<IQuanDeatilView, QuanDeatilPresenter> implements IQuanDeatilView {
    private static final String INTENT_KEY_TALK_ID = "talkid";
    private PopupWindow GiftPopView;
    private IWXAPI api;
    private RelativeLayout articleReplyBox;
    private String chatName;
    private String chatType;
    private DeatilsCommentListAdapter commentAdapter;
    private EditText commentEdit;
    private NoScrollListViewUtil commentListView;
    private TextView commentView;
    private RelativeLayout commentsLayout;
    private ImageView contentImage;
    private TextView contentView;
    private TextView deleteView;
    private ImageView flagVideoView;
    private ArrayList<QuanGiftJsonBean> giftTypeList;
    private DetailGiftsAdapter giftadAdapter;
    private RelativeLayout giftsLayout;
    private NoScrollListViewUtil giftsListview;
    private TextView gotoChatBtn;
    private ImageView imageView;
    private RelativeLayout imageViewLayout;
    private GridViewInListUtil imagesView;
    private RelativeLayout layout;
    private LinearLayout listLayout;
    private IconFontTextView locationView;
    private String schoolID;
    private String schoolIP;
    private ImageView sendComment;
    private TextView sendGiftBtn;
    private Map<String, Object> sendGiftRequestMap;
    private TextView sendTimeView;
    private TextView shareBtn;
    private String talkId;
    private QuanUser thisUser;
    private ISAvatarImageView userHeadView;
    private String userID;
    private TextView userNameView;
    private String userType;
    private float xoff;
    private float yoff;
    private ZanListAdapter zanAdapter;
    private TextView zanListTextView;
    private GridViewInListUtil zanListView;
    private TextView zanView;
    private RelativeLayout zansLayout;
    private QuanItem quanItem = new QuanItem();
    private Handler handler = new Handler() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.11
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 666) {
                Glide.with((Activity) QuanItemDeatilsActivity.this).load(QuanItemDeatilsActivity.this.quanItem.getImagePaths().get(0).getPath()).placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).centerCrop().thumbnail(0.5f).into(QuanItemDeatilsActivity.this.imageView);
            }
            super.handleMessage(message);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.quan_item_deatils);
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912", true);
        this.api = createWXAPI;
        createWXAPI.registerApp("wx76b33beb9b123912");
        findViews();
        if (bundle != null) {
            this.talkId = bundle.getString(INTENT_KEY_TALK_ID);
        } else if (getIntent() != null) {
            this.talkId = getIntent().getStringExtra(INTENT_KEY_TALK_ID);
        } else {
            showToastMsg(R.string.toast_no_data);
            finish();
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String userName = loginInfo.getUserName();
        String navicolor = loginInfo.getNavicolor();
        String userImage = loginInfo.getUserImage();
        this.chatName = loginInfo.getChatName();
        this.schoolIP = loginInfo.getSchoolIp();
        this.chatType = loginInfo.getChatType();
        this.userType = loginInfo.getUserType();
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        QuanUser quanUser = new QuanUser();
        this.thisUser = quanUser;
        quanUser.setUserId(this.schoolID + "_" + this.userID);
        this.thisUser.setHeadPath(userImage);
        this.thisUser.setUserName(userName + this.userType);
        DeatilsCommentListAdapter deatilsCommentListAdapter = new DeatilsCommentListAdapter(this.quanItem.getComments(), this, this.schoolIP);
        this.commentAdapter = deatilsCommentListAdapter;
        this.commentListView.setAdapter(deatilsCommentListAdapter);
        ZanListAdapter zanListAdapter = new ZanListAdapter(this.quanItem, this, this.schoolIP);
        this.zanAdapter = zanListAdapter;
        this.zanListView.setAdapter(zanListAdapter);
        int width = ((WindowManager) getSystemService("window")).getDefaultDisplay().getWidth() / dip2px(40.0f);
        if (width > 10) {
            width -= 4;
        } else if (width > 2) {
            width -= 2;
        }
        this.zanListView.setNumColumns(width);
        ((QuanDeatilPresenter) this.p).getDeatilInfo(this.schoolIP + getString(R.string.method_quanzi_detail), this.talkId, this.thisUser.getUserId());
        HashMap hashMap = new HashMap();
        hashMap.put("userid", this.userID);
        ((QuanDeatilPresenter) this.p).getGiftTypeList(this.schoolIP + getString(R.string.method_get_all_gift), hashMap);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 58285 && i2 == -1) {
            QuanGiftJsonBean quanGiftJsonBean = new QuanGiftJsonBean();
            quanGiftJsonBean.setBg_num(Integer.parseInt(intent.getStringExtra("bg_num")));
            quanGiftJsonBean.setPg_id(intent.getStringExtra("pg_id"));
            quanGiftJsonBean.setSl_id(intent.getStringExtra("sl_id"));
            quanGiftJsonBean.setUserId(intent.getStringExtra("userid"));
            quanGiftJsonBean.setUserName(intent.getStringExtra("username"));
            quanGiftJsonBean.setPg_name(intent.getStringExtra("pg_name"));
            quanGiftJsonBean.setPg_img(intent.getStringExtra("pg_IMG"));
            quanGiftJsonBean.setUserPhoto(intent.getStringExtra("userphoto"));
            Map<String, Object> hashMap = new HashMap<>();
            hashMap.put(INTENT_KEY_TALK_ID, intent.getStringExtra(INTENT_KEY_TALK_ID));
            hashMap.put("gift", quanGiftJsonBean);
            sendGiftSucc(hashMap);
        }
        super.onActivityResult(i, i2, intent);
    }

    private void findViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.userHeadView = (ISAvatarImageView) findViewById(R.id.img_head);
        this.userNameView = (TextView) findViewById(R.id.tv_name);
        this.sendTimeView = (TextView) findViewById(R.id.tv_send_time);
        this.contentView = (TextView) findViewById(R.id.tv_content);
        this.contentImage = (ImageView) findViewById(R.id.iv_temp_unuse);
        this.locationView = findViewById(R.id.text_location);
        this.imagesView = findViewById(R.id.grid_imgs);
        this.imageView = (ImageView) findViewById(R.id.iv_image_one);
        this.imageViewLayout = (RelativeLayout) findViewById(R.id.layout_iv_image_one);
        this.flagVideoView = (ImageView) findViewById(R.id.flag_video);
        this.giftsLayout = (RelativeLayout) findViewById(R.id.layout_gifts);
        this.giftsListview = findViewById(R.id.listview_gifts);
        this.zanView = (TextView) findViewById(R.id.praise_btn);
        this.commentView = (TextView) findViewById(R.id.add_comment_btn);
        this.gotoChatBtn = (TextView) findViewById(R.id.goto_chat_btn);
        this.sendGiftBtn = (TextView) findViewById(R.id.send_gift_btn);
        this.shareBtn = (TextView) findViewById(R.id.share_btn);
        this.deleteView = (TextView) findViewById(R.id.delete_quanzi);
        this.commentsLayout = (RelativeLayout) findViewById(R.id.layout_comments);
        this.commentListView = findViewById(R.id.lv_comment_list);
        this.zansLayout = (RelativeLayout) findViewById(R.id.layout_zans);
        this.zanListView = findViewById(R.id.lv_zan_users);
        this.zanListTextView = (TextView) findViewById(R.id.tv_zan_users);
        this.listLayout = (LinearLayout) findViewById(R.id.list_layout);
        this.commentEdit = (EditText) findViewById(R.id.et_comment);
        this.sendComment = (ImageView) findViewById(R.id.btn_send_comment);
        this.articleReplyBox = (RelativeLayout) findViewById(R.id.articleReplyBox);
        ((TextView) findViewById(2131362902)).setText(R.string.details);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                QuanItemDeatilsActivity.this.finish();
            }
        });
        this.contentView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                TextView textView = new TextView(QuanItemDeatilsActivity.this);
                final PopupWindow popupWindow = new PopupWindow((Context) QuanItemDeatilsActivity.this);
                textView.setText(QuanItemDeatilsActivity.this.getString(R.string.chat_copy));
                textView.setTextColor(UIUtils.getColor(QuanItemDeatilsActivity.this, 2131100174));
                textView.setPadding(15, 10, 15, 10);
                textView.setBackgroundResource(R.drawable.delete_bg);
                textView.setGravity(17);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ((ClipboardManager) QuanItemDeatilsActivity.this.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, QuanItemDeatilsActivity.this.contentView.getText().toString()));
                        ToastUtil.showToast(QuanItemDeatilsActivity.this, (int) R.string.copy_finish);
                        popupWindow.dismiss();
                    }
                });
                popupWindow.setHeight(QuanItemDeatilsActivity.this.dp2px(50));
                popupWindow.setWidth(-2);
                popupWindow.setBackgroundDrawable(new BitmapDrawable());
                popupWindow.setOutsideTouchable(true);
                popupWindow.setFocusable(true);
                popupWindow.setContentView(textView);
                popupWindow.showAsDropDown(QuanItemDeatilsActivity.this.contentView, (int) (QuanItemDeatilsActivity.this.contentView.getWidth() / 2.5d), -(QuanItemDeatilsActivity.this.contentView.getHeight() + popupWindow.getHeight()));
                return true;
            }
        });
        this.deleteView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(QuanItemDeatilsActivity.this, 2131886361);
                iSAlertDialog.setTitle((int) R.string.alert_confirm_delete_quanzi);
                iSAlertDialog.setMessage(QuanItemDeatilsActivity.this.getString(R.string.alert_confirm_delete_quanzi_message));
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.3.1
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        iSAlertDialog2.dismiss();
                    }
                });
                iSAlertDialog.setPositiveButton((int) R.string.delete, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.3.2
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                        ((QuanDeatilPresenter) QuanItemDeatilsActivity.this.p).deleteQuanzi(QuanItemDeatilsActivity.this.schoolIP + QuanItemDeatilsActivity.this.getString(R.string.method_delete_quanzi), QuanItemDeatilsActivity.this.quanItem.getId(), QuanItemDeatilsActivity.this.thisUser.getUserId());
                        iSAlertDialog2.dismiss();
                    }
                });
                iSAlertDialog.show();
            }
        });
        this.shareBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuanItemDeatilsActivity.this.m156lambda$findViews$2$comexampleisactivitiesquanQuanItemDeatilsActivity(view);
            }
        });
        this.zanView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.4
            /* JADX WARN: Type inference failed for: r2v10, types: [com.example.is.activities.quan.QuanItemDeatilsActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean isiIsZan = QuanItemDeatilsActivity.this.quanItem.isiIsZan();
                ((QuanDeatilPresenter) QuanItemDeatilsActivity.this.p).changeZan(QuanItemDeatilsActivity.this.schoolIP + QuanItemDeatilsActivity.this.getString(R.string.method_add_zan), QuanItemDeatilsActivity.this.quanItem.getId(), QuanItemDeatilsActivity.this.thisUser.getUserId(), isiIsZan ? 1 : 0);
                ArrayList<ZanEntity> prasses = QuanItemDeatilsActivity.this.quanItem.getPrasses();
                if (prasses == null) {
                    prasses = new ArrayList<>();
                }
                if (!QuanItemDeatilsActivity.this.quanItem.isiIsZan()) {
                    QuanItemDeatilsActivity.this.zanView.setTextColor(QuanItemDeatilsActivity.this.getResources().getColor(R.color.bg_quanzi_red));
                    QuanItemDeatilsActivity.this.zanView.setText(QuanItemDeatilsActivity.this.getString(2131821153));
                    QuanItemDeatilsActivity.this.quanItem.setiIsZan(true);
                    ZanEntity zanEntity = new ZanEntity();
                    zanEntity.setMsgid(QuanItemDeatilsActivity.this.quanItem.getId());
                    zanEntity.setZanTime(new Date());
                    zanEntity.setZanUser(QuanItemDeatilsActivity.this.thisUser);
                    prasses.add(zanEntity);
                } else {
                    QuanItemDeatilsActivity.this.zanView.setTextColor(QuanItemDeatilsActivity.this.getResources().getColor(R.color.gray_quanzi_icon));
                    QuanItemDeatilsActivity.this.zanView.setText(QuanItemDeatilsActivity.this.getString(2131821153));
                    QuanItemDeatilsActivity.this.quanItem.setiIsZan(false);
                    Iterator<ZanEntity> it = prasses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ZanEntity next = it.next();
                        if (next.getZanUser().getUserId().equals(QuanItemDeatilsActivity.this.thisUser.getUserId())) {
                            prasses.remove(next);
                            break;
                        }
                    }
                }
                if (QuanItemDeatilsActivity.this.quanItem.getPrasses() == null || QuanItemDeatilsActivity.this.quanItem.getPrasses().size() <= 0) {
                    QuanItemDeatilsActivity.this.zansLayout.setVisibility(8);
                    return;
                }
                QuanItemDeatilsActivity.this.zansLayout.setVisibility(0);
                QuanItemDeatilsActivity.this.listLayout.setVisibility(0);
                if ("1".equals(QuanItemDeatilsActivity.this.quanItem.getActivityType())) {
                    QuanItemDeatilsActivity.this.zanListTextView.setVisibility(0);
                    QuanItemDeatilsActivity.this.zanListView.setVisibility(8);
                    TextView textView = QuanItemDeatilsActivity.this.zanListTextView;
                    QuanItemDeatilsActivity quanItemDeatilsActivity = QuanItemDeatilsActivity.this;
                    textView.setText(quanItemDeatilsActivity.getString(R.string.number_of_zan, new Object[]{Integer.valueOf(quanItemDeatilsActivity.quanItem.getPrasses().size())}));
                    return;
                }
                QuanItemDeatilsActivity.this.zanListView.setVisibility(0);
                QuanItemDeatilsActivity.this.zanListTextView.setVisibility(8);
                QuanItemDeatilsActivity quanItemDeatilsActivity2 = QuanItemDeatilsActivity.this;
                QuanItem quanItem = QuanItemDeatilsActivity.this.quanItem;
                ?? r2 = QuanItemDeatilsActivity.this;
                quanItemDeatilsActivity2.zanAdapter = new ZanListAdapter(quanItem, r2, ((QuanItemDeatilsActivity) r2).schoolIP);
                QuanItemDeatilsActivity.this.zanListView.setAdapter(QuanItemDeatilsActivity.this.zanAdapter);
            }
        });
        this.commentView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanItemDeatilsActivity.this.inputComment(null);
            }
        });
        this.gotoChatBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                if (QuanItemDeatilsActivity.this.quanItem != null && QuanItemDeatilsActivity.this.quanItem.getSendUser() != null && !IsStringUtil.isEmpty(QuanItemDeatilsActivity.this.quanItem.getSendUser().getUserId()) && QuanItemDeatilsActivity.this.thisUser != null && !IsStringUtil.isEmpty(QuanItemDeatilsActivity.this.thisUser.getUserId())) {
                    String str = QuanItemDeatilsActivity.this.quanItem.getSendUser().getUserId().split("_")[0];
                    if ("1".equals(QuanItemDeatilsActivity.this.chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(QuanItemDeatilsActivity.this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(QuanItemDeatilsActivity.this.chatType) && "教师".equals(QuanItemDeatilsActivity.this.userType))) {
                        if (!QuanItemDeatilsActivity.this.thisUser.getUserId().equals(QuanItemDeatilsActivity.this.quanItem.getSendUser().getUserId())) {
                            QuanItemDeatilsActivity quanItemDeatilsActivity = QuanItemDeatilsActivity.this;
                            quanItemDeatilsActivity.gotoHxSingleChat(quanItemDeatilsActivity.quanItem.getSendUser().getUserId(), QuanItemDeatilsActivity.this.quanItem.getSendUser().getUserName(), QuanItemDeatilsActivity.this.quanItem.getSendUser().getHeadPath());
                            return;
                        }
                        QuanItemDeatilsActivity.this.showToastMsg(R.string.cannot_chat_whit_oneself);
                        return;
                    } else if ("2".equals(QuanItemDeatilsActivity.this.chatType)) {
                        QuanItemDeatilsActivity.this.showToastMsg(R.string.no_pay_for_chat);
                        return;
                    } else {
                        QuanItemDeatilsActivity.this.showToastMsg("未知的类型");
                        return;
                    }
                }
                QuanItemDeatilsActivity.this.showToastMsg(R.string.toast_no_data);
            }
        });
        this.sendGiftBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanItemDeatilsActivity.this.sendGiftRequestMap = new HashMap();
                QuanItemDeatilsActivity.this.sendGiftRequestMap.put(QuanItemDeatilsActivity.INTENT_KEY_TALK_ID, QuanItemDeatilsActivity.this.quanItem.getId());
                QuanItemDeatilsActivity.this.sendGiftRequestMap.put("talkuserid", QuanItemDeatilsActivity.this.quanItem.getSendUser().getUserId());
                QuanItemDeatilsActivity quanItemDeatilsActivity = QuanItemDeatilsActivity.this;
                quanItemDeatilsActivity.showPayPop(quanItemDeatilsActivity.sendGiftRequestMap);
            }
        });
        ((LinearLayout) findViewById(R.id.article_box)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.8
            /* JADX WARN: Type inference failed for: r2v7, types: [com.example.is.activities.quan.QuanItemDeatilsActivity, android.content.Context] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!FastDoubleClickUtil.fastDoubleClick() && QuanItemDeatilsActivity.this.articleReplyBox.getVisibility() == 0) {
                    QuanItemDeatilsActivity.this.articleReplyBox.setVisibility(8);
                    ?? r2 = QuanItemDeatilsActivity.this;
                    SoftInputUtil.hideSoftInput((Context) r2, ((QuanItemDeatilsActivity) r2).commentEdit);
                }
            }
        });
        this.commentListView.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.9
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                QuanItemDeatilsActivity.this.xoff = motionEvent.getRawX();
                QuanItemDeatilsActivity.this.yoff = motionEvent.getRawY();
                return false;
            }
        });
        this.commentListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.10
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, final int i, long j) {
                if (!QuanItemDeatilsActivity.this.quanItem.getComments().get(i).getSendUser().getUserId().equals(QuanItemDeatilsActivity.this.thisUser.getUserId())) {
                    QuanUser sendUser = QuanItemDeatilsActivity.this.quanItem.getComments().get(i).getSendUser();
                    if (sendUser != null) {
                        QuanItemDeatilsActivity.this.inputComment(sendUser);
                        return;
                    }
                    return;
                }
                TextView textView = new TextView(QuanItemDeatilsActivity.this);
                final PopupWindow popupWindow = new PopupWindow((Context) QuanItemDeatilsActivity.this);
                textView.setText(R.string.delete);
                textView.setTextColor(QuanItemDeatilsActivity.this.getResources().getColor(2131100174));
                textView.setPadding(15, 10, 15, 10);
                textView.setBackgroundResource(R.drawable.delete_bg);
                textView.setGravity(17);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.10.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (FastDoubleClickUtil.fastDoubleClick()) {
                            return;
                        }
                        ((QuanDeatilPresenter) QuanItemDeatilsActivity.this.p).deleteComment(QuanItemDeatilsActivity.this.schoolIP + QuanItemDeatilsActivity.this.getString(R.string.method_delete_comment), QuanItemDeatilsActivity.this.quanItem.getComments().get(i).getId(), QuanItemDeatilsActivity.this.thisUser.getUserId());
                        QuanItemDeatilsActivity.this.quanItem.getComments().remove(i);
                        if (QuanItemDeatilsActivity.this.quanItem.getComments() == null || QuanItemDeatilsActivity.this.quanItem.getComments().size() <= 0) {
                            QuanItemDeatilsActivity.this.commentsLayout.setVisibility(8);
                        }
                        QuanItemDeatilsActivity.this.commentAdapter = new DeatilsCommentListAdapter(QuanItemDeatilsActivity.this.quanItem.getComments(), QuanItemDeatilsActivity.this, QuanItemDeatilsActivity.this.schoolIP);
                        QuanItemDeatilsActivity.this.commentListView.setAdapter(QuanItemDeatilsActivity.this.commentAdapter);
                        popupWindow.dismiss();
                    }
                });
                popupWindow.setHeight(-2);
                popupWindow.setWidth(-2);
                popupWindow.setBackgroundDrawable(new BitmapDrawable());
                popupWindow.setOutsideTouchable(true);
                popupWindow.setFocusable(true);
                popupWindow.setContentView(textView);
                popupWindow.showAtLocation(adapterView, 8388659, ((int) QuanItemDeatilsActivity.this.xoff) - 50, ((int) QuanItemDeatilsActivity.this.yoff) - 100);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViews$2$com-example-is-activities-quan-QuanItemDeatilsActivity  reason: not valid java name */
    public /* synthetic */ void m156lambda$findViews$2$comexampleisactivitiesquanQuanItemDeatilsActivity(View view) {
        new Thread(new Runnable() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                QuanItemDeatilsActivity.this.m155lambda$findViews$1$comexampleisactivitiesquanQuanItemDeatilsActivity();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$findViews$1$com-example-is-activities-quan-QuanItemDeatilsActivity  reason: not valid java name */
    public /* synthetic */ void m155lambda$findViews$1$comexampleisactivitiesquanQuanItemDeatilsActivity() {
        if (IsStringUtil.isEmpty(this.quanItem.getShareUrl())) {
            showToastMsg(R.string.no_quan_data);
            return;
        }
        OnekeyShare onekeyShare = new OnekeyShare();
        onekeyShare.disableSSOWhenAuthorize();
        onekeyShare.setTitle(IsStringUtil.isEmpty(this.quanItem.getContent()) ? "IS圈子的精彩，与你一同分享！" : this.quanItem.getContent());
        onekeyShare.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
        onekeyShare.setUrl(this.quanItem.getShareUrl());
        onekeyShare.addHiddenPlatform(SinaWeibo.NAME);
        onekeyShare.addHiddenPlatform(QQ.NAME);
        onekeyShare.addHiddenPlatform(QZone.NAME);
        onekeyShare.setShareContentCustomizeCallback(new ShareContentCustomizeCallback() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity$$ExternalSyntheticLambda1
            @Override // cn.sharesdk.onekeyshare.ShareContentCustomizeCallback
            public final void onShare(Platform platform, Platform.ShareParams shareParams) {
                QuanItemDeatilsActivity.this.m154lambda$findViews$0$comexampleisactivitiesquanQuanItemDeatilsActivity(platform, shareParams);
            }
        });
        onekeyShare.show(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$findViews$0$com-example-is-activities-quan-QuanItemDeatilsActivity  reason: not valid java name */
    public /* synthetic */ void m154lambda$findViews$0$comexampleisactivitiesquanQuanItemDeatilsActivity(Platform platform, Platform.ShareParams shareParams) {
        if (Wechat.NAME.equals(platform.getName()) || WechatMoments.NAME.equals(platform.getName())) {
            shareParams.setShareType(4);
            shareParams.setUrl(this.quanItem.getShareUrl());
            shareParams.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
            shareParams.setTitle(IsStringUtil.isEmpty(this.quanItem.getContent()) ? "IS圈子的精彩，与你一同分享！" : this.quanItem.getContent());
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_TALK_ID, BaseStringUtil.getUnNullString(this.talkId));
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void inputComment(final QuanUser quanUser) {
        if (this.articleReplyBox.getVisibility() == 8) {
            this.commentEdit.setText("");
        }
        this.articleReplyBox.setVisibility(0);
        SoftInputUtil.showSoftInput(this, this.commentEdit);
        if (quanUser != null && quanUser.getUserName() != null && !quanUser.getUserName().equals("")) {
            this.commentEdit.setHint(getString(R.string.recover_someone, new Object[]{quanUser.getUserName()}));
        } else {
            this.commentEdit.setHint(R.string.comment);
        }
        this.commentEdit.requestFocus();
        this.sendComment.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.12
            /* JADX WARN: Type inference failed for: r4v22, types: [com.example.is.activities.quan.QuanItemDeatilsActivity, android.content.Context] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                String obj = QuanItemDeatilsActivity.this.commentEdit.getText().toString();
                if (IsStringUtil.isEmpty(obj)) {
                    ToastUtil.showToast(QuanItemDeatilsActivity.this, (int) R.string.please_enter_comment);
                    return;
                }
                QuanComment quanComment = new QuanComment();
                quanComment.setContent(obj);
                quanComment.setSendUser(QuanItemDeatilsActivity.this.thisUser);
                QuanUser quanUser2 = quanUser;
                if (quanUser2 != null) {
                    quanComment.setToUser(quanUser2);
                }
                quanComment.setTalkId(QuanItemDeatilsActivity.this.quanItem.getId());
                quanComment.setSendTime(new Date());
                ((QuanDeatilPresenter) QuanItemDeatilsActivity.this.p).sendComment(QuanItemDeatilsActivity.this.schoolIP + QuanItemDeatilsActivity.this.getString(R.string.method_add_comment), quanComment);
                if (QuanItemDeatilsActivity.this.articleReplyBox.getVisibility() == 0) {
                    QuanItemDeatilsActivity.this.commentEdit.setText("");
                    QuanItemDeatilsActivity.this.articleReplyBox.setVisibility(8);
                    ?? r4 = QuanItemDeatilsActivity.this;
                    SoftInputUtil.hideSoftInput((Context) r4, ((QuanItemDeatilsActivity) r4).commentEdit);
                }
            }
        });
    }

    public void onBackPressed() {
        if (this.articleReplyBox.getVisibility() == 0) {
            this.articleReplyBox.setVisibility(8);
        } else {
            super.onBackPressed();
        }
    }

    private int dip2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class MyImageGetter implements Html.ImageGetter {
        ImageView imageView;

        MyImageGetter(ImageView imageView) {
            this.imageView = imageView;
        }

        @Override // android.text.Html.ImageGetter
        public Drawable getDrawable(String str) {
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.MyImageGetter.1
                @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                    onResourceReady((GlideDrawable) obj, (GlideAnimation<? super GlideDrawable>) glideAnimation);
                }

                @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget
                public void onResourceReady(GlideDrawable glideDrawable, GlideAnimation<? super GlideDrawable> glideAnimation) {
                    super.onResourceReady(glideDrawable, glideAnimation);
                }

                @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(Drawable drawable) {
                    super.onLoadStarted(drawable);
                }

                @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                }
            };
            Glide.with((Activity) QuanItemDeatilsActivity.this).load(str).placeholder(2131100174).crossFade().thumbnail(0.5f).into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }

    @Override // com.example.is.view.IQuanDeatilView
    public void deleteQuanzi() {
        setResult(-1);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanDeatilView
    public void addComment(QuanComment quanComment) {
        ArrayList<QuanComment> comments = this.quanItem.getComments();
        comments.add(quanComment);
        this.quanItem.setComments(comments);
        if (this.quanItem.getComments() != null && this.quanItem.getComments().size() > 0) {
            this.commentsLayout.setVisibility(0);
            this.commentListView.setVisibility(0);
        }
        DeatilsCommentListAdapter deatilsCommentListAdapter = new DeatilsCommentListAdapter(this.quanItem.getComments(), this, this.schoolIP);
        this.commentAdapter = deatilsCommentListAdapter;
        this.commentListView.setAdapter(deatilsCommentListAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanDeatilView
    public void changeUI(QuanItem quanItem, String str) {
        if (quanItem == null) {
            return;
        }
        String str2 = str == null ? "0" : str;
        setQuanItem(quanItem);
        str2.hashCode();
        char c = 65535;
        switch (str2.hashCode()) {
            case 48:
                if (str2.equals("0")) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (str2.equals("1")) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (str2.equals("2")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 2:
                this.zanView.setVisibility(0);
                this.commentView.setVisibility(0);
                if ((!"1".equals(this.chatType) && !PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType)) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && !"教师".equals(this.userType))) {
                    this.gotoChatBtn.setVisibility(8);
                } else {
                    this.gotoChatBtn.setVisibility(0);
                }
                if (UserInfoUtil.isEduUser(this.thisUser.getUserId())) {
                    this.sendGiftBtn.setVisibility(8);
                } else {
                    this.sendGiftBtn.setVisibility(0);
                }
                if (!IsStringUtil.isEmpty(this.quanItem.getShareUrl())) {
                    if (UserInfoUtil.isEduUser(this.thisUser.getUserId()) || UserInfoUtil.isEduUser(this.quanItem.getSendUser().getUserId())) {
                        this.shareBtn.setVisibility(8);
                        break;
                    } else {
                        this.shareBtn.setVisibility(0);
                        break;
                    }
                } else {
                    this.shareBtn.setVisibility(8);
                    break;
                }
                break;
            case 1:
                this.zanView.setVisibility(8);
                this.commentView.setVisibility(8);
                this.gotoChatBtn.setVisibility(8);
                this.sendGiftBtn.setVisibility(8);
                this.shareBtn.setVisibility(8);
                break;
        }
        if (this.quanItem.getComments() == null || this.quanItem.getComments().size() <= 0) {
            this.commentsLayout.setVisibility(8);
        } else {
            this.listLayout.setVisibility(0);
            this.commentsLayout.setVisibility(0);
        }
        if (this.quanItem.getPrasses() == null || this.quanItem.getPrasses().size() <= 0) {
            this.zansLayout.setVisibility(8);
        } else {
            this.listLayout.setVisibility(0);
            this.zansLayout.setVisibility(0);
        }
        String userId = this.quanItem.getSendUser().getUserId();
        String userName = this.quanItem.getSendUser().getUserName();
        String userType = IsStringUtil.getUserType(this.quanItem.getSendUser().getUserId());
        ImageViewSetUtil.setISUserAvater(this, this.userHeadView, new UserHeadBean(userId, userName, this.quanItem.getSendUser().getHeadPath(), userType, IsStringUtil.getBadgeColorByUserType(this, userType)));
        this.userNameView.setText(this.quanItem.getSendUser().getUserName());
        this.sendTimeView.setText(getSendTime(this.quanItem.getTime()));
        this.contentView.setText(Html.fromHtml(this.quanItem.getContent(), new MyImageGetter(this.contentImage), null));
        if (!IsStringUtil.isEmpty(this.quanItem.getLocation()) && !IsStringUtil.isEmpty(this.quanItem.getSendUser().getSchoolName())) {
            this.locationView.setVisibility(0);
            IconFontTextView iconFontTextView = this.locationView;
            iconFontTextView.setText(this.quanItem.getLocation() + " " + this.quanItem.getSendUser().getSchoolName());
        } else if (IsStringUtil.isEmpty(this.quanItem.getLocation()) && !IsStringUtil.isEmpty(this.quanItem.getSendUser().getSchoolName())) {
            this.locationView.setVisibility(0);
            this.locationView.setText(this.quanItem.getSendUser().getSchoolName());
        } else if (!IsStringUtil.isEmpty(this.quanItem.getLocation()) && IsStringUtil.isEmpty(this.quanItem.getSendUser().getSchoolName())) {
            this.locationView.setVisibility(0);
            this.locationView.setText(this.quanItem.getLocation());
        } else {
            this.locationView.setVisibility(8);
        }
        if ((this.schoolID + "_" + this.userID).equals(this.quanItem.getSendUser().getUserId())) {
            this.deleteView.setVisibility(0);
        } else {
            this.deleteView.setVisibility(8);
        }
        if (this.quanItem.isiIsZan()) {
            this.zanView.setTextColor(getResources().getColor(R.color.bg_quanzi_red));
            this.zanView.setText(getString(2131821153));
        } else if (this.quanItem.getPrasses().size() > 0) {
            this.zanView.setTextColor(getResources().getColor(R.color.gray_quanzi_icon));
            this.zanView.setText(getString(2131821153));
        } else {
            this.zanView.setTextColor(getResources().getColor(R.color.gray_quanzi_icon));
            this.zanView.setText(getString(2131821153));
        }
        int fileType = this.quanItem.getFileType();
        if (fileType == 1) {
            this.flagVideoView.setVisibility(8);
            if (this.quanItem.getImagePaths().size() == 1) {
                this.imageViewLayout.setVisibility(0);
                this.imagesView.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.imageView.getLayoutParams();
                if (this.quanItem.getImagePaths().get(0).getHeight() > this.quanItem.getImagePaths().get(0).getWidth()) {
                    layoutParams.width = dip2px(120.0f);
                    layoutParams.height = (int) (dip2px(120.0f) * (this.quanItem.getImagePaths().get(0).getHeight() / this.quanItem.getImagePaths().get(0).getWidth()));
                    if (layoutParams.height > getWindowManager().getDefaultDisplay().getHeight() * 0.618d) {
                        layoutParams.height = (int) (getWindowManager().getDefaultDisplay().getHeight() * 0.618d);
                    }
                    this.imageView.setLayoutParams(layoutParams);
                } else {
                    layoutParams.width = (int) ((getWindowManager().getDefaultDisplay().getWidth() - dip2px(50.0f)) * 0.618d);
                    layoutParams.height = (int) ((getWindowManager().getDefaultDisplay().getWidth() - dip2px(50.0f)) * 0.618d * (this.quanItem.getImagePaths().get(0).getHeight() / this.quanItem.getImagePaths().get(0).getWidth()));
                    this.imageView.setLayoutParams(layoutParams);
                }
                new Timer().schedule(new TimerTask() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.13
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        QuanItemDeatilsActivity.this.handler.sendEmptyMessage(666);
                    }
                }, 500L);
            } else {
                this.imagesView.setVisibility(0);
                this.imageViewLayout.setVisibility(8);
                this.imagesView.setAdapter(new GridAdapter(this.quanItem.getImagePaths(), this));
            }
            this.imagesView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.14
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    if (QuanItemDeatilsActivity.this.quanItem.getImagePaths().size() == 4) {
                        if (i == 2) {
                            return;
                        }
                        if (i > 2) {
                            i--;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < QuanItemDeatilsActivity.this.quanItem.getRarImagePaths().size(); i2++) {
                        ImageBean imageBean = QuanItemDeatilsActivity.this.quanItem.getRarImagePaths().get(i2);
                        if (imageBean.getPath() == null || imageBean.getPath().equals("")) {
                            if (QuanItemDeatilsActivity.this.quanItem.getImagePaths().get(i2).getPath() != null) {
                                arrayList.add(QuanItemDeatilsActivity.this.quanItem.getImagePaths().get(i2).getPath());
                            } else {
                                arrayList.add("");
                            }
                        } else {
                            arrayList.add(imageBean.getPath());
                        }
                    }
                    BigPhotoViewActivity.startActivity(QuanItemDeatilsActivity.this, arrayList, i);
                }
            });
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < QuanItemDeatilsActivity.this.quanItem.getRarImagePaths().size(); i++) {
                        ImageBean imageBean = QuanItemDeatilsActivity.this.quanItem.getRarImagePaths().get(i);
                        if (imageBean.getPath() == null || imageBean.getPath().equals("")) {
                            if (QuanItemDeatilsActivity.this.quanItem.getImagePaths().get(i).getPath() != null) {
                                arrayList.add(QuanItemDeatilsActivity.this.quanItem.getImagePaths().get(i).getPath());
                            } else {
                                arrayList.add("");
                            }
                        } else {
                            arrayList.add(imageBean.getPath());
                        }
                    }
                    BigPhotoViewActivity.startActivity(QuanItemDeatilsActivity.this, arrayList, 0);
                }
            });
        } else if (fileType == 2) {
            this.imageViewLayout.setVisibility(0);
            this.imagesView.setVisibility(8);
            this.flagVideoView.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.imageView.getLayoutParams();
            if (this.quanItem.getImagePaths().get(0).getHeight() > this.quanItem.getImagePaths().get(0).getWidth()) {
                layoutParams2.width = dip2px(120.0f);
                layoutParams2.height = (int) (dip2px(120.0f) * (this.quanItem.getImagePaths().get(0).getHeight() / this.quanItem.getImagePaths().get(0).getWidth()));
                if (layoutParams2.height > getWindowManager().getDefaultDisplay().getHeight() * 0.618d) {
                    layoutParams2.height = (int) (getWindowManager().getDefaultDisplay().getHeight() * 0.618d);
                }
                this.imageView.setLayoutParams(layoutParams2);
            } else {
                layoutParams2.width = (int) ((getWindowManager().getDefaultDisplay().getWidth() - dip2px(50.0f)) * 0.618d);
                layoutParams2.height = (int) ((getWindowManager().getDefaultDisplay().getWidth() - dip2px(50.0f)) * 0.618d * (this.quanItem.getImagePaths().get(0).getHeight() / this.quanItem.getImagePaths().get(0).getWidth()));
                this.imageView.setLayoutParams(layoutParams2);
            }
            new Timer().schedule(new TimerTask() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.16
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    QuanItemDeatilsActivity.this.handler.sendEmptyMessage(666);
                }
            }, 500L);
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.17
                /* JADX WARN: Type inference failed for: r7v3, types: [com.example.is.activities.quan.QuanItemDeatilsActivity, android.app.Activity] */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("download", true);
                    hashMap.put("needfull", false);
                    hashMap.put("controller", false);
                    hashMap.put("needBack", false);
                    hashMap.put("click_close", true);
                    hashMap.put("play_again", true);
                    ?? r7 = QuanItemDeatilsActivity.this;
                    VideoPlayActivity.startActivity(r7, ((QuanItemDeatilsActivity) r7).quanItem.getLocalPaths().get(0), QuanItemDeatilsActivity.this.quanItem.getRarImagePaths().get(0).getPath(), 0, hashMap, 18544);
                }
            });
            this.imagesView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.18
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    ToastUtil.showToast(QuanItemDeatilsActivity.this, (int) R.string.nonsupport_function);
                }
            });
        } else {
            this.imageViewLayout.setVisibility(8);
            this.imagesView.setVisibility(0);
            this.flagVideoView.setVisibility(8);
            this.imagesView.setAdapter(new GridAdapter(quanItem.getImagePaths(), this));
            this.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.19
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ToastUtil.showToast(QuanItemDeatilsActivity.this, (int) R.string.nonsupport_function);
                }
            });
            this.imagesView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.20
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    ToastUtil.showToast(QuanItemDeatilsActivity.this, (int) R.string.nonsupport_function);
                }
            });
        }
        if ("1".equals(this.quanItem.getActivityType())) {
            this.zanListTextView.setVisibility(0);
            this.zanListView.setVisibility(8);
            this.zanListTextView.setText(getString(R.string.number_of_zan, new Object[]{Integer.valueOf(this.quanItem.getPrasses().size())}));
        } else {
            this.zanListView.setVisibility(0);
            this.zanListTextView.setVisibility(8);
            ZanListAdapter zanListAdapter = new ZanListAdapter(this.quanItem, this, this.schoolIP);
            this.zanAdapter = zanListAdapter;
            this.zanListView.setAdapter(zanListAdapter);
        }
        DeatilsCommentListAdapter deatilsCommentListAdapter = new DeatilsCommentListAdapter(this.quanItem.getComments(), this, this.schoolIP);
        this.commentAdapter = deatilsCommentListAdapter;
        this.commentListView.setAdapter(deatilsCommentListAdapter);
        if (this.quanItem.getGifts() != null && this.quanItem.getGifts().size() > 0) {
            this.listLayout.setVisibility(0);
            this.giftsLayout.setVisibility(0);
            DetailGiftsAdapter detailGiftsAdapter = new DetailGiftsAdapter(this, quanItem.getGifts(), this.schoolIP);
            this.giftadAdapter = detailGiftsAdapter;
            this.giftsListview.setAdapter(detailGiftsAdapter);
        } else {
            this.giftsLayout.setVisibility(8);
        }
        if (this.quanItem.getPrasses() == null || this.quanItem.getPrasses().size() <= 0) {
            if (this.quanItem.getComments() == null || this.quanItem.getComments().size() <= 0) {
                if (this.quanItem.getGifts() == null || this.quanItem.getGifts().size() <= 0) {
                    this.listLayout.setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public QuanDeatilPresenter m157createPersenter() {
        return new QuanDeatilPresenter(this);
    }

    protected void onDestroy() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        changeQuanChangeList();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanDeatilView
    public void showPayPop(final Map<String, Object> map) {
        ArrayList<QuanGiftJsonBean> arrayList = this.giftTypeList;
        if (arrayList == null || arrayList.size() <= 0) {
            showToastMsg(R.string.no_gift_types);
            return;
        }
        this.GiftPopView = new PopupWindow((Context) this);
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_gift_type, (ViewGroup) null);
        HorizontalListView findViewById = inflate.findViewById(R.id.gift_type_list);
        findViewById.setAdapter(new GiftTypeAdapter(this, this.giftTypeList));
        findViewById.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.21
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (QuanItemDeatilsActivity.this.GiftPopView != null && QuanItemDeatilsActivity.this.GiftPopView.isShowing()) {
                    QuanItemDeatilsActivity.this.GiftPopView.dismiss();
                }
                map.put("pg_name", ((QuanGiftJsonBean) QuanItemDeatilsActivity.this.giftTypeList.get(i)).getPg_name());
                map.put("pg_id", ((QuanGiftJsonBean) QuanItemDeatilsActivity.this.giftTypeList.get(i)).getPg_id());
                map.put("userid", QuanItemDeatilsActivity.this.thisUser.getUserId());
                map.put("username", QuanItemDeatilsActivity.this.thisUser.getUserName());
                map.put("userphoto", QuanItemDeatilsActivity.this.thisUser.getHeadPath());
                map.put("pg_price", ((QuanGiftJsonBean) QuanItemDeatilsActivity.this.giftTypeList.get(i)).getPg_price());
                map.put("pg_IMG", ((QuanGiftJsonBean) QuanItemDeatilsActivity.this.giftTypeList.get(i)).getPg_img());
                QuanItemDeatilsActivity.this.showGiftNumPop(map);
            }
        });
        this.GiftPopView.setFocusable(true);
        this.GiftPopView.setContentView(inflate);
        this.GiftPopView.setWidth(getWindow().getWindowManager().getDefaultDisplay().getWidth());
        this.GiftPopView.setHeight((int) (getWindow().getWindowManager().getDefaultDisplay().getHeight() * 0.3d));
        this.GiftPopView.setBackgroundDrawable(new BitmapDrawable());
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        this.GiftPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.22
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                WindowManager.LayoutParams attributes2 = QuanItemDeatilsActivity.this.getWindow().getAttributes();
                attributes2.alpha = 1.0f;
                QuanItemDeatilsActivity.this.getWindow().setAttributes(attributes2);
            }
        });
        attributes.alpha = 0.3f;
        getWindow().setAttributes(attributes);
        this.GiftPopView.showAtLocation(getWindow().getDecorView(), 81, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGiftNumPop(final Map<String, Object> map) {
        View inflate = getLayoutInflater().inflate(R.layout.input_phone_num, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edit_phone);
        editText.setHint(getString(R.string.hint_please_input_gift_number));
        editText.setText("1");
        editText.setSelection(1);
        this.GiftPopView = new PopupWindow(inflate, -2, -2);
        ((ImageView) inflate.findViewById(R.id.img_close)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (QuanItemDeatilsActivity.this.GiftPopView == null || !QuanItemDeatilsActivity.this.GiftPopView.isShowing()) {
                    return;
                }
                QuanItemDeatilsActivity.this.GiftPopView.dismiss();
            }
        });
        ((TextView) inflate.findViewById(R.id.tv_sure)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.24
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String obj = editText.getText().toString();
                if (BaseStringUtil.isNumeric(obj)) {
                    if (QuanItemDeatilsActivity.this.GiftPopView != null && QuanItemDeatilsActivity.this.GiftPopView.isShowing()) {
                        QuanItemDeatilsActivity.this.GiftPopView.dismiss();
                    }
                    int parseInt = Integer.parseInt(obj);
                    map.put("bg_num", Integer.valueOf(parseInt));
                    String valueOf = String.valueOf(map.get("pg_price"));
                    double parseInt2 = ((BaseStringUtil.isNumeric(valueOf) ? Integer.parseInt(valueOf) : 0) / 100.0d) * parseInt;
                    map.put("bg_price", Double.valueOf(parseInt2));
                    IBaseView iBaseView = QuanItemDeatilsActivity.this;
                    PayAllActivity.startPayActivity((Activity) iBaseView, parseInt + "个" + map.get("pg_name") + "充值", String.valueOf(parseInt2), "", "", "永久有效", ISPayConstant.PAY_FOR_GIFT, (Map<String, Object>) map);
                    return;
                }
                QuanItemDeatilsActivity.this.showToastMsg(R.string.please_input_right_number);
            }
        });
        this.GiftPopView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.25
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                WindowManager.LayoutParams attributes = QuanItemDeatilsActivity.this.getWindow().getAttributes();
                attributes.alpha = 1.0f;
                QuanItemDeatilsActivity.this.getWindow().setAttributes(attributes);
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

    @Override // com.example.is.view.IQuanDeatilView
    public void setGiftTypeList(ArrayList<QuanGiftJsonBean> arrayList) {
        this.giftTypeList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IQuanDeatilView
    public void sendGiftSucc(Map<String, Object> map) {
        String valueOf = String.valueOf(map.get(INTENT_KEY_TALK_ID));
        QuanGiftJsonBean quanGiftJsonBean = (QuanGiftJsonBean) map.get("gift");
        if (this.quanItem.getId().equals(valueOf)) {
            if (this.quanItem.getGifts() != null) {
                this.quanItem.getGifts().add(quanGiftJsonBean);
            } else {
                ArrayList<QuanGiftJsonBean> arrayList = new ArrayList<>();
                arrayList.add(quanGiftJsonBean);
                this.quanItem.setGifts(arrayList);
            }
            this.giftsLayout.setVisibility(0);
            DetailGiftsAdapter detailGiftsAdapter = new DetailGiftsAdapter(this, this.quanItem.getGifts(), this.schoolIP);
            this.giftadAdapter = detailGiftsAdapter;
            this.giftsListview.setAdapter(detailGiftsAdapter);
        }
    }

    private void setQuanItem(QuanItem quanItem) {
        this.quanItem.setCl_id(quanItem.getCl_id());
        this.quanItem.setComments(quanItem.getComments());
        this.quanItem.setContent(quanItem.getContent());
        this.quanItem.setHits(quanItem.getHits());
        this.quanItem.setId(quanItem.getId());
        this.quanItem.setiIsZan(quanItem.isiIsZan());
        this.quanItem.setImagePaths(quanItem.getImagePaths());
        this.quanItem.setRarImagePaths(quanItem.getRarImagePaths());
        this.quanItem.setPrasses(quanItem.getPrasses());
        this.quanItem.setSendUser(quanItem.getSendUser());
        this.quanItem.setTime(quanItem.getTime());
        this.quanItem.setIconImages(quanItem.getIconImages());
        this.quanItem.setGifts(quanItem.getGifts());
        this.quanItem.setFileType(quanItem.getFileType());
        this.quanItem.setLocalPaths(quanItem.getLocalPaths());
        this.quanItem.setLocation(quanItem.getLocation());
        this.quanItem.setActivityId(quanItem.getActivityId());
        this.quanItem.setActivityType(quanItem.getActivityType());
        this.quanItem.setShareUrl(quanItem.getShareUrl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void gotoHxSingleChat(final String str, final String str2, final String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.chatName);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(this, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.activities.quan.QuanItemDeatilsActivity.26
            public void onProgress() {
            }

            public void onSuccess() {
                ChattingActivity.startSignChat(QuanItemDeatilsActivity.this, str, str2, str3);
            }

            public void onFail() {
                ToastUtil.showToast(QuanItemDeatilsActivity.this, 2131821470);
            }
        });
    }

    private void changeQuanChangeList() {
        ArrayList<QuanItem> changeList = DataHolder.getInstance().getChangeList();
        ArrayList arrayList = new ArrayList();
        Iterator<QuanItem> it = changeList.iterator();
        while (it.hasNext()) {
            QuanItem next = it.next();
            if (!IsStringUtil.isEmpty(next.getId()) && next.getId().equals(this.quanItem.getId())) {
                arrayList.add(next);
            }
        }
        changeList.removeAll(arrayList);
        changeList.add(this.quanItem);
    }

    private String getSendTime(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public static void startActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, QuanItemDeatilsActivity.class);
        intent.putExtra(INTENT_KEY_TALK_ID, str);
        activity.startActivityForResult(intent, 1040);
    }
}