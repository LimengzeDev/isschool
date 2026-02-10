package com.xckj.isptchat.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.google.gson.Gson;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.GlideCircleColorTransform;
import com.xckj.base.Utils.ui.customView.AvatarImageView;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.R;
import com.xckj.isptchat.bean.EMGroupExtJsonBean;
import com.xckj.isptchat.bean.EaseUserHead;
import com.xckj.isptchat.domain.EaseAvatarOptions;
import com.xckj.isptchat.model.EaseAtMessageHelper;
import com.xckj.isptchat.utils.EaseCommonUtils;
import com.xckj.isptchat.utils.EaseSmileUtils;
import com.xckj.isptchat.utils.EaseUserUtils;
import com.xckj.isptchat.widget.EaseConversationList;
import com.xckj.isptchat.widget.EaseImageView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class EaseConversationAdapter extends ArrayAdapter<EMConversation> {
    private static final String TAG = "ChatAllHistoryAdapter";
    private ConversationFilter conversationFilter;
    private List<EMConversation> conversationList;
    private List<EMConversation> copyConversationList;
    private EaseConversationList.EaseConversationListHelper cvsListHelper;
    private Context mContext;
    private ListView mListView;
    private boolean notiyfyByFilter;
    protected int primaryColor;
    protected int primarySize;
    protected int secondaryColor;
    protected int secondarySize;
    protected int timeColor;
    protected float timeSize;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return 2;
    }

    public EaseConversationAdapter(Context context, int i, List<EMConversation> list) {
        super(context, i, list);
        this.mContext = context;
        this.conversationList = list;
        ArrayList arrayList = new ArrayList();
        this.copyConversationList = arrayList;
        arrayList.addAll(list);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.conversationList.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public EMConversation getItem(int i) {
        if (i < this.conversationList.size()) {
            return this.conversationList.get(i);
        }
        return null;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.mListView == null) {
            this.mListView = (ListView) viewGroup;
        }
        View inflate = view == null ? LayoutInflater.from(this.mContext).inflate(R.layout.ease_row_chat_history, viewGroup, false) : view;
        ViewHolder viewHolder = (ViewHolder) inflate.getTag();
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.name = (TextView) inflate.findViewById(R.id.name);
            viewHolder.unreadLabel = (TextView) inflate.findViewById(R.id.unread_msg_number);
            viewHolder.message = (TextView) inflate.findViewById(R.id.message);
            viewHolder.time = (TextView) inflate.findViewById(R.id.time);
            viewHolder.avatar = (AvatarImageView) inflate.findViewById(R.id.avatar);
            viewHolder.avatarLayout = (RelativeLayout) inflate.findViewById(R.id.avatar_container);
            viewHolder.msgState = inflate.findViewById(R.id.msg_state);
            viewHolder.list_itease_layout = (RelativeLayout) inflate.findViewById(R.id.list_itease_layout);
            viewHolder.motioned = (TextView) inflate.findViewById(R.id.mentioned);
            inflate.setTag(viewHolder);
        }
        ViewHolder viewHolder2 = viewHolder;
        viewHolder2.list_itease_layout.setBackgroundResource(R.drawable.ease_mm_listitem);
        EMConversation item = getItem(i);
        final String conversationId = item.conversationId();
        String extField = item.getExtField();
        if (item.getType() == EMConversation.EMConversationType.GroupChat) {
            if (EaseAtMessageHelper.get(this.mContext).hasAtMeMsg(item.conversationId())) {
                viewHolder2.motioned.setVisibility(0);
            } else {
                viewHolder2.motioned.setVisibility(8);
            }
            viewHolder2.avatarLayout.setTag(conversationId);
            viewHolder2.avatar.setImageResource(R.drawable.ease_group_system_icon);
            final AvatarImageView avatarImageView = viewHolder2.avatar;
            final RelativeLayout relativeLayout = viewHolder2.avatarLayout;
            new Thread(new Runnable() { // from class: com.xckj.isptchat.adapter.EaseConversationAdapter.1
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
                    r3.post(new com.xckj.isptchat.adapter.EaseConversationAdapter.AnonymousClass1.AnonymousClass3(r5));
                 */
                /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
                    return;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    try {
                        final EMGroup groupFromServer = EMClient.getInstance().groupManager().getGroupFromServer(conversationId);
                        Log.e("cjqlog", "run " + groupFromServer.getExtension());
                        String extension = groupFromServer.getExtension();
                        if (IsStringUtil.isEmpty(extension)) {
                            relativeLayout.post(new Runnable() { // from class: com.xckj.isptchat.adapter.EaseConversationAdapter.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (groupFromServer.getGroupId().equals(relativeLayout.getTag())) {
                                        avatarImageView.setImageResource(R.drawable.ease_group_system_icon);
                                    }
                                }
                            });
                            return;
                        }
                        String type = ((EMGroupExtJsonBean) new Gson().fromJson(extension, EMGroupExtJsonBean.class)).getType();
                        char c = 65535;
                        int hashCode = type.hashCode();
                        if (hashCode != 48) {
                            if (hashCode == 49 && type.equals("1")) {
                                c = 0;
                            }
                        } else if (type.equals("0")) {
                            c = 1;
                        }
                        relativeLayout.post(new Runnable() { // from class: com.xckj.isptchat.adapter.EaseConversationAdapter.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (groupFromServer.getGroupId().equals(relativeLayout.getTag())) {
                                    avatarImageView.setImageResource(R.drawable.ease_group_custom_icon);
                                }
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();
            EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationId);
            TextView textView = viewHolder2.name;
            if (group != null) {
                conversationId = group.getGroupName();
            }
            textView.setText(conversationId);
        } else if (item.getType() == EMConversation.EMConversationType.ChatRoom) {
            viewHolder2.avatarLayout.setTag(conversationId);
            viewHolder2.avatar.setImageResource(R.drawable.ease_group_system_icon);
            EMChatRoom chatRoom = EMClient.getInstance().chatroomManager().getChatRoom(conversationId);
            TextView textView2 = viewHolder2.name;
            if (chatRoom != null && !IsStringUtil.isEmpty(chatRoom.getName())) {
                conversationId = chatRoom.getName();
            }
            textView2.setText(conversationId);
            viewHolder2.motioned.setVisibility(8);
        } else {
            if (!IsStringUtil.isEmpty(extField)) {
                try {
                    JSONObject jSONObject = new JSONObject(extField);
                    String string = jSONObject.getString("to");
                    String string2 = jSONObject.getString("toNick");
                    String string3 = jSONObject.getString("toImg");
                    viewHolder2.name.setText(string2);
                    EaseUserHead easeUserHead = new EaseUserHead(string, string2, string3, "", IsStringUtil.getBadgeColorByUserType(this.mContext, IsStringUtil.getUserType(string)));
                    viewHolder2.avatarLayout.setTag(easeUserHead.getHeadUrl());
                    setUserAvater(this.mContext, inflate, easeUserHead, i);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            } else {
                viewHolder2.name.setText(conversationId);
                viewHolder2.avatar.setImageResource(R.drawable.ease_default_avatar);
            }
            viewHolder2.motioned.setVisibility(8);
        }
        EaseAvatarOptions avatarOptions = EaseUI.getInstance().getAvatarOptions();
        if (avatarOptions != null && (viewHolder2.avatar instanceof EaseImageView)) {
            EaseImageView easeImageView = (EaseImageView) viewHolder2.avatar;
            if (avatarOptions.getAvatarShape() != 0) {
                easeImageView.setShapeType(avatarOptions.getAvatarShape());
            }
            if (avatarOptions.getAvatarBorderWidth() != 0) {
                easeImageView.setBorderWidth(avatarOptions.getAvatarBorderWidth());
            }
            if (avatarOptions.getAvatarBorderColor() != 0) {
                easeImageView.setBorderColor(avatarOptions.getAvatarBorderColor());
            }
            if (avatarOptions.getAvatarRadius() != 0) {
                easeImageView.setRadius(avatarOptions.getAvatarRadius());
            }
        }
        if (item.getUnreadMsgCount() > 0) {
            viewHolder2.unreadLabel.setText(String.valueOf(item.getUnreadMsgCount()));
            viewHolder2.unreadLabel.setVisibility(0);
        } else {
            viewHolder2.unreadLabel.setVisibility(4);
        }
        if (item.getAllMsgCount() != 0) {
            EMMessage lastMessage = item.getLastMessage();
            String stringAttribute = lastMessage.getStringAttribute(EaseConstant.IS_USER_NAME, "");
            Context context = this.mContext;
            viewHolder2.message.setText(EaseSmileUtils.getSmiledText(context, stringAttribute + Constants.COLON_SEPARATOR + EaseCommonUtils.getMessageDigest(lastMessage, this.mContext)), TextView.BufferType.SPANNABLE);
            viewHolder2.time.setText(getTimestampString(new Date(lastMessage.getMsgTime())));
            if (lastMessage.direct() == EMMessage.Direct.SEND && lastMessage.status() == EMMessage.Status.FAIL) {
                viewHolder2.msgState.setVisibility(0);
            } else {
                viewHolder2.msgState.setVisibility(8);
            }
        }
        return inflate;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        if (this.notiyfyByFilter) {
            return;
        }
        this.copyConversationList.clear();
        this.copyConversationList.addAll(this.conversationList);
        this.notiyfyByFilter = false;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        if (this.conversationFilter == null) {
            this.conversationFilter = new ConversationFilter(this.conversationList);
        }
        return this.conversationFilter;
    }

    private String getTimestampString(Date date) {
        long time = new Date(System.currentTimeMillis()).getTime() - date.getTime();
        if (time < 0 || time <= 60000) {
            return "刚刚";
        }
        if (time <= 3600000) {
            int i = (int) (time / 60000);
            return String.valueOf(i) + "分钟前";
        } else if (time <= 86400000) {
            int i2 = (int) (time / 3600000);
            return String.valueOf(i2) + "小时前";
        } else {
            int i3 = (int) (time / 86400000);
            return String.valueOf(i3) + "天前";
        }
    }

    public void setPrimaryColor(int i) {
        this.primaryColor = i;
    }

    public void setSecondaryColor(int i) {
        this.secondaryColor = i;
    }

    public void setTimeColor(int i) {
        this.timeColor = i;
    }

    public void setPrimarySize(int i) {
        this.primarySize = i;
    }

    public void setSecondarySize(int i) {
        this.secondarySize = i;
    }

    public void setTimeSize(float f) {
        this.timeSize = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class ConversationFilter extends Filter {
        List<EMConversation> mOriginalValues;

        public ConversationFilter(List<EMConversation> list) {
            this.mOriginalValues = list;
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (this.mOriginalValues == null) {
                this.mOriginalValues = new ArrayList();
            }
            if (charSequence == null || charSequence.length() == 0) {
                filterResults.values = EaseConversationAdapter.this.copyConversationList;
                filterResults.count = EaseConversationAdapter.this.copyConversationList.size();
            } else {
                if (EaseConversationAdapter.this.copyConversationList.size() > this.mOriginalValues.size()) {
                    this.mOriginalValues = EaseConversationAdapter.this.copyConversationList;
                }
                String charSequence2 = charSequence.toString();
                int size = this.mOriginalValues.size();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < size; i++) {
                    EMConversation eMConversation = this.mOriginalValues.get(i);
                    String conversationId = eMConversation.conversationId();
                    EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationId);
                    if (group != null) {
                        conversationId = group.getGroupName();
                    } else {
                        String extField = eMConversation.getExtField();
                        if (extField != null && !extField.equals("")) {
                            try {
                                conversationId = new JSONObject(extField).getString("toNick");
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    if (conversationId.startsWith(charSequence2)) {
                        arrayList.add(eMConversation);
                    } else {
                        String[] split = conversationId.split(" ");
                        int length = split.length;
                        int length2 = split.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length2) {
                                break;
                            } else if (split[i2].startsWith(charSequence2)) {
                                arrayList.add(eMConversation);
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            EaseConversationAdapter.this.conversationList.clear();
            if (filterResults.values != null) {
                EaseConversationAdapter.this.conversationList.addAll((List) filterResults.values);
            }
            if (filterResults.count > 0) {
                EaseConversationAdapter.this.notiyfyByFilter = true;
                EaseConversationAdapter.this.notifyDataSetChanged();
                return;
            }
            EaseConversationAdapter.this.notifyDataSetInvalidated();
        }
    }

    public void setCvsListHelper(EaseConversationList.EaseConversationListHelper easeConversationListHelper) {
        this.cvsListHelper = easeConversationListHelper;
    }

    private void setUserAvater(Context context, final View view, final EaseUserHead easeUserHead, int i) {
        AvatarImageView avatarImageView;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewWithTag(easeUserHead.getHeadUrl());
        final EMConversation item = getItem(i);
        if ((relativeLayout == null && item == null) || (avatarImageView = (AvatarImageView) relativeLayout.findViewById(R.id.avatar)) == null || IsStringUtil.isEmpty(easeUserHead.getUserName()) || !easeUserHead.getUserId().toLowerCase().equals(item.conversationId().toLowerCase())) {
            return;
        }
        final String replaceAll = easeUserHead.getUserName().replaceAll("（", "(").replaceAll("）", ")");
        while (true) {
            if (!replaceAll.contains("(") && !replaceAll.contains(")")) {
                break;
            }
            int indexOf = replaceAll.indexOf("(");
            int indexOf2 = replaceAll.indexOf(")");
            if (indexOf == -1) {
                replaceAll = replaceAll.replaceAll("\\)", "");
            } else if (indexOf2 == -1) {
                replaceAll = replaceAll.substring(indexOf);
            } else if (indexOf > indexOf2) {
                replaceAll = replaceAll.replaceFirst("\\)", "");
            } else if (indexOf2 > indexOf) {
                replaceAll = replaceAll.substring(0, indexOf) + replaceAll.substring(indexOf2 + 1);
            }
        }
        final String userType = IsStringUtil.getUserType(easeUserHead.getUserId());
        if (!IsStringUtil.isEmpty(easeUserHead.getHeadUrl()) && (easeUserHead.getHeadUrl().startsWith("http://") || easeUserHead.getHeadUrl().startsWith("https://"))) {
            Glide.with(context).load(easeUserHead.getHeadUrl()).placeholder(R.color.white).dontAnimate().fitCenter().transform(new BitmapTransformation[]{new GlideCircleColorTransform(context, 1, context.getResources().getColor(R.color.white))}).into(new GlideDrawableImageViewTarget(avatarImageView) { // from class: com.xckj.isptchat.adapter.EaseConversationAdapter.2
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewWithTag(easeUserHead.getHeadUrl());
                    if (relativeLayout2 == null) {
                        EaseConversationAdapter.this.notifyDataSetChanged();
                        return;
                    }
                    AvatarImageView avatarImageView2 = (AvatarImageView) relativeLayout2.findViewById(R.id.avatar);
                    Log.e("cjqlog", "bean.getUserId() " + easeUserHead.getUserId() + "   item.conversationId() " + item.conversationId());
                    if (avatarImageView2 == null || !easeUserHead.getUserId().toLowerCase().equals(item.conversationId().toLowerCase())) {
                        return;
                    }
                    EaseUserUtils.setTextUserHead(replaceAll, userType, easeUserHead.getBadgeColor(), avatarImageView2);
                }
            });
        } else {
            EaseUserUtils.setTextUserHead(replaceAll, userType, easeUserHead.getBadgeColor(), avatarImageView);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class ViewHolder {
        AvatarImageView avatar;
        RelativeLayout avatarLayout;
        RelativeLayout list_itease_layout;
        TextView message;
        TextView motioned;
        View msgState;
        TextView name;
        TextView time;
        TextView unreadLabel;

        private ViewHolder() {
        }
    }
}