package com.example.is.utils.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import cn.jpush.android.local.JPushConstants;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.example.is.R;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.net.http.DownloadCallBack;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.glide.GlideImgManager;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.GlideCircleColorTransform;
import com.xckj.base.Utils.ui.customView.AvatarImageView;
import com.xckj.httplibrary.CommonHttpCallback;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ImageViewSetUtil {
    private static final String savePath = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image/";

    /* JADX WARN: Multi-variable type inference failed */
    public static void setISUserAvaterWithoutLogo(Context context, final ISAvatarImageView iSAvatarImageView, final UserHeadBean userHeadBean) {
        final String str;
        if (iSAvatarImageView == 0 || userHeadBean == null || IsStringUtil.isEmpty(userHeadBean.getUserName())) {
            return;
        }
        String replaceAll = userHeadBean.getUserName().replaceAll("（", "(").replaceAll("）", ")");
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
                                replaceAll = str.substring(0, indexOf) + str.substring(indexOf2 + 1, str.length());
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
        final String userType = IsStringUtil.getUserType(userHeadBean.getUserId());
        setTextUserHead(str, userType, userHeadBean.getBadgeColor(), iSAvatarImageView);
        if (IsStringUtil.isEmpty(userHeadBean.getHeadUrl())) {
            return;
        }
        if (userHeadBean.getHeadUrl().startsWith(JPushConstants.HTTP_PRE) || userHeadBean.getHeadUrl().startsWith(JPushConstants.HTTPS_PRE)) {
            Glide.with(context).load(userHeadBean.getHeadUrl()).dontAnimate().fitCenter().transform(new GlideCircleColorTransform(context, 1, context.getResources().getColor(2131100174))).into((DrawableRequestBuilder<String>) new GlideDrawableImageViewTarget(iSAvatarImageView) { // from class: com.example.is.utils.ui.ImageViewSetUtil.1
                @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    ImageViewSetUtil.setTextUserHead(str, userType, userHeadBean.getBadgeColor(), iSAvatarImageView);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setISUserAvater(Context context, final ISAvatarImageView iSAvatarImageView, final UserHeadBean userHeadBean) {
        final String str;
        if (iSAvatarImageView == 0 || userHeadBean == null || IsStringUtil.isEmpty(userHeadBean.getUserName())) {
            return;
        }
        String replaceAll = userHeadBean.getUserName().replaceAll("（", "(").replaceAll("）", ")");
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
                                replaceAll = str.substring(0, indexOf) + str.substring(indexOf2 + 1, str.length());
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
        final String userType = IsStringUtil.getUserType(userHeadBean.getUserId());
        setTextUserHead(str, userType, userHeadBean.getBadgeColor(), iSAvatarImageView);
        if (!IsStringUtil.isEmpty(userHeadBean.getHeadUrl()) && (userHeadBean.getHeadUrl().startsWith(JPushConstants.HTTP_PRE) || userHeadBean.getHeadUrl().startsWith(JPushConstants.HTTPS_PRE))) {
            Glide.with(context).load(userHeadBean.getHeadUrl()).dontAnimate().fitCenter().transform(new GlideCircleColorTransform(context, 1, context.getResources().getColor(2131100174))).into((DrawableRequestBuilder<String>) new GlideDrawableImageViewTarget(iSAvatarImageView) { // from class: com.example.is.utils.ui.ImageViewSetUtil.2
                @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Exception exc, Drawable drawable) {
                    super.onLoadFailed(exc, drawable);
                    ImageViewSetUtil.setTextUserHead(str, userType, userHeadBean.getBadgeColor(), iSAvatarImageView);
                }
            });
        }
        setUserHeadLogo(iSAvatarImageView, userHeadBean.getBadgeColor(), userHeadBean.getBadgeText());
    }

    private static void setUserHeadLogo(ISAvatarImageView iSAvatarImageView, int i, String str) {
        if (iSAvatarImageView == null) {
            return;
        }
        if (i == -1 || IsStringUtil.isEmpty(str)) {
            iSAvatarImageView.setShowBoarder(false);
            return;
        }
        iSAvatarImageView.setBoarderColor(i);
        iSAvatarImageView.setShowBoarder(true);
        iSAvatarImageView.setBoarderSurfaceColor(2131100174);
        iSAvatarImageView.setShowText(str);
    }

    public static void setWXUserAvater(Context context, String str, ImageView imageView) {
        if (str != null && !str.equals("")) {
            GlideImgManager.glideLoader(context, str, (int) R.drawable.wx_default_avatar, (int) R.drawable.wx_default_avatar, imageView, 0);
        } else {
            GlideImgManager.glideLoader(context, (int) R.drawable.wx_default_avatar, (int) R.drawable.wx_default_avatar, (int) R.drawable.wx_default_avatar, imageView, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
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
            avatarImageView.setTextAndColor(str.substring(str.length() - 2, str.length()), i);
        }
    }

    public static void CropHeadImage(final Context context, String str, final DownloadCallBack<String> downloadCallBack) {
        if (IsStringUtil.isEmpty(str) || str.endsWith("null")) {
            downloadCallBack.onFail();
            return;
        }
        StringBuilder sb = new StringBuilder();
        String str2 = savePath;
        sb.append(str2);
        sb.append("imageHead.jpg");
        String sb2 = sb.toString();
        final String str3 = str2 + "HeadSquare.jpg";
        if (new File(sb2).exists()) {
            new File(sb2).delete();
        }
        ISHttpUtils.download(str, null, null, new CommonHttpCallback<File>() { // from class: com.example.is.utils.ui.ImageViewSetUtil.3
            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(File file) {
                try {
                    Bitmap cropHeadImgToSquare = CompressImageUtil.cropHeadImgToSquare(context, BitmapFactory.decodeFile(file.getPath()));
                    if (cropHeadImgToSquare == null) {
                        downloadCallBack.onFail();
                        return;
                    }
                    File file2 = new File(str3);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                    cropHeadImgToSquare.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    downloadCallBack.onSuccess(str3);
                } catch (IOException e) {
                    e.printStackTrace();
                    downloadCallBack.onFail();
                }
            }

            public void onFail(String str4, String str5) {
                downloadCallBack.onFail();
            }

            public void onFail(int i, String str4) {
                downloadCallBack.onFail();
            }

            public void onCancelled() {
                downloadCallBack.onFail();
            }
        }, sb2, false);
    }
}