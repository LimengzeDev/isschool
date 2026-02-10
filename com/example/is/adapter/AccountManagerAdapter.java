package com.example.is.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.bean.dbbean.DBAccount;
import com.xckj.base.db.DBHelper;
import java.util.List;

public class AccountManagerAdapter extends ArrayAdapter<DBAccount> {
    private static final int HANDLER_ACCOUNT_LIST_REFRESH = 0;
    private static final int TYPE_ADD = 0;
    private static final int TYPE_CURRENT = 3;
    private static final int TYPE_LOG_OUT = 1;
    private static final int TYPE_NORMAL = 2;
    private List<DBAccount> accountList;
    private Handler handler;
    private String loginSchoolId;
    private String loginUserId;
    private Context mContext;
    private int selectedPosition;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }

    public AccountManagerAdapter(Context context, int i, List<DBAccount> list) {
        super(context, i, list);
        this.handler = new Handler() { // from class: com.example.is.adapter.AccountManagerAdapter.1
            private void refreshList() {
                AccountManagerAdapter accountManagerAdapter = AccountManagerAdapter.this;
                accountManagerAdapter.accountList = DBHelper.getInstance(accountManagerAdapter.mContext).getAllAccount();
                AccountManagerAdapter.this.notifyDataSetChanged();
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 0) {
                    return;
                }
                refreshList();
            }
        };
        this.mContext = context;
        this.accountList = list;
        this.loginUserId = String.valueOf(SPUtils.get(context, "userID", ""));
        this.loginSchoolId = String.valueOf(SPUtils.get(this.mContext, "schoolID", ""));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        String str;
        if (i == this.accountList.size()) {
            return 0;
        }
        if (i == this.accountList.size() + 1) {
            return 1;
        }
        DBAccount item = getItem(i);
        String str2 = null;
        if (item != null) {
            str2 = item.getUserID();
            str = item.getSchoolID();
        } else {
            str = null;
        }
        return (str2 == null || !str2.equals(this.loginUserId) || str == null || !str.equals(this.loginSchoolId)) ? 2 : 3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.accountList.size() + 2;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public DBAccount getItem(int i) {
        if (i < this.accountList.size()) {
            return this.accountList.get(i);
        }
        return null;
    }

    public DBAccount getSelectedItem() {
        if (this.selectedPosition < this.accountList.size()) {
            return this.accountList.get(this.selectedPosition);
        }
        return null;
    }

    public void refresh() {
        if (this.handler.hasMessages(0)) {
            return;
        }
        this.handler.sendMessage(this.handler.obtainMessage(0));
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        String str;
        String str2;
        String str3;
        String str4;
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            if (view == null) {
                return LayoutInflater.from(getContext()).inflate(R.layout.account_add, viewGroup, false);
            }
        } else if (itemViewType != 1) {
            View inflate = view == null ? LayoutInflater.from(getContext()).inflate(R.layout.account_change, viewGroup, false) : view;
            ViewHolder viewHolder = (ViewHolder) inflate.getTag();
            if (viewHolder == null) {
                viewHolder = new ViewHolder();
                viewHolder.headImageView = (ISAvatarImageView) inflate.findViewById(R.id.headImage);
                viewHolder.schoolName = (TextView) inflate.findViewById(R.id.schoolName);
                viewHolder.userName = (TextView) inflate.findViewById(R.id.userName);
                viewHolder.isLoginView = (ImageView) inflate.findViewById(R.id.iv_islogin);
                inflate.setTag(viewHolder);
            }
            DBAccount item = getItem(i);
            String str5 = "";
            if (item != null) {
                String userID = item.getUserID();
                str2 = item.getUserName();
                String userType = item.getUserType();
                String userHead = item.getUserHead();
                str = item.getSchoolName();
                str3 = userID;
                str5 = userType;
                str4 = userHead;
            } else {
                str = "";
                str2 = str;
                str3 = str2;
                str4 = str3;
            }
            if (itemViewType == 3) {
                viewHolder.isLoginView.setVisibility(0);
                this.selectedPosition = i;
            } else {
                viewHolder.isLoginView.setVisibility(8);
            }
            ImageViewSetUtil.setISUserAvater(getContext(), viewHolder.headImageView, new UserHeadBean(str3, str2, str4, str5, IsStringUtil.getBadgeColorByUserType(this.mContext, str5)));
            viewHolder.schoolName.setText(str);
            if (str2.contains(str5)) {
                viewHolder.userName.setText(str2);
                return inflate;
            }
            TextView textView = viewHolder.userName;
            textView.setText(str2 + str5);
            return inflate;
        } else if (view == null) {
            return LayoutInflater.from(getContext()).inflate(R.layout.account_delete, viewGroup, false);
        }
        return view;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class ViewHolder {
        ISAvatarImageView headImageView;
        ImageView isLoginView;
        TextView schoolName;
        TextView userName;

        private ViewHolder() {
        }
    }
}