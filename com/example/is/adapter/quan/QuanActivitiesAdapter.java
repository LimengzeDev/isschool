package com.example.is.adapter.quan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.example.is.R;
import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import java.util.ArrayList;

public class QuanActivitiesAdapter extends BaseAdapter {
    private Context context;
    private LayoutInflater inflater;
    private ArrayList<QuanActivitiesJsonBean.QuanActivityBean> list;
    private String schoolID;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public QuanActivitiesAdapter(Context context, ArrayList<QuanActivitiesJsonBean.QuanActivityBean> arrayList, String str) {
        this.context = context;
        this.list = arrayList;
        this.schoolID = str;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        QuanActivitiesJsonBean.QuanActivityBean quanActivityBean = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.item_quan_activity, viewGroup, false);
            viewHolder.actiovityContent = (TextView) view2.findViewById(R.id.text_content);
            viewHolder.activityIcon = (ImageView) view2.findViewById(R.id.iv_activity_icon);
            viewHolder.activityTime = (TextView) view2.findViewById(R.id.text_time);
            viewHolder.activityTitle = (TextView) view2.findViewById(R.id.text_title);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.actiovityContent.setText(quanActivityBean.getActivity_remarks());
        viewHolder.activityTitle.setText(quanActivityBean.getActivity_title());
        Glide.with(this.context).load(Integer.valueOf((quanActivityBean.getActivity_slid() == null || !this.schoolID.equals(quanActivityBean.getActivity_slid())) ? R.drawable.quan_all_activity : R.drawable.quan_school_activity)).asBitmap().placeholder((int) R.drawable.quan_all_activity).error((int) R.drawable.quan_all_activity).centerCrop().thumbnail(0.5f).into(viewHolder.activityIcon);
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        TextView actiovityContent;
        ImageView activityIcon;
        TextView activityTime;
        TextView activityTitle;

        ViewHolder() {
        }
    }
}