package com.example.is.adapter.quan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.Glide;
import com.example.is.R;
import com.example.is.bean.quan.ImageBean;
import java.util.ArrayList;

public class GridAdapter extends BaseAdapter {
    Context context;
    private ArrayList<ImageBean> imagePaths;
    LayoutInflater inflater;
    private int phoneWidth;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public GridAdapter(ArrayList<ImageBean> arrayList, Context context) {
        this.imagePaths = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.phoneWidth = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.imagePaths.size() <= 9) {
            if (this.imagePaths.size() == 4) {
                return 5;
            }
            return this.imagePaths.size();
        }
        return 9;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.imagePaths.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.gridview_item, viewGroup, false);
            viewHolder.imageView = (ImageView) view2.findViewById(R.id.image_grid_100);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewHolder.imageView.getLayoutParams();
            layoutParams.width = (int) (this.phoneWidth / 3.2d);
            layoutParams.height = (int) (this.phoneWidth / 3.2d);
            viewHolder.imageView.setLayoutParams(layoutParams);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        int i2 = (this.imagePaths.size() != 4 || i <= 2) ? i : i - 1;
        if (this.imagePaths.size() == 4 && i == 2) {
            viewHolder.imageView.setVisibility(4);
        } else {
            viewHolder.imageView.setVisibility(0);
            Glide.with(this.context).load(this.imagePaths.get(i2).getPath()).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).centerCrop().thumbnail(0.5f).into(viewHolder.imageView);
        }
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView imageView;

        ViewHolder() {
        }
    }
}