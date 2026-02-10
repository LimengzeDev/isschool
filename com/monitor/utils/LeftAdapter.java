package com.monitor.utils;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.monitorlib.R;
import com.monitor.entity.MonitorGroupJsonBean;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;

public class LeftAdapter extends BaseAdapter {
    private ArrayList<MonitorGroupJsonBean.MonitorGroup> groupList;
    private LayoutInflater layoutInflater;
    private int mSelect = -1;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public LeftAdapter(Context context, ArrayList<MonitorGroupJsonBean.MonitorGroup> arrayList) {
        this.groupList = arrayList;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.groupList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.groupList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.layoutInflater.inflate(R.layout.monitor_list_item_left, viewGroup, false);
            viewHolder.itemImage = (ImageView) view2.findViewById(R.id.item_image);
            viewHolder.nameText = (TextView) view2.findViewById(R.id.item_text);
            viewHolder.selectImage = (ImageView) view2.findViewById(R.id.select_view);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.nameText.setText(this.groupList.get(i).getDirName());
        if (this.mSelect == i) {
            view2.setBackgroundColor(-1);
            viewHolder.itemImage.setImageResource(R.drawable.jkicon1_l);
            viewHolder.nameText.setTextColor(Color.rgb(52, 152, 219));
            viewHolder.selectImage.setBackgroundColor(Color.rgb(52, 152, 219));
        } else {
            view2.setBackgroundColor(Color.rgb((int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION));
            viewHolder.itemImage.setImageResource(R.drawable.jkicon1_h);
            viewHolder.nameText.setTextColor(WebView.NIGHT_MODE_COLOR);
            viewHolder.selectImage.setBackgroundColor(Color.rgb((int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION));
        }
        return view2;
    }

    public void changeSelected(int i) {
        if (i != this.mSelect) {
            this.mSelect = i;
            notifyDataSetChanged();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class ViewHolder {
        ImageView itemImage;
        TextView nameText;
        ImageView selectImage;

        private ViewHolder() {
        }
    }
}