package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.is.R;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.bean.dbbean.DBDistrict;
import java.util.List;

public class DistrictAdapter extends ArrayAdapter<DBDistrict> {
    private List<DBDistrict> dbDistrictList;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DistrictAdapter(Context context, int i, List<DBDistrict> list) {
        super(context, i, list);
        this.dbDistrictList = list;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.dbDistrictList.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public DBDistrict getItem(int i) {
        if (i < this.dbDistrictList.size()) {
            return this.dbDistrictList.get(i);
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(17367048, viewGroup, false);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.distritName = (TextView) view.findViewById(16908308);
            view.setTag(viewHolder);
        }
        DBDistrict item = getItem(i);
        if (item != null) {
            viewHolder.distritName.setText(item.getDt_name());
        }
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