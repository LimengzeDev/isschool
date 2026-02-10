package com.example.is.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import java.util.List;

public class UserSelectAdapter extends ArrayAdapter<List<UserSelectInfoJsonBean>> {
    private List<UserSelectInfoJsonBean> userSelectList;

    public UserSelectAdapter(Context context, int i, List<UserSelectInfoJsonBean> list) {
        super(context, i);
        this.userSelectList = list;
    }

    public UserSelectInfoJsonBean getSelectedItem(int i) {
        return this.userSelectList.get(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        List<UserSelectInfoJsonBean> list = this.userSelectList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.user_select_layout, viewGroup, false);
        }
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.tv_userName = (TextView) view.findViewById(R.id.tv_userselect_user);
            viewHolder.tv_userId = (TextView) view.findViewById(R.id.tv_userselect_user_id);
        }
        String str = this.userSelectList.get(i).getUserName() + this.userSelectList.get(i).getUserType();
        String userId = this.userSelectList.get(i).getUserId();
        viewHolder.tv_userName.setText(str);
        viewHolder.tv_userId.setText(userId);
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        TextView tv_userId;
        TextView tv_userName;

        private ViewHolder() {
        }
    }
}