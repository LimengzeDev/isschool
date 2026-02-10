package com.xckj.isptchat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.Glide;
import com.xckj.isptchat.R;
import java.util.ArrayList;
import java.util.List;

public class EaseChatExtendMenu extends ViewPager {
    private final int GRID_MAX_COLUMN;
    protected Context context;
    private int gridViewColumns;
    private List<ChatMenuItemModel> itemModels;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class ChatMenuItemModel {
        EaseChatExtendMenuItemClickListener clickListener;
        int id;
        int imageRes;
        String imageUrl;
        String name;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseChatExtendMenuItemClickListener {
        void onClick(int i, View view);
    }

    public EaseChatExtendMenu(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public EaseChatExtendMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.GRID_MAX_COLUMN = 4;
        this.itemModels = new ArrayList();
        init(context, attributeSet);
    }

    public EaseChatExtendMenu(Context context) {
        super(context);
        this.GRID_MAX_COLUMN = 4;
        this.itemModels = new ArrayList();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.context = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.EaseChatExtendMenu);
        this.gridViewColumns = obtainStyledAttributes.getInt(R.styleable.EaseChatExtendMenu_numColumns, 4);
        obtainStyledAttributes.recycle();
    }

    public void init() {
        setAdapter(new ExtendPagerAdapter(this.context, this.itemModels));
    }

    public void registerMenuItem(String str, int i, String str2, int i2, EaseChatExtendMenuItemClickListener easeChatExtendMenuItemClickListener) {
        ChatMenuItemModel chatMenuItemModel = new ChatMenuItemModel();
        chatMenuItemModel.name = str;
        chatMenuItemModel.imageRes = i;
        chatMenuItemModel.imageUrl = str2;
        chatMenuItemModel.id = i2;
        chatMenuItemModel.clickListener = easeChatExtendMenuItemClickListener;
        this.itemModels.add(chatMenuItemModel);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class ExtendPagerAdapter extends PagerAdapter {
        private Context context;
        private List<GridView> gridList = new ArrayList();
        private List<View> testList = new ArrayList();

        public int getItemPosition(Object obj) {
            return -2;
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            return viewGroup;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return false;
        }

        public ExtendPagerAdapter(Context context, List<ChatMenuItemModel> list) {
            int size = list.size() % EaseChatExtendMenu.this.gridViewColumns == 0 ? list.size() / EaseChatExtendMenu.this.gridViewColumns : (list.size() / EaseChatExtendMenu.this.gridViewColumns) + 1;
            for (int i = 0; i < size; i++) {
                TextView textView = new TextView(context);
                textView.setText("asdasdf");
                this.testList.add(textView);
            }
            this.context = context;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        public int getCount() {
            return this.gridList.size();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    class ChatMenuItem extends LinearLayout {
        private ImageView imageView;
        private TextView textView;

        public ChatMenuItem(EaseChatExtendMenu easeChatExtendMenu, Context context, AttributeSet attributeSet, int i) {
            this(context, attributeSet);
        }

        public ChatMenuItem(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            init(context, attributeSet);
        }

        public ChatMenuItem(Context context) {
            super(context);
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
            Glide.with(EaseChatExtendMenu.this.context).load(str).placeholder(R.drawable.ease_chat_image).error(R.drawable.ease_chat_image).crossFade().into(this.imageView);
        }

        public void setText(int i) {
            this.textView.setText(i);
        }

        public void setText(String str) {
            this.textView.setText(str);
        }
    }
}