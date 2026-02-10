package com.example.is.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.example.is.R;
import com.example.is.bean.jsonbean.DesktopThirdJsonBean;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.utils.EaseSmileUtils;
import java.util.ArrayList;
import java.util.HashMap;

public class DesktopThirdAdapter extends BaseAdapter {
    private static ArrayList<DesktopThirdJsonBean> items = new ArrayList<>();
    private Context context;
    private LayoutInflater inflater;
    private HashMap<String, CharSequence> mSmilyContentCache = new HashMap<>();

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DesktopThirdAdapter(ArrayList<DesktopThirdJsonBean> arrayList, Context context) {
        items = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return items.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        DesktopThirdJsonBean desktopThirdJsonBean = items.get(i);
        if (desktopThirdJsonBean == null) {
            return view;
        }
        if (view == null) {
            view = this.inflater.inflate(R.layout.desktop_adapter_third_list, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.titleText = (TextView) view.findViewById(R.id.tv_info_title);
            viewHolder.mentionedTest = (TextView) view.findViewById(R.id.mentioned);
            viewHolder.contentText = (TextView) view.findViewById(R.id.tv_info_content);
            viewHolder.tempImage = (ImageView) view.findViewById(R.id.img_temp);
            viewHolder.timeText = (TextView) view.findViewById(R.id.tv_info_time);
            viewHolder.imageView = (ImageView) view.findViewById(R.id.img_info_flag);
            viewHolder.newFlagView = (ImageView) view.findViewById(R.id.img_isnew_flag);
            viewHolder.newNumView = (TextView) view.findViewById(R.id.badge_num);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (desktopThirdJsonBean.getTitle() == null) {
            desktopThirdJsonBean.setTitle("");
        }
        if (desktopThirdJsonBean.getContent() == null) {
            desktopThirdJsonBean.setContent("");
        }
        if (desktopThirdJsonBean.getLastTime() == null) {
            desktopThirdJsonBean.setLastTime("");
        }
        if (desktopThirdJsonBean.getImagePath() == null) {
            desktopThirdJsonBean.setImagePath("");
        }
        if ("ISHuanxinGroupChatViewController".equals(desktopThirdJsonBean.getViewName())) {
            viewHolder.contentText.setText(EaseSmileUtils.getSmiledText(this.context, desktopThirdJsonBean.getContent()), TextView.BufferType.SPANNABLE);
            if (EaseAtMessageHelper.get(this.context).hasAtMeMsg()) {
                viewHolder.mentionedTest.setVisibility(0);
            } else {
                viewHolder.mentionedTest.setVisibility(8);
            }
        } else {
            viewHolder.contentText.setText(Html.fromHtml(desktopThirdJsonBean.getContent(), new MyImageGetter(viewHolder.tempImage), null), TextView.BufferType.SPANNABLE);
            viewHolder.mentionedTest.setVisibility(8);
        }
        viewHolder.titleText.setText(desktopThirdJsonBean.getTitle());
        viewHolder.timeText.setText(desktopThirdJsonBean.getLastTime());
        Glide.with(this.context).load(desktopThirdJsonBean.getImagePath()).placeholder((int) R.drawable.shouye_load_fail).error((int) R.drawable.shouye_load_fail).centerCrop().into(viewHolder.imageView);
        if (!IsStringUtil.isEmpty(desktopThirdJsonBean.getUnCount()) && BaseStringUtil.isNumeric(desktopThirdJsonBean.getUnCount()) && Integer.parseInt(desktopThirdJsonBean.getUnCount()) > 0) {
            viewHolder.newNumView.setVisibility(0);
            if (Integer.parseInt(desktopThirdJsonBean.getUnCount()) > 99) {
                viewHolder.newNumView.setText(this.context.getString(R.string.num_surpass_max));
            } else {
                viewHolder.newNumView.setText(desktopThirdJsonBean.getUnCount());
            }
            viewHolder.newFlagView.setVisibility(8);
        } else {
            viewHolder.newNumView.setVisibility(8);
            if (desktopThirdJsonBean.isNew()) {
                viewHolder.newFlagView.setVisibility(0);
            } else {
                viewHolder.newFlagView.setVisibility(8);
            }
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        TextView contentText;
        ImageView imageView;
        TextView mentionedTest;
        ImageView newFlagView;
        TextView newNumView;
        ImageView tempImage;
        TextView timeText;
        TextView titleText;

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
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.adapter.DesktopThirdAdapter.MyImageGetter.1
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
            Glide.with(DesktopThirdAdapter.this.context).load(str).placeholder(2131100174).crossFade().into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }
}