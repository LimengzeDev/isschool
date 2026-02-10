package com.monitor.utils;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.monitorlib.R;
import com.monitor.entity.MonitorItemJsonBean;
import java.util.ArrayList;

public class RightAdapter extends BaseAdapter {
    private LayoutInflater layoutInflater;
    private int mSelect = -1;
    private ArrayList<MonitorItemJsonBean.MonitorItem> monitorList;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public RightAdapter(Context context, ArrayList<MonitorItemJsonBean.MonitorItem> arrayList) {
        this.monitorList = arrayList;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.monitorList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.monitorList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            ViewHolder viewHolder2 = new ViewHolder();
            View inflate = this.layoutInflater.inflate(R.layout.monitor_list_item_right, viewGroup, false);
            viewHolder2.nameText = (TextView) inflate.findViewById(R.id.text1);
            inflate.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view = inflate;
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.mSelect == i) {
            view.setBackgroundColor(Color.rgb(217, 217, 217));
        } else {
            view.setBackgroundColor(-1);
        }
        viewHolder.nameText.setText(this.monitorList.get(i).getMonitorName());
        return view;
    }

    public void changeSelected(int i) {
        if (i != this.mSelect) {
            this.mSelect = i;
            notifyDataSetChanged();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class ViewHolder {
        TextView nameText;

        private ViewHolder() {
        }
    }
}