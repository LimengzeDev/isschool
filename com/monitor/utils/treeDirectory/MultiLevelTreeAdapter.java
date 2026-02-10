package com.monitor.utils.treeDirectory;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.monitorlib.R;
import com.xckj.base.Utils.tree.BaseTreeAdapter;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import java.util.List;

public class MultiLevelTreeAdapter extends BaseTreeAdapter<VH, MultiChildrenBean> {
    private final float fixLeft;
    private boolean isCollapsed;
    private Context mContext;
    private OnItemClickListener onItemClickListener;
    private int selectPosition;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnItemClickListener {
        void onCheckClick(View view, int i, MultiChildrenBean multiChildrenBean);

        void onOpenChildClick(View view, int i, int i2, MultiChildrenBean multiChildrenBean);
    }

    public MultiLevelTreeAdapter(Context context, List<MultiChildrenBean> list) {
        super(context, list);
        this.selectPosition = -1;
        this.fixLeft = 50.0f;
        this.isCollapsed = true;
        this.mContext = context;
    }

    public void setSelectPosition(int i) {
        this.selectPosition = i;
        notifyDataSetChanged();
    }

    @Override // com.xckj.base.Utils.tree.BaseTreeAdapter
    public void onBindHolder(VH vh, final int i, final MultiChildrenBean multiChildrenBean) {
        if (multiChildrenBean.getHasSubset() != null && "1".equals(multiChildrenBean.getHasSubset())) {
            vh.iftvNext.setVisibility(0);
            TextView textView = vh.tvName;
            textView.setText(this.mContext.getString(R.string.icon_font_monitor_location) + "  " + multiChildrenBean.getName());
        } else {
            vh.iftvNext.setVisibility(4);
            TextView textView2 = vh.tvName;
            textView2.setText(this.mContext.getString(R.string.icon_font_monitor_item) + "  " + multiChildrenBean.getName());
        }
        if (multiChildrenBean.isOpen()) {
            vh.iftvNext.setRotation(90.0f);
        } else {
            vh.iftvNext.setRotation(0.0f);
        }
        int leave = (int) ((multiChildrenBean.getLeave() + 1) * 50.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) vh.ivCheck.getLayoutParams();
        layoutParams.leftMargin = leave;
        vh.ivCheck.setLayoutParams(layoutParams);
        vh.ivCheck.setTag(Integer.valueOf(i));
        vh.ivCheck.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.utils.treeDirectory.MultiLevelTreeAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MultiLevelTreeAdapter.this.onItemClickListener != null) {
                    MultiLevelTreeAdapter.this.onItemClickListener.onCheckClick(view, ((Integer) view.getTag()).intValue(), multiChildrenBean);
                }
            }
        });
        if (i == this.selectPosition) {
            vh.itemView.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.multi_select_background_color));
            vh.tvName.setTextColor(ContextCompat.getColor(this.mContext, R.color.multi_select_text_color));
            vh.iftvNext.setTextColor(ContextCompat.getColor(this.mContext, R.color.multi_select_text_color));
        } else {
            vh.itemView.setBackgroundColor(ContextCompat.getColor(this.mContext, 17170443));
            vh.tvName.setTextColor(ContextCompat.getColor(this.mContext, R.color.monitor_title_text));
            vh.iftvNext.setTextColor(ContextCompat.getColor(this.mContext, R.color.monitor_title_text));
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) vh.tvName.getLayoutParams();
        layoutParams2.leftMargin = leave;
        vh.tvName.setLayoutParams(layoutParams2);
        vh.tvName.setTag(Integer.valueOf(i));
        vh.itemView.setTag(Integer.valueOf(i));
        vh.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.monitor.utils.treeDirectory.MultiLevelTreeAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MultiLevelTreeAdapter.this.onItemClickListener != null) {
                    MultiLevelTreeAdapter.this.selectPosition = i;
                    MultiLevelTreeAdapter.this.onItemClickListener.onOpenChildClick(view, ((Integer) view.getTag()).intValue(), 0, multiChildrenBean);
                }
            }
        });
    }

    public VH onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new VH(getLayoutView(R.layout.item_multi_level_tree, viewGroup));
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class VH extends RecyclerView.ViewHolder {
        IconFontTextView iftvNext;
        ImageView ivCheck;
        TextView tvName;

        public VH(View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(R.id.tvName);
            this.ivCheck = (ImageView) view.findViewById(R.id.ivCheck);
            this.iftvNext = (IconFontTextView) view.findViewById(R.id.iftvNext);
        }
    }
}