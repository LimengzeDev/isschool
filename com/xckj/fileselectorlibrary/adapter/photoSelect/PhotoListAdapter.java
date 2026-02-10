package com.xckj.fileselectorlibrary.adapter.photoSelect;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.ImageLoader;
import com.xckj.fileselectorlibrary.utils.ui.GFImageView;
import java.util.List;
import java.util.Map;

public class PhotoListAdapter extends BaseAdapter {
    private CheckLisiner checkLisiner;
    private Activity mActivity;
    private LayoutInflater mInflater;
    private List<PhotoInfo> mList;
    private int mRowWidth;
    private int mScreenWidth;
    private Map<String, PhotoInfo> mSelectList;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface CheckLisiner {
        void photoCheck(PhotoViewHolder photoViewHolder, int i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PhotoListAdapter(Activity activity, List<PhotoInfo> list, Map<String, PhotoInfo> map, int i, CheckLisiner checkLisiner) {
        this.mActivity = activity;
        this.mList = list;
        this.mInflater = LayoutInflater.from(activity);
        this.mSelectList = map;
        this.mScreenWidth = i;
        this.mRowWidth = i / 3;
        this.checkLisiner = checkLisiner;
    }

    private void setHeight(View view) {
        view.setLayoutParams(new AbsListView.LayoutParams(-1, (this.mScreenWidth / 3) - 8));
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
        final PhotoViewHolder photoViewHolder;
        if (view == null) {
            View inflate = this.mInflater.inflate(R.layout.adapter_iamge_select_photo_list_item, viewGroup, false);
            setHeight(inflate);
            photoViewHolder = new PhotoViewHolder(inflate);
            photoViewHolder.mView.setTag(photoViewHolder);
        } else {
            photoViewHolder = (PhotoViewHolder) view.getTag();
        }
        final PhotoInfo photoInfo = this.mList.get(i);
        String thumbPath = photoInfo != null ? photoInfo.getThumbPath() : "";
        if (photoInfo != null && "video".equals(photoInfo.getTypeFlag())) {
            photoViewHolder.mVideoFlag.setVisibility(0);
        } else {
            photoViewHolder.mVideoFlag.setVisibility(8);
        }
        photoViewHolder.mIvThumb.setImageResource(R.drawable.ic_file_default_photo);
        final Drawable drawable = this.mActivity.getResources().getDrawable(R.drawable.ic_file_default_photo);
        if (IsStringUtil.isEmpty(thumbPath)) {
            new Thread(new Runnable() { // from class: com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoListAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    PhotoInfo photoInfo2 = photoInfo;
                    if (photoInfo2 == null) {
                        return;
                    }
                    FileSelect.getCoreConfig().getImageLoader().displayImage(PhotoListAdapter.this.mActivity, PhotoListAdapter.this.getVideoThumb2(photoInfo2.getPhotoPath()), photoViewHolder.mIvThumb, drawable, PhotoListAdapter.this.mRowWidth, PhotoListAdapter.this.mRowWidth);
                }
            }).start();
        } else {
            ImageLoader imageLoader = FileSelect.getCoreConfig().getImageLoader();
            Activity activity = this.mActivity;
            GFImageView gFImageView = photoViewHolder.mIvThumb;
            int i2 = this.mRowWidth;
            imageLoader.displayImage(activity, thumbPath, gFImageView, drawable, i2, i2);
        }
        photoViewHolder.mView.setAnimation(null);
        if (FileSelect.getCoreConfig().getAnimation() > 0) {
            photoViewHolder.mView.setAnimation(AnimationUtils.loadAnimation(this.mActivity, FileSelect.getCoreConfig().getAnimation()));
        }
        photoViewHolder.mIvCheck.setImageResource(FileSelect.getGalleryTheme().getIconCheck());
        if (FileSelect.getFunctionConfig().isMutiSelect()) {
            photoViewHolder.mIvCheck.setVisibility(0);
            if (this.mSelectList.get(photoInfo.getPhotoPath()) != null) {
                photoViewHolder.mIvCheck.setBackgroundColor(FileSelect.getGalleryTheme().getCheckSelectedColor());
            } else {
                photoViewHolder.mIvCheck.setBackgroundColor(FileSelect.getGalleryTheme().getCheckNornalColor());
            }
            photoViewHolder.mIvCheck.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.adapter.photoSelect.PhotoListAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    PhotoListAdapter.this.checkLisiner.photoCheck(photoViewHolder, i);
                }
            });
        } else {
            photoViewHolder.mIvCheck.setVisibility(8);
        }
        return photoViewHolder.mView;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class PhotoViewHolder {
        ImageView mIvCheck;
        GFImageView mIvThumb;
        ImageView mVideoFlag;
        View mView;

        PhotoViewHolder(View view) {
            this.mView = view;
            this.mIvThumb = (GFImageView) view.findViewById(R.id.iv_thumb);
            this.mIvCheck = (ImageView) view.findViewById(R.id.iv_check);
            this.mVideoFlag = (ImageView) view.findViewById(R.id.flag_paly_video);
        }

        public GFImageView getmIvThumb() {
            return this.mIvThumb;
        }

        public ImageView getmIvCheck() {
            return this.mIvCheck;
        }

        public ImageView getmVideoFlag() {
            return this.mVideoFlag;
        }
    }

    public void removeSelect(Map<String, PhotoInfo> map) {
        for (Map.Entry<String, PhotoInfo> entry : map.entrySet()) {
            this.mSelectList.remove(entry.getKey());
        }
    }

    public void addSelect(Map<String, PhotoInfo> map) {
        this.mSelectList.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }
}