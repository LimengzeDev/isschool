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
import com.example.is.bean.jsonbean.DesktopSecondJsonBean;
import com.example.is.utils.ui.glide.GlideCircleTransform;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.ArrayList;
import java.util.HashMap;

public class DesktopSecondAdapter extends BaseAdapter {
    private static ArrayList<DesktopSecondJsonBean> items = new ArrayList<>();
    private Context context;
    private LayoutInflater inflater;
    private HashMap<String, CharSequence> mSmilyContentCache = new HashMap<>();

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DesktopSecondAdapter(ArrayList<DesktopSecondJsonBean> arrayList, Context context) {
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
        DesktopSecondJsonBean desktopSecondJsonBean = items.get(i);
        if (view == null) {
            view = this.inflater.inflate(R.layout.desktop_adapter_second_grid, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.textTitle = (TextView) view.findViewById(R.id.text_title);
            viewHolder.textMessage = (TextView) view.findViewById(R.id.text_message);
            viewHolder.imageView = (ImageView) view.findViewById(R.id.image_icon);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (desktopSecondJsonBean != null && !IsStringUtil.isEmpty(desktopSecondJsonBean.getMname())) {
            if (desktopSecondJsonBean.getMname() == null) {
                desktopSecondJsonBean.setMname("");
            }
            if (desktopSecondJsonBean.getMessage() == null) {
                desktopSecondJsonBean.setMessage("");
            }
            if (desktopSecondJsonBean.getImage() == null) {
                desktopSecondJsonBean.setImage("");
            }
            viewHolder.textTitle.setText(desktopSecondJsonBean.getMname());
            viewHolder.textMessage.setText(desktopSecondJsonBean.getMessage());
            Glide.with(this.context).load(desktopSecondJsonBean.getImage()).placeholder((int) R.drawable.shouye_load_fail).error((int) R.drawable.shouye_load_fail).centerCrop().transform(new GlideCircleTransform(this.context)).into(viewHolder.imageView);
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView imageView;
        TextView textMessage;
        TextView textTitle;

        ViewHolder() {
        }
    }
}