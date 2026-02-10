package com.xckj.isptchat.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.GlideCircleColorTransform;
import com.xckj.base.Utils.ui.customView.AvatarImageView;
import com.xckj.isptchat.R;
import com.xckj.isptchat.bean.EaseUserHead;

public class EaseUserUtils {
    public static void setUserAvater(Context context, final AvatarImageView avatarImageView, final EaseUserHead easeUserHead) {
        final String str;
        Log.e("cjqlog", "setUserAvater " + easeUserHead.getUserName());
        if (avatarImageView == null || easeUserHead == null || IsStringUtil.isEmpty(easeUserHead.getUserName())) {
            return;
        }
        String replaceAll = easeUserHead.getUserName().replaceAll("（", "(").replaceAll("）", ")");
        loop0: while (true) {
            str = replaceAll;
            while (true) {
                if (!str.contains("(") && !str.contains(")")) {
                    break loop0;
                }
                int indexOf = str.indexOf("(");
                int indexOf2 = str.indexOf(")");
                if (indexOf != -1) {
                    if (indexOf2 != -1) {
                        if (indexOf <= indexOf2) {
                            if (indexOf2 > indexOf) {
                                replaceAll = str.substring(0, indexOf) + str.substring(indexOf2 + 1);
                                break;
                            }
                        } else {
                            replaceAll = str.replaceFirst("\\)", "");
                            break;
                        }
                    } else {
                        replaceAll = str.substring(indexOf);
                        break;
                    }
                } else {
                    replaceAll = str.replaceAll("\\)", "");
                    break;
                }
            }
        }
        final String userType = IsStringUtil.getUserType(easeUserHead.getUserId());
        if (!IsStringUtil.isEmpty(easeUserHead.getHeadUrl()) && (easeUserHead.getHeadUrl().startsWith("http://") || easeUserHead.getHeadUrl().startsWith("https://"))) {
            Glide.with(context).load(easeUserHead.getHeadUrl()).dontAnimate().fitCenter().transform(new BitmapTransformation[]{new GlideCircleColorTransform(context, 1, context.getResources().getColor(R.color.white))}).into(new GlideDrawableImageViewTarget(avatarImageView) { // from class: com.xckj.isptchat.utils.EaseUserUtils.1
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    Log.e("cjqlog", "onLoadFailed " + str);
                    EaseUserUtils.setTextUserHead(str, userType, easeUserHead.getBadgeColor(), avatarImageView);
                }
            });
        } else {
            setTextUserHead(str, userType, easeUserHead.getBadgeColor(), avatarImageView);
        }
    }

    public static void setTextUserHead(String str, String str2, int i, AvatarImageView avatarImageView) {
        if (str == null || i == -1 || avatarImageView == null) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str.contains(str2)) {
            str = str.replace(str2, "");
        }
        if (str.length() <= 2) {
            avatarImageView.setTextAndColor(str, i);
        } else if (!BaseStringUtil.isContainChinese(str)) {
            avatarImageView.setTextAndColor(str.substring(0, 2), i);
        } else {
            avatarImageView.setTextAndColor(str.substring(str.length() - 2), i);
        }
    }
}