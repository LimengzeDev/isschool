package com.example.is.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.activities.tool.kaoqin.MapDakaActivity;
import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.ArrayList;

public class KaoqinHistoryAdapter extends BaseAdapter {
    private KaoqinHistoryBean dataBean;
    private String kaoqinGroupId;
    private Activity mActivity;
    private LayoutInflater mInflater;
    private ArrayList<KaoqinHistoryBean.HisroryItemBean> mList;
    private UserHeadBean mUserHeadBean;
    private TextView timeView;
    private final int VIEW_TYPE_HISTORY_ITEM = 0;
    private final int VIEW_TYPE_BTN_ITEM = 1;
    private final int VIEW_TYPE_USER_INFO_ITEM = 2;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    public KaoqinHistoryAdapter(KaoqinHistoryBean kaoqinHistoryBean, String str, UserHeadBean userHeadBean, Activity activity) {
        this.mList = kaoqinHistoryBean.getRecordlist();
        this.dataBean = kaoqinHistoryBean;
        this.mActivity = activity;
        this.mUserHeadBean = userHeadBean;
        this.kaoqinGroupId = str;
        this.mInflater = LayoutInflater.from(activity);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mList.size() + 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i == 0 || i == this.mList.size() + 1) {
            return null;
        }
        return this.mList.get(i - 1);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 2;
        }
        return i == this.mList.size() + 1 ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        int itemViewType = getItemViewType(i);
        if (itemViewType == 2) {
            if (view == null) {
                view = this.mInflater.inflate(R.layout.kaoqin_history_user_info_layout, viewGroup, false);
            }
            ImageViewSetUtil.setISUserAvater(this.mActivity, (ISAvatarImageView) view.findViewById(R.id.user_head), this.mUserHeadBean);
            ((TextView) view.findViewById(R.id.txt_user_name)).setText(this.dataBean.getUsername());
            ((TextView) view.findViewById(R.id.txt_group_name)).setText(this.mActivity.getString(R.string.kaoqin_group) + this.dataBean.getGroupname());
            ((TextView) view.findViewById(R.id.txt_date)).setText(this.dataBean.getCurrentDate());
            return view;
        } else if (itemViewType == 1) {
            if (view == null) {
                view = this.mInflater.inflate(R.layout.kaoqin_history_btn_item, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.daka_btn_view);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.btn_goto_map);
            View findViewById = view.findViewById(R.id.base_line_top);
            this.timeView = (TextView) view.findViewById(R.id.daka_btn_time_view);
            if (!IsStringUtil.isEmpty(this.dataBean.getKaoqinset())) {
                textView.setText(this.dataBean.getKaoqinset());
            }
            if (i == 0) {
                findViewById.setVisibility(4);
            } else {
                findViewById.setVisibility(0);
            }
            if (this.dataBean.getButtonStatus() == 0) {
                relativeLayout.setVisibility(0);
                relativeLayout.setBackgroundResource(R.drawable.shape_daka_btn_circle_blue);
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        MapDakaActivity.startMyActivity(KaoqinHistoryAdapter.this.mActivity, KaoqinHistoryAdapter.this.kaoqinGroupId);
                    }
                });
                return view;
            } else if (this.dataBean.getButtonStatus() == 1) {
                relativeLayout.setVisibility(0);
                relativeLayout.setBackgroundResource(R.drawable.shape_daka_btn_circle_gray);
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                    }
                });
                return view;
            } else if (this.dataBean.getButtonStatus() == 2) {
                relativeLayout.setVisibility(4);
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                    }
                });
                return view;
            } else {
                relativeLayout.setVisibility(0);
                relativeLayout.setBackgroundResource(R.drawable.shape_daka_btn_circle_blue);
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        MapDakaActivity.startMyActivity(KaoqinHistoryAdapter.this.mActivity, KaoqinHistoryAdapter.this.kaoqinGroupId);
                    }
                });
                return view;
            }
        } else {
            if (view == null) {
                viewHolder = new ViewHolder();
                view2 = this.mInflater.inflate(R.layout.kaoqin_history_item, viewGroup, false);
                viewHolder.timeTextView = (TextView) view2.findViewById(R.id.daka_time_show_view);
                viewHolder.badgeTextView = (TextView) view2.findViewById(R.id.daka_badge_view);
                viewHolder.locationTextView = (TextView) view2.findViewById(R.id.daka_location_view);
                viewHolder.updateTimeView = (TextView) view2.findViewById(R.id.daka_update);
                viewHolder.topLineView = view2.findViewById(R.id.base_line_top);
                view2.setTag(viewHolder);
            } else {
                view2 = view;
                viewHolder = (ViewHolder) view.getTag();
            }
            int i2 = i - 1;
            if (i2 == 0) {
                viewHolder.topLineView.setVisibility(4);
            } else {
                viewHolder.topLineView.setVisibility(0);
            }
            viewHolder.timeTextView.setText(this.mList.get(i2).getTime());
            TextView textView2 = viewHolder.locationTextView;
            textView2.setText(this.mActivity.getString(2131821127) + " " + this.mList.get(i2).getSite());
            if (!IsStringUtil.isEmpty(this.mList.get(i2).getKaoqin())) {
                viewHolder.badgeTextView.setVisibility(0);
                viewHolder.badgeTextView.setText(this.mList.get(i2).getKaoqin());
            } else {
                viewHolder.badgeTextView.setVisibility(8);
            }
            ArrayList<KaoqinHistoryBean.HisroryItemBean> arrayList = this.mList;
            if (arrayList == null || arrayList.get(i2) == null || this.mList.get(i2).getFlashFlag() != 1) {
                viewHolder.updateTimeView.setVisibility(4);
            } else {
                viewHolder.updateTimeView.setVisibility(0);
            }
            viewHolder.updateTimeView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    MapDakaActivity.startMyActivity(KaoqinHistoryAdapter.this.mActivity, KaoqinHistoryAdapter.this.kaoqinGroupId);
                }
            });
            return view2;
        }
    }

    public void setTimeViewShow(final String str) {
        if (this.timeView == null || str == null || this.mActivity.isFinishing()) {
            return;
        }
        this.mActivity.runOnUiThread(new Runnable() { // from class: com.example.is.adapter.KaoqinHistoryAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                KaoqinHistoryAdapter.this.timeView.setText(str);
            }
        });
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class ViewHolder {
        TextView badgeTextView;
        TextView locationTextView;
        TextView timeTextView;
        View topLineView;
        TextView updateTimeView;

        private ViewHolder() {
        }
    }
}