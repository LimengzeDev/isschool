package com.example.is.adapter.quan;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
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
import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.company.NetSDK.SDK_NEWLOG_TYPE;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChattingActivity;
import com.example.is.activities.media.VideoPlayActivity;
import com.example.is.activities.quan.QuanConterActivity;
import com.example.is.activities.tool.BigPhotoViewActivity;
import com.example.is.adapter.quan.QuanListAdapter;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.ImageBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.QuanUser;
import com.example.is.bean.quan.ZanEntity;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.tool.UserInfoUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.google.gson.Gson;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.GridViewInListUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.NoScrollListViewUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

public class QuanListAdapter extends BaseAdapter {
    private static final String ATTENTION_STATE_NO = "unfollow";
    private static final String ATTENTION_STATE_YES = "attention";
    private IWXAPI api;
    private boolean canOperation = true;
    private String chatType;
    private QuanComment comment;
    private Activity context;
    private LayoutInflater inflater;
    private Handler mHandler;
    private ArrayList<QuanItem> mList;
    private HashMap<String, String> quanAttentionChangeMap;
    private String schoolId;
    private String schoolIp;
    private HashMap<String, Object> sendGiftRequestMap;
    private QuanUser thisUser;
    private String userType;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public QuanListAdapter(ArrayList<QuanItem> arrayList, Activity activity, String str, String str2, QuanUser quanUser, Handler handler) {
        this.mList = arrayList;
        this.context = activity;
        this.inflater = LayoutInflater.from(activity);
        this.schoolIp = str;
        this.schoolId = str2;
        this.thisUser = quanUser;
        this.mHandler = handler;
        ISApplication iSApplication = (ISApplication) activity.getApplication();
        iSApplication.getQuanAttentionChangeMap().clear();
        this.quanAttentionChangeMap = iSApplication.getQuanAttentionChangeMap();
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this.context, "wx76b33beb9b123912", true);
        this.api = createWXAPI;
        createWXAPI.registerApp("wx76b33beb9b123912");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.mList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        final ViewHolder viewHolder;
        View view2;
        final LoginResultInfoBean loginResultInfoBean;
        View view3;
        final QuanItem quanItem = this.mList.get(i);
        final Handler handler = new Handler() { // from class: com.example.is.adapter.quan.QuanListAdapter.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i2 = message.what;
                if (i2 != 666) {
                    if (i2 == 1023 && QuanListAdapter.this.canOperation) {
                        View view4 = (View) message.obj;
                        final int i3 = message.arg1;
                        QuanUser sendUser = quanItem.getComments().get(i3).getSendUser();
                        if (sendUser.getUserId().equals(QuanListAdapter.this.thisUser.getUserId())) {
                            TextView textView = new TextView(QuanListAdapter.this.context);
                            final PopupWindow popupWindow = new PopupWindow(QuanListAdapter.this.context);
                            textView.setText(R.string.delete);
                            textView.setTextColor(QuanListAdapter.this.context.getResources().getColor(2131100174));
                            textView.setPadding(10, 5, 10, 5);
                            textView.setBackgroundResource(R.drawable.delete_bg);
                            textView.setGravity(17);
                            textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.1.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view5) {
                                    if (FastDoubleClickUtil.fastDoubleClick()) {
                                        return;
                                    }
                                    QuanListAdapter.this.deleteComment(quanItem.getComments().get(i3).getId());
                                    quanItem.getComments().remove(i3);
                                    QuanListAdapter.this.notifyDataSetChanged();
                                    popupWindow.dismiss();
                                }
                            });
                            popupWindow.setHeight(QuanListAdapter.this.dp2px(50));
                            popupWindow.setWidth(-2);
                            popupWindow.setBackgroundDrawable(new BitmapDrawable());
                            popupWindow.setOutsideTouchable(true);
                            popupWindow.setFocusable(true);
                            popupWindow.setContentView(textView);
                            popupWindow.showAsDropDown(view4, (int) (view4.getWidth() / 2.5d), -(view4.getHeight() + popupWindow.getHeight()));
                            return;
                        }
                        QuanListAdapter.this.comment = new QuanComment();
                        QuanListAdapter.this.comment.setSendTime(new Date());
                        QuanListAdapter.this.comment.setToUser(sendUser);
                        QuanListAdapter.this.comment.setTalkId(quanItem.getId());
                        Message message2 = new Message();
                        message2.what = 1023;
                        view4.measure(0, 0);
                        message2.arg1 = view4.getMeasuredHeight();
                        message2.arg2 = i;
                        message2.obj = view4;
                        QuanListAdapter.this.mHandler.sendMessage(message2);
                        return;
                    }
                    return;
                }
                ImageView imageView = (ImageView) message.obj;
                if (QuanListAdapter.this.context.hasWindowFocus()) {
                    Glide.with(QuanListAdapter.this.context).load(quanItem.getImagePaths().get(0).getPath()).placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).centerCrop().thumbnail(0.5f).into(imageView);
                }
            }
        };
        LoginResultInfoBean loginInfo = ((ISApplication) this.context.getApplication()).getLoginInfo();
        this.chatType = loginInfo.getChatType();
        this.userType = loginInfo.getUserType();
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.quanzi_list_item, viewGroup, false);
            viewHolder.sendUserHead = (ISAvatarImageView) view2.findViewById(R.id.img_head);
            viewHolder.sendUserText = (TextView) view2.findViewById(R.id.user_name);
            viewHolder.iconImages = (GridView) view2.findViewById(R.id.grid_icons);
            viewHolder.schoolLocationText = view2.findViewById(R.id.text_school_location);
            viewHolder.areaLocationText = view2.findViewById(R.id.text_area_location);
            viewHolder.contentText = (TextView) view2.findViewById(R.id.text_content);
            viewHolder.moreContent = (TextView) view2.findViewById(R.id.more_content);
            viewHolder.contentImage = (ImageView) view2.findViewById(R.id.iv_content);
            viewHolder.sendTimeText = (TextView) view2.findViewById(R.id.text_time);
            viewHolder.imageGrid = view2.findViewById(R.id.grid_shuoshuo_images);
            viewHolder.imageView = (ImageView) view2.findViewById(R.id.shuoshuo_image_one);
            viewHolder.flagPlayVideo = (ImageView) view2.findViewById(R.id.flag_paly_video);
            viewHolder.giftsListview = view2.findViewById(R.id.listview_gifts);
            viewHolder.sendCommentBtn = (TextView) view2.findViewById(R.id.add_comment_btn);
            viewHolder.shareBtn = (TextView) view2.findViewById(R.id.share_btn);
            viewHolder.praiseBtn = (TextView) view2.findViewById(R.id.praise_btn);
            viewHolder.gotoChatBtn = (TextView) view2.findViewById(R.id.goto_chat_btn);
            viewHolder.sendGiftBtn = (TextView) view2.findViewById(R.id.send_gift_btn);
            viewHolder.praiseInfo = (TextView) view2.findViewById(R.id.tv_praise);
            viewHolder.bgLayout = (LinearLayout) view2.findViewById(R.id.bg_layout);
            viewHolder.commentList = view2.findViewById(R.id.list_comment);
            viewHolder.deleteQuanzi = (TextView) view2.findViewById(R.id.delete_quanzi);
            viewHolder.attentionBtn = (TextView) view2.findViewById(R.id.attention_btn);
            view2.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
            view2 = view;
        }
        if (!this.canOperation) {
            viewHolder.shareBtn.setVisibility(8);
            viewHolder.sendCommentBtn.setVisibility(8);
            viewHolder.praiseBtn.setVisibility(8);
            viewHolder.gotoChatBtn.setVisibility(8);
            viewHolder.sendGiftBtn.setVisibility(8);
        } else {
            viewHolder.sendCommentBtn.setVisibility(0);
            viewHolder.praiseBtn.setVisibility(0);
            viewHolder.gotoChatBtn.setVisibility(0);
            if (UserInfoUtil.isEduUser(this.thisUser.getUserId()) || UserInfoUtil.isEduUser(quanItem.getSendUser().getUserId())) {
                viewHolder.shareBtn.setVisibility(8);
            } else {
                viewHolder.shareBtn.setVisibility(0);
            }
            if (UserInfoUtil.isEduUser(this.thisUser.getUserId())) {
                viewHolder.sendGiftBtn.setVisibility(8);
            } else {
                viewHolder.sendGiftBtn.setVisibility(0);
            }
        }
        if ((!"1".equals(this.chatType) && !PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(this.chatType)) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(this.chatType) && !"教师".equals(this.userType))) {
            viewHolder.gotoChatBtn.setVisibility(8);
        }
        viewHolder.iconImages.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                viewHolder.iconImages.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                viewHolder.iconImages.setNumColumns((viewHolder.iconImages.getWidth() / QuanListAdapter.this.dp2px(18)) + 1);
            }
        });
        String headPath = quanItem.getSendUser().getHeadPath();
        String userId = quanItem.getSendUser().getUserId();
        String userName = quanItem.getSendUser().getUserName();
        String userType = IsStringUtil.getUserType(quanItem.getSendUser().getUserId());
        ImageViewSetUtil.setISUserAvater(this.context, viewHolder.sendUserHead, new UserHeadBean(userId, userName, headPath, userType, IsStringUtil.getBadgeColorByUserType(this.context, userType)));
        if (!IsStringUtil.isEmpty(quanItem.getLocation())) {
            viewHolder.areaLocationText.setVisibility(0);
            viewHolder.areaLocationText.setText(quanItem.getLocation());
        } else {
            viewHolder.areaLocationText.setVisibility(8);
            viewHolder.areaLocationText.setText("");
        }
        if (!IsStringUtil.isEmpty(quanItem.getSendUser().getSchoolName())) {
            viewHolder.schoolLocationText.setVisibility(0);
            viewHolder.schoolLocationText.setText(quanItem.getSendUser().getSchoolName());
        } else {
            viewHolder.schoolLocationText.setVisibility(8);
            viewHolder.schoolLocationText.setText("");
        }
        String str = this.quanAttentionChangeMap.get(quanItem.getSendUser().getUserId());
        if (!IsStringUtil.isEmpty(str)) {
            if (ATTENTION_STATE_NO.equals(str)) {
                quanItem.setIsAttention("0");
            } else if (ATTENTION_STATE_YES.equals(str)) {
                quanItem.setIsAttention("1");
            }
        }
        if (this.thisUser.getUserId().equals(quanItem.getSendUser().getUserId())) {
            quanItem.setIsAttention("1");
        }
        if (!"1".equals(quanItem.getIsAttention())) {
            if (UserInfoUtil.isEduUser(this.thisUser.getUserId()) || UserInfoUtil.isEduUser(quanItem.getSendUser().getUserId())) {
                viewHolder.attentionBtn.setVisibility(8);
            } else {
                viewHolder.attentionBtn.setVisibility(0);
            }
            viewHolder.attentionBtn.setText(2131821110);
            viewHolder.attentionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    QuanListAdapter.this.m273lambda$getView$0$comexampleisadapterquanQuanListAdapter(quanItem, viewHolder, view4);
                }
            });
        } else {
            viewHolder.attentionBtn.setVisibility(8);
        }
        viewHolder.sendUserText.setText(quanItem.getSendUser().getUserName());
        viewHolder.sendTimeText.setText(getSendTime(quanItem.getTime()));
        if (quanItem.isMoreState()) {
            viewHolder.moreContent.setVisibility(0);
            if (this.context.getString(R.string.more).equals(viewHolder.moreContent.getText().toString())) {
                viewHolder.contentText.setMaxLines(5);
            } else {
                viewHolder.contentText.setMaxLines(500);
            }
        } else {
            viewHolder.moreContent.setVisibility(8);
            viewHolder.contentText.setMaxLines(500);
        }
        if (IsStringUtil.isEmpty(quanItem.getContent())) {
            viewHolder.contentText.setText("");
            viewHolder.contentText.setVisibility(8);
        } else {
            viewHolder.contentText.setVisibility(0);
            viewHolder.contentText.setText(Html.fromHtml(quanItem.getContent().replaceAll("\n", "<br />"), new MyImageGetter(viewHolder.contentImage), null));
        }
        final boolean[] zArr = {true};
        viewHolder.contentText.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda5
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return QuanListAdapter.this.m274lambda$getView$1$comexampleisadapterquanQuanListAdapter(zArr, quanItem, viewHolder);
            }
        });
        int fileType = quanItem.getFileType();
        if (fileType != 1) {
            if (fileType == 2) {
                viewHolder.imageView.setVisibility(0);
                viewHolder.imageGrid.setVisibility(8);
                viewHolder.flagPlayVideo.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewHolder.imageView.getLayoutParams();
                if (quanItem.getImagePaths().get(0).getHeight() > quanItem.getImagePaths().get(0).getWidth()) {
                    layoutParams.width = dp2px(120);
                    ViewHolder viewHolder2 = viewHolder;
                    layoutParams.height = (int) (dp2px(120) * (quanItem.getImagePaths().get(0).getHeight() / quanItem.getImagePaths().get(0).getWidth()));
                    if (layoutParams.height > this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.3d) {
                        layoutParams.height = (int) (this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.3d);
                    }
                    viewHolder = viewHolder2;
                    viewHolder.imageView.setLayoutParams(layoutParams);
                    loginResultInfoBean = loginInfo;
                } else {
                    layoutParams.width = (int) ((this.context.getWindowManager().getDefaultDisplay().getWidth() - dp2px(50)) * 0.618d);
                    loginResultInfoBean = loginInfo;
                    layoutParams.height = (int) ((this.context.getWindowManager().getDefaultDisplay().getWidth() - dp2px(50)) * 0.618d * (quanItem.getImagePaths().get(0).getHeight() / quanItem.getImagePaths().get(0).getWidth()));
                    if (layoutParams.height < this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.05d) {
                        layoutParams.height = (int) (this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.05d);
                    }
                    viewHolder.imageView.setLayoutParams(layoutParams);
                }
                new Timer().schedule(new TimerTask() { // from class: com.example.is.adapter.quan.QuanListAdapter.5
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        Message message = new Message();
                        message.what = 666;
                        message.obj = viewHolder.imageView;
                        message.arg1 = i;
                        handler.sendMessage(message);
                    }
                }, 100L);
            } else {
                viewHolder.imageView.setVisibility(8);
                viewHolder.imageGrid.setVisibility(0);
                viewHolder.flagPlayVideo.setVisibility(8);
                viewHolder.imageGrid.setAdapter(new GridAdapter(quanItem.getImagePaths(), this.context));
                loginResultInfoBean = loginInfo;
            }
            view3 = view2;
        } else {
            loginResultInfoBean = loginInfo;
            viewHolder.flagPlayVideo.setVisibility(8);
            if (quanItem.getImagePaths().size() == 1) {
                viewHolder.imageView.setVisibility(0);
                viewHolder.imageGrid.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewHolder.imageView.getLayoutParams();
                if (quanItem.getImagePaths().get(0).getHeight() > quanItem.getImagePaths().get(0).getWidth()) {
                    layoutParams2.width = dp2px(120);
                    view3 = view2;
                    layoutParams2.height = (int) (dp2px(120) * (quanItem.getImagePaths().get(0).getHeight() / quanItem.getImagePaths().get(0).getWidth()));
                    if (layoutParams2.height > this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.3d) {
                        layoutParams2.height = (int) (this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.3d);
                    }
                    viewHolder.imageView.setLayoutParams(layoutParams2);
                } else {
                    view3 = view2;
                    layoutParams2.width = (int) ((this.context.getWindowManager().getDefaultDisplay().getWidth() - dp2px(50)) * 0.618d);
                    layoutParams2.height = (int) ((this.context.getWindowManager().getDefaultDisplay().getWidth() - dp2px(50)) * 0.618d * (quanItem.getImagePaths().get(0).getHeight() / quanItem.getImagePaths().get(0).getWidth()));
                    if (layoutParams2.height < this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.05d) {
                        layoutParams2.height = (int) (this.context.getWindowManager().getDefaultDisplay().getHeight() * 0.05d);
                    }
                    viewHolder.imageView.setLayoutParams(layoutParams2);
                }
                new Timer().schedule(new TimerTask() { // from class: com.example.is.adapter.quan.QuanListAdapter.4
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        Message message = new Message();
                        message.what = 666;
                        message.obj = viewHolder.imageView;
                        message.arg1 = i;
                        handler.sendMessage(message);
                    }
                }, 100L);
            } else {
                view3 = view2;
                viewHolder.imageView.setVisibility(8);
                viewHolder.imageGrid.setVisibility(0);
                viewHolder.imageGrid.setAdapter(new GridAdapter(quanItem.getImagePaths(), this.context));
            }
        }
        if ((quanItem.getGifts() != null && quanItem.getGifts().size() > 0) || ((quanItem.getPrasses() != null && quanItem.getPrasses().size() > 0) || (quanItem.getComments() != null && quanItem.getComments().size() > 0))) {
            viewHolder.bgLayout.setVisibility(0);
        } else {
            viewHolder.bgLayout.setVisibility(8);
        }
        if (quanItem.getGifts() != null && quanItem.getGifts().size() > 0) {
            viewHolder.giftsListview.setVisibility(0);
            viewHolder.giftsListview.setAdapter(new GiftsAdapter(this.context, quanItem.getGifts(), this.schoolIp));
        } else {
            viewHolder.giftsListview.setVisibility(8);
        }
        if (quanItem.getPrasses() != null && quanItem.getPrasses().size() > 0) {
            ArrayList<ZanEntity> prasses = quanItem.getPrasses();
            if (quanItem.isiIsZan()) {
                viewHolder.praiseBtn.setTextColor(this.context.getResources().getColor(R.color.bg_quanzi_red));
                viewHolder.praiseBtn.setText(this.context.getString(2131821153));
            } else {
                viewHolder.praiseBtn.setTextColor(this.context.getResources().getColor(R.color.gray_quanzi_icon));
                viewHolder.praiseBtn.setText(this.context.getString(2131821153));
            }
            if ("1".equals(quanItem.getActivityType())) {
                viewHolder.praiseInfo.setVisibility(0);
                viewHolder.praiseInfo.setText(this.context.getString(R.string.number_of_zan, new Object[]{Integer.valueOf(prasses.size())}));
                viewHolder.praiseInfo.setMovementMethod(LinkMovementMethod.getInstance());
                viewHolder.praiseInfo.setFocusable(true);
                viewHolder.praiseInfo.requestFocus();
            } else {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < prasses.size(); i2++) {
                    if (i2 < 10) {
                        sb.append(prasses.get(i2).getZanUser().getUserName());
                        sb.append(",");
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
                String sb2 = sb.toString();
                SpannableString spannableString = new SpannableString(this.context.getString(2131821154) + sb2 + this.context.getString(R.string.number_of_zan_and_so_on, new Object[]{Integer.valueOf(prasses.size())}));
                String[] split = sb2.split(",");
                for (int i3 = 0; i3 < split.length; i3++) {
                    int length = split[i3].length() + 1;
                    int i4 = 1;
                    for (int i5 = 0; i5 < i3; i5++) {
                        i4 = i4 + split[i5].length() + 1;
                        length = length + split[i5].length() + 1;
                    }
                    spannableString.setSpan(new NoLineClickSpan(prasses.get(i3).getZanUser()), i4, length, 18);
                }
                viewHolder.praiseInfo.setVisibility(0);
                viewHolder.praiseInfo.setText(spannableString);
                viewHolder.praiseInfo.setMovementMethod(LinkMovementMethod.getInstance());
                viewHolder.praiseInfo.setFocusable(true);
                viewHolder.praiseInfo.requestFocus();
            }
        } else {
            viewHolder.praiseBtn.setTextColor(this.context.getResources().getColor(R.color.gray_quanzi_icon));
            viewHolder.praiseBtn.setText(this.context.getString(2131821153));
            viewHolder.praiseInfo.setVisibility(8);
        }
        if (quanItem.getComments() != null && quanItem.getComments().size() > 0) {
            viewHolder.commentList.setVisibility(0);
            viewHolder.commentList.setAdapter(new CommentAdapterNew(quanItem.getComments(), this.context, handler, this.schoolIp));
        } else {
            viewHolder.commentList.setVisibility(8);
        }
        viewHolder.moreContent.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                QuanListAdapter.this.m275lambda$getView$2$comexampleisadapterquanQuanListAdapter(viewHolder, view4);
            }
        });
        viewHolder.contentText.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view4) {
                return QuanListAdapter.this.m276lambda$getView$3$comexampleisadapterquanQuanListAdapter(viewHolder, view4);
            }
        });
        if (this.thisUser.getUserId().equals(quanItem.getSendUser().getUserId())) {
            viewHolder.deleteQuanzi.setVisibility(0);
            viewHolder.deleteQuanzi.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    QuanListAdapter.this.m278lambda$getView$5$comexampleisadapterquanQuanListAdapter(quanItem, view4);
                }
            });
        } else {
            viewHolder.deleteQuanzi.setVisibility(8);
        }
        if (!IsStringUtil.isEmpty(quanItem.getShareUrl())) {
            if (UserInfoUtil.isEduUser(this.thisUser.getUserId()) || UserInfoUtil.isEduUser(quanItem.getSendUser().getUserId())) {
                viewHolder.shareBtn.setVisibility(4);
            } else {
                viewHolder.shareBtn.setVisibility(0);
            }
            viewHolder.shareBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    QuanListAdapter.this.m280lambda$getView$8$comexampleisadapterquanQuanListAdapter(quanItem, view4);
                }
            });
        } else {
            viewHolder.shareBtn.setVisibility(4);
        }
        viewHolder.sendCommentBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanListAdapter.this.comment = new QuanComment();
                QuanListAdapter.this.comment.setSendTime(new Date());
                QuanListAdapter.this.comment.setToUser(null);
                QuanListAdapter.this.comment.setTalkId(quanItem.getId());
                Message message = new Message();
                message.what = 1023;
                viewHolder.sendCommentBtn.measure(0, 0);
                message.arg1 = viewHolder.sendCommentBtn.getMeasuredHeight();
                message.arg2 = i;
                message.obj = viewHolder.sendCommentBtn;
                QuanListAdapter.this.mHandler.sendMessage(message);
            }
        });
        viewHolder.praiseBtn.setOnClickListener(new AnonymousClass8(quanItem, viewHolder));
        viewHolder.gotoChatBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                String str2 = quanItem.getSendUser().getUserId().split("_")[0];
                if ("1".equals(QuanListAdapter.this.chatType) || PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(QuanListAdapter.this.chatType)) {
                    if (!QuanListAdapter.this.thisUser.getUserId().equals(quanItem.getSendUser().getUserId())) {
                        QuanListAdapter.this.gotoHxSingleChat(loginResultInfoBean, quanItem.getSendUser().getUserId(), quanItem.getSendUser().getUserName(), quanItem.getSendUser().getHeadPath());
                    } else {
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.cannot_chat_whit_oneself);
                    }
                } else if ("2".equals(QuanListAdapter.this.chatType)) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.no_pay_for_chat);
                } else {
                    ToastUtil.showToast(QuanListAdapter.this.context, "未知的类型");
                }
            }
        });
        viewHolder.sendGiftBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanListAdapter.this.sendGiftRequestMap = new HashMap();
                QuanListAdapter.this.sendGiftRequestMap.put("talkid", quanItem.getId());
                QuanListAdapter.this.sendGiftRequestMap.put("talkuserid", quanItem.getSendUser().getUserId());
                QuanListAdapter.this.mHandler.sendEmptyMessage(SDK_NEWLOG_TYPE.SDK_NEWLOG_CLOSED_RECORD);
            }
        });
        int fileType2 = quanItem.getFileType();
        if (fileType2 == 1) {
            viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    if (FastDoubleClickUtil.fastDoubleClick()) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i6 = 0; i6 < quanItem.getRarImagePaths().size(); i6++) {
                        ImageBean imageBean = quanItem.getRarImagePaths().get(i6);
                        if (imageBean.getPath() != null && !imageBean.getPath().equals("")) {
                            arrayList.add(imageBean.getPath());
                        } else if (quanItem.getImagePaths().get(i6).getPath() != null) {
                            arrayList.add(quanItem.getImagePaths().get(i6).getPath());
                        } else {
                            arrayList.add("");
                        }
                    }
                    BigPhotoViewActivity.startActivity(QuanListAdapter.this.context, arrayList, 0);
                }
            });
            viewHolder.imageGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.12
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view4, int i6, long j) {
                    if (quanItem.getImagePaths().size() == 4) {
                        if (i6 == 2) {
                            return;
                        }
                        if (i6 > 2) {
                            i6--;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i7 = 0; i7 < quanItem.getRarImagePaths().size(); i7++) {
                        ImageBean imageBean = quanItem.getRarImagePaths().get(i7);
                        if (imageBean.getPath() != null && !imageBean.getPath().equals("")) {
                            arrayList.add(imageBean.getPath());
                        } else if (quanItem.getImagePaths().get(i7).getPath() != null) {
                            arrayList.add(quanItem.getImagePaths().get(i7).getPath());
                        } else {
                            arrayList.add("");
                        }
                    }
                    BigPhotoViewActivity.startActivity(QuanListAdapter.this.context, arrayList, i6);
                }
            });
        } else if (fileType2 == 2) {
            viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    if (FastDoubleClickUtil.fastDoubleClick()) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("download", true);
                    hashMap.put("needfull", false);
                    hashMap.put("controller", false);
                    hashMap.put("needBack", false);
                    hashMap.put("click_close", true);
                    hashMap.put("play_again", true);
                    VideoPlayActivity.startActivity(QuanListAdapter.this.context, quanItem.getLocalPaths().get(0), quanItem.getRarImagePaths().get(0).getPath(), 0, hashMap, 18544);
                }
            });
            viewHolder.imageGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.14
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view4, int i6, long j) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.nonsupport_function);
                }
            });
        } else {
            viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.nonsupport_function);
                }
            });
            viewHolder.imageGrid.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.16
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view4, int i6, long j) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.nonsupport_function);
                }
            });
        }
        viewHolder.sendUserHead.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                if (QuanListAdapter.this.thisUser.getUserId() == null || !QuanListAdapter.this.thisUser.getUserId().contains("edu")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("huanxinID", quanItem.getSendUser().getUserId());
                    hashMap.put("huanxinNick", quanItem.getSendUser().getUserName());
                    hashMap.put("huanxinImg", quanItem.getSendUser().getHeadPath());
                    hashMap.put(a.f, "24678221");
                    ChatOperationUtil.gotoUserInfo(QuanListAdapter.this.schoolIp, hashMap, QuanListAdapter.this.context);
                }
            }
        });
        viewHolder.sendUserText.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                QuanConterActivity.startActivity(QuanListAdapter.this.context, quanItem.getSendUser());
            }
        });
        return view3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$0$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m273lambda$getView$0$comexampleisadapterquanQuanListAdapter(final QuanItem quanItem, final ViewHolder viewHolder, View view) {
        this.quanAttentionChangeMap.put(quanItem.getSendUser().getUserId(), ATTENTION_STATE_YES);
        viewHolder.attentionBtn.setVisibility(8);
        quanItem.setIsAttention("1");
        HashMap hashMap = new HashMap();
        hashMap.put("huanxinID", quanItem.getSendUser().getUserId());
        hashMap.put("myuser", this.thisUser.getUserId());
        hashMap.put("flag", "1");
        ISHttpUtils.post(this.schoolIp + this.context.getString(R.string.method_quanzi_follow), null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.adapter.quan.QuanListAdapter.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str, IntFlagJsonBean.class);
                if (!"1".equals(intFlagJsonBean.getFlag())) {
                    QuanListAdapter.this.quanAttentionChangeMap.put(quanItem.getSendUser().getUserId(), QuanListAdapter.ATTENTION_STATE_NO);
                    viewHolder.attentionBtn.setVisibility(0);
                    quanItem.setIsAttention("0");
                }
                String msg = intFlagJsonBean.getMsg();
                if (IsStringUtil.isEmpty(msg)) {
                    msg = QuanListAdapter.this.context.getString(R.string.attention);
                }
                ToastUtil.showToast(QuanListAdapter.this.context, msg);
                QuanListAdapter.this.notifyDataSetChanged();
            }

            public void onFail(String str, String str2) {
                ToastUtil.showToast(QuanListAdapter.this.context, 2131821470);
                QuanListAdapter.this.quanAttentionChangeMap.put(quanItem.getSendUser().getUserId(), QuanListAdapter.ATTENTION_STATE_NO);
                viewHolder.attentionBtn.setVisibility(0);
                quanItem.setIsAttention("0");
            }

            public void onFail(int i, String str) {
                ToastUtil.showToast(QuanListAdapter.this.context, 2131821470);
                QuanListAdapter.this.quanAttentionChangeMap.put(quanItem.getSendUser().getUserId(), QuanListAdapter.ATTENTION_STATE_NO);
                viewHolder.attentionBtn.setVisibility(0);
                quanItem.setIsAttention("0");
            }
        }, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$1$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ boolean m274lambda$getView$1$comexampleisadapterquanQuanListAdapter(boolean[] zArr, QuanItem quanItem, ViewHolder viewHolder) {
        if (zArr[0] && !quanItem.isMoreState()) {
            zArr[0] = false;
            if (viewHolder.contentText.getLineCount() > 5) {
                quanItem.setMoreState(true);
                viewHolder.contentText.setMaxLines(5);
                viewHolder.moreContent.setVisibility(0);
                viewHolder.moreContent.setText(this.context.getString(R.string.more));
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$2$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m275lambda$getView$2$comexampleisadapterquanQuanListAdapter(ViewHolder viewHolder, View view) {
        if (this.context.getString(R.string.more).equals(viewHolder.moreContent.getText().toString())) {
            viewHolder.contentText.setMaxLines(500);
            viewHolder.moreContent.setText(this.context.getString(R.string.pack_up));
        } else if (this.context.getString(R.string.pack_up).equals(viewHolder.moreContent.getText().toString())) {
            viewHolder.contentText.setMaxLines(5);
            viewHolder.moreContent.setText(this.context.getString(R.string.more));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$3$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ boolean m276lambda$getView$3$comexampleisadapterquanQuanListAdapter(final ViewHolder viewHolder, View view) {
        TextView textView = new TextView(this.context);
        final PopupWindow popupWindow = new PopupWindow(this.context);
        textView.setText(this.context.getString(R.string.chat_copy));
        textView.setTextColor(this.context.getResources().getColor(2131100174));
        textView.setPadding(10, 5, 10, 5);
        textView.setBackgroundResource(R.drawable.delete_bg);
        textView.setGravity(17);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (FastDoubleClickUtil.fastDoubleClick()) {
                    return;
                }
                ((ClipboardManager) QuanListAdapter.this.context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, viewHolder.contentText.getText().toString()));
                ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.copy_finish);
                popupWindow.dismiss();
            }
        });
        popupWindow.setHeight(dp2px(50));
        popupWindow.setWidth(-2);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.setContentView(textView);
        popupWindow.showAsDropDown(viewHolder.contentText, (int) (viewHolder.contentText.getWidth() / 2.5d), -(viewHolder.contentText.getHeight() + popupWindow.getHeight()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$5$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m278lambda$getView$5$comexampleisadapterquanQuanListAdapter(final QuanItem quanItem, View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        Activity activity = this.context;
        ISAlertDialog.createDialog(activity, (int) R.string.alert_confirm_delete_quanzi, activity.getString(R.string.alert_confirm_delete_quanzi_message), 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda7
            public final void OnClick(ISAlertDialog iSAlertDialog, View view2) {
                QuanListAdapter.this.m277lambda$getView$4$comexampleisadapterquanQuanListAdapter(quanItem, iSAlertDialog, view2);
            }
        }, 2131820797, (ISAlertDialog.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$4$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m277lambda$getView$4$comexampleisadapterquanQuanListAdapter(QuanItem quanItem, ISAlertDialog iSAlertDialog, View view) {
        deleteQuanzi(quanItem.getId());
        this.mList.remove(quanItem);
        notifyDataSetChanged();
        iSAlertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$8$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m280lambda$getView$8$comexampleisadapterquanQuanListAdapter(final QuanItem quanItem, View view) {
        new Thread(new Runnable() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                QuanListAdapter.this.m279lambda$getView$7$comexampleisadapterquanQuanListAdapter(quanItem);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$7$com-example-is-adapter-quan-QuanListAdapter  reason: not valid java name */
    public /* synthetic */ void m279lambda$getView$7$comexampleisadapterquanQuanListAdapter(final QuanItem quanItem) {
        OnekeyShare onekeyShare = new OnekeyShare();
        onekeyShare.disableSSOWhenAuthorize();
        onekeyShare.setTitle(IsStringUtil.isEmpty(quanItem.getContent()) ? "IS圈子的精彩，与你一同分享！" : quanItem.getContent());
        onekeyShare.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
        onekeyShare.setUrl(quanItem.getShareUrl());
        onekeyShare.addHiddenPlatform(SinaWeibo.NAME);
        onekeyShare.addHiddenPlatform(QQ.NAME);
        onekeyShare.addHiddenPlatform(QZone.NAME);
        onekeyShare.setShareContentCustomizeCallback(new ShareContentCustomizeCallback() { // from class: com.example.is.adapter.quan.QuanListAdapter$$ExternalSyntheticLambda6
            @Override // cn.sharesdk.onekeyshare.ShareContentCustomizeCallback
            public final void onShare(Platform platform, Platform.ShareParams shareParams) {
                QuanListAdapter.lambda$getView$6(QuanItem.this, platform, shareParams);
            }
        });
        onekeyShare.show(this.context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getView$6(QuanItem quanItem, Platform platform, Platform.ShareParams shareParams) {
        if (Wechat.NAME.equals(platform.getName()) || WechatMoments.NAME.equals(platform.getName())) {
            shareParams.setShareType(4);
            shareParams.setUrl(quanItem.getShareUrl());
            shareParams.setImageUrl("http://app.ispt.com.cn/APP/isapp.png");
            shareParams.setTitle(IsStringUtil.isEmpty(quanItem.getContent()) ? "IS圈子的精彩，与你一同分享！" : quanItem.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.adapter.quan.QuanListAdapter$8  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass8 implements View.OnClickListener {
        final /* synthetic */ ViewHolder val$holder;
        final /* synthetic */ QuanItem val$item;

        AnonymousClass8(QuanItem quanItem, ViewHolder viewHolder) {
            this.val$item = quanItem;
            this.val$holder = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FastDoubleClickUtil.fastDoubleClick()) {
                return;
            }
            final String str = QuanListAdapter.this.schoolIp + QuanListAdapter.this.context.getString(R.string.method_add_zan);
            final String id = this.val$item.getId();
            final String userId = QuanListAdapter.this.thisUser.getUserId();
            final String activityId = this.val$item.getActivityId();
            final String activityType = this.val$item.getActivityType();
            final String str2 = this.val$item.isiIsZan() ? "1" : "0";
            final QuanItem quanItem = this.val$item;
            final ViewHolder viewHolder = this.val$holder;
            new Thread(new Runnable() { // from class: com.example.is.adapter.quan.QuanListAdapter$8$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    QuanListAdapter.AnonymousClass8.this.m281lambda$onClick$0$comexampleisadapterquanQuanListAdapter$8(userId, str2, id, activityId, activityType, str, quanItem, viewHolder);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onClick$0$com-example-is-adapter-quan-QuanListAdapter$8  reason: not valid java name */
        public /* synthetic */ void m281lambda$onClick$0$comexampleisadapterquanQuanListAdapter$8(String str, String str2, String str3, String str4, String str5, String str6, final QuanItem quanItem, final ViewHolder viewHolder) {
            HashMap hashMap = new HashMap();
            hashMap.put("userid", str);
            hashMap.put(e.p, str2);
            hashMap.put("talkid", str3);
            hashMap.put("activity_id", str4);
            hashMap.put("activity_type", str5);
            ISHttpUtils.post(str6, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.adapter.quan.QuanListAdapter.8.1
                public void onCancelled() {
                }

                public void onFinish() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str7) {
                    FlagJsonBean flagJsonBean = (FlagJsonBean) new Gson().fromJson(str7, FlagJsonBean.class);
                    if (!flagJsonBean.isFlag()) {
                        ToastUtil.showToast(QuanListAdapter.this.context, String.valueOf(flagJsonBean.getMsg()));
                        return;
                    }
                    ArrayList<ZanEntity> prasses = quanItem.getPrasses();
                    if (!quanItem.isiIsZan()) {
                        viewHolder.praiseBtn.setTextColor(QuanListAdapter.this.context.getResources().getColor(R.color.bg_quanzi_red));
                        viewHolder.praiseBtn.setText(QuanListAdapter.this.context.getString(2131821153));
                        quanItem.setiIsZan(true);
                        ZanEntity zanEntity = new ZanEntity();
                        zanEntity.setMsgid(quanItem.getId());
                        zanEntity.setZanTime(new Date());
                        zanEntity.setZanUser(QuanListAdapter.this.thisUser);
                        prasses.add(zanEntity);
                    } else {
                        viewHolder.praiseBtn.setTextColor(QuanListAdapter.this.context.getResources().getColor(R.color.gray_quanzi_icon));
                        viewHolder.praiseBtn.setText(QuanListAdapter.this.context.getString(2131821153));
                        quanItem.setiIsZan(false);
                        Iterator<ZanEntity> it = prasses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ZanEntity next = it.next();
                            if (next.getZanUser().getUserId().equals(QuanListAdapter.this.thisUser.getUserId())) {
                                prasses.remove(next);
                                break;
                            }
                        }
                    }
                    if (prasses.size() <= 0) {
                        viewHolder.praiseBtn.setTextColor(QuanListAdapter.this.context.getResources().getColor(R.color.gray_quanzi_icon));
                        viewHolder.praiseBtn.setText(QuanListAdapter.this.context.getString(2131821153));
                        viewHolder.praiseInfo.setVisibility(8);
                        if (quanItem.getComments() == null || quanItem.getComments().size() <= 0) {
                            if (quanItem.getGifts() == null || quanItem.getGifts().size() <= 0) {
                                viewHolder.bgLayout.setVisibility(8);
                            }
                        }
                    } else if ("1".equals(quanItem.getActivityType())) {
                        viewHolder.bgLayout.setVisibility(0);
                        viewHolder.praiseInfo.setVisibility(0);
                        viewHolder.praiseInfo.setText(QuanListAdapter.this.context.getString(R.string.number_of_zan, new Object[]{Integer.valueOf(prasses.size())}));
                        viewHolder.praiseInfo.setMovementMethod(LinkMovementMethod.getInstance());
                        viewHolder.praiseInfo.setFocusable(true);
                        viewHolder.praiseInfo.requestFocus();
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < prasses.size(); i++) {
                            if (i < 10) {
                                sb.append(prasses.get(i).getZanUser().getUserName());
                                sb.append(",");
                            }
                        }
                        sb.deleteCharAt(sb.length() - 1);
                        String sb2 = sb.toString();
                        SpannableString spannableString = new SpannableString(QuanListAdapter.this.context.getString(2131821154) + sb2 + QuanListAdapter.this.context.getString(R.string.number_of_zan_and_so_on, new Object[]{Integer.valueOf(prasses.size())}));
                        String[] split = sb2.split(",");
                        for (int i2 = 0; i2 < split.length; i2++) {
                            int length = split[i2].length();
                            int i3 = 1;
                            for (int i4 = 0; i4 < i2; i4++) {
                                i3 = i3 + split[i4].length() + 1;
                                length = length + split[i4].length() + 1;
                            }
                            spannableString.setSpan(new NoLineClickSpan(prasses.get(i2).getZanUser()), i3, length, 18);
                        }
                        viewHolder.praiseInfo.setVisibility(0);
                        viewHolder.bgLayout.setVisibility(0);
                        viewHolder.praiseInfo.setText(spannableString);
                        viewHolder.praiseInfo.setMovementMethod(LinkMovementMethod.getInstance());
                        viewHolder.praiseInfo.setFocusable(true);
                        viewHolder.praiseInfo.requestFocus();
                    }
                }

                public void onFail(String str7, String str8) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.toast_praise_fail);
                }

                public void onFail(int i, String str7) {
                    ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.toast_praise_fail);
                }
            }, new Object[0]);
        }
    }

    private String getSendTime(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class NoLineClickSpan extends ClickableSpan {
        private QuanUser zanUser;

        NoLineClickSpan(QuanUser quanUser) {
            this.zanUser = quanUser;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (QuanListAdapter.this.thisUser.getUserId() == null || !QuanListAdapter.this.thisUser.getUserId().contains("edu")) {
                HashMap hashMap = new HashMap();
                hashMap.put("huanxinID", this.zanUser.getUserId());
                hashMap.put("huanxinNick", this.zanUser.getUserName());
                hashMap.put("huanxinImg", this.zanUser.getHeadPath());
                hashMap.put(a.f, "24678221");
                ChatOperationUtil.gotoUserInfo(QuanListAdapter.this.schoolIp, hashMap, QuanListAdapter.this.context);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteComment(final String str) {
        final String str2 = this.schoolIp + this.context.getString(R.string.method_delete_comment);
        new Thread(new Runnable() { // from class: com.example.is.adapter.quan.QuanListAdapter.19
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("commentid", str);
                hashMap.put("userid", QuanListAdapter.this.thisUser.getUserId());
                ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.adapter.quan.QuanListAdapter.19.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str3) {
                        if (((FlagJsonBean) new Gson().fromJson(str3, FlagJsonBean.class)).isFlag()) {
                            return;
                        }
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }

                    public void onFail(String str3, String str4) {
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }

                    public void onFail(int i, String str3) {
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }
                }, new Object[0]);
            }
        }).start();
    }

    private void deleteQuanzi(final String str) {
        final String str2 = this.schoolIp + this.context.getString(R.string.method_delete_quanzi);
        new Thread(new Runnable() { // from class: com.example.is.adapter.quan.QuanListAdapter.20
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("talkid", str);
                hashMap.put("userid", QuanListAdapter.this.thisUser.getUserId());
                ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.adapter.quan.QuanListAdapter.20.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str3) {
                        if (((FlagJsonBean) new Gson().fromJson(str3, FlagJsonBean.class)).isFlag()) {
                            return;
                        }
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }

                    public void onFail(String str3, String str4) {
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }

                    public void onFail(int i, String str3) {
                        ToastUtil.showToast(QuanListAdapter.this.context, (int) R.string.delete_failed);
                    }
                }, new Object[0]);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ViewHolder {
        IconFontTextView areaLocationText;
        TextView attentionBtn;
        LinearLayout bgLayout;
        NoScrollListViewUtil commentList;
        ImageView contentImage;
        TextView contentText;
        TextView deleteQuanzi;
        ImageView flagPlayVideo;
        NoScrollListViewUtil giftsListview;
        TextView gotoChatBtn;
        GridView iconImages;
        GridViewInListUtil imageGrid;
        ImageView imageView;
        TextView moreContent;
        TextView praiseBtn;
        TextView praiseInfo;
        IconFontTextView schoolLocationText;
        TextView sendCommentBtn;
        TextView sendGiftBtn;
        TextView sendTimeText;
        ISAvatarImageView sendUserHead;
        TextView sendUserText;
        TextView shareBtn;

        ViewHolder() {
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class MyImageGetter implements Html.ImageGetter {
        ImageView imageView;

        MyImageGetter(ImageView imageView) {
            this.imageView = imageView;
        }

        @Override // android.text.Html.ImageGetter
        public Drawable getDrawable(String str) {
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.adapter.quan.QuanListAdapter.MyImageGetter.1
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
            Glide.with(QuanListAdapter.this.context).load(str).placeholder(2131100174).crossFade().thumbnail(0.5f).into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }

    public void setComment(QuanComment quanComment) {
        this.comment = quanComment;
    }

    public QuanComment getComment() {
        return this.comment;
    }

    public HashMap<String, Object> getSendGiftRequestMap() {
        return this.sendGiftRequestMap;
    }

    public void setCanOperation(boolean z) {
        this.canOperation = z;
    }

    public void setSendGiftRequestMap(HashMap<String, Object> hashMap) {
        this.sendGiftRequestMap = hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoHxSingleChat(LoginResultInfoBean loginResultInfoBean, final String str, final String str2, final String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", loginResultInfoBean.getChatName());
        hashMap.put("userid", loginResultInfoBean.getUserID());
        hashMap.put("slid", loginResultInfoBean.getSchoolID());
        ChatOperationUtil.initChat(this.context, loginResultInfoBean.getSchoolIp(), hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.adapter.quan.QuanListAdapter.21
            public void onProgress() {
            }

            public void onSuccess() {
                ChattingActivity.startSignChat(QuanListAdapter.this.context, str, str2, str3);
            }

            public void onFail() {
                ToastUtil.showToast(QuanListAdapter.this.context, 2131821470);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, this.context.getResources().getDisplayMetrics());
    }

    private int px2dip(float f) {
        return (int) ((f / this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}