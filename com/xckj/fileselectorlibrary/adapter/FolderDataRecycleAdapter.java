package com.xckj.fileselectorlibrary.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.activity.MediaStoreActivity;
import com.xckj.fileselectorlibrary.fragments.BaseFileSelectorFragment;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.util.List;

public class FolderDataRecycleAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<FileInfo> data;
    private boolean isPhoto;
    private BaseFileSelectorFragment.OnRecyclerItemClickListener listener;
    private Activity mContext;

    public FolderDataRecycleAdapter(Activity activity, List<FileInfo> list, boolean z, BaseFileSelectorFragment.OnRecyclerItemClickListener onRecyclerItemClickListener) {
        this.mContext = activity;
        this.data = list;
        this.isPhoto = z;
        this.listener = onRecyclerItemClickListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_folder_data_rv_item, viewGroup, false));
    }

    public void onBindViewHolder(ViewHolder viewHolder, final int i) {
        viewHolder.tv_content.setText(this.data.get(i).getFileName());
        viewHolder.tv_size.setText(FileSelectorUtil.FormetFileSize(this.data.get(i).getFileSize()));
        viewHolder.tv_time.setText(this.data.get(i).getTime());
        if (this.isPhoto) {
            Glide.with(this.mContext).load(this.data.get(i).getFilePath()).into(viewHolder.iv_cover);
        } else {
            Glide.with(this.mContext).load(Integer.valueOf(FileSelectorUtil.getFileTypeImageId(this.data.get(i).getFilePath()))).fitCenter().into(viewHolder.iv_cover);
        }
        if (FileSelectorUtil.maxSelectCount > 1) {
            viewHolder.selectView.setVisibility(0);
            viewHolder.selectView.setChecked(this.data.get(i).getIsSelect() == 1);
        } else {
            viewHolder.selectView.setVisibility(8);
        }
        viewHolder.rlMain.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.fileselectorlibrary.adapter.FolderDataRecycleAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FileSelectorUtil.maxSelectCount > 1) {
                    if (((FileInfo) FolderDataRecycleAdapter.this.data.get(i)).getIsSelect() == 1) {
                        ((FileInfo) FolderDataRecycleAdapter.this.data.get(i)).setIsSelect(0);
                        FileSelectorUtil.removeFileInfo((FileInfo) FolderDataRecycleAdapter.this.data.get(i));
                    } else if (FileSelectorUtil.getFileInfoCount() >= FileSelectorUtil.maxSelectCount) {
                        ToastUtil.showToast(FolderDataRecycleAdapter.this.mContext, R.string.select_max_tips);
                        return;
                    } else {
                        ((FileInfo) FolderDataRecycleAdapter.this.data.get(i)).setIsSelect(1);
                        FileSelectorUtil.addFileInfo((FileInfo) FolderDataRecycleAdapter.this.data.get(i));
                    }
                    FolderDataRecycleAdapter.this.notifyItemChanged(i);
                    if (FolderDataRecycleAdapter.this.mContext instanceof MediaStoreActivity) {
                        ((MediaStoreActivity) FolderDataRecycleAdapter.this.mContext).setSelectNum();
                        return;
                    }
                    return;
                }
                FolderDataRecycleAdapter.this.listener.onItemClick(i, FolderDataRecycleAdapter.this.data);
            }
        });
    }

    public int getItemCount() {
        return this.data.size();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_cover;
        RelativeLayout rlMain;
        CheckBox selectView;
        TextView tv_content;
        TextView tv_size;
        TextView tv_time;

        public ViewHolder(View view) {
            super(view);
            this.rlMain = (RelativeLayout) view.findViewById(R.id.rl_main);
            this.tv_content = (TextView) view.findViewById(R.id.tv_content);
            this.tv_size = (TextView) view.findViewById(R.id.tv_size);
            this.tv_time = (TextView) view.findViewById(R.id.tv_time);
            this.iv_cover = (ImageView) view.findViewById(R.id.iv_cover);
            this.selectView = (CheckBox) view.findViewById(R.id.check_file_cb);
        }
    }
}