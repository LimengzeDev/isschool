package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.RedPacketDetailJsonBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class GrabRPDetailsAdapter extends BaseAdapter {
    private LayoutInflater inflater;
    private Context mContext;
    private ArrayList<RedPacketDetailJsonBean.GrabRedpacketBean> mList;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public GrabRPDetailsAdapter(Context context, ArrayList<RedPacketDetailJsonBean.GrabRedpacketBean> arrayList) {
        this.mList = arrayList;
        this.mContext = context;
        this.inflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.mList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        RedPacketDetailJsonBean.GrabRedpacketBean grabRedpacketBean = this.mList.get(i);
        if (view == null) {
            view = this.inflater.inflate(R.layout.item_grab_rp_details, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.userHeadImage = (ISAvatarImageView) view.findViewById(R.id.user_head_image);
            viewHolder.userNameText = (TextView) view.findViewById(R.id.user_name_text);
            viewHolder.grabTimeText = (TextView) view.findViewById(R.id.grab_time_text);
            viewHolder.grabNumText = (TextView) view.findViewById(R.id.grab_num_text);
            viewHolder.flagLuckKingView = (TextView) view.findViewById(R.id.flag_luck_king_view);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        String userType = IsStringUtil.getUserType(grabRedpacketBean.getUserid());
        ImageViewSetUtil.setISUserAvaterWithoutLogo(this.mContext, viewHolder.userHeadImage, new UserHeadBean(grabRedpacketBean.getUserid(), grabRedpacketBean.getUsername(), grabRedpacketBean.getUserphoto(), userType, IsStringUtil.getBadgeColorByUserType(this.mContext, userType)));
        viewHolder.userNameText.setText(grabRedpacketBean.getUsername());
        viewHolder.grabTimeText.setText(grabRedpacketBean.getRpd_ctm());
        double parseDouble = BaseStringUtil.strIsPositiveFloat(grabRedpacketBean.getRpd_money()) ? Double.parseDouble(grabRedpacketBean.getRpd_money()) : 0.0d;
        viewHolder.grabNumText.setText(new DecimalFormat("0.00").format(parseDouble) + this.mContext.getString(R.string.chat_yuan));
        if (grabRedpacketBean.isKingFlag()) {
            viewHolder.flagLuckKingView.setVisibility(0);
        } else {
            viewHolder.flagLuckKingView.setVisibility(8);
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static class ViewHolder {
        TextView flagLuckKingView;
        TextView grabNumText;
        TextView grabTimeText;
        ISAvatarImageView userHeadImage;
        TextView userNameText;

        ViewHolder() {
        }
    }
}