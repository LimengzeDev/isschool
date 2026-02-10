package com.xckj.base.Utils.thirdparty.dateTimePicker;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.thirdparty.dateTimePicker.LineConfig;
import com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class DateTimePicker extends WheelPicker {
    public static final int HOUR_12 = 4;
    public static final int HOUR_24 = 3;
    public static final int MONTH_DAY = 2;
    public static final int NONE = -1;
    public static final int YEAR_MONTH = 1;
    public static final int YEAR_MONTH_DAY = 0;
    private int dateMode;
    private String dayLabel;
    private ArrayList<String> days;
    private int endDay;
    private int endHour;
    private int endMinute;
    private int endMonth;
    private int endYear;
    private String hourLabel;
    private ArrayList<String> hours;
    private String minuteLabel;
    private ArrayList<String> minutes;
    private String monthLabel;
    private ArrayList<String> months;
    private OnDateTimePickListener onDateTimePickListener;
    private OnWheelListener onWheelListener;
    private int selectedDayIndex;
    private String selectedHour;
    private int selectedHourIndex;
    private String selectedMinute;
    private int selectedMinuteIndex;
    private int selectedMonthIndex;
    private int selectedYearIndex;
    private int startDay;
    private int startHour;
    private int startMinute;
    private int startMonth;
    private int startYear;
    private int stepHour;
    private int stepMinute;
    private int timeMode;
    private String yearLabel;
    private ArrayList<String> years;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public @interface DateMode {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    protected interface OnDateTimePickListener {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnMonthDayTimePickListener extends OnDateTimePickListener {
        void onDateTimePicked(String str, String str2, String str3, String str4);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnTimePickListener extends OnDateTimePickListener {
        void onDateTimePicked(String str, String str2);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnWheelListener {
        void onDayWheeled(int i, String str);

        void onHourWheeled(int i, String str);

        void onMinuteWheeled(int i, String str);

        void onMonthWheeled(int i, String str);

        void onYearWheeled(int i, String str);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnYearMonthDayTimePickListener extends OnDateTimePickListener {
        void onDateTimePicked(String str, String str2, String str3, String str4, String str5);
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnYearMonthTimePickListener extends OnDateTimePickListener {
        void onDateTimePicked(String str, String str2, String str3, String str4);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public @interface TimeMode {
    }

    public DateTimePicker(Activity activity, int i) {
        this(activity, 0, i);
    }

    public DateTimePicker(Activity activity, int i, int i2) {
        super(activity);
        this.years = new ArrayList<>();
        this.months = new ArrayList<>();
        this.days = new ArrayList<>();
        this.hours = new ArrayList<>();
        this.minutes = new ArrayList<>();
        this.yearLabel = "年";
        this.monthLabel = "月";
        this.dayLabel = "日";
        this.hourLabel = "时";
        this.minuteLabel = "分";
        this.selectedYearIndex = 0;
        this.selectedMonthIndex = 0;
        this.selectedDayIndex = 0;
        this.selectedHourIndex = 0;
        this.selectedMinuteIndex = 0;
        this.selectedHour = "";
        this.selectedMinute = "";
        this.dateMode = 0;
        this.timeMode = 3;
        this.startYear = 2010;
        this.startMonth = 1;
        this.startDay = 1;
        this.endYear = 2020;
        this.endMonth = 12;
        this.endDay = 31;
        this.startMinute = 0;
        this.endMinute = 59;
        this.stepMinute = 1;
        this.stepHour = 1;
        if (i == -1 && i2 == -1) {
            throw new IllegalArgumentException("The modes are NONE at the same time");
        }
        if (i == 0 && i2 != -1) {
            if (this.screenWidthPixels < 720) {
                this.textSize = 14;
            } else if (this.screenWidthPixels < 480) {
                this.textSize = 12;
            }
        }
        this.dateMode = i;
        if (i2 == 4) {
            this.startHour = 1;
            this.endHour = 12;
        } else {
            this.startHour = 0;
            this.endHour = 23;
        }
        this.timeMode = i2;
    }

    public void setDateRangeStart(int i, int i2, int i3) {
        if (this.dateMode == -1) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        this.startYear = i;
        this.startMonth = i2;
        this.startDay = i3;
    }

    public void setDateRangeEnd(int i, int i2, int i3) {
        if (this.dateMode == -1) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        this.endYear = i;
        this.endMonth = i2;
        this.endDay = i3;
        initYearData();
    }

    public void setDateRangeStart(int i, int i2) {
        int i3 = this.dateMode;
        if (i3 == -1) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        if (i3 == 0) {
            throw new IllegalArgumentException("Not support year/month/day mode");
        }
        if (i3 == 1) {
            this.startYear = i;
            this.startMonth = i2;
        } else if (i3 == 2) {
            int i4 = Calendar.getInstance(Locale.CHINA).get(1);
            this.endYear = i4;
            this.startYear = i4;
            this.startMonth = i;
            this.startDay = i2;
        }
    }

    public void setDateRangeEnd(int i, int i2) {
        int i3 = this.dateMode;
        if (i3 == -1) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        if (i3 == 0) {
            throw new IllegalArgumentException("Not support year/month/day mode");
        }
        if (i3 == 1) {
            this.endYear = i;
            this.endMonth = i2;
        } else if (i3 == 2) {
            this.endMonth = i;
            this.endDay = i2;
        }
        initYearData();
    }

    public void setTimeRangeStart(int i, int i2) {
        int i3 = this.timeMode;
        if (i3 == -1) {
            throw new IllegalArgumentException("Time mode invalid");
        }
        boolean z = false;
        boolean z2 = true;
        z = (i < 0 || i2 < 0 || i2 > 59) ? true : true;
        if (i3 == 4 && (i == 0 || i > 12)) {
            z = true;
        }
        if (i3 != 3 || i < 24) {
            z2 = z;
        }
        if (z2) {
            throw new IllegalArgumentException("Time out of range");
        }
        this.startHour = i;
        this.startMinute = i2;
    }

    public void setTimeRangeEnd(int i, int i2) {
        int i3 = this.timeMode;
        if (i3 == -1) {
            throw new IllegalArgumentException("Time mode invalid");
        }
        boolean z = false;
        boolean z2 = true;
        z = (i < 0 || i2 < 0 || i2 > 59) ? true : true;
        if (i3 == 4 && (i == 0 || i > 12)) {
            z = true;
        }
        if (i3 != 3 || i < 24) {
            z2 = z;
        }
        if (z2) {
            throw new IllegalArgumentException("Time out of range");
        }
        this.endHour = i;
        this.endMinute = i2;
        initHourData();
    }

    public void setLabel(String str, String str2, String str3, String str4, String str5) {
        this.yearLabel = str;
        this.monthLabel = str2;
        this.dayLabel = str3;
        this.hourLabel = str4;
        this.minuteLabel = str5;
    }

    public void setSelectedItem(int i, int i2, int i3, int i4, int i5) {
        if (this.dateMode != 0) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        changeMonthData(i);
        changeDayData(i, i2);
        this.selectedYearIndex = findItemIndex(this.years, i);
        this.selectedMonthIndex = findItemIndex(this.months, i2);
        this.selectedDayIndex = findItemIndex(this.days, i3);
        if (this.timeMode != -1) {
            this.selectedHour = fillZero(i4);
            this.selectedMinute = fillZero(i5);
            if (this.hours.size() == 0) {
                initHourData();
            }
            this.selectedHourIndex = findItemIndex(this.hours, i4);
            changeMinuteData(i4);
            this.selectedMinuteIndex = findItemIndex(this.minutes, i5);
        }
    }

    public void setSelectedItem(int i, int i2, int i3, int i4) {
        int i5 = this.dateMode;
        if (i5 == 0) {
            throw new IllegalArgumentException("Date mode invalid");
        }
        if (i5 == 2) {
            int i6 = Calendar.getInstance(Locale.CHINA).get(1);
            this.endYear = i6;
            this.startYear = i6;
            changeMonthData(i6);
            changeDayData(i6, i);
            this.selectedMonthIndex = findItemIndex(this.months, i);
            this.selectedDayIndex = findItemIndex(this.days, i2);
        } else if (i5 == 1) {
            changeMonthData(i);
            this.selectedYearIndex = findItemIndex(this.years, i);
            this.selectedMonthIndex = findItemIndex(this.months, i2);
        }
        if (this.timeMode != -1) {
            this.selectedHour = fillZero(i3);
            this.selectedMinute = fillZero(i4);
        }
    }

    public void setOnWheelListener(OnWheelListener onWheelListener) {
        this.onWheelListener = onWheelListener;
    }

    public void setOnDateTimePickListener(OnDateTimePickListener onDateTimePickListener) {
        this.onDateTimePickListener = onDateTimePickListener;
    }

    public String getSelectedYear() {
        int i = this.dateMode;
        if (i == 0 || i == 1) {
            if (this.years.size() <= this.selectedYearIndex) {
                this.selectedYearIndex = this.years.size() - 1;
            }
            return this.years.get(this.selectedYearIndex);
        }
        return "";
    }

    public String getSelectedMonth() {
        if (this.dateMode != -1) {
            if (this.months.size() <= this.selectedMonthIndex) {
                this.selectedMonthIndex = this.months.size() - 1;
            }
            return this.months.get(this.selectedMonthIndex);
        }
        return "";
    }

    public String getSelectedDay() {
        int i = this.dateMode;
        if (i == 0 || i == 2) {
            if (this.days.size() <= this.selectedDayIndex) {
                this.selectedDayIndex = this.days.size() - 1;
            }
            return this.days.get(this.selectedDayIndex);
        }
        return "";
    }

    public String getSelectedHour() {
        return this.timeMode != -1 ? this.selectedHour : "";
    }

    public String getSelectedMinute() {
        return this.timeMode != -1 ? this.selectedMinute : "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog
    public View makeCenterView() {
        int i;
        LinearLayout.LayoutParams layoutParams;
        int i2 = this.dateMode;
        if ((i2 == 0 || i2 == 1) && this.years.size() == 0) {
            initYearData();
        }
        if (this.dateMode != -1 && this.months.size() == 0) {
            changeMonthData(trimZero(getSelectedYear()));
        }
        int i3 = this.dateMode;
        if ((i3 == 0 || i3 == 2) && this.days.size() == 0) {
            if (this.dateMode == 0) {
                i = trimZero(getSelectedYear());
            } else {
                i = Calendar.getInstance(Locale.CHINA).get(1);
            }
            changeDayData(i, trimZero(getSelectedMonth()));
        }
        if (this.timeMode != -1 && this.hours.size() == 0) {
            initHourData();
        }
        if (this.timeMode != -1 && this.minutes.size() == 0) {
            changeMinuteData(trimZero(this.selectedHour));
        }
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int i4 = this.dateMode;
        if (i4 != -1 && this.timeMode != -1) {
            linearLayout.setWeightSum(5.0f);
        } else if (i4 == 0) {
            linearLayout.setWeightSum(3.0f);
        } else {
            linearLayout.setWeightSum(2.0f);
        }
        if (this.weightEnable) {
            layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
        } else {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (this.wheelModeEnable) {
            WheelView wheelView = new WheelView(this.activity);
            final WheelView wheelView2 = new WheelView(this.activity);
            final WheelView wheelView3 = new WheelView(this.activity);
            final WheelView wheelView4 = new WheelView(this.activity);
            final WheelView wheelView5 = new WheelView(this.activity);
            int i5 = this.dateMode;
            if (i5 == 0 || i5 == 1) {
                wheelView.setCanLoop(this.canLoop);
                wheelView.setTextSize(this.textSize);
                wheelView.setSelectedTextColor(this.textColorFocus);
                wheelView.setUnSelectedTextColor(this.textColorNormal);
                wheelView.setLineConfig(this.lineConfig);
                wheelView.setAdapter(new ArrayWheelAdapter(this.years));
                wheelView.setCurrentItem(this.selectedYearIndex);
                wheelView.setDividerType(LineConfig.DividerType.FILL);
                wheelView.setLayoutParams(layoutParams);
                wheelView.setOnItemPickListener(new OnItemPickListener<String>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.1
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.OnItemPickListener
                    public void onItemPicked(int i6, String str) {
                        DateTimePicker.this.selectedYearIndex = i6;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onYearWheeled(DateTimePicker.this.selectedYearIndex, str);
                        }
                        if (DateTimePicker.this.canLinkage) {
                            DateTimePicker.this.selectedMonthIndex = 0;
                            DateTimePicker.this.selectedDayIndex = 0;
                            int trimZero = DateTimePicker.this.trimZero(str);
                            DateTimePicker.this.changeMonthData(trimZero);
                            wheelView2.setAdapter(new ArrayWheelAdapter(DateTimePicker.this.months));
                            wheelView2.setCurrentItem(DateTimePicker.this.selectedMonthIndex);
                            DateTimePicker dateTimePicker = DateTimePicker.this;
                            dateTimePicker.changeDayData(trimZero, dateTimePicker.trimZero((String) dateTimePicker.months.get(DateTimePicker.this.selectedMonthIndex)));
                            wheelView3.setAdapter(new ArrayWheelAdapter(DateTimePicker.this.days));
                            wheelView3.setCurrentItem(DateTimePicker.this.selectedDayIndex);
                        }
                    }
                });
                linearLayout.addView(wheelView);
                if (!IsStringUtil.isEmpty(this.yearLabel)) {
                    TextView textView = new TextView(this.activity);
                    textView.setLayoutParams(layoutParams2);
                    textView.setTextColor(this.textColorFocus);
                    textView.setTextSize(this.textSize);
                    textView.setText(this.yearLabel);
                    linearLayout.addView(textView);
                }
            }
            if (this.dateMode != -1) {
                wheelView2.setCanLoop(this.canLoop);
                wheelView2.setTextSize(this.textSize);
                wheelView2.setSelectedTextColor(this.textColorFocus);
                wheelView2.setUnSelectedTextColor(this.textColorNormal);
                wheelView2.setAdapter(new ArrayWheelAdapter(this.months));
                wheelView2.setLineConfig(this.lineConfig);
                wheelView2.setCurrentItem(this.selectedMonthIndex);
                wheelView2.setDividerType(LineConfig.DividerType.FILL);
                wheelView2.setLayoutParams(layoutParams);
                wheelView2.setOnItemPickListener(new OnItemPickListener<String>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.2
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.OnItemPickListener
                    public void onItemPicked(int i6, String str) {
                        int i7;
                        DateTimePicker.this.selectedMonthIndex = i6;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onMonthWheeled(DateTimePicker.this.selectedMonthIndex, str);
                        }
                        if (DateTimePicker.this.dateMode == 0 || DateTimePicker.this.dateMode == 2) {
                            DateTimePicker.this.selectedDayIndex = 0;
                            if (DateTimePicker.this.dateMode == 0) {
                                DateTimePicker dateTimePicker = DateTimePicker.this;
                                i7 = dateTimePicker.trimZero(dateTimePicker.getSelectedYear());
                            } else {
                                i7 = Calendar.getInstance(Locale.CHINA).get(1);
                            }
                            DateTimePicker dateTimePicker2 = DateTimePicker.this;
                            dateTimePicker2.changeDayData(i7, dateTimePicker2.trimZero(str));
                            wheelView3.setAdapter(new ArrayWheelAdapter(DateTimePicker.this.days));
                            wheelView3.setCurrentItem(DateTimePicker.this.selectedDayIndex);
                        }
                    }
                });
                linearLayout.addView(wheelView2);
                if (!IsStringUtil.isEmpty(this.monthLabel)) {
                    TextView textView2 = new TextView(this.activity);
                    textView2.setLayoutParams(layoutParams2);
                    textView2.setTextColor(this.textColorFocus);
                    textView2.setTextSize(this.textSize);
                    textView2.setText(this.monthLabel);
                    linearLayout.addView(textView2);
                }
            }
            int i6 = this.dateMode;
            if (i6 == 0 || i6 == 2) {
                wheelView3.setCanLoop(this.canLoop);
                wheelView3.setTextSize(this.textSize);
                wheelView3.setSelectedTextColor(this.textColorFocus);
                wheelView3.setUnSelectedTextColor(this.textColorNormal);
                wheelView3.setAdapter(new ArrayWheelAdapter(this.days));
                wheelView3.setCurrentItem(this.selectedDayIndex);
                wheelView3.setLineConfig(this.lineConfig);
                wheelView3.setDividerType(LineConfig.DividerType.FILL);
                wheelView3.setLayoutParams(layoutParams);
                wheelView3.setOnItemPickListener(new OnItemPickListener<String>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.3
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.OnItemPickListener
                    public void onItemPicked(int i7, String str) {
                        DateTimePicker.this.selectedDayIndex = i7;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onDayWheeled(i7, str);
                        }
                        if (DateTimePicker.this.canLinkage) {
                            DateTimePicker.this.initHourData();
                            wheelView4.setAdapter(new ArrayWheelAdapter(DateTimePicker.this.hours));
                        }
                    }
                });
                linearLayout.addView(wheelView3);
                if (!IsStringUtil.isEmpty(this.dayLabel)) {
                    TextView textView3 = new TextView(this.activity);
                    textView3.setLayoutParams(layoutParams2);
                    textView3.setTextColor(this.textColorFocus);
                    textView3.setTextSize(this.textSize);
                    textView3.setText(this.dayLabel);
                    linearLayout.addView(textView3);
                }
            }
            if (this.timeMode != -1) {
                wheelView4.setCanLoop(this.canLoop);
                wheelView4.setTextSize(this.textSize);
                wheelView4.setSelectedTextColor(this.textColorFocus);
                wheelView4.setUnSelectedTextColor(this.textColorNormal);
                wheelView4.setDividerType(LineConfig.DividerType.FILL);
                wheelView4.setAdapter(new ArrayWheelAdapter(this.hours));
                wheelView4.setCurrentItem(this.selectedHourIndex);
                wheelView4.setLineConfig(this.lineConfig);
                wheelView4.setLayoutParams(layoutParams);
                wheelView4.setOnItemPickListener(new OnItemPickListener<String>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.4
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.OnItemPickListener
                    public void onItemPicked(int i7, String str) {
                        DateTimePicker.this.selectedHourIndex = i7;
                        DateTimePicker.this.selectedHour = str;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onHourWheeled(i7, str);
                        }
                        if (DateTimePicker.this.canLinkage) {
                            DateTimePicker dateTimePicker = DateTimePicker.this;
                            dateTimePicker.changeMinuteData(dateTimePicker.trimZero(str));
                            wheelView5.setAdapter(new ArrayWheelAdapter(DateTimePicker.this.minutes));
                            wheelView5.setCurrentItem(DateTimePicker.this.selectedMinuteIndex);
                        }
                    }
                });
                linearLayout.addView(wheelView4);
                if (!IsStringUtil.isEmpty(this.hourLabel)) {
                    TextView textView4 = new TextView(this.activity);
                    textView4.setLayoutParams(layoutParams2);
                    textView4.setTextColor(this.textColorFocus);
                    textView4.setTextSize(this.textSize);
                    textView4.setText(this.hourLabel);
                    linearLayout.addView(textView4);
                }
                wheelView5.setCanLoop(this.canLoop);
                wheelView5.setTextSize(this.textSize);
                wheelView5.setSelectedTextColor(this.textColorFocus);
                wheelView5.setUnSelectedTextColor(this.textColorNormal);
                wheelView5.setAdapter(new ArrayWheelAdapter(this.minutes));
                wheelView5.setCurrentItem(this.selectedMinuteIndex);
                wheelView5.setDividerType(LineConfig.DividerType.FILL);
                wheelView5.setLineConfig(this.lineConfig);
                wheelView5.setLayoutParams(layoutParams);
                linearLayout.addView(wheelView5);
                wheelView5.setOnItemPickListener(new OnItemPickListener<String>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.5
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.OnItemPickListener
                    public void onItemPicked(int i7, String str) {
                        DateTimePicker.this.selectedMinuteIndex = i7;
                        DateTimePicker.this.selectedMinute = str;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onMinuteWheeled(i7, str);
                        }
                    }
                });
                if (!IsStringUtil.isEmpty(this.minuteLabel)) {
                    TextView textView5 = new TextView(this.activity);
                    textView5.setLayoutParams(layoutParams2);
                    textView5.setTextColor(this.textColorFocus);
                    textView5.setTextSize(this.textSize);
                    textView5.setText(this.minuteLabel);
                    linearLayout.addView(textView5);
                }
            }
        } else {
            WheelListView wheelListView = new WheelListView(this.activity);
            final WheelListView wheelListView2 = new WheelListView(this.activity);
            final WheelListView wheelListView3 = new WheelListView(this.activity);
            WheelListView wheelListView4 = new WheelListView(this.activity);
            final WheelListView wheelListView5 = new WheelListView(this.activity);
            int i7 = this.dateMode;
            if (i7 == 0 || i7 == 1) {
                wheelListView.setLayoutParams(layoutParams);
                wheelListView.setTextSize(this.textSize);
                wheelListView.setSelectedTextColor(this.textColorFocus);
                wheelListView.setUnSelectedTextColor(this.textColorNormal);
                wheelListView.setLineConfig(this.lineConfig);
                wheelListView.setOffset(this.offset);
                wheelListView.setCanLoop(this.canLoop);
                wheelListView.setItems(this.years, this.selectedYearIndex);
                wheelListView.setOnWheelChangeListener(new WheelListView.OnWheelChangeListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.6
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView.OnWheelChangeListener
                    public void onItemSelected(int i8, String str) {
                        DateTimePicker.this.selectedYearIndex = i8;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onYearWheeled(DateTimePicker.this.selectedYearIndex, str);
                        }
                        if (DateTimePicker.this.canLinkage) {
                            DateTimePicker.this.selectedMonthIndex = 0;
                            DateTimePicker.this.selectedDayIndex = 0;
                            int trimZero = DateTimePicker.this.trimZero(str);
                            DateTimePicker.this.changeMonthData(trimZero);
                            wheelListView2.setItems(DateTimePicker.this.months, DateTimePicker.this.selectedMonthIndex);
                            DateTimePicker dateTimePicker = DateTimePicker.this;
                            dateTimePicker.changeDayData(trimZero, dateTimePicker.trimZero((String) dateTimePicker.months.get(DateTimePicker.this.selectedMonthIndex)));
                            wheelListView3.setItems(DateTimePicker.this.days, DateTimePicker.this.selectedDayIndex);
                        }
                    }
                });
                linearLayout.addView(wheelListView);
                if (!IsStringUtil.isEmpty(this.yearLabel)) {
                    TextView textView6 = new TextView(this.activity);
                    textView6.setLayoutParams(layoutParams2);
                    textView6.setTextSize(this.textSize);
                    textView6.setTextColor(this.textColorFocus);
                    textView6.setText(this.yearLabel);
                    linearLayout.addView(textView6);
                }
            }
            if (this.dateMode != -1) {
                wheelListView2.setLayoutParams(layoutParams);
                wheelListView2.setTextSize(this.textSize);
                wheelListView2.setSelectedTextColor(this.textColorFocus);
                wheelListView2.setUnSelectedTextColor(this.textColorNormal);
                wheelListView2.setLineConfig(this.lineConfig);
                wheelListView2.setOffset(this.offset);
                wheelListView2.setCanLoop(this.canLoop);
                wheelListView2.setItems(this.months, this.selectedMonthIndex);
                wheelListView2.setOnWheelChangeListener(new WheelListView.OnWheelChangeListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.7
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView.OnWheelChangeListener
                    public void onItemSelected(int i8, String str) {
                        int i9;
                        DateTimePicker.this.selectedMonthIndex = i8;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onMonthWheeled(DateTimePicker.this.selectedMonthIndex, str);
                        }
                        if (DateTimePicker.this.dateMode == 0 || DateTimePicker.this.dateMode == 2) {
                            DateTimePicker.this.selectedDayIndex = 0;
                            if (DateTimePicker.this.dateMode == 0) {
                                DateTimePicker dateTimePicker = DateTimePicker.this;
                                i9 = dateTimePicker.trimZero(dateTimePicker.getSelectedYear());
                            } else {
                                i9 = Calendar.getInstance(Locale.CHINA).get(1);
                            }
                            DateTimePicker dateTimePicker2 = DateTimePicker.this;
                            dateTimePicker2.changeDayData(i9, dateTimePicker2.trimZero(str));
                            wheelListView3.setItems(DateTimePicker.this.days, DateTimePicker.this.selectedDayIndex);
                        }
                    }
                });
                linearLayout.addView(wheelListView2);
                if (!IsStringUtil.isEmpty(this.monthLabel)) {
                    TextView textView7 = new TextView(this.activity);
                    textView7.setLayoutParams(layoutParams2);
                    textView7.setTextSize(this.textSize);
                    textView7.setTextColor(this.textColorFocus);
                    textView7.setText(this.monthLabel);
                    linearLayout.addView(textView7);
                }
            }
            int i8 = this.dateMode;
            if (i8 == 0 || i8 == 2) {
                wheelListView3.setLayoutParams(layoutParams);
                wheelListView3.setTextSize(this.textSize);
                wheelListView3.setSelectedTextColor(this.textColorFocus);
                wheelListView3.setUnSelectedTextColor(this.textColorNormal);
                wheelListView3.setLineConfig(this.lineConfig);
                wheelListView3.setOffset(this.offset);
                wheelListView3.setCanLoop(this.canLoop);
                wheelListView3.setItems(this.days, this.selectedDayIndex);
                wheelListView3.setOnWheelChangeListener(new WheelListView.OnWheelChangeListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.8
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView.OnWheelChangeListener
                    public void onItemSelected(int i9, String str) {
                        DateTimePicker.this.selectedDayIndex = i9;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onDayWheeled(DateTimePicker.this.selectedDayIndex, str);
                        }
                    }
                });
                linearLayout.addView(wheelListView3);
                if (!IsStringUtil.isEmpty(this.dayLabel)) {
                    TextView textView8 = new TextView(this.activity);
                    textView8.setLayoutParams(layoutParams2);
                    textView8.setTextSize(this.textSize);
                    textView8.setTextColor(this.textColorFocus);
                    textView8.setText(this.dayLabel);
                    linearLayout.addView(textView8);
                }
            }
            if (this.timeMode != -1) {
                wheelListView4.setLayoutParams(layoutParams);
                wheelListView4.setTextSize(this.textSize);
                wheelListView4.setSelectedTextColor(this.textColorFocus);
                wheelListView4.setUnSelectedTextColor(this.textColorNormal);
                wheelListView4.setLineConfig(this.lineConfig);
                wheelListView4.setCanLoop(this.canLoop);
                wheelListView4.setItems(this.hours, this.selectedHour);
                wheelListView4.setOnWheelChangeListener(new WheelListView.OnWheelChangeListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.9
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView.OnWheelChangeListener
                    public void onItemSelected(int i9, String str) {
                        DateTimePicker.this.selectedHourIndex = i9;
                        DateTimePicker.this.selectedMinuteIndex = 0;
                        DateTimePicker.this.selectedHour = str;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onHourWheeled(i9, str);
                        }
                        if (DateTimePicker.this.canLinkage) {
                            DateTimePicker dateTimePicker = DateTimePicker.this;
                            dateTimePicker.changeMinuteData(dateTimePicker.trimZero(str));
                            wheelListView5.setItems(DateTimePicker.this.minutes, DateTimePicker.this.selectedMinuteIndex);
                        }
                    }
                });
                linearLayout.addView(wheelListView4);
                if (!IsStringUtil.isEmpty(this.hourLabel)) {
                    TextView textView9 = new TextView(this.activity);
                    textView9.setLayoutParams(layoutParams2);
                    textView9.setTextSize(this.textSize);
                    textView9.setTextColor(this.textColorFocus);
                    textView9.setText(this.hourLabel);
                    linearLayout.addView(textView9);
                }
                wheelListView5.setLayoutParams(layoutParams);
                wheelListView5.setTextSize(this.textSize);
                wheelListView5.setSelectedTextColor(this.textColorFocus);
                wheelListView5.setUnSelectedTextColor(this.textColorNormal);
                wheelListView5.setLineConfig(this.lineConfig);
                wheelListView5.setOffset(this.offset);
                wheelListView5.setCanLoop(this.canLoop);
                wheelListView5.setItems(this.minutes, this.selectedMinute);
                wheelListView5.setOnWheelChangeListener(new WheelListView.OnWheelChangeListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.10
                    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.WheelListView.OnWheelChangeListener
                    public void onItemSelected(int i9, String str) {
                        DateTimePicker.this.selectedMinuteIndex = i9;
                        DateTimePicker.this.selectedMinute = str;
                        if (DateTimePicker.this.onWheelListener != null) {
                            DateTimePicker.this.onWheelListener.onMinuteWheeled(i9, str);
                        }
                    }
                });
                linearLayout.addView(wheelListView5);
                if (!IsStringUtil.isEmpty(this.minuteLabel)) {
                    TextView textView10 = new TextView(this.activity);
                    textView10.setLayoutParams(layoutParams2);
                    textView10.setTextSize(this.textSize);
                    textView10.setTextColor(this.textColorFocus);
                    textView10.setText(this.minuteLabel);
                    linearLayout.addView(textView10);
                }
            }
        }
        return linearLayout;
    }

    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog
    protected void onSubmit() {
        if (this.onDateTimePickListener == null) {
            return;
        }
        String selectedYear = getSelectedYear();
        String selectedMonth = getSelectedMonth();
        String selectedDay = getSelectedDay();
        String selectedHour = getSelectedHour();
        String selectedMinute = getSelectedMinute();
        int i = this.dateMode;
        if (i == -1) {
            ((OnTimePickListener) this.onDateTimePickListener).onDateTimePicked(selectedHour, selectedMinute);
        } else if (i == 0) {
            ((OnYearMonthDayTimePickListener) this.onDateTimePickListener).onDateTimePicked(selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute);
        } else if (i == 1) {
            ((OnYearMonthTimePickListener) this.onDateTimePickListener).onDateTimePicked(selectedYear, selectedMonth, selectedHour, selectedMinute);
        } else if (i != 2) {
        } else {
            ((OnMonthDayTimePickListener) this.onDateTimePickListener).onDateTimePicked(selectedMonth, selectedDay, selectedHour, selectedMinute);
        }
    }

    private int findItemIndex(ArrayList<String> arrayList, int i) {
        int binarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i), new Comparator<Object>() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.DateTimePicker.11
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                String valueOf = String.valueOf(obj);
                String valueOf2 = String.valueOf(obj2);
                if (valueOf.startsWith("0") && valueOf.length() > 1) {
                    valueOf = valueOf.substring(1);
                }
                if (valueOf2.startsWith("0") && valueOf2.length() > 1) {
                    valueOf2 = valueOf2.substring(1);
                }
                return Integer.parseInt(valueOf) - Integer.parseInt(valueOf2);
            }
        });
        if (binarySearch >= 0) {
            return binarySearch;
        }
        throw new IllegalArgumentException("Item[" + i + "] out of range");
    }

    private void initYearData() {
        this.years.clear();
        int i = this.startYear;
        int i2 = this.endYear;
        if (i == i2) {
            this.years.add(String.valueOf(i));
        } else if (i < i2) {
            while (i <= this.endYear) {
                this.years.add(String.valueOf(i));
                i++;
            }
        } else {
            while (i >= this.endYear) {
                this.years.add(String.valueOf(i));
                i--;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeMonthData(int i) {
        int i2;
        this.months.clear();
        int i3 = this.startMonth;
        int i4 = 1;
        if (i3 < 1 || (i2 = this.endMonth) < 1 || i3 > 12 || i2 > 12) {
            throw new IllegalArgumentException("Month out of range [1-12]");
        }
        int i5 = this.startYear;
        int i6 = this.endYear;
        if (i5 == i6) {
            if (i3 > i2) {
                while (i2 >= this.startMonth) {
                    this.months.add(fillZero(i2));
                    i2--;
                }
                return;
            }
            while (i3 <= this.endMonth) {
                this.months.add(fillZero(i3));
                i3++;
            }
        } else if (i == i5) {
            while (i3 <= 12) {
                this.months.add(fillZero(i3));
                i3++;
            }
        } else if (i == i6) {
            while (i4 <= this.endMonth) {
                this.months.add(fillZero(i4));
                i4++;
            }
        } else {
            while (i4 <= 12) {
                this.months.add(fillZero(i4));
                i4++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeDayData(int i, int i2) {
        int calculateDaysInMonth = calculateDaysInMonth(i, i2);
        this.days.clear();
        int i3 = this.startYear;
        if (i == i3 && i2 == this.startMonth && i == this.endYear && i2 == this.endMonth) {
            for (int i4 = this.startDay; i4 <= this.endDay; i4++) {
                this.days.add(fillZero(i4));
            }
        } else if (i == i3 && i2 == this.startMonth) {
            for (int i5 = this.startDay; i5 <= calculateDaysInMonth; i5++) {
                this.days.add(fillZero(i5));
            }
        } else {
            int i6 = 1;
            if (i == this.endYear && i2 == this.endMonth) {
                while (i6 <= this.endDay) {
                    this.days.add(fillZero(i6));
                    i6++;
                }
                return;
            }
            while (i6 <= calculateDaysInMonth) {
                this.days.add(fillZero(i6));
                i6++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initHourData() {
        this.hours.clear();
        int i = this.endHour;
        try {
            if (this.endYear == Integer.parseInt(this.years.get(this.selectedYearIndex)) && this.endMonth == Integer.parseInt(this.months.get(this.selectedMonthIndex)) && this.endDay == Integer.parseInt(this.days.get(this.selectedDayIndex))) {
                i = this.endHour;
            } else {
                i = this.timeMode == 4 ? 12 : 23;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int i2 = this.startHour;
        while (i2 <= i) {
            this.hours.add(fillZero(i2));
            i2 += this.stepHour;
        }
        if (this.hours.indexOf(this.selectedHour) == -1) {
            this.selectedHour = this.hours.get(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeMinuteData(int i) {
        try {
            this.minutes.clear();
            int i2 = this.startHour;
            if (i2 == this.endHour) {
                int i3 = this.startMinute;
                int i4 = this.endMinute;
                if (i3 > i4) {
                    this.startMinute = i4;
                    this.endMinute = i3;
                }
                int i5 = this.startMinute;
                while (i5 <= this.endMinute) {
                    this.minutes.add(fillZero(i5));
                    i5 += this.stepMinute;
                }
            } else if (i == i2 && Integer.parseInt(getSelectedYear()) == this.startYear && Integer.parseInt(getSelectedMonth()) == this.startMonth && Integer.parseInt(getSelectedDay()) == this.startDay) {
                int i6 = this.startMinute;
                while (i6 <= 59) {
                    this.minutes.add(fillZero(i6));
                    i6 += this.stepMinute;
                }
            } else if (i == this.endHour && Integer.parseInt(getSelectedYear()) == this.endYear && Integer.parseInt(getSelectedMonth()) == this.endMonth && Integer.parseInt(getSelectedDay()) == this.endDay) {
                int i7 = 0;
                while (i7 <= this.endMinute) {
                    this.minutes.add(fillZero(i7));
                    i7 += this.stepMinute;
                }
            } else {
                int i8 = 0;
                while (i8 <= 59) {
                    this.minutes.add(fillZero(i8));
                    i8 += this.stepMinute;
                }
            }
            if (this.minutes.indexOf(this.selectedMinute) == -1) {
                this.selectedMinute = this.minutes.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String fillZero(int i) {
        StringBuilder sb;
        String str;
        if (i < 10) {
            sb = new StringBuilder();
            str = "0";
        } else {
            sb = new StringBuilder();
            str = "";
        }
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public int trimZero(String str) {
        try {
            if (str.startsWith("0")) {
                str = str.substring(1);
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public int calculateDaysInMonth(int i, int i2) {
        String[] strArr = {"1", ISMsgConstant.CHAT_TYPE_CHARGE_YES, "5", "7", "8", "10", "12"};
        String[] strArr2 = {ISMsgConstant.CHAT_TYPE_TEACHER_FREE, "6", "9", "11"};
        List asList = Arrays.asList(strArr);
        List asList2 = Arrays.asList(strArr2);
        if (asList.contains(String.valueOf(i2))) {
            return 31;
        }
        if (asList2.contains(String.valueOf(i2))) {
            return 30;
        }
        if (i <= 0) {
            return 29;
        }
        return ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) ? 28 : 29;
    }
}