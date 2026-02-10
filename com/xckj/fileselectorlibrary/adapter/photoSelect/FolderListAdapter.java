package com.xckj.fileselectorlibrary.adapter.photoSelect;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.PhotoFolderInfo;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.ui.GFImageView;
import java.util.List;

public class FolderListAdapter extends BaseAdapter {
    private Activity mActivity;
    private FunctionConfig mFunctionConfig;
    private LayoutInflater mInflater;
    private List<PhotoFolderInfo> mList;
    private PhotoFolderInfo mSelectFolder;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public FolderListAdapter(Activity activity, List<PhotoFolderInfo> list, FunctionConfig functionConfig) {
        this.mActivity = activity;
        this.mList = list;
        this.mInflater = LayoutInflater.from(activity);
        this.mFunctionConfig = functionConfig;
    }

    public void setSelectFolder(PhotoFolderInfo photoFolderInfo) {
        this.mSelectFolder = photoFolderInfo;
    }

    public PhotoFolderInfo getSelectFolder() {
        return this.mSelectFolder;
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
    public View getView(int i, View view, ViewGroup viewGroup) {
        FolderViewHolder folderViewHolder;
        if (view == null) {
            folderViewHolder = new FolderViewHolder(this.mInflater.inflate(R.layout.adapter_image_select_list_item, viewGroup, false));
            folderViewHolder.mView.setTag(folderViewHolder);
        } else {
            folderViewHolder = (FolderViewHolder) view.getTag();
        }
        PhotoFolderInfo photoFolderInfo = this.mList.get(i);
        PhotoInfo coverPhoto = photoFolderInfo.getCoverPhoto();
        String thumbPath = coverPhoto != null ? coverPhoto.getThumbPath() : "";
        folderViewHolder.mIvCover.setImageResource(R.drawable.ic_file_default_photo);
        Drawable drawable = this.mActivity.getResources().getDrawable(R.drawable.ic_file_default_photo);
        if (IsStringUtil.isEmpty(thumbPath)) {
            FileSelect.getCoreConfig().getImageLoader().displayImage(this.mActivity, getVideoThumb2(thumbPath), folderViewHolder.mIvCover, drawable, 200, 200);
        } else {
            FileSelect.getCoreConfig().getImageLoader().displayImage(this.mActivity, thumbPath, folderViewHolder.mIvCover, drawable, 200, 200);
        }
        if (coverPhoto != null && "video".equals(coverPhoto.getTypeFlag())) {
            folderViewHolder.mVideoFlag.setVisibility(0);
        } else {
            folderViewHolder.mVideoFlag.setVisibility(8);
        }
        folderViewHolder.mTvFolderName.setText(photoFolderInfo.getFolderName());
        folderViewHolder.mTvPhotoCount.setText(this.mActivity.getString(R.string.folder_photo_size, new Object[]{Integer.valueOf(photoFolderInfo.getPhotoList() != null ? photoFolderInfo.getPhotoList().size() : 0)}));
        if (FileSelect.getCoreConfig().getAnimation() > 0) {
            folderViewHolder.mView.startAnimation(AnimationUtils.loadAnimation(this.mActivity, FileSelect.getCoreConfig().getAnimation()));
        }
        folderViewHolder.mIvFolderCheck.setImageResource(FileSelect.getGalleryTheme().getIconCheck());
        PhotoFolderInfo photoFolderInfo2 = this.mSelectFolder;
        if (photoFolderInfo2 == photoFolderInfo || (photoFolderInfo2 == null && i == 0)) {
            folderViewHolder.mIvFolderCheck.setVisibility(0);
            folderViewHolder.mIvFolderCheck.setColorFilter(FileSelect.getGalleryTheme().getCheckSelectedColor());
        } else {
            folderViewHolder.mIvFolderCheck.setVisibility(8);
        }
        return folderViewHolder.mView;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FolderViewHolder {
        GFImageView mIvCover;
        ImageView mIvFolderCheck;
        TextView mTvFolderName;
        TextView mTvPhotoCount;
        ImageView mVideoFlag;
        View mView;

        FolderViewHolder(View view) {
            this.mView = view;
            this.mIvCover = (GFImageView) view.findViewById(R.id.iv_cover);
            this.mTvFolderName = (TextView) view.findViewById(R.id.tv_folder_name);
            this.mTvPhotoCount = (TextView) view.findViewById(R.id.tv_photo_count);
            this.mIvFolderCheck = (ImageView) view.findViewById(R.id.iv_folder_check);
            this.mVideoFlag = (ImageView) view.findViewById(R.id.flag_paly_video);
        }
    }

    private Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }
}