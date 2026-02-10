package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import java.util.List;

public class HomeSchoolRouteListAdapter extends BaseAdapter {
    private Context context;
    private LayoutInflater inflater;
    private List<HomeSchoolRouteDataItem> list;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public HomeSchoolRouteListAdapter(List<HomeSchoolRouteDataItem> list, Context context) {
        this.list = list;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public HomeSchoolRouteDataItem getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            ViewHolder viewHolder2 = new ViewHolder();
            View inflate = this.inflater.inflate(R.layout.kaoqin_group_list_item_layout_dir, (ViewGroup) null);
            viewHolder2.imageView = (ImageView) inflate.findViewById(2131362281);
            viewHolder2.textView = (TextView) inflate.findViewById(R.id.groupname);
            inflate.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view = inflate;
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        HomeSchoolRouteDataItem homeSchoolRouteDataItem = this.list.get(i);
        if (homeSchoolRouteDataItem == null) {
            return view;
        }
        if ("1".equals(homeSchoolRouteDataItem.getAreaStatus())) {
            viewHolder.imageView.setImageResource(R.drawable.location_polygon_icon);
        } else {
            viewHolder.imageView.setImageResource(R.drawable.location_icon);
        }
        viewHolder.textView.setText(homeSchoolRouteDataItem.getAreaName());
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        ImageView imageView;
        TextView textView;

        private ViewHolder() {
        }
    }
}