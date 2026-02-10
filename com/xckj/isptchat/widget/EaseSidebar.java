package com.xckj.isptchat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import android.widget.TextView;
import com.hyphenate.util.DensityUtil;
import com.xckj.isptchat.R;

public class EaseSidebar extends View {
    private Context context;
    private TextView header;
    private float height;
    private ListView mListView;
    private Paint paint;
    private SectionIndexer sectionIndex;
    private String[] sections;

    public void setListView(ListView listView) {
        this.mListView = listView;
    }

    public EaseSidebar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.sectionIndex = null;
        this.context = context;
        init();
    }

    private void init() {
        this.sections = new String[]{this.context.getString(R.string.search_new), "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(Color.parseColor("#8C8C8C"));
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setTextSize(DensityUtil.sp2px(this.context, 10.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        int height = getHeight();
        String[] strArr = this.sections;
        this.height = height / strArr.length;
        int length = strArr.length;
        while (true) {
            length--;
            if (length <= -1) {
                return;
            }
            canvas.drawText(this.sections[length], width, this.height * (length + 1), this.paint);
        }
    }

    private int sectionForPoint(float f) {
        int i = (int) (f / this.height);
        if (i < 0) {
            i = 0;
        }
        String[] strArr = this.sections;
        return i > strArr.length + (-1) ? strArr.length - 1 : i;
    }

    private void setHeaderTextAndscroll(MotionEvent motionEvent) {
        if (this.mListView == null) {
            return;
        }
        String str = this.sections[sectionForPoint(motionEvent.getY())];
        this.header.setText(str);
        ListAdapter adapter = this.mListView.getAdapter();
        if (this.sectionIndex == null) {
            if (adapter instanceof HeaderViewListAdapter) {
                this.sectionIndex = (SectionIndexer) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else if (adapter instanceof SectionIndexer) {
                this.sectionIndex = (SectionIndexer) adapter;
            } else {
                throw new RuntimeException("listview sets adapter does not implement SectionIndexer interface");
            }
        }
        String[] strArr = (String[]) this.sectionIndex.getSections();
        try {
            int length = strArr.length;
            while (true) {
                length--;
                if (length <= -1) {
                    return;
                }
                if (strArr[length].equals(str)) {
                    this.mListView.setSelection(this.sectionIndex.getPositionForSection(length));
                    return;
                }
            }
        } catch (Exception e) {
            Log.e("setHeaderTextAndScroll", e.getMessage());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.header == null) {
                this.header = (TextView) ((View) getParent()).findViewById(R.id.floating_header);
            }
            setHeaderTextAndscroll(motionEvent);
            this.header.setVisibility(0);
            setBackgroundResource(R.drawable.ease_sidebar_background_pressed);
            return true;
        } else if (action == 1) {
            this.header.setVisibility(4);
            setBackgroundColor(0);
            return true;
        } else if (action == 2) {
            setHeaderTextAndscroll(motionEvent);
            return true;
        } else if (action == 3) {
            this.header.setVisibility(4);
            setBackgroundColor(0);
            return true;
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }
}