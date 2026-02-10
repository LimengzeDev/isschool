package com.example.is.adapter.quan;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.company.NetSDK.CtrlType;
import com.example.is.R;
import com.example.is.bean.quan.QuanItem;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class QuanUserConterAdapter extends BaseAdapter {
    private Context context;
    private LayoutInflater inflater;
    private ArrayList<QuanItem> items;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public QuanUserConterAdapter(ArrayList<QuanItem> arrayList, Context context) {
        this.items = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.items.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.quan_user_list_item, viewGroup, false);
            viewHolder.dayText = (TextView) view2.findViewById(R.id.day_text);
            viewHolder.monthText = (TextView) view2.findViewById(R.id.month_text);
            viewHolder.contentText = (TextView) view2.findViewById(2131362015);
            viewHolder.contentImage = (ImageView) view2.findViewById(R.id.iv_temp_unuse);
            viewHolder.imageView = (ImageView) view2.findViewById(R.id.quan_image);
            viewHolder.imageLayout = (RelativeLayout) view2.findViewById(R.id.layout_quan_image);
            viewHolder.videoFlag = (ImageView) view2.findViewById(R.id.flag_video);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        QuanItem quanItem = this.items.get(i);
        viewHolder.contentText.setText(Html.fromHtml(quanItem.getContent(), new MyImageGetter(viewHolder.imageView), null));
        if (quanItem.getImagePaths().size() > 0) {
            viewHolder.imageLayout.setVisibility(0);
            viewHolder.contentText.setBackgroundColor(Color.argb(0, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE_ALL));
            Glide.with(this.context).load(quanItem.getImagePaths().get(0).getPath()).asBitmap().centerCrop().thumbnail(0.5f).error((int) R.drawable.quan_loading_img).placeholder((int) R.drawable.quan_loading_img).into(viewHolder.imageView);
            if (quanItem.getFileType() == 2) {
                viewHolder.videoFlag.setVisibility(0);
            } else if (quanItem.getFileType() == 1) {
                viewHolder.videoFlag.setVisibility(8);
            } else {
                viewHolder.videoFlag.setVisibility(8);
            }
        } else {
            viewHolder.imageLayout.setVisibility(8);
            viewHolder.contentText.setBackgroundColor(Color.argb(255, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE, (int) CtrlType.SDK_CTRL_SEQPOWER_CLOSE_ALL));
        }
        String format = new SimpleDateFormat("yyyy年MM月dd日").format(quanItem.getTime());
        String substring = format.substring(8, 10);
        String substring2 = format.substring(5, 8);
        viewHolder.dayText.setText(substring);
        viewHolder.monthText.setText(substring2);
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView contentImage;
        TextView contentText;
        TextView dayText;
        RelativeLayout imageLayout;
        ImageView imageView;
        TextView monthText;
        ImageView videoFlag;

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
            GlideDrawableImageViewTarget glideDrawableImageViewTarget = new GlideDrawableImageViewTarget(this.imageView) { // from class: com.example.is.adapter.quan.QuanUserConterAdapter.MyImageGetter.1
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
            Glide.with(QuanUserConterAdapter.this.context).load(str).placeholder(2131100174).crossFade().thumbnail(0.5f).into((DrawableRequestBuilder<String>) glideDrawableImageViewTarget);
            Drawable currentDrawable = glideDrawableImageViewTarget.getCurrentDrawable();
            if (currentDrawable != null) {
                currentDrawable.setBounds(0, 0, currentDrawable.getIntrinsicWidth(), currentDrawable.getIntrinsicHeight());
            }
            return currentDrawable;
        }
    }
}