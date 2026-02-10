package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.xckj.base.Utils.tool.IsStringUtil;

public class ClassScheduleAdapter extends BaseAdapter {
    private Context context;
    private ClassScheduleJsonBean data;
    private LayoutInflater mInflater;

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ClassScheduleAdapter(Context context, ClassScheduleJsonBean classScheduleJsonBean) {
        this.context = context;
        this.data = classScheduleJsonBean;
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ClassScheduleJsonBean classScheduleJsonBean = this.data;
        if (classScheduleJsonBean == null || classScheduleJsonBean.getLessonTimes() == null) {
            return 0;
        }
        return this.data.getLessonTimes().length;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(R.layout.item_class_schedule_landscape, viewGroup, false);
            viewHolder.itemLayout = (LinearLayout) view2.findViewById(R.id.item_layout);
            viewHolder.sectionTv = (TextView) view2.findViewById(R.id.section_tv);
            viewHolder.sectionTimeTv = (TextView) view2.findViewById(R.id.section_time_tv);
            viewHolder.subNameTv1 = (TextView) view2.findViewById(R.id.subname_tv1);
            viewHolder.teaNameTv1 = (TextView) view2.findViewById(R.id.teaname_tv1);
            viewHolder.subNameTv2 = (TextView) view2.findViewById(R.id.subname_tv2);
            viewHolder.teaNameTv2 = (TextView) view2.findViewById(R.id.teaname_tv2);
            viewHolder.subNameTv3 = (TextView) view2.findViewById(R.id.subname_tv3);
            viewHolder.teaNameTv3 = (TextView) view2.findViewById(R.id.teaname_tv3);
            viewHolder.subNameTv4 = (TextView) view2.findViewById(R.id.subname_tv4);
            viewHolder.teaNameTv4 = (TextView) view2.findViewById(R.id.teaname_tv4);
            viewHolder.subNameTv5 = (TextView) view2.findViewById(R.id.subname_tv5);
            viewHolder.teaNameTv5 = (TextView) view2.findViewById(R.id.teaname_tv5);
            viewHolder.subNameTv6 = (TextView) view2.findViewById(R.id.subname_tv6);
            viewHolder.teaNameTv6 = (TextView) view2.findViewById(R.id.teaname_tv6);
            viewHolder.subNameTv7 = (TextView) view2.findViewById(R.id.subname_tv7);
            viewHolder.teaNameTv7 = (TextView) view2.findViewById(R.id.teaname_tv7);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (i % 2 == 0) {
            viewHolder.itemLayout.setBackgroundColor(this.context.getResources().getColor(2131100165));
        } else {
            viewHolder.itemLayout.setBackgroundColor(this.context.getResources().getColor(R.color.class_schedule_dark));
        }
        TextView textView = viewHolder.sectionTv;
        StringBuilder sb = new StringBuilder();
        sb.append("第");
        int i2 = i + 1;
        sb.append(i2);
        sb.append("节");
        textView.setText(sb.toString());
        viewHolder.sectionTimeTv.setText(this.data.getLessonTimes()[i]);
        viewHolder.sectionTimeTv.setVisibility(IsStringUtil.isEmpty(this.data.getLessonTimes()[i]) ? 8 : 0);
        setInfo(viewHolder, String.valueOf(i2));
        return view2;
    }

    private void setInfo(ViewHolder viewHolder, String str) {
        viewHolder.subNameTv1.setText("");
        viewHolder.teaNameTv1.setText("");
        viewHolder.subNameTv2.setText("");
        viewHolder.teaNameTv2.setText("");
        viewHolder.subNameTv3.setText("");
        viewHolder.teaNameTv3.setText("");
        viewHolder.subNameTv4.setText("");
        viewHolder.teaNameTv4.setText("");
        viewHolder.subNameTv5.setText("");
        viewHolder.teaNameTv5.setText("");
        viewHolder.subNameTv6.setText("");
        viewHolder.teaNameTv6.setText("");
        viewHolder.subNameTv7.setText("");
        viewHolder.teaNameTv7.setText("");
        if (this.data.getResultLessonList() == null) {
            return;
        }
        for (int i = 0; i < this.data.getResultLessonList().size(); i++) {
            if (str.equals(this.data.getResultLessonList().get(i).getY())) {
                String x = this.data.getResultLessonList().get(i).getX();
                x.hashCode();
                char c = 65535;
                switch (x.hashCode()) {
                    case 49:
                        if (x.equals("1")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 50:
                        if (x.equals("2")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 51:
                        if (x.equals(PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 52:
                        if (x.equals(PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION)) {
                            c = 3;
                            break;
                        }
                        break;
                    case 53:
                        if (x.equals("5")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 54:
                        if (x.equals("6")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 55:
                        if (x.equals("7")) {
                            c = 6;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        setClassInfo(viewHolder.subNameTv1, viewHolder.teaNameTv1, i);
                        continue;
                    case 1:
                        setClassInfo(viewHolder.subNameTv2, viewHolder.teaNameTv2, i);
                        continue;
                    case 2:
                        setClassInfo(viewHolder.subNameTv3, viewHolder.teaNameTv3, i);
                        continue;
                    case 3:
                        setClassInfo(viewHolder.subNameTv4, viewHolder.teaNameTv4, i);
                        continue;
                    case 4:
                        setClassInfo(viewHolder.subNameTv5, viewHolder.teaNameTv5, i);
                        continue;
                    case 5:
                        setClassInfo(viewHolder.subNameTv6, viewHolder.teaNameTv6, i);
                        continue;
                    case 6:
                        setClassInfo(viewHolder.subNameTv7, viewHolder.teaNameTv7, i);
                        continue;
                }
            }
        }
    }

    private void setClassInfo(TextView textView, TextView textView2, int i) {
        textView.setVisibility(IsStringUtil.isEmpty(this.data.getResultLessonList().get(i).getSubname()) ? 8 : 0);
        textView2.setVisibility(IsStringUtil.isEmpty(this.data.getResultLessonList().get(i).getTename()) ? 8 : 0);
        textView.setText(this.data.getResultLessonList().get(i).getSubname());
        if (!IsStringUtil.isEmpty(this.data.getResultLessonList().get(i).getTename())) {
            textView2.setText("(" + this.data.getResultLessonList().get(i).getTename() + ")");
            return;
        }
        textView2.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ViewHolder {
        LinearLayout itemLayout;
        TextView sectionTimeTv;
        TextView sectionTv;
        TextView subNameTv1;
        TextView subNameTv2;
        TextView subNameTv3;
        TextView subNameTv4;
        TextView subNameTv5;
        TextView subNameTv6;
        TextView subNameTv7;
        TextView teaNameTv1;
        TextView teaNameTv2;
        TextView teaNameTv3;
        TextView teaNameTv4;
        TextView teaNameTv5;
        TextView teaNameTv6;
        TextView teaNameTv7;

        private ViewHolder() {
        }
    }
}