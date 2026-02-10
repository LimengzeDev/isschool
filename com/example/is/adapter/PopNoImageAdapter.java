package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.example.is.R;
import com.xckj.base.Utils.ui.customView.ImageTextViewUtil;
import java.util.ArrayList;
import java.util.Map;

public class PopNoImageAdapter extends BaseAdapter {
    private LayoutInflater mInflater;
    private ArrayList<Map<String, Object>> oList;
    private int selectItem = -1;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public PopNoImageAdapter(ArrayList<Map<String, Object>> arrayList, Context context) {
        this.oList = arrayList;
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.oList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.oList.get(i).get("strList");
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(R.layout.list_activity_noimg, (ViewGroup) null);
            viewHolder.textView = view2.findViewById(2131362015);
            viewHolder.image = (ImageView) view2.findViewById(2131362281);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.selectItem == i) {
            viewHolder.textView.setBackgroundResource((int) R.drawable.shape_quanzi_area_select);
        } else {
            viewHolder.textView.setBackgroundColor(0);
        }
        viewHolder.textView.setText((String) this.oList.get(i).get("strList"));
        return view2;
    }

    public void setSelect(int i) {
        this.selectItem = i;
        notifyDataSetChanged();
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        ImageView image;
        ImageTextViewUtil textView;

        private ViewHolder() {
        }
    }
}