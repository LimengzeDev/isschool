package com.example.is.adapter.quan;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.sys.a;
import com.bumptech.glide.Glide;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatOperationUtil;
import java.util.ArrayList;
import java.util.HashMap;

class GiftsAdapter extends BaseAdapter {
    private Activity context;
    private ArrayList<QuanGiftJsonBean> gifts;
    private LayoutInflater inflater;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GiftsAdapter(Activity activity, ArrayList<QuanGiftJsonBean> arrayList, String str) {
        this.context = activity;
        this.gifts = arrayList;
        this.inflater = LayoutInflater.from(activity);
        this.schoolIP = str;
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
        final QuanGiftJsonBean quanGiftJsonBean = this.gifts.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.inflater.inflate(R.layout.item_quan_gift, viewGroup, false);
            viewHolder.giftsendUserView = (TextView) view2.findViewById(R.id.gift_send_user);
            viewHolder.giftNameAndNumView = (TextView) view2.findViewById(R.id.gift_name_num);
            viewHolder.giftImageView = (ImageView) view2.findViewById(R.id.gift_image);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        TextView textView = viewHolder.giftsendUserView;
        textView.setText(String.valueOf(quanGiftJsonBean.getUserName()) + this.context.getString(R.string.gift_presented));
        TextView textView2 = viewHolder.giftNameAndNumView;
        textView2.setText(String.valueOf(quanGiftJsonBean.getPg_name()) + " x" + String.valueOf(quanGiftJsonBean.getBg_num()));
        Glide.with(this.context).load(String.valueOf(quanGiftJsonBean.getPg_img())).asBitmap().placeholder((int) R.drawable.quan_loading_img).error((int) R.drawable.quan_loading_img).fitCenter().into(viewHolder.giftImageView);
        viewHolder.giftsendUserView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.GiftsAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                LoginResultInfoBean loginInfo = ((ISApplication) GiftsAdapter.this.context.getApplication()).getLoginInfo();
                if (loginInfo.getSchoolID() == null || !loginInfo.getSchoolID().contains("edu")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("huanxinID", quanGiftJsonBean.getSl_id() + "_" + quanGiftJsonBean.getUserId());
                    hashMap.put("huanxinNick", quanGiftJsonBean.getUserName());
                    hashMap.put("huanxinImg", "");
                    hashMap.put(a.f, "24678221");
                    ChatOperationUtil.gotoUserInfo(GiftsAdapter.this.schoolIP, hashMap, GiftsAdapter.this.context);
                }
            }
        });
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ImageView giftImageView;
        TextView giftNameAndNumView;
        TextView giftsendUserView;

        ViewHolder() {
        }
    }
}