package com.example.is.adapter;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.i;
import com.example.is.R;
import com.example.is.bean.utils.DebugUrlBean;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.httplibrary.KeyValue;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

public class DebugUrlAdapter extends BaseAdapter {
    private Context context;
    private LayoutInflater inflater;
    private List<DebugUrlBean> list;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public DebugUrlAdapter(List<DebugUrlBean> list, Context context) {
        this.list = list;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public DebugUrlBean getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        final ViewHolder viewHolder;
        DebugUrlBean debugUrlBean;
        try {
            if (view == null) {
                viewHolder = new ViewHolder();
                view = this.inflater.inflate(R.layout.list_item_debug_url, (ViewGroup) null);
                viewHolder.layout = (LinearLayout) view.findViewById(R.id.layout_url_item);
                viewHolder.headView = (TextView) view.findViewById(R.id.text_head);
                viewHolder.urlView = (TextView) view.findViewById(R.id.text_params);
                viewHolder.dateView = (TextView) view.findViewById(R.id.text_create_time);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            debugUrlBean = this.list.get(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (debugUrlBean == null) {
            return view;
        }
        if (debugUrlBean.getUrlType() == 1) {
            viewHolder.layout.setBackgroundColor(Color.parseColor("#1C1F21"));
        } else {
            viewHolder.layout.setBackgroundColor(Color.parseColor("#3C3F41"));
        }
        if (debugUrlBean.getHead() != null && debugUrlBean.getHead().size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : debugUrlBean.getHead().entrySet()) {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append(i.b);
            }
            viewHolder.headView.setText(sb.substring(0, sb.length() - 1));
        }
        if (IsStringUtil.isEmpty(viewHolder.headView.getText())) {
            viewHolder.headView.setVisibility(8);
        }
        viewHolder.headView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.adapter.DebugUrlAdapter.1
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                ((ClipboardManager) DebugUrlAdapter.this.context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, viewHolder.headView.getText().toString()));
                ToastUtil.showToast(DebugUrlAdapter.this.context, (int) R.string.copy_finish);
                return true;
            }
        });
        StringBuilder sb2 = new StringBuilder();
        if (!IsStringUtil.isEmpty(debugUrlBean.getUrl())) {
            sb2.append(debugUrlBean.getUrl());
            sb2.append("?");
        }
        if (debugUrlBean.getParams() != null && debugUrlBean.getParams().size() > 0) {
            for (Map.Entry<String, Object> entry2 : debugUrlBean.getParams().entrySet()) {
                sb2.append(entry2.getKey());
                sb2.append("=");
                sb2.append(entry2.getValue());
                sb2.append(a.b);
            }
            viewHolder.urlView.setText(sb2.substring(0, sb2.length() - 1));
        } else if (debugUrlBean.getParamsList() != null && debugUrlBean.getParamsList().size() > 0) {
            for (KeyValue keyValue : debugUrlBean.getParamsList()) {
                sb2.append(keyValue.getKey());
                sb2.append("=");
                sb2.append(keyValue.getValue());
                sb2.append(a.b);
            }
            viewHolder.urlView.setText(sb2.substring(0, sb2.length() - 1));
        } else {
            viewHolder.urlView.setText(sb2.toString());
        }
        if (IsStringUtil.isEmpty(viewHolder.urlView.getText())) {
            viewHolder.urlView.setVisibility(8);
        }
        viewHolder.urlView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.example.is.adapter.DebugUrlAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                ((ClipboardManager) DebugUrlAdapter.this.context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, viewHolder.urlView.getText().toString()));
                ToastUtil.showToast(DebugUrlAdapter.this.context, (int) R.string.copy_finish);
                return true;
            }
        });
        if (debugUrlBean.getCreatTime() != null) {
            viewHolder.dateView.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(debugUrlBean.getCreatTime()));
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        TextView dateView;
        TextView headView;
        LinearLayout layout;
        TextView urlView;

        private ViewHolder() {
        }
    }
}