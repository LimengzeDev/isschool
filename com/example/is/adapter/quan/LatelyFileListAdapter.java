package com.example.is.adapter.quan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.is.R;
import com.xckj.fileselectorlibrary.model.FileInfo;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import java.util.ArrayList;

public class LatelyFileListAdapter extends BaseAdapter {
    private ArrayList<FileInfo> list;
    private Context mContext;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public LatelyFileListAdapter(ArrayList<FileInfo> arrayList, Context context) {
        this.list = arrayList;
        this.mContext = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public FileInfo getItem(int i) {
        if (i < this.list.size()) {
            return this.list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.lately_file_item, viewGroup, false);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.iconView = (ImageView) view.findViewById(R.id.file_icon);
            viewHolder.fileNameView = (TextView) view.findViewById(R.id.txt_file_name);
            viewHolder.fileTimeView = (TextView) view.findViewById(R.id.txt_file_time);
            view.setTag(viewHolder);
        }
        viewHolder.fileNameView.setText(this.list.get(i).getFileName());
        viewHolder.fileTimeView.setText(this.list.get(i).getTime());
        viewHolder.iconView.setImageResource(FileSelectorUtil.getFileTypeImageId(this.list.get(i).getFileName()));
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        TextView fileNameView;
        TextView fileTimeView;
        ImageView iconView;

        private ViewHolder() {
        }
    }
}