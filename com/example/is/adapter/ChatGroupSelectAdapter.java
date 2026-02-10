package com.example.is.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.R;
import com.google.gson.Gson;
import com.hyphenate.chat.EMGroup;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.bean.EMGroupExtJsonBean;
import java.util.ArrayList;

public class ChatGroupSelectAdapter extends BaseAdapter {
    private ArrayList<EMGroup> list;
    private Context mContext;
    private ArrayList<EMGroup> selectList = new ArrayList<>();

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public Object[] getSections() {
        return null;
    }

    public ChatGroupSelectAdapter(Context context, ArrayList<EMGroup> arrayList) {
        this.list = arrayList;
        this.mContext = context;
    }

    public void updateListView(ArrayList<EMGroup> arrayList) {
        this.list = arrayList;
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

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d7, code lost:
        r11.iv_head.setImageResource(com.example.is.R.drawable.ease_group_system_icon);
     */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        final ViewHolder viewHolder;
        final EMGroup eMGroup = this.list.get(i);
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = LayoutInflater.from(this.mContext).inflate(R.layout.all_chat_group_item, (ViewGroup) null);
            viewHolder.layout = (RelativeLayout) view2.findViewById(R.id.layout);
            viewHolder.iv_head = (ImageView) view2.findViewById(R.id.user_head);
            viewHolder.tv_name = (TextView) view2.findViewById(R.id.txt_user_name);
            viewHolder.checkLayout = (RelativeLayout) view2.findViewById(R.id.check_layout);
            viewHolder.checkView = (CheckBox) view2.findViewById(R.id.check_view);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.tv_name.setText(eMGroup.getGroupName());
        viewHolder.iv_head.setImageResource(R.drawable.ease_group_system_icon);
        viewHolder.iv_head.setTag(eMGroup.getGroupId());
        String extension = eMGroup.getExtension();
        try {
            if (IsStringUtil.isEmpty(extension)) {
                viewHolder.iv_head.setImageResource(R.drawable.ease_group_system_icon);
            } else {
                Gson gson = new Gson();
                Log.e("cjqlog", "getView " + extension);
                String type = ((EMGroupExtJsonBean) gson.fromJson(extension, EMGroupExtJsonBean.class)).getType();
                char c = 65535;
                int hashCode = type.hashCode();
                if (hashCode != 48) {
                    if (hashCode == 49 && type.equals("1")) {
                        c = 0;
                    }
                } else if (type.equals("0")) {
                    c = 1;
                }
                viewHolder.iv_head.setImageResource(R.drawable.ease_group_custom_icon);
            }
        } catch (Exception unused) {
            viewHolder.iv_head.setImageResource(R.drawable.ease_group_system_icon);
        }
        viewHolder.checkLayout.setVisibility(0);
        if (this.selectList.contains(eMGroup)) {
            viewHolder.checkView.setChecked(true);
        } else {
            viewHolder.checkView.setChecked(false);
        }
        viewHolder.layout.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.ChatGroupSelectAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ChatGroupSelectAdapter.this.m264lambda$getView$0$comexampleisadapterChatGroupSelectAdapter(viewHolder, eMGroup, view3);
            }
        });
        viewHolder.checkView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.ChatGroupSelectAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ChatGroupSelectAdapter.this.m265lambda$getView$1$comexampleisadapterChatGroupSelectAdapter(viewHolder, eMGroup, view3);
            }
        });
        return view2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$0$com-example-is-adapter-ChatGroupSelectAdapter  reason: not valid java name */
    public /* synthetic */ void m264lambda$getView$0$comexampleisadapterChatGroupSelectAdapter(ViewHolder viewHolder, EMGroup eMGroup, View view) {
        if (viewHolder.checkView.isChecked()) {
            this.selectList.remove(eMGroup);
            viewHolder.checkView.setChecked(false);
            return;
        }
        this.selectList.add(eMGroup);
        viewHolder.checkView.setChecked(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$getView$1$com-example-is-adapter-ChatGroupSelectAdapter  reason: not valid java name */
    public /* synthetic */ void m265lambda$getView$1$comexampleisadapterChatGroupSelectAdapter(ViewHolder viewHolder, EMGroup eMGroup, View view) {
        if (!viewHolder.checkView.isChecked()) {
            this.selectList.remove(eMGroup);
        } else {
            this.selectList.add(eMGroup);
        }
    }

    public ArrayList<EMGroup> getSelectList() {
        return this.selectList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class ViewHolder {
        RelativeLayout checkLayout;
        CheckBox checkView;
        ImageView iv_head;
        RelativeLayout layout;
        TextView tv_name;

        ViewHolder() {
        }
    }
}