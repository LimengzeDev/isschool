package com.example.is.utils.ui.chat;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.RedPacketDetailActivity;
import com.example.is.bean.jsonbean.GrabRedPacketDetailJsonBean;
import com.example.is.bean.jsonbean.GrabRedPacketJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.HongbaoAnimation;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.google.gson.Gson;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.bean.dbbean.DBRedPacket;
import com.xckj.base.db.DBHelper;
import com.xckj.base.db.RedPacketDao;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.widget.PopUpwindowLayout;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.WhereCondition;

public class EaseChatRowRedPacketMessage extends EaseChatRow {
    private RelativeLayout bgLayout;
    private LinearLayout bubbleLayout;
    private TextView contentView;
    private ImageView imageView;
    private Activity mActivity;
    private View popView;
    private PopupWindow popupWindow;

    protected void onBubbleClick() {
    }

    protected void onViewUpdate(EMMessage eMMessage) {
    }

    public EaseChatRowRedPacketMessage(Activity activity, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(activity, eMMessage, i, baseAdapter);
        this.mActivity = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onInflateView() {
        this.inflater.inflate(this.message.direct() == EMMessage.Direct.RECEIVE ? R.layout.ease_row_received_red_packet : R.layout.ease_row_sent_red_packet, (ViewGroup) this);
    }

    protected void onFindViewById() {
        this.bubbleLayout = (LinearLayout) findViewById(R.id.bubble);
        this.contentView = (TextView) findViewById(R.id.hongbao_content);
        this.bgLayout = (RelativeLayout) findViewById(R.id.bg_red_view);
        this.imageView = (ImageView) findViewById(R.id.hongbao_logo);
    }

    protected void onSetUpView() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.activity.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        ((RelativeLayout.LayoutParams) this.bubbleLayout.getLayoutParams()).width = (int) (displayMetrics.widthPixels * 0.65d);
        LoginResultInfoBean loginInfo = ((ISApplication) this.mActivity.getApplication()).getLoginInfo();
        List list = ISApplication.getDaoSession(this.mActivity).queryBuilder(DBRedPacket.class).where(RedPacketDao.Properties.msgid.eq(String.valueOf(this.message.getMsgId())), new WhereCondition[]{RedPacketDao.Properties.userid.eq(loginInfo.getUserID()), RedPacketDao.Properties.schoolid.eq(loginInfo.getSchoolID())}).orderAsc(new Property[]{RedPacketDao.Properties.id}).list();
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((DBRedPacket) it.next()).getState().longValue() == 1) {
                    this.bgLayout.setBackgroundResource(R.drawable.shape_hongbao_red_read);
                    this.contentView.setText(this.mActivity.getString(R.string.chat_hongbao_is_grabed));
                    this.imageView.setImageResource(R.drawable.chat_icon_layout_null);
                    break;
                }
            }
        } else {
            this.bgLayout.setBackgroundResource(R.drawable.shape_hongbao_red_unread);
            this.contentView.setText(this.mActivity.getString(R.string.chat_grab_hongbao));
            this.imageView.setImageResource(R.drawable.chat_icon_layout_have);
        }
        this.bubbleLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EaseChatRowRedPacketMessage.this.m326lambda$onSetUpView$1$comexampleisutilsuichatEaseChatRowRedPacketMessage(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onSetUpView$1$com-example-is-utils-ui-chat-EaseChatRowRedPacketMessage  reason: not valid java name */
    public /* synthetic */ void m326lambda$onSetUpView$1$comexampleisutilsuichatEaseChatRowRedPacketMessage(View view) {
        Map params = this.message.getBody().getParams();
        LoginResultInfoBean loginInfo = ((ISApplication) this.mActivity.getApplication()).getLoginInfo();
        HashMap hashMap = new HashMap();
        hashMap.put("rp_id", (String) params.get("redpacketID"));
        hashMap.put("userid", loginInfo.getUserID());
        hashMap.put("username", loginInfo.getChatName());
        hashMap.put("sl_id", loginInfo.getSchoolID());
        hashMap.put("sl_name", loginInfo.getSchoolName());
        hashMap.put("userphoto", loginInfo.getChatPhoto());
        hashMap.put("senduserid", (String) params.get("senderID"));
        hashMap.put("senduserphoto", (String) params.get("senderPhoto"));
        hashMap.put("sendusername", (String) params.get("senderName"));
        PopupWindow popupWindow = new PopupWindow(this.mActivity);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage$$ExternalSyntheticLambda1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                EaseChatRowRedPacketMessage.this.m325lambda$onSetUpView$0$comexampleisutilsuichatEaseChatRowRedPacketMessage();
            }
        });
        snatchRedPacket(popupWindow, loginInfo.getSchoolIp() + this.mActivity.getString(R.string.method_grab_hongbao), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onSetUpView$0$com-example-is-utils-ui-chat-EaseChatRowRedPacketMessage  reason: not valid java name */
    public /* synthetic */ void m325lambda$onSetUpView$0$comexampleisutilsuichatEaseChatRowRedPacketMessage() {
        this.adapter.notifyDataSetChanged();
        backgroundAlpha(this.mActivity, 1.0f);
    }

    protected void onBubbleLongClick() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("删除");
        if (EaseConstant.isAdmin || this.message.direct() != EMMessage.Direct.RECEIVE) {
            arrayList.add("撤回");
        }
        if (this.popupWindow == null) {
            View inflate = this.inflater.inflate(R.layout.layout_popupwindow, (ViewGroup) null);
            this.popView = inflate;
            PopUpwindowLayout findViewById = inflate.findViewById(R.id.llayout_popupwindow);
            findViewById.initViews(this.context, arrayList, false);
            this.popupWindow = new PopupWindow(this.popView, -2, -2);
            this.popView.measure(0, 0);
            this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
            this.popupWindow.setOutsideTouchable(true);
            this.popupWindow.setFocusable(true);
            findViewById.setClickListener(new PopUpwindowLayout.OnClickCallback() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage$$ExternalSyntheticLambda2
                public final void onItemClick(LinearLayout linearLayout, int i, int i2) {
                    EaseChatRowRedPacketMessage.this.m324lambda$onBubbleLongClick$2$comexampleisutilsuichatEaseChatRowRedPacketMessage(linearLayout, i, i2);
                }
            });
        }
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
        int measuredWidth = this.popView.getMeasuredWidth();
        int measuredHeight = this.popView.getMeasuredHeight();
        int[] iArr = new int[2];
        this.bgLayout.getLocationOnScreen(iArr);
        this.popupWindow.setAnimationStyle(R.style.mypopwindow_anim_style);
        PopupWindow popupWindow = this.popupWindow;
        LinearLayout linearLayout = this.bubbleLayout;
        popupWindow.showAtLocation(linearLayout, 0, (iArr[0] + (linearLayout.getWidth() / 2)) - (measuredWidth / 2), iArr[1] - measuredHeight);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onBubbleLongClick$2$com-example-is-utils-ui-chat-EaseChatRowRedPacketMessage  reason: not valid java name */
    public /* synthetic */ void m324lambda$onBubbleLongClick$2$comexampleisutilsuichatEaseChatRowRedPacketMessage(LinearLayout linearLayout, int i, int i2) {
        String conversationId = this.message.conversationId();
        if (i2 != 0) {
            return;
        }
        EMClient.getInstance().chatManager().getConversation(conversationId).removeMessage(this.message.getMsgId());
        this.popupWindow.dismiss();
        this.adapter.refresh();
    }

    private void snatchRedPacket(final PopupWindow popupWindow, String str, final Map<String, Object> map) {
        int i;
        List list = ISApplication.getDaoSession(this.mActivity).queryBuilder(DBRedPacket.class).where(RedPacketDao.Properties.msgid.eq(String.valueOf(this.message.getMsgId())), new WhereCondition[]{RedPacketDao.Properties.userid.eq(map.get("userid")), RedPacketDao.Properties.schoolid.eq(map.get("sl_id"))}).orderAsc(new Property[]{RedPacketDao.Properties.id}).list();
        if (list != null && list.size() > 0) {
            RedPacketDetailActivity.startRedPacketDetailActivity(this.mActivity, ((DBRedPacket) list.get(0)).getRpid());
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        View inflate = LayoutInflater.from(this.mActivity).inflate(R.layout.layout_chai_hongbao_pop, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.icon_chai_view);
        TextView textView = (TextView) inflate.findViewById(R.id.close_hongbao_view);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tag_ungarb_view);
        TextView textView3 = (TextView) inflate.findViewById(R.id.greeting_view);
        TextView textView4 = (TextView) inflate.findViewById(R.id.textview_yuan);
        TextView textView5 = (TextView) inflate.findViewById(R.id.goto_detail_view);
        ImageViewSetUtil.setISUserAvater(this.mActivity, (ISAvatarImageView) inflate.findViewById(R.id.head_hongbao_view), new UserHeadBean(String.valueOf(map.get("senduserid")), String.valueOf(map.get("sendusername")), String.valueOf(map.get("senduserphoto")), "", IsStringUtil.getBadgeColorByUserType(this.mActivity, IsStringUtil.getUserType(String.valueOf(map.get("senduserid"))))));
        ((TextView) inflate.findViewById(R.id.name_hongbao_view)).setText(String.valueOf(map.get("sendusername")));
        if ((map.get("sl_id") + "_" + map.get("userid")).toLowerCase().equals(this.message.getFrom().toLowerCase())) {
            textView5.setVisibility(0);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        if (layoutParams == null) {
            double d = ((i2 * 0.8d) * 740.0d) / 536.0d;
            int i3 = (int) (0.25d * d);
            layoutParams = new RelativeLayout.LayoutParams(i3, i3);
            layoutParams.setMargins(0, (int) (d * 0.6d), 0, 0);
            i = i2;
        } else {
            double d2 = ((i2 * 0.8d) * 740.0d) / 536.0d;
            i = i2;
            layoutParams.setMargins(0, (int) (d2 * 0.6d), 0, 0);
            int i4 = (int) (d2 * 0.25d);
            layoutParams.width = i4;
            layoutParams.height = i4;
        }
        imageView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PopupWindow popupWindow2 = popupWindow;
                if (popupWindow2 == null || !popupWindow2.isShowing()) {
                    return;
                }
                popupWindow.dismiss();
            }
        });
        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PopupWindow popupWindow2 = popupWindow;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    popupWindow.dismiss();
                }
                RedPacketDetailActivity.startRedPacketDetailActivity(EaseChatRowRedPacketMessage.this.mActivity, String.valueOf(map.get("rp_id")));
            }
        });
        imageView.setOnClickListener(new AnonymousClass3(str, map, imageView, textView2, textView3, textView4, textView5, list));
        popupWindow.setContentView(inflate);
        double d3 = i * 0.8d;
        popupWindow.setWidth((int) d3);
        popupWindow.setHeight((int) ((d3 * 740.0d) / 536.0d));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(getRootView(), 17, 0, 0);
        backgroundAlpha(this.mActivity, 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ ImageView val$chaiView;
        final /* synthetic */ TextView val$detailView;
        final /* synthetic */ TextView val$greetingView;
        final /* synthetic */ List val$list;
        final /* synthetic */ Map val$requestMap;
        final /* synthetic */ TextView val$ungarbTagView;
        final /* synthetic */ String val$url;
        final /* synthetic */ TextView val$yuanView;

        AnonymousClass3(String str, Map map, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, List list) {
            this.val$url = str;
            this.val$requestMap = map;
            this.val$chaiView = imageView;
            this.val$ungarbTagView = textView;
            this.val$greetingView = textView2;
            this.val$yuanView = textView3;
            this.val$detailView = textView4;
            this.val$list = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(final View view) {
            if (FastDoubleClickUtil.fastDoubleClick()) {
                return;
            }
            HongbaoAnimation hongbaoAnimation = new HongbaoAnimation(1, 360.0f, 0.0f, view.getWidth() / 2.0f, view.getHeight() / 2.0f, 0.0f);
            hongbaoAnimation.setDuration(800L);
            hongbaoAnimation.setInterpolator(new LinearInterpolator());
            hongbaoAnimation.setFillAfter(true);
            hongbaoAnimation.setRepeatCount(-1);
            view.startAnimation(hongbaoAnimation);
            new Handler().postDelayed(new Runnable() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage.3.1
                @Override // java.lang.Runnable
                public void run() {
                    ISHttpUtils.post(AnonymousClass3.this.val$url, null, AnonymousClass3.this.val$requestMap, new CommonHttpCallback<String>() { // from class: com.example.is.utils.ui.chat.EaseChatRowRedPacketMessage.3.1.1
                        public void onCancelled() {
                        }

                        public void onProgress(double d) {
                        }

                        public void onSuccess(String str) {
                            String str2;
                            GrabRedPacketJsonBean grabRedPacketJsonBean = (GrabRedPacketJsonBean) new Gson().fromJson(str, GrabRedPacketJsonBean.class);
                            str2 = "0.00";
                            if (grabRedPacketJsonBean.isFlag()) {
                                GrabRedPacketDetailJsonBean redPacketDetail = grabRedPacketJsonBean.getRedPacketDetail();
                                AnonymousClass3.this.val$chaiView.setVisibility(8);
                                AnonymousClass3.this.val$ungarbTagView.setVisibility(8);
                                AnonymousClass3.this.val$greetingView.setVisibility(0);
                                str2 = BaseStringUtil.strIsPositiveFloat(redPacketDetail.getRpd_money()) ? new DecimalFormat("0.00").format(Double.parseDouble(redPacketDetail.getRpd_money())) : "0.00";
                                AnonymousClass3.this.val$greetingView.setText(str2);
                                AnonymousClass3.this.val$greetingView.setTextColor(EaseChatRowRedPacketMessage.this.mActivity.getResources().getColor(R.color.hongbao_text_yellow));
                                AnonymousClass3.this.val$yuanView.setVisibility(0);
                                AnonymousClass3.this.val$detailView.setVisibility(0);
                            } else {
                                AnonymousClass3.this.val$chaiView.setVisibility(8);
                                AnonymousClass3.this.val$ungarbTagView.setVisibility(8);
                                AnonymousClass3.this.val$greetingView.setVisibility(0);
                                AnonymousClass3.this.val$greetingView.setText(EaseChatRowRedPacketMessage.this.mActivity.getString(R.string.chat_have_not_redpacket));
                                AnonymousClass3.this.val$greetingView.setTextColor(EaseChatRowRedPacketMessage.this.mActivity.getResources().getColor(R.color.hongbao_text_yellow));
                                AnonymousClass3.this.val$yuanView.setVisibility(8);
                                AnonymousClass3.this.val$detailView.setVisibility(0);
                            }
                            String str3 = str2;
                            if (AnonymousClass3.this.val$list != null && AnonymousClass3.this.val$list.size() > 0) {
                                for (DBRedPacket dBRedPacket : AnonymousClass3.this.val$list) {
                                    dBRedPacket.setState(1L);
                                    DBHelper.getInstance(EaseChatRowRedPacketMessage.this.mActivity).addRedPacket(dBRedPacket);
                                }
                                return;
                            }
                            DBHelper.getInstance(EaseChatRowRedPacketMessage.this.mActivity).addRedPacket(new DBRedPacket(String.valueOf(EaseChatRowRedPacketMessage.this.message.getMsgId()), String.valueOf(AnonymousClass3.this.val$requestMap.get("rp_id")), str3, 1L, String.valueOf(AnonymousClass3.this.val$requestMap.get("userid")), String.valueOf(AnonymousClass3.this.val$requestMap.get("sl_id"))));
                        }

                        public void onFail(String str, String str2) {
                            ToastUtil.showToast(EaseChatRowRedPacketMessage.this.mActivity, str);
                        }

                        public void onFail(int i, String str) {
                            ToastUtil.showToast(EaseChatRowRedPacketMessage.this.mActivity, i);
                        }

                        public void onFinish() {
                            view.clearAnimation();
                        }
                    }, new Object[0]);
                }
            }, 1000L);
        }
    }

    private void backgroundAlpha(Activity activity, float f) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.alpha = f;
        activity.getWindow().setAttributes(attributes);
    }
}