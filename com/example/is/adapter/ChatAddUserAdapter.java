package com.example.is.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.chat.ChatAddFriend;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.List;

public class ChatAddUserAdapter extends BaseAdapter {
    private final String TARGET_CALL = "target_call";
    private final String TARGET_SMS = "target_sms";
    private List<ChatAddFriend> list;
    private Activity mContext;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ChatAddUserAdapter(Activity activity, List<ChatAddFriend> list, String str) {
        this.list = list;
        this.mContext = activity;
        this.schoolIP = str;
    }

    public void updateListView(List<ChatAddFriend> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        String str;
        String[] split;
        String[] split2;
        ChatAddFriend chatAddFriend = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.item_chat_at_user, (ViewGroup) null);
            viewHolder.freiendItemView = (RelativeLayout) view2.findViewById(R.id.item_layout_chat_at);
            viewHolder.tvName = (TextView) view2.findViewById(R.id.text_user_name);
            viewHolder.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        ((ISApplication) this.mContext.getApplication()).getLoginInfo();
        viewHolder.tvName.setText(chatAddFriend.getUserName());
        String str2 = "";
        String userImg = chatAddFriend.getUserImg();
        if (userImg.contains("/isschool/")) {
            if (userImg.split("/isschool/").length == 2) {
                str2 = this.schoolIP + "/" + split2[1];
            }
        } else if (userImg.contains("/isedu/")) {
            if (userImg.split("/isedu/").length == 2) {
                str2 = this.schoolIP + "/" + split[1];
            }
        } else {
            str = userImg;
            String userType = IsStringUtil.getUserType(chatAddFriend.getUserid());
            ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(chatAddFriend.getUserid(), chatAddFriend.getUserName(), str, userType, IsStringUtil.getBadgeColorByUserType(this.mContext, userType)));
            return view2;
        }
        str = str2;
        String userType2 = IsStringUtil.getUserType(chatAddFriend.getUserid());
        ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(chatAddFriend.getUserid(), chatAddFriend.getUserName(), str, userType2, IsStringUtil.getBadgeColorByUserType(this.mContext, userType2)));
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static final class ViewHolder {
        RelativeLayout freiendItemView;
        TextView tvName;
        ISAvatarImageView userHeadView;

        ViewHolder() {
        }
    }
}