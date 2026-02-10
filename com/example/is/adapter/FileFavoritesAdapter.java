package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.example.is.R;
import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.xckj.fileselectorlibrary.fragments.BaseFileSelectorFragment;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.util.List;

public class FileFavoritesAdapter extends BaseAdapter {
    private List<GeiFileFavoritesJsonBean.FileJsonBean> data;
    private BaseFileSelectorFragment.OnRecyclerItemClickListener listener;
    private Context mContext;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class ViewHolder {
        ImageView iv_cover;
        RelativeLayout rlMain;
        TextView tv_content;
        TextView tv_size;
        TextView tv_time;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public FileFavoritesAdapter(Context context, List<GeiFileFavoritesJsonBean.FileJsonBean> list, BaseFileSelectorFragment.OnRecyclerItemClickListener onRecyclerItemClickListener) {
        this.mContext = context;
        this.data = list;
        this.listener = onRecyclerItemClickListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.data.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        GeiFileFavoritesJsonBean.FileJsonBean fileJsonBean = this.data.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.adapter_file_favorites_item, viewGroup, false);
            viewHolder.rlMain = (RelativeLayout) view2.findViewById(R.id.rl_main);
            viewHolder.tv_content = (TextView) view2.findViewById(R.id.tv_content);
            viewHolder.tv_size = (TextView) view2.findViewById(R.id.tv_size);
            viewHolder.tv_time = (TextView) view2.findViewById(R.id.tv_time);
            viewHolder.iv_cover = (ImageView) view2.findViewById(R.id.iv_cover);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tv_content.setText(fileJsonBean.getFileName());
        viewHolder.tv_size.setText(FileSelectorUtil.FormetFileSize(fileJsonBean.getFileSize()));
        viewHolder.tv_time.setText(fileJsonBean.getTime());
        Glide.with(this.mContext).load(Integer.valueOf(FileSelectorUtil.getFileTypeImageId(fileJsonBean.getFilePath()))).fitCenter().into(viewHolder.iv_cover);
        return view2;
    }
}