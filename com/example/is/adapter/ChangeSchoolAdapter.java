package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.ChangeSchoolJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import java.util.ArrayList;

public class ChangeSchoolAdapter extends BaseAdapter {
    private Context context;
    private LoginResultInfoBean loginInfo;
    private LayoutInflater mInflater;
    private ArrayList<ChangeSchoolJsonBean> mList;
    private int selectItem = -1;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ChangeSchoolAdapter(ArrayList<ChangeSchoolJsonBean> arrayList, Context context, LoginResultInfoBean loginResultInfoBean) {
        this.mList = arrayList;
        this.context = context;
        this.loginInfo = loginResultInfoBean;
        this.mInflater = LayoutInflater.from(context);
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
        View view2;
        ViewHolder viewHolder;
        ChangeSchoolJsonBean changeSchoolJsonBean = this.mList.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(R.layout.item_change_school, (ViewGroup) null);
            viewHolder.textView = (TextView) view2.findViewById(R.id.text_content);
            viewHolder.image = (ISAvatarImageView) view2.findViewById(R.id.head_view);
            viewHolder.currentView = view2.findViewById(R.id.current_view);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (this.selectItem == i) {
            viewHolder.currentView.setVisibility(0);
        } else {
            viewHolder.currentView.setVisibility(4);
        }
        ImageViewSetUtil.setISUserAvaterWithoutLogo(this.context, viewHolder.image, new UserHeadBean(this.loginInfo.getUserID(), this.loginInfo.getUserName(), changeSchoolJsonBean.getImage(), this.loginInfo.getUserType(), IsStringUtil.getBadgeColorByUserType(this.context, this.loginInfo.getUserType())));
        viewHolder.textView.setText(changeSchoolJsonBean.getSchoolName());
        return view2;
    }

    public void setSelect(int i) {
        this.selectItem = i;
        notifyDataSetChanged();
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        IconFontTextView currentView;
        ISAvatarImageView image;
        TextView textView;

        private ViewHolder() {
        }
    }
}