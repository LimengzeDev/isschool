package com.example.is.adapter.quan;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.Html;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.sys.a;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanUser;
import com.example.is.utils.chat.ChatOperationUtil;
import com.xckj.base.Utils.ui.UIUtils;
import java.util.ArrayList;
import java.util.HashMap;

class CommentAdapterNew extends BaseAdapter {
    private ArrayList<QuanComment> comments;
    private Activity context;
    private LayoutInflater inflater;
    private Handler mHandler;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CommentAdapterNew(ArrayList<QuanComment> arrayList, Activity activity, Handler handler, String str) {
        this.comments = arrayList;
        this.inflater = LayoutInflater.from(activity);
        this.context = activity;
        this.mHandler = handler;
        this.schoolIP = str;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.comments.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.comments.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        final ViewHolder viewHolder;
        String str;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.comment_item, viewGroup, false);
            viewHolder.textComment = (TextView) view2.findViewById(R.id.comment_text);
            viewHolder.imageView = (ImageView) view2.findViewById(R.id.iv_temp_unuse);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        QuanComment quanComment = this.comments.get(i);
        String userName = quanComment.getSendUser().getUserName();
        StringBuilder sb = new StringBuilder();
        sb.append(userName);
        if (quanComment.getToUser() == null || quanComment.getToUser().getUserId().equals(quanComment.getSendUser().getUserId())) {
            str = "";
        } else {
            sb.append(this.context.getString(R.string.recover));
            str = quanComment.getToUser().getUserName();
            sb.append(str);
        }
        sb.append(": ");
        sb.append(quanComment.getContent());
        final SpannableString spannableString = new SpannableString(Html.fromHtml(sb.toString(), new MyImageGetter(viewHolder.imageView), null));
        spannableString.setSpan(new NoLineClickSpan(quanComment.getSendUser()), 0, userName.length(), 18);
        spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(this.context, (int) R.color.text_user_blue)), 0, userName.length(), 18);
        if (quanComment.getToUser() != null && !quanComment.getToUser().getUserId().equals(quanComment.getSendUser().getUserId())) {
            spannableString.setSpan(new NoLineClickSpan(quanComment.getToUser()), userName.length() + this.context.getString(R.string.recover).length(), userName.length() + this.context.getString(R.string.recover).length() + str.length(), 18);
            spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(this.context, (int) R.color.text_user_blue)), userName.length() + this.context.getString(R.string.recover).length(), userName.length() + this.context.getString(R.string.recover).length() + str.length(), 18);
        }
        viewHolder.textComment.setText(spannableString);
        viewHolder.textComment.setOnTouchListener(new View.OnTouchListener() { // from class: com.example.is.adapter.quan.CommentAdapterNew.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view3, MotionEvent motionEvent) {
                TextView textView = (TextView) view3;
                if (motionEvent.getAction() == 1) {
                    int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
                    int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
                    int scrollX = x + textView.getScrollX();
                    int scrollY = y + textView.getScrollY();
                    Layout layout = textView.getLayout();
                    int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableString.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr.length != 0) {
                        clickableSpanArr[0].onClick(textView);
                    } else {
                        Message message = new Message();
                        message.what = 1023;
                        message.arg1 = i;
                        message.obj = viewHolder.textComment;
                        CommentAdapterNew.this.mHandler.sendMessage(message);
                    }
                }
                return true;
            }
        });
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class NoLineClickSpan extends ClickableSpan {
        private QuanUser zanUser;

        NoLineClickSpan(QuanUser quanUser) {
            this.zanUser = quanUser;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(textPaint.linkColor);
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            LoginResultInfoBean loginInfo = ((ISApplication) CommentAdapterNew.this.context.getApplication()).getLoginInfo();
            if (loginInfo.getSchoolID() == null || !loginInfo.getSchoolID().contains("edu")) {
                HashMap hashMap = new HashMap();
                hashMap.put("huanxinID", this.zanUser.getUserId());
                hashMap.put("huanxinNick", this.zanUser.getUserName());
                hashMap.put("huanxinImg", this.zanUser.getHeadPath());
                hashMap.put(a.f, "24678221");
                ChatOperationUtil.gotoUserInfo(CommentAdapterNew.this.schoolIP, hashMap, CommentAdapterNew.this.context);
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView imageView;
        TextView textComment;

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
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.adapter.quan.CommentAdapterNew.MyImageGetter.1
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
            Glide.with(CommentAdapterNew.this.context).load(str).placeholder(2131100174).crossFade().thumbnail(0.5f).into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }
}