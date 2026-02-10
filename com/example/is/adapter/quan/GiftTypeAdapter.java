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
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import java.util.ArrayList;

public class GiftTypeAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<QuanGiftJsonBean> gifts;
    private LayoutInflater inflater;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public GiftTypeAdapter(Context context, ArrayList<QuanGiftJsonBean> arrayList) {
        this.context = context;
        this.gifts = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.gifts.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.gifts.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        QuanGiftJsonBean quanGiftJsonBean = this.gifts.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.item_gift_type, viewGroup, false);
            viewHolder.giftNameView = (TextView) view2.findViewById(R.id.gift_type_name);
            viewHolder.giftPriceView = (TextView) view2.findViewById(R.id.gift_type_price);
            viewHolder.giftImageView = (ImageView) view2.findViewById(R.id.gift_type_img);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.giftNameView.setText(quanGiftJsonBean.getPg_name());
        viewHolder.giftPriceView.setText(quanGiftJsonBean.getPg_price());
        Glide.with(this.context).load(String.valueOf(quanGiftJsonBean.getPg_img())).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).fitCenter().into(viewHolder.giftImageView);
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView giftImageView;
        TextView giftNameView;
        TextView giftPriceView;

        ViewHolder() {
        }
    }
}