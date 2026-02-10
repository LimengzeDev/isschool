package com.xckj.base.Utils.tree;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.xckj.base.bean.tree.BaseTreeModel;
import java.util.List;

public abstract class BaseTreeAdapter<T extends RecyclerView.ViewHolder, E extends BaseTreeModel> extends RecyclerView.Adapter<T> {
    protected List<E> list;
    protected Context mContext;
    private int oldCheck = -1;
    private OnBaseItemClickListener onBaseItemClickListener;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnBaseItemClickListener {
        void onItemClick(View view, int i);
    }

    public abstract void onBindHolder(T t, int i, E e);

    public BaseTreeAdapter(Context context, List<E> list) {
        this.list = list;
        this.mContext = context;
    }

    public final void onBindViewHolder(T t, int i) {
        ((RecyclerView.ViewHolder) t).itemView.setTag(Integer.valueOf(i));
        ((RecyclerView.ViewHolder) t).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.tree.BaseTreeAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BaseTreeAdapter.this.onBaseItemClickListener != null) {
                    BaseTreeAdapter.this.onBaseItemClickListener.onItemClick(view, ((Integer) view.getTag()).intValue());
                }
            }
        });
        onBindHolder(t, i, this.list.get(i));
    }

    public int getItemCount() {
        List<E> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    protected View getLayoutView(int i) {
        return LayoutInflater.from(this.mContext).inflate(i, (ViewGroup) null, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getLayoutView(int i, ViewGroup viewGroup) {
        return LayoutInflater.from(this.mContext).inflate(i, viewGroup, false);
    }

    public void setOnBaseItemClickListener(OnBaseItemClickListener onBaseItemClickListener) {
        this.onBaseItemClickListener = onBaseItemClickListener;
    }

    public <W extends BaseTreeModel> void setOpenOrClose(List<W> list, int i) {
        W w = list.get(i);
        if (w.isOpen()) {
            w.setOpen(false);
            removeChild(w.getId(), list, 0);
            return;
        }
        w.setOpen(true);
        List<E> subset = w.getSubset();
        int size = subset.size();
        int leave = w.getLeave() + 1;
        for (int i2 = 0; i2 < size; i2++) {
            subset.get(i2).setLeave(leave);
        }
        list.addAll(i + 1, subset);
    }

    private <W extends BaseTreeModel> void removeChild(String str, List<W> list, int i) {
        while (i < list.size()) {
            W w = list.get(i);
            if (str.equals(w.getParentId())) {
                list.remove(i);
                i--;
                if (w.getSubset() != null && w.getSubset().size() > 0 && w.isOpen()) {
                    w.setOpen(false);
                    removeChild(w.getId(), list, i);
                }
            }
            i++;
        }
    }
}