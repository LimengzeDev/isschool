package com.xckj.isptchat.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.style.ImageSpan;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.domain.EaseEmojicon;
import com.xckj.isptchat.model.EaseDefaultEmojiconDatas;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EaseSmileUtils {
    public static final String DELETE_KEY = "em_delete_delete_expression";
    public static final String ee_1 = "[(微笑)]";
    public static final String ee_10 = "[(大哭)]";
    public static final String ee_100 = "[(福到了)]";
    public static final String ee_101 = "[(IS智慧平台)]";
    public static final String ee_102 = "[(学川科技)]";
    public static final String ee_11 = "[(尴尬)]";
    public static final String ee_12 = "[(愤怒)]";
    public static final String ee_13 = "[(调皮)]";
    public static final String ee_14 = "[(龇牙)]";
    public static final String ee_15 = "[(惊讶)]";
    public static final String ee_16 = "[(难过)]";
    public static final String ee_17 = "[(囧)]";
    public static final String ee_18 = "[(抓狂)]";
    public static final String ee_19 = "[(吐)]";
    public static final String ee_2 = "[(伤心)]";
    public static final String ee_20 = "[(偷笑)]";
    public static final String ee_21 = "[(可爱)]";
    public static final String ee_22 = "[(白眼)]";
    public static final String ee_23 = "[(傲慢)]";
    public static final String ee_24 = "[(困)]";
    public static final String ee_25 = "[(惊恐)]";
    public static final String ee_26 = "[(流汗)]";
    public static final String ee_27 = "[(大笑)]";
    public static final String ee_28 = "[(大兵)]";
    public static final String ee_29 = "[(奋斗)]";
    public static final String ee_3 = "[(色)]";
    public static final String ee_30 = "[(骂人)]";
    public static final String ee_31 = "[(疑问)]";
    public static final String ee_32 = "[(嘘)]";
    public static final String ee_33 = "[(晕)]";
    public static final String ee_34 = "[(雷人)]";
    public static final String ee_35 = "[(骷髅)]";
    public static final String ee_36 = "[(敲打)]";
    public static final String ee_37 = "[(再见)]";
    public static final String ee_38 = "[(擦汗)]";
    public static final String ee_39 = "[(抠鼻)]";
    public static final String ee_4 = "[(发呆)]";
    public static final String ee_40 = "[(鼓掌)]";
    public static final String ee_41 = "[(坏笑)]";
    public static final String ee_42 = "[(左哼哼)]";
    public static final String ee_43 = "[(右哼哼)]";
    public static final String ee_44 = "[(哈欠)]";
    public static final String ee_45 = "[(鄙视)]";
    public static final String ee_46 = "[(委屈)]";
    public static final String ee_47 = "[(快哭了)]";
    public static final String ee_48 = "[(阴险)]";
    public static final String ee_49 = "[(亲亲)]";
    public static final String ee_5 = "[(墨镜)]";
    public static final String ee_50 = "[(可怜)]";
    public static final String ee_51 = "[(菜刀)]";
    public static final String ee_52 = "[(西瓜)]";
    public static final String ee_53 = "[(啤酒)]";
    public static final String ee_54 = "[(咖啡)]";
    public static final String ee_55 = "[(猪)]";
    public static final String ee_56 = "[(玫瑰)]";
    public static final String ee_57 = "[(凋谢)]";
    public static final String ee_58 = "[(红唇)]";
    public static final String ee_59 = "[(爱心)]";
    public static final String ee_6 = "[(哭)]";
    public static final String ee_60 = "[(心碎)]";
    public static final String ee_61 = "[(蛋糕)]";
    public static final String ee_62 = "[(炸弹)]";
    public static final String ee_63 = "[(便便)]";
    public static final String ee_64 = "[(月亮)]";
    public static final String ee_65 = "[(太阳)]";
    public static final String ee_66 = "[(抱抱)]";
    public static final String ee_67 = "[(赞)]";
    public static final String ee_68 = "[(踩)]";
    public static final String ee_69 = "[(握手)]";
    public static final String ee_7 = "[(羞)]";
    public static final String ee_70 = "[(胜利)]";
    public static final String ee_71 = "[(抱拳)]";
    public static final String ee_72 = "[(勾手)]";
    public static final String ee_73 = "[(拳头)]";
    public static final String ee_74 = "[(OK)]";
    public static final String ee_75 = "[(跳跳)]";
    public static final String ee_76 = "[(发抖)]";
    public static final String ee_77 = "[(怄火)]";
    public static final String ee_78 = "[(转圈)]";
    public static final String ee_79 = "[(讪笑)]";
    public static final String ee_8 = "[(哑)]";
    public static final String ee_80 = "[(口罩)]";
    public static final String ee_81 = "[(笑哭)]";
    public static final String ee_82 = "[(吐舌头)]";
    public static final String ee_83 = "[(脸红)]";
    public static final String ee_84 = "[(恐惧)]";
    public static final String ee_85 = "[(失望)]";
    public static final String ee_86 = "[(无语)]";
    public static final String ee_87 = "[(嘿哈)]";
    public static final String ee_88 = "[(捂脸)]";
    public static final String ee_89 = "[(滑稽)]";
    public static final String ee_9 = "[(睡)]";
    public static final String ee_90 = "[(机智)]";
    public static final String ee_91 = "[(皱眉)]";
    public static final String ee_92 = "[(耶)]";
    public static final String ee_93 = "[(鬼魂)]";
    public static final String ee_94 = "[(祈祷)]";
    public static final String ee_95 = "[(强壮)]";
    public static final String ee_96 = "[(庆祝)]";
    public static final String ee_97 = "[(礼物)]";
    public static final String ee_98 = "[(红包)]";
    public static final String ee_99 = "[(麻将)]";
    private static final Spannable.Factory spannableFactory = Spannable.Factory.getInstance();
    private static final Map<Pattern, Object> emoticons = new HashMap();

    static {
        EaseEmojicon[] data;
        for (EaseEmojicon easeEmojicon : EaseDefaultEmojiconDatas.getData()) {
            addPattern(easeEmojicon.getEmojiText(), Integer.valueOf(easeEmojicon.getIcon()));
        }
        EaseUI.EaseEmojiconInfoProvider emojiconInfoProvider = EaseUI.getInstance().getEmojiconInfoProvider();
        if (emojiconInfoProvider == null || emojiconInfoProvider.getTextEmojiconMapping() == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : emojiconInfoProvider.getTextEmojiconMapping().entrySet()) {
            addPattern(entry.getKey(), entry.getValue());
        }
    }

    public static void addPattern(String str, Object obj) {
        emoticons.put(Pattern.compile(Pattern.quote(str)), obj);
    }

    public static boolean addSmiles(Context context, Spannable spannable) {
        ImageSpan[] imageSpanArr;
        boolean z;
        boolean z2 = false;
        for (Map.Entry<Pattern, Object> entry : emoticons.entrySet()) {
            Matcher matcher = entry.getKey().matcher(spannable);
            while (matcher.find()) {
                for (ImageSpan imageSpan : (ImageSpan[]) spannable.getSpans(matcher.start(), matcher.end(), ImageSpan.class)) {
                    if (spannable.getSpanStart(imageSpan) < matcher.start() || spannable.getSpanEnd(imageSpan) > matcher.end()) {
                        z = false;
                        break;
                    }
                    spannable.removeSpan(imageSpan);
                }
                z = true;
                if (z) {
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        String str = (String) value;
                        if (!str.startsWith("http")) {
                            File file = new File(str);
                            if (!file.exists() || file.isDirectory()) {
                                return false;
                            }
                            spannable.setSpan(new CenterImageSpan(context, Uri.fromFile(file)), matcher.start(), matcher.end(), 33);
                            z2 = true;
                        }
                    }
                    spannable.setSpan(new CenterImageSpan(context, ((Integer) value).intValue()), matcher.start(), matcher.end(), 33);
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public static Spannable getSmiledText(Context context, CharSequence charSequence) {
        Spannable newSpannable = spannableFactory.newSpannable(charSequence);
        addSmiles(context, newSpannable);
        return newSpannable;
    }

    public static boolean containsKey(String str) {
        for (Map.Entry<Pattern, Object> entry : emoticons.entrySet()) {
            if (entry.getKey().matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    public static int getSmilesSize() {
        return emoticons.size();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class CenterImageSpan extends ImageSpan {
        public CenterImageSpan(Context context, Uri uri) {
            super(context, uri);
        }

        public CenterImageSpan(Context context, int i) {
            super(context, i);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            Rect bounds = getDrawable().getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i4 = (bounds.bottom - bounds.top) / 2;
                int i5 = i3 / 4;
                int i6 = i4 - i5;
                int i7 = -(i4 + i5);
                fontMetricsInt.ascent = i7;
                fontMetricsInt.top = i7;
                fontMetricsInt.bottom = i6;
                fontMetricsInt.descent = i6;
            }
            return bounds.right;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            Drawable drawable = getDrawable();
            canvas.save();
            canvas.translate(f, (((i5 - i3) - drawable.getBounds().bottom) / 2) + i3);
            drawable.draw(canvas);
            canvas.restore();
        }
    }
}