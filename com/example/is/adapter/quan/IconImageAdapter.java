package com.example.is.adapter.quan;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.example.is.R;
import java.util.ArrayList;

public class IconImageAdapter extends BaseAdapter {
    private Context context;
    private int dpSize;
    private LayoutInflater inflater;
    private ArrayList<String> paths;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public IconImageAdapter(ArrayList<String> arrayList, Context context, int i) {
        if (arrayList != null) {
            this.paths = arrayList;
        } else {
            this.paths = new ArrayList<>();
        }
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.dpSize = i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.paths.size() > 5) {
            return 5;
        }
        return this.paths.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.paths.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.gridview_item, viewGroup, false);
            viewHolder.imageview = (ImageView) view2.findViewById(R.id.image_grid_18);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewHolder.imageview.getLayoutParams();
            layoutParams.height = dip2px(this.dpSize, this.context);
            layoutParams.width = dip2px(this.dpSize, this.context);
            viewHolder.imageview.setLayoutParams(layoutParams);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.paths.get(i) != null && !this.paths.get(i).equals("")) {
            viewHolder.imageview.setVisibility(0);
            final String str = this.paths.get(i);
            Glide.with(this.context).load(str).placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).centerCrop().into((DrawableRequestBuilder<String>) new GlideDrawableImageViewTarget(viewHolder.imageview) { // from class: com.example.is.adapter.quan.IconImageAdapter.1
                @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    IconImageAdapter.this.paths.remove(str);
                    IconImageAdapter.this.notifyDataSetChanged();
                }
            });
        }
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        ImageView imageview;

        private ViewHolder() {
        }
    }

    private int dip2px(float f, Context context) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}