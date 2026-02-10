package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.xckj.base.Utils.ui.UIUtils;
import java.util.List;

public class ContactSchoolAdapter extends ArrayAdapter<PhoneSchoolJsonBean> {
    private List<PhoneSchoolJsonBean> mList;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ContactSchoolAdapter(Context context, int i, List<PhoneSchoolJsonBean> list) {
        super(context, i, list);
        this.mList = list;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.mList.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public PhoneSchoolJsonBean getItem(int i) {
        if (i < this.mList.size()) {
            return this.mList.get(i);
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_school_group, viewGroup, false);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.distritName = (TextView) view.findViewById(R.id.comment_text);
            view.setTag(viewHolder);
        }
        PhoneSchoolJsonBean item = getItem(i);
        if (item != null) {
            viewHolder.distritName.setText(item.getSchoolName());
        }
        viewHolder.distritName.setTextSize(16.0f);
        viewHolder.distritName.setTextColor(UIUtils.getColor(getContext(), (int) R.color.text_input_color));
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        TextView distritName;

        private ViewHolder() {
        }
    }
}