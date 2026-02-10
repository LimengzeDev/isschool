package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.is.R;

public class TopTabAdpater extends RecyclerView.Adapter<TabViewHolder> {
    private Context context;
    private String[] datas;

    public TopTabAdpater(Context context) {
        this.context = context;
    }

    public void setDatas(String[] strArr) {
        this.datas = strArr;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TabViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new TabViewHolder(LayoutInflater.from(this.context).inflate(R.layout.layout_item_class_schedule_top, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(TabViewHolder tabViewHolder, int i) {
        if (i < 0 || i >= 7) {
            return;
        }
        tabViewHolder.mTabTv.setText(this.datas[i]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        String[] strArr = this.datas;
        if (strArr == null) {
            return 0;
        }
        return strArr.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class TabViewHolder extends RecyclerView.ViewHolder {
        TextView mTabTv;

        public TabViewHolder(View view) {
            super(view);
            this.mTabTv = (TextView) view.findViewById(R.id.tv_right_scroll);
        }
    }
}