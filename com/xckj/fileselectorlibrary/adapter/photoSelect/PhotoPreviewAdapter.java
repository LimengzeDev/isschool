package com.xckj.fileselectorlibrary.adapter.photoSelect;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.adapter.photoSelect.ViewHolderRecyclingPagerAdapter;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.PhotoTools;
import com.xckj.fileselectorlibrary.utils.ui.zoonview.PhotoView;
import java.util.List;

public class PhotoPreviewAdapter extends ViewHolderRecyclingPagerAdapter<PreviewViewHolder, PhotoInfo> {
    private Activity mActivity;
    private DisplayMetrics mDisplayMetrics;

    public int getItemPosition(Object obj) {
        return -2;
    }

    public PhotoPreviewAdapter(Activity activity, List<PhotoInfo> list) {
        super(activity, list);
        this.mActivity = activity;
        this.mDisplayMetrics = activity.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xckj.fileselectorlibrary.adapter.photoSelect.ViewHolderRecyclingPagerAdapter
    public PreviewViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new PreviewViewHolder(getLayoutInflater().inflate(R.layout.adapter_image_preview_viewpgaer_item, (ViewGroup) null));
    }

    @Override // com.xckj.fileselectorlibrary.adapter.photoSelect.ViewHolderRecyclingPagerAdapter
    public void onBindViewHolder(PreviewViewHolder previewViewHolder, int i) {
        final PhotoInfo photoInfo = getDatas().get(i);
        String thumbPath = photoInfo != null ? photoInfo.getThumbPath() : "";
        final PhotoView photoView = (PhotoView) previewViewHolder.parentView.findViewById(R.id.photo_preview);
        photoView.setImageResource(R.drawable.ic_file_default_photo);
        final Drawable drawable = this.mActivity.getResources().getDrawable(R.drawable.ic_file_default_photo);
        if (IsStringUtil.isEmpty(thumbPath)) {
            new Thread(new Runnable() { // from class: com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoPreviewAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    FileSelect.getCoreConfig().getImageLoader().displayImage(PhotoPreviewAdapter.this.mActivity, PhotoTools.getVideoThumb2(photoInfo.getPhotoPath()), photoView, drawable, PhotoPreviewAdapter.this.mDisplayMetrics.widthPixels / 2, PhotoPreviewAdapter.this.mDisplayMetrics.heightPixels / 2);
                }
            }).start();
        } else {
            FileSelect.getCoreConfig().getImageLoader().displayImage(this.mActivity, thumbPath, photoView, drawable, this.mDisplayMetrics.widthPixels / 2, this.mDisplayMetrics.heightPixels / 2);
        }
        ImageView imageView = (ImageView) previewViewHolder.parentView.findViewById(R.id.flag_paly_video);
        if ("video".equals(photoInfo.getTypeFlag())) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoPreviewAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class PreviewViewHolder extends ViewHolderRecyclingPagerAdapter.ViewHolder {
        RelativeLayout parentView;

        public PreviewViewHolder(View view) {
            super(view);
            this.parentView = (RelativeLayout) view;
        }
    }
}