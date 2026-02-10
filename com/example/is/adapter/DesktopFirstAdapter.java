package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.example.is.R;
import com.example.is.bean.jsonbean.DesktopFirstJsonBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class DesktopFirstAdapter extends BaseAdapter {
    private static ArrayList<DesktopFirstJsonBean> items = new ArrayList<>();
    private Context context;
    private LayoutInflater inflater;
    private HashMap<String, CharSequence> mSmilyContentCache = new HashMap<>();

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DesktopFirstAdapter(ArrayList<DesktopFirstJsonBean> arrayList, Context context) {
        items = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return items.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        DesktopFirstJsonBean desktopFirstJsonBean = items.get(i);
        if (view == null) {
            view = this.inflater.inflate(R.layout.desktop_adapter_first_grid, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.textView = (TextView) view.findViewById(R.id.text_name);
            viewHolder.imageView = (ImageView) view.findViewById(R.id.image_icon);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (desktopFirstJsonBean == null) {
            return view;
        }
        if (desktopFirstJsonBean.getMname() == null) {
            desktopFirstJsonBean.setMname("");
        }
        if (desktopFirstJsonBean.getImage() == null) {
            desktopFirstJsonBean.setImage("");
        }
        viewHolder.textView.setText(desktopFirstJsonBean.getMname());
        Objects.requireNonNull(desktopFirstJsonBean);
        if ("selfModule.view".equals(desktopFirstJsonBean.getViewname())) {
            Glide.with(this.context).load(Integer.valueOf((int) R.drawable.home_custom_edit)).placeholder((int) R.drawable.shouye_load_fail).error((int) R.drawable.shouye_load_fail).centerCrop().into(viewHolder.imageView);
        } else {
            Glide.with(this.context).load(desktopFirstJsonBean.getImage()).placeholder((int) R.drawable.shouye_load_fail).error((int) R.drawable.shouye_load_fail).centerCrop().into(viewHolder.imageView);
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView imageView;
        TextView textView;

        ViewHolder() {
        }
    }
}