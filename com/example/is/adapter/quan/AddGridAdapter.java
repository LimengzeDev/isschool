package com.example.is.adapter.quan;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bumptech.glide.Glide;
import com.example.is.R;
import java.util.ArrayList;

public class AddGridAdapter extends BaseAdapter {
    private Bitmap bitmap;
    private Activity context;
    private LayoutInflater inflater;
    private ArrayList<String> paths;
    private int phoneWidth;
    private boolean isVideo = false;
    private String videoPath = "";

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public AddGridAdapter(ArrayList<String> arrayList, Activity activity) {
        this.paths = arrayList;
        this.context = activity;
        this.inflater = LayoutInflater.from(activity);
        this.phoneWidth = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.paths.size() <= 10) {
            return this.paths.size();
        }
        return 10;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.paths.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        final ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.gridview_item, viewGroup, false);
            viewHolder.imageview = (ImageView) view2.findViewById(R.id.image_grid_90);
            viewHolder.layout = (RelativeLayout) view2.findViewById(R.id.layout_grid_90);
            viewHolder.videoFlag = (ImageView) view2.findViewById(R.id.flag_video);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewHolder.layout.getLayoutParams();
            layoutParams.width = (int) (this.phoneWidth / 3.5d);
            layoutParams.height = (int) (this.phoneWidth / 3.5d);
            layoutParams.setMargins(5, 20, 0, 0);
            viewHolder.layout.setLayoutParams(layoutParams);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.layout.setVisibility(0);
        viewHolder.imageview.setVisibility(0);
        if (this.isVideo) {
            viewHolder.videoFlag.setVisibility(0);
            new Thread(new Runnable() { // from class: com.example.is.adapter.quan.AddGridAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    AddGridAdapter.this.context.runOnUiThread(new Runnable() { // from class: com.example.is.adapter.quan.AddGridAdapter.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            viewHolder.imageview.setImageDrawable(AddGridAdapter.this.context.getResources().getDrawable(R.drawable.quan_loading_img));
                        }
                    });
                    if (!AddGridAdapter.this.videoPath.equals(AddGridAdapter.this.paths.get(i)) || AddGridAdapter.this.bitmap == null) {
                        AddGridAdapter addGridAdapter = AddGridAdapter.this;
                        addGridAdapter.bitmap = addGridAdapter.getVideoThumb2((String) addGridAdapter.paths.get(i));
                        AddGridAdapter addGridAdapter2 = AddGridAdapter.this;
                        addGridAdapter2.videoPath = (String) addGridAdapter2.paths.get(i);
                    }
                    AddGridAdapter.this.context.runOnUiThread(new Runnable() { // from class: com.example.is.adapter.quan.AddGridAdapter.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            viewHolder.imageview.setImageBitmap(AddGridAdapter.this.bitmap);
                        }
                    });
                }
            }).start();
        } else {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.bitmap.recycle();
                this.bitmap = null;
            }
            viewHolder.videoFlag.setVisibility(8);
            if ("add_camera_flag".equals(this.paths.get(i))) {
                Glide.with(this.context).load(Integer.valueOf((int) R.drawable.add_camera_btn)).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_error_img).centerCrop().thumbnail(0.5f).into(viewHolder.imageview);
            } else if ("add_select_flag".equals(this.paths.get(i))) {
                Glide.with(this.context).load(Integer.valueOf((int) R.drawable.add_select_btn)).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_error_img).centerCrop().thumbnail(0.5f).into(viewHolder.imageview);
            } else {
                Glide.with(this.context).load(this.paths.get(i)).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_error_img).centerCrop().thumbnail(0.5f).into(viewHolder.imageview);
            }
        }
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        ImageView imageview;
        RelativeLayout layout;
        ImageView videoFlag;

        private ViewHolder() {
        }
    }

    public void setIsVideo(boolean z) {
        this.isVideo = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }
}