package com.xckj.isptchat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.hyphenate.util.DensityUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.R;
import com.xckj.isptchat.widget.EaseChatExtendMenu;
import java.util.ArrayList;
import java.util.List;

public class EaseChatExtendGridView extends GridView {
    protected Context context;
    private List<EaseChatExtendMenu.ChatMenuItemModel> itemModels;

    public EaseChatExtendGridView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public EaseChatExtendGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.itemModels = new ArrayList();
        init(context, attributeSet);
    }

    public EaseChatExtendGridView(Context context) {
        super(context);
        this.itemModels = new ArrayList();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.context = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.EaseChatExtendMenu);
        int i = obtainStyledAttributes.getInt(R.styleable.EaseChatExtendMenu_numColumns, 4);
        obtainStyledAttributes.recycle();
        setNumColumns(i);
        setStretchMode(2);
        setGravity(16);
        setVerticalSpacing(DensityUtil.dip2px(context, 8.0f));
    }

    public void init() {
        setAdapter((ListAdapter) new ItemAdapter(this.context, this.itemModels));
    }

    public void registerMenuItem(String str, int i, String str2, int i2, EaseChatExtendMenu.EaseChatExtendMenuItemClickListener easeChatExtendMenuItemClickListener) {
        EaseChatExtendMenu.ChatMenuItemModel chatMenuItemModel = new EaseChatExtendMenu.ChatMenuItemModel();
        chatMenuItemModel.name = str;
        chatMenuItemModel.imageRes = i;
        chatMenuItemModel.imageUrl = str2;
        chatMenuItemModel.id = i2;
        chatMenuItemModel.clickListener = easeChatExtendMenuItemClickListener;
        this.itemModels.add(chatMenuItemModel);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class ItemAdapter extends ArrayAdapter<EaseChatExtendMenu.ChatMenuItemModel> {
        private Context context;

        public ItemAdapter(Context context, List<EaseChatExtendMenu.ChatMenuItemModel> list) {
            super(context, 1, list);
            this.context = context;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            final EaseChatExtendMenu.ChatMenuItemModel item = getItem(i);
            if (item == null) {
                return view;
            }
            if (view == null) {
                view = new ChatMenuItem(this.context);
            }
            ChatMenuItem chatMenuItem = (ChatMenuItem) view;
            if (!IsStringUtil.isEmpty(item.imageUrl)) {
                chatMenuItem.setImage(item.imageUrl);
            } else {
                chatMenuItem.setImage(item.imageRes);
            }
            chatMenuItem.setText(item.name);
            chatMenuItem.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.EaseChatExtendGridView.ItemAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (item.clickListener != null) {
                        item.clickListener.onClick(item.id, view2);
                    }
                }
            });
            return view;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class ChatMenuItem extends LinearLayout {
        private Context context;
        private ImageView imageView;
        private TextView textView;

        public ChatMenuItem(Context context, AttributeSet attributeSet, int i) {
            this(context, attributeSet);
        }

        public ChatMenuItem(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.context = context;
            init(context, attributeSet);
        }

        public ChatMenuItem(Context context) {
            super(context);
            this.context = context;
            init(context, null);
        }

        private void init(Context context, AttributeSet attributeSet) {
            LayoutInflater.from(context).inflate(R.layout.ease_chat_menu_item, this);
            this.imageView = (ImageView) findViewById(R.id.image);
            this.textView = (TextView) findViewById(R.id.text);
        }

        public void setImage(int i) {
            this.imageView.setBackgroundResource(i);
        }

        public void setImage(String str) {
            Glide.with(this.context).load(str).placeholder(R.drawable.ease_chat_image).error(R.drawable.ease_chat_image).crossFade().into(this.imageView);
        }

        public void setText(int i) {
            this.textView.setText(i);
        }

        public void setText(String str) {
            this.textView.setText(str);
        }
    }
}