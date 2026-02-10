package com.example.is.utils.ui.glide;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;

public class GlideImgManager {
    public static void glideLoader(Context context, String str, int i, int i2, ImageView imageView) {
        Glide.with(context).load(str).placeholder(i2).error(i).into(imageView);
    }

    public static void glideLoader(Context context, String str, int i, int i2, ImageView imageView, int i3) {
        if (i3 == 0) {
            Glide.with(context).load(str).placeholder(i2).error(i).transform(new GlideCircleTransform(context)).into(imageView);
        } else if (1 == i3) {
            Glide.with(context).load(str).placeholder(i2).error(i).transform(new GlideRoundTransform(context, 10)).into(imageView);
        }
    }

    public static void glideLoader(Context context, int i, int i2, int i3, ImageView imageView, int i4) {
        if (i4 == 0) {
            Glide.with(context).load(Integer.valueOf(i)).placeholder(i3).error(i2).transform(new GlideCircleTransform(context)).into(imageView);
        } else if (1 == i4) {
            Glide.with(context).load(Integer.valueOf(i)).placeholder(i3).error(i2).transform(new GlideRoundTransform(context, 10)).into(imageView);
        }
    }
}