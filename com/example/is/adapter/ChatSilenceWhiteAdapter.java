package com.example.is.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SectionIndexer;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.jsonbean.GroupSilenceWhiteUserJsonBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.List;

public class ChatSilenceWhiteAdapter extends BaseAdapter implements SectionIndexer {
    private List<GroupSilenceWhiteUserJsonBean> list;
    private SetSelectListener listener;
    private Activity mContext;
    private String schoolIP;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface SetSelectListener {
        void setSelect(int i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return null;
    }

    public ChatSilenceWhiteAdapter(Activity activity, List<GroupSilenceWhiteUserJsonBean> list, String str, SetSelectListener setSelectListener) {
        this.list = list;
        this.mContext = activity;
        this.schoolIP = str;
        this.listener = setSelectListener;
    }

    public void updateListView(List<GroupSilenceWhiteUserJsonBean> list) {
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011e  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        final ViewHolder viewHolder;
        String str;
        String[] split;
        String[] split2;
        final GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.user_multiple_list_item, (ViewGroup) null);
            viewHolder.ItemView = (LinearLayout) view2.findViewById(R.id.layout_list_item);
            viewHolder.selectView = (ImageView) view2.findViewById(R.id.image_select_flag);
            viewHolder.tvName = (TextView) view2.findViewById(R.id.txt_user_name);
            viewHolder.tvLetter = (TextView) view2.findViewById(R.id.txt_catalog);
            viewHolder.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.user_head);
            viewHolder.userHeadTextView = (TextView) view2.findViewById(R.id.text_user_head);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (i == getPositionForSection(getSectionForPosition(i))) {
            viewHolder.tvLetter.setVisibility(0);
            viewHolder.tvLetter.setText(groupSilenceWhiteUserJsonBean.getInitialLetter());
        } else {
            viewHolder.tvLetter.setVisibility(8);
        }
        viewHolder.tvName.setText(groupSilenceWhiteUserJsonBean.getNickname());
        String str2 = "";
        String photo = groupSilenceWhiteUserJsonBean.getPhoto();
        if (photo.contains("/isschool/")) {
            if (photo.split("/isschool/").length == 2) {
                str2 = this.schoolIP + "/" + split2[1];
            }
        } else if (photo.contains("/isedu/")) {
            if (photo.split("/isedu/").length == 2) {
                str2 = this.schoolIP + "/" + split[1];
            }
        } else {
            str = photo;
            ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(groupSilenceWhiteUserJsonBean.getReguserid(), groupSilenceWhiteUserJsonBean.getNickname(), str, IsStringUtil.getUserType(groupSilenceWhiteUserJsonBean.getReguserid()), groupSilenceWhiteUserJsonBean.getBadgeColor()));
            if (!groupSilenceWhiteUserJsonBean.isSelect()) {
                viewHolder.selectView.setImageResource(R.drawable.temperature_select);
            } else {
                viewHolder.selectView.setImageResource(R.drawable.temperature_unselect);
            }
            viewHolder.ItemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.ChatSilenceWhiteAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean2 = groupSilenceWhiteUserJsonBean;
                    groupSilenceWhiteUserJsonBean2.setIsSelect(!groupSilenceWhiteUserJsonBean2.getIsSelect());
                    if (groupSilenceWhiteUserJsonBean.isSelect()) {
                        viewHolder.selectView.setImageResource(R.drawable.temperature_select);
                    } else {
                        viewHolder.selectView.setImageResource(R.drawable.temperature_unselect);
                    }
                    if (ChatSilenceWhiteAdapter.this.listener != null) {
                        ChatSilenceWhiteAdapter.this.listener.setSelect(i);
                    }
                }
            });
            return view2;
        }
        str = str2;
        ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(groupSilenceWhiteUserJsonBean.getReguserid(), groupSilenceWhiteUserJsonBean.getNickname(), str, IsStringUtil.getUserType(groupSilenceWhiteUserJsonBean.getReguserid()), groupSilenceWhiteUserJsonBean.getBadgeColor()));
        if (!groupSilenceWhiteUserJsonBean.isSelect()) {
        }
        viewHolder.ItemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.ChatSilenceWhiteAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                GroupSilenceWhiteUserJsonBean groupSilenceWhiteUserJsonBean2 = groupSilenceWhiteUserJsonBean;
                groupSilenceWhiteUserJsonBean2.setIsSelect(!groupSilenceWhiteUserJsonBean2.getIsSelect());
                if (groupSilenceWhiteUserJsonBean.isSelect()) {
                    viewHolder.selectView.setImageResource(R.drawable.temperature_select);
                } else {
                    viewHolder.selectView.setImageResource(R.drawable.temperature_unselect);
                }
                if (ChatSilenceWhiteAdapter.this.listener != null) {
                    ChatSilenceWhiteAdapter.this.listener.setSelect(i);
                }
            }
        });
        return view2;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    static final class ViewHolder {
        LinearLayout ItemView;
        ImageView selectView;
        TextView tvLetter;
        TextView tvName;
        TextView userHeadTextView;
        ISAvatarImageView userHeadView;

        ViewHolder() {
        }
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i) {
        for (int i2 = 0; i2 < getCount(); i2++) {
            if (this.list.get(i2).getInitialLetter().toUpperCase().charAt(0) == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i) {
        return this.list.get(i).getInitialLetter().charAt(0);
    }
}