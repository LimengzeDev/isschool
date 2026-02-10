package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.example.is.R;
import com.xckj.base.Utils.ui.customView.ChangeSpaceTextView;
import com.xckj.base.bean.dbbean.DBTemperature;
import java.util.ArrayList;
import java.util.List;

public class TemperatureAdapter extends BaseAdapter {
    private float abnormalHighTemperature;
    private boolean canSelect;
    private Context context;
    private LayoutInflater inflater;
    private List<DBTemperature> list;
    private OnCheckChangeListener listener;
    private ArrayList<DBTemperature> selectList = new ArrayList<>();

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface OnCheckChangeListener {
        void onCheckChange();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public TemperatureAdapter(Context context, List<DBTemperature> list, float f, OnCheckChangeListener onCheckChangeListener) {
        this.list = list;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.abnormalHighTemperature = f;
        this.listener = onCheckChangeListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public DBTemperature getItem(int i) {
        if (i < this.list.size()) {
            return this.list.get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        final ViewHolder viewHolder;
        if (this.list.get(i) == null) {
            return null;
        }
        final DBTemperature dBTemperature = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.item_temperature_deatil, viewGroup, false);
            viewHolder.layout = (LinearLayout) view2.findViewById(R.id.layout_item);
            viewHolder.cardIdView = view2.findViewById(R.id.text_view_card_id);
            viewHolder.cardIdView.setSpacing(2.0f);
            viewHolder.temperatureView = (TextView) view2.findViewById(R.id.text_view_temperature);
            viewHolder.dateView = (TextView) view2.findViewById(R.id.text_view_date);
            viewHolder.checkBox = (CheckBox) view2.findViewById(R.id.check_temperature);
            viewHolder.checkLayout = (RelativeLayout) view2.findViewById(R.id.check_layout);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.cardIdView.setText(dBTemperature.getCardId());
        TextView textView = viewHolder.temperatureView;
        textView.setText(dBTemperature.getTemperatureValue() + "°C");
        viewHolder.dateView.setText(dBTemperature.getDate());
        if (Float.parseFloat(dBTemperature.getTemperatureValue()) > this.abnormalHighTemperature) {
            viewHolder.temperatureView.setTextColor(SupportMenu.CATEGORY_MASK);
        } else {
            viewHolder.temperatureView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        if (this.canSelect) {
            viewHolder.checkLayout.setVisibility(0);
        } else {
            viewHolder.checkLayout.setVisibility(8);
        }
        if (this.selectList.contains(dBTemperature)) {
            viewHolder.checkBox.setChecked(true);
        } else {
            viewHolder.checkBox.setChecked(false);
        }
        viewHolder.layout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.TemperatureAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (TemperatureAdapter.this.canSelect) {
                    if (viewHolder.checkBox.isChecked()) {
                        TemperatureAdapter.this.selectList.remove(dBTemperature);
                        viewHolder.checkBox.setChecked(false);
                    } else {
                        TemperatureAdapter.this.selectList.add(dBTemperature);
                        viewHolder.checkBox.setChecked(true);
                    }
                    TemperatureAdapter.this.listener.onCheckChange();
                }
            }
        });
        viewHolder.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.TemperatureAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (TemperatureAdapter.this.canSelect) {
                    if (!viewHolder.checkBox.isChecked()) {
                        TemperatureAdapter.this.selectList.remove(dBTemperature);
                    } else {
                        TemperatureAdapter.this.selectList.add(dBTemperature);
                    }
                    TemperatureAdapter.this.listener.onCheckChange();
                }
            }
        });
        return view2;
    }

    public void setCanSelect(boolean z) {
        this.selectList.clear();
        this.canSelect = z;
        notifyDataSetChanged();
    }

    public ArrayList<DBTemperature> getSelectList() {
        return this.selectList;
    }

    public void setAllSelect(boolean z) {
        this.selectList.clear();
        if (z) {
            this.selectList.addAll(this.list);
        }
        notifyDataSetChanged();
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        ChangeSpaceTextView cardIdView;
        CheckBox checkBox;
        RelativeLayout checkLayout;
        TextView dateView;
        LinearLayout layout;
        TextView temperatureView;

        private ViewHolder() {
        }
    }
}