package com.xckj.isptchat.widget.emojicon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.hyphenate.util.DensityUtil;
import com.xckj.isptchat.R;
import java.util.ArrayList;
import java.util.List;

public class EaseEmojiconScrollTabBar extends RelativeLayout {
    private Context context;
    private EaseScrollTabBarItemClickListener itemClickListener;
    private HorizontalScrollView scrollView;
    private LinearLayout tabContainer;
    private List<ImageView> tabList;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseScrollTabBarItemClickListener {
        void onItemClick(int i);
    }

    public EaseEmojiconScrollTabBar(Context context) {
        this(context, null);
    }

    public EaseEmojiconScrollTabBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public EaseEmojiconScrollTabBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.tabList = new ArrayList();
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.context = context;
        LayoutInflater.from(context).inflate(R.layout.ease_widget_emojicon_tab_bar, this);
        this.scrollView = (HorizontalScrollView) findViewById(R.id.scroll_view);
        this.tabContainer = (LinearLayout) findViewById(R.id.tab_container);
    }

    public void addTab(int i) {
        View inflate = View.inflate(this.context, R.layout.ease_scroll_tab_item, null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_icon);
        imageView.setImageResource(i);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(DensityUtil.dip2px(this.context, 60), -1));
        this.tabContainer.addView(inflate);
        this.tabList.add(imageView);
        final int size = this.tabList.size() - 1;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.emojicon.EaseEmojiconScrollTabBar.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EaseEmojiconScrollTabBar.this.itemClickListener != null) {
                    EaseEmojiconScrollTabBar.this.itemClickListener.onItemClick(size);
                }
            }
        });
    }

    public void removeTab(int i) {
        this.tabContainer.removeViewAt(i);
        this.tabList.remove(i);
    }

    public void selectedTo(int i) {
        scrollTo(i);
        for (int i2 = 0; i2 < this.tabList.size(); i2++) {
            if (i == i2) {
                this.tabList.get(i2).setBackgroundColor(getResources().getColor(R.color.emojicon_tab_selected));
            } else {
                this.tabList.get(i2).setBackgroundColor(getResources().getColor(R.color.emojicon_tab_nomal));
            }
        }
    }

    private void scrollTo(final int i) {
        if (i < this.tabContainer.getChildCount()) {
            this.scrollView.post(new Runnable() { // from class: com.xckj.isptchat.widget.emojicon.EaseEmojiconScrollTabBar.2
                @Override // java.lang.Runnable
                public void run() {
                    int scrollX = EaseEmojiconScrollTabBar.this.tabContainer.getScrollX();
                    int x = (int) ViewCompat.getX(EaseEmojiconScrollTabBar.this.tabContainer.getChildAt(i));
                    if (x < scrollX) {
                        EaseEmojiconScrollTabBar.this.scrollView.scrollTo(x, 0);
                        return;
                    }
                    int width = x + EaseEmojiconScrollTabBar.this.tabContainer.getChildAt(i).getWidth();
                    int width2 = scrollX + EaseEmojiconScrollTabBar.this.scrollView.getWidth();
                    if (width > width2) {
                        EaseEmojiconScrollTabBar.this.scrollView.scrollTo(width - width2, 0);
                    }
                }
            });
        }
    }

    public void setTabBarItemClickListener(EaseScrollTabBarItemClickListener easeScrollTabBarItemClickListener) {
        this.itemClickListener = easeScrollTabBarItemClickListener;
    }
}