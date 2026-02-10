package com.example.is.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.bean.setting.PersonBean;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import java.util.List;

public class ChatAtUserAdapter extends BaseAdapter {
    private final String TARGET_CALL = "target_call";
    private final String TARGET_SMS = "target_sms";
    private List<ChatGroupDetailsJsonBean.GroupUserJsonBean> list;
    private Activity mContext;
    private String schoolIP;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public Object[] getSections() {
        return null;
    }

    public ChatAtUserAdapter(Activity activity, List<ChatGroupDetailsJsonBean.GroupUserJsonBean> list, String str) {
        this.list = list;
        this.mContext = activity;
        this.schoolIP = str;
    }

    public void updateListView(List<ChatGroupDetailsJsonBean.GroupUserJsonBean> list) {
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
        ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean = this.list.get(i);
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
        viewHolder.tvName.setText(groupUserJsonBean.getNickname());
        String str2 = "";
        String photo = groupUserJsonBean.getPhoto();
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
            String userType = IsStringUtil.getUserType(groupUserJsonBean.getReguserid());
            ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(groupUserJsonBean.getReguserid(), groupUserJsonBean.getNickname(), str, userType, IsStringUtil.getBadgeColorByUserType(this.mContext, userType)));
            return view2;
        }
        str = str2;
        String userType2 = IsStringUtil.getUserType(groupUserJsonBean.getReguserid());
        ImageViewSetUtil.setISUserAvater(this.mContext, viewHolder.userHeadView, new UserHeadBean(groupUserJsonBean.getReguserid(), groupUserJsonBean.getNickname(), str, userType2, IsStringUtil.getBadgeColorByUserType(this.mContext, userType2)));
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

    private boolean isPhoneNumber(String str) {
        return BaseStringUtil.isNumeric(str) && str.length() == 11;
    }

    private void showDialog(final String str, PersonBean personBean) {
        final String string;
        final String[] strArr;
        final String replaceAll = personBean.getPhone1().replaceAll("\\s*", "");
        final String replaceAll2 = personBean.getShortPhone() == null ? "" : personBean.getShortPhone().replaceAll("\\s*", "");
        if (!IsStringUtil.isEmpty(replaceAll)) {
            if ((personBean.getPhone2() != null && !personBean.getPhone2().equals("")) || (personBean.getShortPhone() != null && !personBean.getShortPhone().equals(""))) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
                str.hashCode();
                if (str.equals("target_sms")) {
                    builder.setTitle(R.string.alert_select_phone_to_email);
                    string = this.mContext.getString(R.string.alert_message);
                } else {
                    builder.setTitle(R.string.alert_select_phone_to_call);
                    string = this.mContext.getString(R.string.alert_call);
                }
                if (personBean.getPhone2() == null || personBean.getPhone2().equals("")) {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getShortPhone()};
                } else if (personBean.getShortPhone() == null || personBean.getShortPhone().equals("")) {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getPhone2()};
                } else {
                    strArr = new String[]{string + personBean.getPhone1(), string + personBean.getPhone2(), string + personBean.getShortPhone()};
                }
                builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.example.is.adapter.ChatAtUserAdapter.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        String replace = strArr[i].replace(string, "");
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replace));
                            if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent)) {
                                ChatAtUserAdapter.this.mContext.startActivity(intent);
                                return;
                            } else {
                                ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                                return;
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replace));
                        if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent2)) {
                            ChatAtUserAdapter.this.mContext.startActivity(intent2);
                        } else {
                            ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                        }
                    }
                });
                builder.setCancelable(true);
                builder.create().show();
            } else if (isPhoneNumber(replaceAll)) {
                ISAlertDialog iSAlertDialog = new ISAlertDialog(this.mContext, 2131886361);
                str.hashCode();
                if (str.equals("target_sms")) {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_message) + replaceAll);
                } else {
                    iSAlertDialog.setMessage(this.mContext.getString(R.string.alert_dial) + replaceAll);
                }
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.ChatAtUserAdapter.2
                    public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        iSAlertDialog2.dismiss();
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replaceAll));
                            if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent)) {
                                ChatAtUserAdapter.this.mContext.startActivity(intent);
                                return;
                            } else {
                                ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                                return;
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replaceAll));
                        if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent2)) {
                            ChatAtUserAdapter.this.mContext.startActivity(intent2);
                        } else {
                            ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                        }
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog.setCancelable(true);
                iSAlertDialog.show();
            } else {
                ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
            }
        } else if (!IsStringUtil.isEmpty(replaceAll2)) {
            if (BaseStringUtil.isNumeric(replaceAll2)) {
                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this.mContext, 2131886361);
                str.hashCode();
                if (str.equals("target_sms")) {
                    iSAlertDialog2.setMessage(this.mContext.getString(R.string.alert_message) + replaceAll2);
                } else {
                    iSAlertDialog2.setMessage(this.mContext.getString(R.string.alert_dial) + replaceAll2);
                }
                iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.adapter.ChatAtUserAdapter.3
                    public void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                        iSAlertDialog3.dismiss();
                        String str2 = str;
                        str2.hashCode();
                        if (str2.equals("target_sms")) {
                            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + replaceAll2));
                            if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent)) {
                                ChatAtUserAdapter.this.mContext.startActivity(intent);
                                return;
                            } else {
                                ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                                return;
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL", Uri.parse("tel:" + replaceAll2));
                        if (AppInfoUtil.isIntentAvaileble(ChatAtUserAdapter.this.mContext, intent2)) {
                            ChatAtUserAdapter.this.mContext.startActivity(intent2);
                        } else {
                            ToastUtil.showToast(ChatAtUserAdapter.this.mContext, 2131820715);
                        }
                    }
                });
                iSAlertDialog2.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                iSAlertDialog2.setCancelable(true);
                iSAlertDialog2.show();
                return;
            }
            ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
        } else {
            ToastUtil.showToast(this.mContext, (int) R.string.smsmsg3);
        }
    }
}