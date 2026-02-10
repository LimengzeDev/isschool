package com.example.is.adapter.quan;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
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
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;

public class DeatilsCommentListAdapter extends BaseAdapter {
    private Activity context;
    private LayoutInflater inflater;
    private ArrayList<QuanComment> list;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DeatilsCommentListAdapter(ArrayList<QuanComment> arrayList, Activity activity, String str) {
        this.list = arrayList;
        this.context = activity;
        this.schoolIP = str;
        this.inflater = LayoutInflater.from(activity);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<QuanComment> arrayList = this.list;
        if (arrayList == null || arrayList.size() <= 0) {
            return 0;
        }
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolderComment viewHolderComment;
        View view2 = view;
        if (view2 == null) {
            view2 = this.inflater.inflate(R.layout.quan_item_comment_deatil, viewGroup, false);
            viewHolderComment = new ViewHolderComment();
            viewHolderComment.addComment = (ImageView) view2.findViewById(R.id.add_comment);
            viewHolderComment.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head);
            viewHolderComment.userNameView = (TextView) view2.findViewById(R.id.user_name);
            viewHolderComment.senDateView = (TextView) view2.findViewById(R.id.send_time);
            viewHolderComment.replyContentView = (TextView) view2.findViewById(R.id.tv_reply_content);
            viewHolderComment.replyContentImage = (ImageView) view2.findViewById(R.id.iv_temp_unuse);
            view2.setTag(R.string.quanzi_add_upload, "comment");
            view2.setTag(R.string.quanzi_add_content_hint, viewHolderComment);
        } else if ("comment".equals((String) view2.getTag(R.string.quanzi_add_upload))) {
            viewHolderComment = (ViewHolderComment) view2.getTag(R.string.quanzi_add_content_hint);
        } else {
            view2 = this.inflater.inflate(R.layout.quan_item_comment_deatil, viewGroup, false);
            viewHolderComment = new ViewHolderComment();
            viewHolderComment.addComment = (ImageView) view2.findViewById(R.id.add_comment);
            viewHolderComment.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head);
            viewHolderComment.userNameView = (TextView) view2.findViewById(R.id.user_name);
            viewHolderComment.senDateView = (TextView) view2.findViewById(R.id.send_time);
            viewHolderComment.replyContentView = (TextView) view2.findViewById(R.id.tv_reply_content);
            viewHolderComment.replyContentImage = (ImageView) view2.findViewById(R.id.iv_temp_unuse);
            view2.setTag(R.string.quanzi_add_upload, "comment");
            view2.setTag(R.string.quanzi_add_content_hint, viewHolderComment);
        }
        String userId = this.list.get(i).getSendUser().getUserId();
        String userName = this.list.get(i).getSendUser().getUserName();
        String userType = IsStringUtil.getUserType(this.list.get(i).getSendUser().getUserId());
        ImageViewSetUtil.setISUserAvater(this.context, viewHolderComment.userHeadView, new UserHeadBean(userId, userName, this.list.get(i).getSendUser().getHeadPath(), userType, IsStringUtil.getBadgeColorByUserType(this.context, userType)));
        viewHolderComment.userNameView.setText(this.list.get(i).getSendUser().getUserName());
        viewHolderComment.senDateView.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(this.list.get(i).getSendTime()));
        if (this.list.get(i).getToUser() != null && !this.list.get(i).getToUser().getUserId().equals(this.list.get(i).getSendUser().getUserId())) {
            SpannableString spannableString = new SpannableString(Html.fromHtml(this.context.getString(R.string.recover) + this.list.get(i).getToUser().getUserName() + " :" + this.list.get(i).getContent(), new MyImageGetter(viewHolderComment.replyContentImage), null));
            spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(this.context, (int) R.color.text_user_blue)), this.context.getString(R.string.recover).length(), this.context.getString(R.string.recover).length() + this.list.get(i).getToUser().getUserName().length(), 18);
            viewHolderComment.replyContentView.setText(spannableString);
        } else {
            viewHolderComment.replyContentView.setText(Html.fromHtml(this.list.get(i).getContent(), new MyImageGetter(viewHolderComment.replyContentImage), null));
        }
        viewHolderComment.addComment.setImageResource(R.drawable.comment);
        viewHolderComment.userHeadView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.DeatilsCommentListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                LoginResultInfoBean loginInfo = ((ISApplication) DeatilsCommentListAdapter.this.context.getApplication()).getLoginInfo();
                if (loginInfo.getSchoolID() == null || !loginInfo.getSchoolID().contains("edu")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("huanxinID", ((QuanComment) DeatilsCommentListAdapter.this.list.get(i)).getSendUser().getUserId());
                    hashMap.put("huanxinNick", ((QuanComment) DeatilsCommentListAdapter.this.list.get(i)).getSendUser().getUserName());
                    hashMap.put("huanxinImg", ((QuanComment) DeatilsCommentListAdapter.this.list.get(i)).getSendUser().getHeadPath());
                    hashMap.put(a.f, "24678221");
                    ChatOperationUtil.gotoUserInfo(DeatilsCommentListAdapter.this.schoolIP, hashMap, DeatilsCommentListAdapter.this.context);
                }
            }
        });
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolderComment {
        ImageView addComment;
        ImageView replyContentImage;
        TextView replyContentView;
        TextView senDateView;
        ISAvatarImageView userHeadView;
        TextView userNameView;

        private ViewHolderComment() {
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
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.adapter.quan.DeatilsCommentListAdapter.MyImageGetter.1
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
            Glide.with(DeatilsCommentListAdapter.this.context).load(str).placeholder(2131100174).crossFade().thumbnail(0.5f).into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }
}