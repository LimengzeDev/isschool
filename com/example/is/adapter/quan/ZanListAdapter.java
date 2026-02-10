package com.example.is.adapter.quan;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.alipay.sdk.sys.a;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.ZanEntity;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.HashMap;

public class ZanListAdapter extends BaseAdapter {
    private Activity context;
    private LayoutInflater inflater;
    private QuanItem quanItem;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public ZanListAdapter(QuanItem quanItem, Activity activity, String str) {
        this.quanItem = quanItem;
        this.context = activity;
        this.schoolIP = str;
        this.inflater = LayoutInflater.from(activity);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.quanItem.getPrasses() == null) {
            return 0;
        }
        return this.quanItem.getPrasses().size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.quanItem.getPrasses().get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        final ZanEntity zanEntity = this.quanItem.getPrasses().get(i);
        if (view == null) {
            view = this.inflater.inflate(R.layout.gridview_user_item, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.imageView = (ISAvatarImageView) view.findViewById(R.id.image_grid_40);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.imageView.setVisibility(0);
        String userId = zanEntity.getZanUser().getUserId();
        String userName = zanEntity.getZanUser().getUserName();
        String userType = IsStringUtil.getUserType(zanEntity.getZanUser().getUserId());
        ImageViewSetUtil.setISUserAvater(this.context, viewHolder.imageView, new UserHeadBean(userId, userName, zanEntity.getZanUser().getHeadPath(), userType, IsStringUtil.getBadgeColorByUserType(this.context, userType)));
        viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.quan.ZanListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                LoginResultInfoBean loginInfo = ((ISApplication) ZanListAdapter.this.context.getApplication()).getLoginInfo();
                if (loginInfo.getSchoolID() == null || !loginInfo.getSchoolID().contains("edu")) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("huanxinID", zanEntity.getZanUser().getUserId());
                    hashMap.put("huanxinNick", zanEntity.getZanUser().getUserName());
                    hashMap.put("huanxinImg", zanEntity.getZanUser().getHeadPath());
                    hashMap.put(a.f, "24678221");
                    ChatOperationUtil.gotoUserInfo(ZanListAdapter.this.schoolIP, hashMap, ZanListAdapter.this.context);
                }
            }
        });
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class ViewHolder {
        ISAvatarImageView imageView;

        ViewHolder() {
        }
    }
}