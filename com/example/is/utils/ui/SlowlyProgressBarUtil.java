package com.example.is.utils.ui;

import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

public class SlowlyProgressBarUtil {
    private static final int StartAnimation = 18;
    private Handler handler;
    private int phoneWidth;
    private View view;
    private int thisWidth = 0;
    private int thisSpeed = 0;
    private int progress = 0;
    private int record = 0;
    private int width = 10;
    private int height = 3;
    private boolean isStart = false;
    private int i = 0;
    private List<Integer> progressQuery = new ArrayList();
    private List<Integer> speedQuery = new ArrayList();

    static /* synthetic */ int access$308(SlowlyProgressBarUtil slowlyProgressBarUtil) {
        int i = slowlyProgressBarUtil.i;
        slowlyProgressBarUtil.i = i + 1;
        return i;
    }

    public SlowlyProgressBarUtil(View view, int i) {
        this.phoneWidth = 0;
        initHandler();
        this.phoneWidth = i;
        this.view = view;
        if (view.getVisibility() != 0) {
            this.view.setVisibility(0);
        }
        view.setLayoutParams(new LinearLayout.LayoutParams(0, this.height * 3));
    }

    public void destroy() {
        List<Integer> list = this.progressQuery;
        if (list != null) {
            list.clear();
            this.progressQuery = null;
        }
        List<Integer> list2 = this.speedQuery;
        if (list2 != null) {
            list2.clear();
            this.speedQuery = null;
        }
        this.view = null;
        this.handler.removeCallbacksAndMessages(null);
        this.handler = null;
    }

    public void setProgress(int i) {
        if (i > 100 || i <= 0) {
            return;
        }
        this.width = (i * this.phoneWidth) / 100;
        int size = this.progressQuery.size();
        if (size != 0) {
            size = this.progressQuery.get(size - 1).intValue();
        }
        int i2 = this.width;
        int i3 = i2 - size;
        int i4 = i3 > 100 ? (int) ((i3 * 2) / 100.0d) : 2;
        this.progressQuery.add(Integer.valueOf(i2));
        this.speedQuery.add(Integer.valueOf(i4));
        if (this.isStart) {
            return;
        }
        this.isStart = true;
        this.handler.sendEmptyMessage(18);
    }

    public SlowlyProgressBarUtil setViewHeight(int i) {
        this.height = i;
        return this;
    }

    private void initHandler() {
        this.handler = new Handler() { // from class: com.example.is.utils.ui.SlowlyProgressBarUtil.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 18) {
                    return;
                }
                if (SlowlyProgressBarUtil.this.progress >= SlowlyProgressBarUtil.this.thisWidth) {
                    if (SlowlyProgressBarUtil.this.progressQuery.size() == SlowlyProgressBarUtil.this.i) {
                        if (SlowlyProgressBarUtil.this.progress >= 100) {
                            SlowlyProgressBarUtil.this.view.setVisibility(8);
                        }
                        SlowlyProgressBarUtil.this.isStart = false;
                        return;
                    }
                    SlowlyProgressBarUtil slowlyProgressBarUtil = SlowlyProgressBarUtil.this;
                    slowlyProgressBarUtil.thisWidth = ((Integer) slowlyProgressBarUtil.progressQuery.get(SlowlyProgressBarUtil.this.i)).intValue();
                    SlowlyProgressBarUtil slowlyProgressBarUtil2 = SlowlyProgressBarUtil.this;
                    slowlyProgressBarUtil2.thisSpeed = ((Integer) slowlyProgressBarUtil2.speedQuery.get(SlowlyProgressBarUtil.this.i)).intValue();
                    SlowlyProgressBarUtil.access$308(SlowlyProgressBarUtil.this);
                }
                SlowlyProgressBarUtil slowlyProgressBarUtil3 = SlowlyProgressBarUtil.this;
                slowlyProgressBarUtil3.move(slowlyProgressBarUtil3.thisSpeed, SlowlyProgressBarUtil.this.view.getLayoutParams().width);
                SlowlyProgressBarUtil.this.handler.sendEmptyMessageDelayed(18, 1L);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void move(int i, int i2) {
        if (i > 9) {
            i = 9;
        }
        int i3 = this.record * i;
        this.progress = i3;
        if (i3 >= i2) {
            this.view.setLayoutParams(new LinearLayout.LayoutParams(this.progress, this.height * 3));
        }
        this.record++;
    }
}