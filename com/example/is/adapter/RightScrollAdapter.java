package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.is.R;
import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.Iterator;
import java.util.List;

public class RightScrollAdapter extends RecyclerView.Adapter<ScrollViewHolder> {
    private Context context;
    private List<ClassScheduleJsonBean.ResultLessonListBean> rightDatas;

    public RightScrollAdapter(Context context) {
        this.context = context;
    }

    public void setDatas(List<ClassScheduleJsonBean.ResultLessonListBean> list) {
        this.rightDatas = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ScrollViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ScrollViewHolder(LayoutInflater.from(this.context).inflate(R.layout.layout_item_class_schedule_scroll, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ScrollViewHolder scrollViewHolder, int i) {
        ClassScheduleJsonBean.ResultLessonListBean resultLessonListBean;
        Iterator<ClassScheduleJsonBean.ResultLessonListBean> it = this.rightDatas.iterator();
        while (true) {
            if (!it.hasNext()) {
                resultLessonListBean = null;
                break;
            }
            resultLessonListBean = it.next();
            if (i + 1 == Integer.parseInt(resultLessonListBean.getX())) {
                break;
            }
        }
        if (resultLessonListBean == null) {
            return;
        }
        setClassInfo(scrollViewHolder, resultLessonListBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ClassScheduleJsonBean.ResultLessonListBean> list = this.rightDatas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private void setClassInfo(ScrollViewHolder scrollViewHolder, ClassScheduleJsonBean.ResultLessonListBean resultLessonListBean) {
        scrollViewHolder.mTvSubName.setVisibility(IsStringUtil.isEmpty(resultLessonListBean.getSubname()) ? 8 : 0);
        scrollViewHolder.mTvTeacherName.setVisibility(IsStringUtil.isEmpty(resultLessonListBean.getTename()) ? 8 : 0);
        scrollViewHolder.mTvSubName.setText(resultLessonListBean.getSubname());
        if (!IsStringUtil.isEmpty(resultLessonListBean.getTename())) {
            TextView textView = scrollViewHolder.mTvTeacherName;
            textView.setText("(" + resultLessonListBean.getTename() + ")");
            return;
        }
        scrollViewHolder.mTvTeacherName.setText("");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ScrollViewHolder extends RecyclerView.ViewHolder {
        TextView mTvSubName;
        TextView mTvTeacherName;

        public ScrollViewHolder(View view) {
            super(view);
            this.mTvSubName = (TextView) view.findViewById(R.id.subname_tv1);
            this.mTvTeacherName = (TextView) view.findViewById(R.id.teaname_tv1);
        }
    }
}