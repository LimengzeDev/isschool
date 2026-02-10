package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.is.R;
import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.example.is.utils.ui.CustomHorizontalScrollView;
import java.util.ArrayList;
import java.util.List;

public class ContentAdapter extends RecyclerView.Adapter<ItemViewHolder> {
    private Context context;
    private ClassScheduleJsonBean data;
    private List<ItemViewHolder> mViewHolderList = new ArrayList();
    public int offestX = 0;
    private OnContentScrollListener onContentScrollListener;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface OnContentScrollListener {
        void onScroll(MotionEvent motionEvent);
    }

    public void setOnContentScrollListener(OnContentScrollListener onContentScrollListener) {
        this.onContentScrollListener = onContentScrollListener;
    }

    public ContentAdapter(Context context) {
        this.context = context;
    }

    public void setDatas(ClassScheduleJsonBean classScheduleJsonBean) {
        this.data = classScheduleJsonBean;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ItemViewHolder(LayoutInflater.from(this.context).inflate(R.layout.layout_item_class_schedule_content, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final ItemViewHolder itemViewHolder, int i) {
        TextView textView = itemViewHolder.tvLeftTitle;
        StringBuilder sb = new StringBuilder();
        sb.append("第");
        int i2 = i + 1;
        sb.append(i2);
        sb.append("节");
        textView.setText(sb.toString());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        itemViewHolder.rvItemRight.setLayoutManager(linearLayoutManager);
        itemViewHolder.rvItemRight.setHasFixedSize(true);
        RightScrollAdapter rightScrollAdapter = new RightScrollAdapter(this.context);
        List<ClassScheduleJsonBean.ResultLessonListBean> resultLessonList = this.data.getResultLessonList();
        ArrayList arrayList = new ArrayList();
        for (ClassScheduleJsonBean.ResultLessonListBean resultLessonListBean : resultLessonList) {
            if (i2 == Integer.parseInt(resultLessonListBean.getY())) {
                arrayList.add(resultLessonListBean);
            }
        }
        rightScrollAdapter.setDatas(arrayList);
        itemViewHolder.rvItemRight.setAdapter(rightScrollAdapter);
        if (!this.mViewHolderList.contains(itemViewHolder)) {
            this.mViewHolderList.add(itemViewHolder);
        }
        itemViewHolder.horItemScrollview.setEventListener(new CustomHorizontalScrollView.EventListener() { // from class: com.example.is.adapter.ContentAdapter.1
            @Override // com.example.is.utils.ui.CustomHorizontalScrollView.EventListener
            public void onEvent(MotionEvent motionEvent) {
                if (ContentAdapter.this.onContentScrollListener != null) {
                    ContentAdapter.this.onContentScrollListener.onScroll(motionEvent);
                }
            }
        });
        itemViewHolder.horItemScrollview.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.adapter.ContentAdapter.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (itemViewHolder.isLayoutFinish()) {
                    return;
                }
                itemViewHolder.horItemScrollview.scrollTo(ContentAdapter.this.offestX, 0);
                itemViewHolder.setLayoutFinish(true);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ClassScheduleJsonBean classScheduleJsonBean = this.data;
        if (classScheduleJsonBean == null || classScheduleJsonBean.getLessonTimes() == null) {
            return 0;
        }
        return this.data.getLessonTimes().length;
    }

    public List<ItemViewHolder> getViewHolderCacheList() {
        return this.mViewHolderList;
    }

    public int getOffestX() {
        return this.offestX;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ItemViewHolder extends RecyclerView.ViewHolder {
        CustomHorizontalScrollView horItemScrollview;
        private boolean isLayoutFinish;
        RecyclerView rvItemRight;
        TextView tvLeftTitle;

        public boolean isLayoutFinish() {
            return this.isLayoutFinish;
        }

        public void setLayoutFinish(boolean z) {
            this.isLayoutFinish = z;
        }

        public ItemViewHolder(View view) {
            super(view);
            initViews(view);
        }

        private void initViews(View view) {
            this.tvLeftTitle = (TextView) view.findViewById(R.id.tv_left_title);
            this.rvItemRight = (RecyclerView) view.findViewById(R.id.rv_item_right);
            this.horItemScrollview = (CustomHorizontalScrollView) view.findViewById(R.id.hor_item_scrollview);
        }

        public TextView getTvLeftTitle() {
            return this.tvLeftTitle;
        }

        public RecyclerView getRvItemRight() {
            return this.rvItemRight;
        }

        public CustomHorizontalScrollView getHorItemScrollview() {
            return this.horItemScrollview;
        }
    }
}