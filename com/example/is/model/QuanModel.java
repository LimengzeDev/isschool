package com.example.is.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.util.Log;
import com.alipay.sdk.packet.e;
import com.example.is.bean.jsonbean.CommentJsonBean;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.example.is.bean.jsonbean.QuanAreaJsonBean;
import com.example.is.bean.jsonbean.QuanCommentJsonBean;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.jsonbean.QuanGiftListJsonBean;
import com.example.is.bean.jsonbean.QuanItemJsonBean;
import com.example.is.bean.jsonbean.QuanListJaonBean;
import com.example.is.bean.jsonbean.QuanUserConterJsonBean;
import com.example.is.bean.jsonbean.QuanUserTypeAreaJsonBean;
import com.example.is.bean.jsonbean.ZanEntityJsonBean;
import com.example.is.bean.quan.ImageBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.quan.QuanUser;
import com.example.is.bean.quan.ZanEntity;
import com.example.is.model.IQuanModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.xckj.httplibrary.RequestConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

public class QuanModel implements IQuanModel {
    protected Context context;

    public QuanModel(Context context) {
        this.context = context;
    }

    @Override // com.example.is.model.IQuanModel
    public void getAllList(final String str, final Map<String, String> map, final IQuanModel.IGetListCallBack iGetListCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("userid", map.get("userid"));
                hashMap.put("area", map.get("area"));
                hashMap.put("flag", map.get("flag"));
                hashMap.put("usertype", map.get("usertype"));
                if (!IsStringUtil.isEmpty((CharSequence) map.get("startId"))) {
                    hashMap.put("startId", map.get("startId"));
                }
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.1.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str2) {
                        iGetListCallBack.onSuccess(QuanModel.this.parseResult(str2));
                    }

                    public void onFail(String str2, String str3) {
                        iGetListCallBack.onFail();
                    }

                    public void onFail(int i, String str2) {
                        iGetListCallBack.onFail();
                    }
                }, new Object[0]);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void getListByUser(final String str, final int i, final String str2, final IQuanModel.IGetUserListCallBack iGetUserListCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.2
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                RequestConfig requestConfig = new RequestConfig();
                hashMap.put("userid", str2);
                hashMap.put("pageNo", String.valueOf(i));
                requestConfig.setReadTimeout(10000);
                requestConfig.setNeedCache(false);
                requestConfig.setCacheTime(0);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.2.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str3) {
                        iGetUserListCallBack.onSuccess(QuanModel.this.parseQuanConterJson(str3), QuanModel.this.getUserInfo(str3));
                    }

                    public void onFail(String str3, String str4) {
                        iGetUserListCallBack.onFail();
                    }

                    public void onFail(int i2, String str3) {
                        iGetUserListCallBack.onFail();
                    }
                }, requestConfig);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void getAreaList(final String str, final String str2, final IQuanModel.IGetAreaCallBack iGetAreaCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.3
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                RequestConfig requestConfig = new RequestConfig();
                hashMap.put("userid", str2);
                requestConfig.setReadTimeout(10000);
                requestConfig.setNeedCache(false);
                requestConfig.setCacheTime(0);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.3.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str3) {
                        try {
                            ArrayList<Map<String, Object>>[] parseAreaJson = QuanModel.this.parseAreaJson(str3);
                            if (parseAreaJson != null && parseAreaJson.length > 0) {
                                iGetAreaCallBack.onSuccess(parseAreaJson);
                            }
                            iGetAreaCallBack.onFail();
                        } catch (Exception e) {
                            iGetAreaCallBack.onFail();
                            e.printStackTrace();
                        }
                    }

                    public void onFail(String str3, String str4) {
                        iGetAreaCallBack.onFail();
                    }

                    public void onFail(int i, String str3) {
                        iGetAreaCallBack.onFail();
                    }
                }, requestConfig);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void getDeatils(final String str, final String str2, final String str3, final IQuanModel.IGetDeatilCallBack iGetDeatilCallBack) {
        if (str2 == null || str2.equals("")) {
            return;
        }
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.4
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                RequestConfig requestConfig = new RequestConfig();
                hashMap.put("talkid", str2);
                hashMap.put("userid", str3);
                requestConfig.setReadTimeout(10000);
                requestConfig.setNeedCache(false);
                requestConfig.setCacheTime(0);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.4.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str4) {
                        QuanListJaonBean quanListJaonBean = (QuanListJaonBean) new Gson().fromJson(str4, QuanListJaonBean.class);
                        iGetDeatilCallBack.onSuccess(QuanModel.this.parseDeatilJson(quanListJaonBean), quanListJaonBean.getRight());
                    }

                    public void onFail(String str4, String str5) {
                        iGetDeatilCallBack.onFail();
                    }

                    public void onFail(int i, String str4) {
                        iGetDeatilCallBack.onFail();
                    }
                }, requestConfig);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void deleteComment(final String str, final String str2, final String str3, final IBaseModel.IBaseCallBack iBaseCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.5
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                RequestConfig requestConfig = new RequestConfig();
                hashMap.put("commentid", str2);
                hashMap.put("userid", str3);
                requestConfig.setReadTimeout(10000);
                requestConfig.setNeedCache(false);
                requestConfig.setCacheTime(0);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.5.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str4) {
                        Log.i("QuanListAdapter", str4);
                        if (!((FlagJsonBean) new Gson().fromJson(str4, FlagJsonBean.class)).isFlag()) {
                            iBaseCallBack.onFail();
                        } else {
                            iBaseCallBack.onSuccess();
                        }
                    }

                    public void onFail(String str4, String str5) {
                        iBaseCallBack.onFail();
                    }

                    public void onFail(int i, String str4) {
                        iBaseCallBack.onFail();
                    }
                }, requestConfig);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void deleteQuanZi(final String str, final String str2, final String str3, final IBaseModel.IBaseCallBack iBaseCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.6
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                RequestConfig requestConfig = new RequestConfig();
                hashMap.put("talkid", str2);
                hashMap.put("userid", str3);
                requestConfig.setReadTimeout(10000);
                requestConfig.setNeedCache(false);
                requestConfig.setCacheTime(0);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.6.1
                    public void onCancelled() {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str4) {
                        if (!((FlagJsonBean) new Gson().fromJson(str4, FlagJsonBean.class)).isFlag()) {
                            iBaseCallBack.onFail();
                        } else {
                            iBaseCallBack.onSuccess();
                        }
                    }

                    public void onFail(String str4, String str5) {
                        iBaseCallBack.onFail();
                    }

                    public void onFail(int i, String str4) {
                        iBaseCallBack.onFail();
                    }
                }, requestConfig);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void changeZan(final String str, final String str2, final String str3, final int i, IBaseModel.IBaseCallBack iBaseCallBack) {
        new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.7
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("userid", str3);
                hashMap.put(e.p, String.valueOf(i));
                hashMap.put("talkid", str2);
                ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.7.1
                    public void onCancelled() {
                    }

                    public void onFail(int i2, String str4) {
                    }

                    public void onFail(String str4, String str5) {
                    }

                    public void onFinish() {
                    }

                    public void onProgress(double d) {
                    }

                    public void onSuccess(String str4) {
                    }
                }, new Object[0]);
            }
        }).start();
    }

    @Override // com.example.is.model.IQuanModel
    public void sendComment(final String str, final QuanComment quanComment, final int i, final IQuanModel.IAddCommentCallBack iAddCommentCallBack) {
        if (quanComment.getTalkId() != null) {
            String str2 = "";
            if (quanComment.getTalkId().equals("") || quanComment.getSendUser() == null || quanComment.getSendUser().getUserId() == null || quanComment.getSendUser().getUserId().equals("")) {
                return;
            }
            if (quanComment.getToUser() != null && quanComment.getToUser().getUserId() != null) {
                str2 = quanComment.getToUser().getUserId();
            }
            final String str3 = str2;
            new Thread(new Runnable() { // from class: com.example.is.model.QuanModel.8
                @Override // java.lang.Runnable
                public void run() {
                    HashMap hashMap = new HashMap();
                    hashMap.put("talkid", quanComment.getTalkId());
                    hashMap.put("userid", quanComment.getSendUser().getUserId());
                    hashMap.put("touserid", str3);
                    hashMap.put("content", quanComment.getContent());
                    ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.8.1
                        public void onCancelled() {
                        }

                        public void onFinish() {
                        }

                        public void onProgress(double d) {
                        }

                        public void onSuccess(String str4) {
                            CommentJsonBean commentJsonBean = (CommentJsonBean) new Gson().fromJson(str4, CommentJsonBean.class);
                            if (commentJsonBean.isFlag()) {
                                quanComment.setId(commentJsonBean.getCommentID());
                                iAddCommentCallBack.onSuccess(quanComment, i);
                                return;
                            }
                            iAddCommentCallBack.onFail();
                        }

                        public void onFail(String str4, String str5) {
                            iAddCommentCallBack.onFail();
                        }

                        public void onFail(int i2, String str4) {
                            iAddCommentCallBack.onFail();
                        }
                    }, new Object[0]);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuanItem parseDeatilJson(QuanListJaonBean quanListJaonBean) {
        Date date;
        Date date2;
        Date date3;
        String str;
        Date date4;
        QuanItem quanItem = new QuanItem();
        QuanItemJsonBean message = quanListJaonBean.getMessage();
        String id = message.getId();
        String userId = message.getUserId();
        String userName = message.getUserName();
        String sl_id = message.getSl_id();
        String sl_name = message.getSl_name();
        String userPhoto = message.getUserPhoto();
        String shareUrl = message.getShareUrl();
        String content = message.getContent();
        if (content != null) {
            String replaceAll = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(content).replaceAll("\r\n");
            if (replaceAll.startsWith("\r\n")) {
                replaceAll = replaceAll.substring(2, replaceAll.length());
            }
            if (replaceAll.endsWith("\r\n")) {
                replaceAll = replaceAll.substring(0, replaceAll.length() - 2);
            }
            content = replaceAll.replaceAll("\r\n", "<br>");
        }
        String str2 = content;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS");
        try {
            date = simpleDateFormat.parse(message.getCreateTime());
        } catch (ParseException e) {
            e.printStackTrace();
            date = null;
        }
        int hits = message.getHits();
        boolean isiIsZan = message.isiIsZan();
        String localPath = message.getLocalPath();
        int fileType = message.getFileType();
        String location = message.getLocation();
        String activity_id = message.getActivity_id();
        String activity_type = message.getActivity_type();
        ArrayList<String> userIdPic = message.getUserIdPic();
        ArrayList<QuanGiftJsonBean> gifts = message.getGifts();
        ArrayList<QuanComment> arrayList = new ArrayList<>();
        Iterator<QuanCommentJsonBean> it = message.getRepliess().iterator();
        while (true) {
            date2 = date;
            if (!it.hasNext()) {
                break;
            }
            QuanCommentJsonBean next = it.next();
            ArrayList<String> arrayList2 = userIdPic;
            QuanComment quanComment = new QuanComment();
            int i = fileType;
            String id2 = next.getId();
            String str3 = localPath;
            String content2 = next.getContent();
            String str4 = sl_name;
            String msg_id = next.getMsg_id();
            try {
                date4 = simpleDateFormat.parse(next.getCreateTime());
                str = userPhoto;
            } catch (ParseException e2) {
                e2.printStackTrace();
                str = userPhoto;
                date4 = null;
            }
            String userId2 = next.getUserId();
            String str5 = userName;
            String userName2 = next.getUserName();
            String str6 = userId;
            String sl_id2 = next.getSl_id();
            String str7 = sl_id;
            String photo = next.getPhoto();
            String str8 = str2;
            String replaySlid = next.getReplaySlid();
            QuanItem quanItem2 = quanItem;
            String replyId = next.getReplyId();
            String str9 = id;
            String replayName = next.getReplayName();
            quanComment.setId(id2);
            quanComment.setContent(content2);
            quanComment.setSendTime(date4);
            quanComment.setTalkId(msg_id);
            QuanUser quanUser = new QuanUser();
            quanUser.setUserId(sl_id2 + "_" + userId2);
            quanUser.setUserName(userName2);
            quanUser.setHeadPath(photo);
            quanComment.setSendUser(quanUser);
            if (replaySlid != null && !replaySlid.equals("") && replyId != null && !replyId.equals("")) {
                QuanUser quanUser2 = new QuanUser();
                quanUser2.setUserId(replaySlid + "_" + replyId);
                quanUser2.setUserName(replayName);
                quanUser2.setHeadPath("");
                quanComment.setToUser(quanUser2);
            }
            arrayList.add(quanComment);
            date = date2;
            userIdPic = arrayList2;
            fileType = i;
            localPath = str3;
            sl_name = str4;
            userPhoto = str;
            userName = str5;
            userId = str6;
            sl_id = str7;
            str2 = str8;
            quanItem = quanItem2;
            id = str9;
        }
        QuanItem quanItem3 = quanItem;
        String str10 = id;
        String str11 = userId;
        String str12 = userName;
        String str13 = sl_id;
        String str14 = sl_name;
        String str15 = userPhoto;
        int i2 = fileType;
        ArrayList<String> arrayList3 = userIdPic;
        String str16 = localPath;
        String str17 = str2;
        ArrayList<ZanEntity> arrayList4 = new ArrayList<>();
        for (ZanEntityJsonBean zanEntityJsonBean : message.getZans()) {
            ZanEntity zanEntity = new ZanEntity();
            String id3 = zanEntityJsonBean.getId();
            String msgid = zanEntityJsonBean.getMsgid();
            String sl_id3 = zanEntityJsonBean.getSl_id();
            String userid = zanEntityJsonBean.getUserid();
            String username = zanEntityJsonBean.getUsername();
            String usericon = zanEntityJsonBean.getUsericon();
            try {
                date3 = simpleDateFormat.parse(zanEntityJsonBean.getCtm());
            } catch (ParseException e3) {
                e3.printStackTrace();
                date3 = null;
            }
            zanEntity.setId(id3);
            zanEntity.setMsgid(msgid);
            zanEntity.setZanTime(date3);
            QuanUser quanUser3 = new QuanUser();
            quanUser3.setUserId(sl_id3 + "_" + userid);
            quanUser3.setHeadPath(usericon);
            quanUser3.setUserName(username);
            zanEntity.setZanUser(quanUser3);
            arrayList4.add(zanEntity);
        }
        ArrayList<ImageBean> arrayList5 = new ArrayList<>();
        for (String str18 : message.getImgPaths()) {
            if (str18 != null) {
                String[] split = str18.split("@ispt@");
                if (split.length < 3) {
                    String str19 = split[0];
                    if (str19 != null) {
                        ImageBean imageBean = new ImageBean();
                        imageBean.setPath(str19);
                        imageBean.setHeight(120);
                        imageBean.setWidth(120);
                        arrayList5.add(imageBean);
                    }
                } else {
                    String str20 = split[0];
                    int intValue = Integer.valueOf(split[1]).intValue();
                    int intValue2 = Integer.valueOf(split[2]).intValue();
                    if (str20 != null) {
                        ImageBean imageBean2 = new ImageBean();
                        imageBean2.setPath(str20);
                        imageBean2.setHeight(intValue2);
                        imageBean2.setWidth(intValue);
                        arrayList5.add(imageBean2);
                    }
                }
            }
        }
        ArrayList<ImageBean> arrayList6 = new ArrayList<>();
        for (String str21 : message.getRarimgPaths()) {
            if (str21 != null) {
                String[] split2 = str21.split("@ispt@");
                if (split2.length < 3) {
                    if (split2[0] != null) {
                        ImageBean imageBean3 = new ImageBean();
                        imageBean3.setPath(split2[0]);
                        imageBean3.setHeight(120);
                        imageBean3.setWidth(120);
                        arrayList6.add(imageBean3);
                    }
                } else {
                    String str22 = split2[0];
                    int intValue3 = Integer.valueOf(split2[1]).intValue();
                    int intValue4 = Integer.valueOf(split2[2]).intValue();
                    if (str22 != null) {
                        ImageBean imageBean4 = new ImageBean();
                        imageBean4.setPath(str22);
                        imageBean4.setHeight(intValue4);
                        imageBean4.setWidth(intValue3);
                        arrayList6.add(imageBean4);
                    }
                }
            }
        }
        quanItem3.setId(str10);
        quanItem3.setContent(str17);
        QuanUser quanUser4 = new QuanUser();
        quanUser4.setUserId(str13 + "_" + str11);
        quanUser4.setUserName(str12);
        quanUser4.setHeadPath(str15);
        quanUser4.setSchoolName(str14);
        quanItem3.setSendUser(quanUser4);
        ArrayList<String> arrayList7 = new ArrayList<>();
        arrayList7.add(str16);
        quanItem3.setLocalPaths(arrayList7);
        quanItem3.setFileType(i2);
        quanItem3.setIconImages(arrayList3);
        quanItem3.setTime(date2);
        quanItem3.setHits(hits);
        quanItem3.setiIsZan(isiIsZan);
        quanItem3.setComments(arrayList);
        quanItem3.setPrasses(arrayList4);
        quanItem3.setImagePaths(arrayList5);
        quanItem3.setRarImagePaths(arrayList6);
        quanItem3.setGifts(gifts);
        quanItem3.setLocation(location);
        quanItem3.setActivityType(activity_type);
        quanItem3.setActivityId(activity_id);
        quanItem3.setShareUrl(shareUrl);
        return quanItem3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.example.is.model.QuanModel$10] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.example.is.model.QuanModel$9] */
    public ArrayList<Map<String, Object>>[] parseAreaJson(String str) {
        ArrayList<Map<String, Object>>[] arrayListArr = {new ArrayList<>(), new ArrayList<>(), new ArrayList<>()};
        Gson gson = new Gson();
        JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
        Iterator it = asJsonObject.getAsJsonArray("list").iterator();
        while (it.hasNext()) {
            QuanAreaJsonBean quanAreaJsonBean = (QuanAreaJsonBean) gson.fromJson((JsonElement) it.next(), new TypeToken<QuanAreaJsonBean>() { // from class: com.example.is.model.QuanModel.9
            }.getType());
            HashMap hashMap = new HashMap();
            hashMap.put("strList", quanAreaJsonBean.getClName());
            hashMap.put("cl_id", quanAreaJsonBean.getClId());
            hashMap.put("flag", quanAreaJsonBean.getFlag());
            hashMap.put("right", quanAreaJsonBean.getRight());
            arrayListArr[0].add(hashMap);
        }
        JsonArray asJsonArray = asJsonObject.getAsJsonArray("userTypeList");
        if (asJsonArray != null && asJsonArray.size() > 0) {
            Iterator it2 = asJsonArray.iterator();
            while (it2.hasNext()) {
                QuanUserTypeAreaJsonBean quanUserTypeAreaJsonBean = (QuanUserTypeAreaJsonBean) gson.fromJson((JsonElement) it2.next(), new TypeToken<QuanUserTypeAreaJsonBean>() { // from class: com.example.is.model.QuanModel.10
                }.getType());
                HashMap hashMap2 = new HashMap();
                hashMap2.put("type_name", quanUserTypeAreaJsonBean.getTypeName());
                hashMap2.put("type_id", quanUserTypeAreaJsonBean.getTypeId());
                arrayListArr[1].add(hashMap2);
            }
        }
        String valueOf = String.valueOf(asJsonObject.get("cl_id"));
        HashMap hashMap3 = new HashMap();
        hashMap3.put("default_cl_id", valueOf);
        arrayListArr[2].add(hashMap3);
        return arrayListArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<QuanItem> parseResult(String str) {
        Date date;
        Date date2;
        SimpleDateFormat simpleDateFormat;
        Date date3;
        ArrayList<QuanItem> arrayList = new ArrayList<>();
        Date date4 = null;
        if (str == null || str.equals("")) {
            return null;
        }
        ArrayList<QuanItemJsonBean> result = ((QuanListJaonBean) new Gson().fromJson(str, QuanListJaonBean.class)).getResult();
        if (result.size() <= 0) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (i2 < result.size()) {
            QuanItem quanItem = new QuanItem();
            QuanItemJsonBean quanItemJsonBean = result.get(i2);
            String id = quanItemJsonBean.getId();
            String content = quanItemJsonBean.getContent();
            if (content != null) {
                content = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(content).replaceAll("\r\n");
                if (content.startsWith("\r\n")) {
                    content = content.substring(2, content.length());
                }
                if (content.endsWith("\r\n")) {
                    content = content.substring(i, content.length() - 2);
                }
            }
            String str2 = content;
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS");
            try {
                date = simpleDateFormat2.parse(quanItemJsonBean.getCreateTime());
            } catch (ParseException e) {
                e.printStackTrace();
                date = date4;
            }
            int hits = quanItemJsonBean.getHits();
            String cl_id = quanItemJsonBean.getCl_id();
            boolean isiIsZan = quanItemJsonBean.isiIsZan();
            String userId = quanItemJsonBean.getUserId();
            String userName = quanItemJsonBean.getUserName();
            String sl_id = quanItemJsonBean.getSl_id();
            String sl_name = quanItemJsonBean.getSl_name();
            ArrayList<QuanItemJsonBean> arrayList2 = result;
            String userPhoto = quanItemJsonBean.getUserPhoto();
            int i3 = i2;
            int fileType = quanItemJsonBean.getFileType();
            ArrayList<QuanItem> arrayList3 = arrayList;
            String localPath = quanItemJsonBean.getLocalPath();
            String location = quanItemJsonBean.getLocation();
            if (IsStringUtil.isEmpty(location)) {
                location = "其他·其他";
            }
            SimpleDateFormat simpleDateFormat3 = simpleDateFormat2;
            String activity_id = quanItemJsonBean.getActivity_id();
            String activity_type = quanItemJsonBean.getActivity_type();
            String isAttention = quanItemJsonBean.getIsAttention();
            String shareUrl = quanItemJsonBean.getShareUrl();
            quanItem.setId(id);
            quanItem.setContent(str2);
            quanItem.setTime(date);
            quanItem.setHits(hits);
            quanItem.setCl_id(cl_id);
            quanItem.setiIsZan(isiIsZan);
            quanItem.setFileType(fileType);
            quanItem.setLocation(location);
            quanItem.setActivityId(activity_id);
            quanItem.setActivityType(activity_type);
            quanItem.setIsAttention(isAttention);
            quanItem.setShareUrl(shareUrl);
            ArrayList<String> arrayList4 = new ArrayList<>();
            arrayList4.add(localPath);
            quanItem.setLocalPaths(arrayList4);
            QuanUser quanUser = new QuanUser();
            quanUser.setUserId(sl_id + "_" + userId);
            quanUser.setHeadPath(userPhoto);
            quanUser.setUserName(userName);
            quanUser.setSchoolName(sl_name);
            quanItem.setSendUser(quanUser);
            ArrayList<ImageBean> arrayList5 = new ArrayList<>();
            for (String str3 : quanItemJsonBean.getImgPaths()) {
                ImageBean imageBean = new ImageBean();
                String[] split = str3.split("@ispt@");
                if (split.length != 3) {
                    imageBean.setPath(split[0]);
                    imageBean.setHeight(120);
                    imageBean.setWidth(120);
                    arrayList5.add(imageBean);
                } else {
                    String str4 = split[0];
                    int intValue = Integer.valueOf(split[1]).intValue();
                    int intValue2 = Integer.valueOf(split[2]).intValue();
                    imageBean.setPath(str4);
                    imageBean.setHeight(intValue2);
                    imageBean.setWidth(intValue);
                    arrayList5.add(imageBean);
                }
            }
            quanItem.setImagePaths(arrayList5);
            ArrayList<ImageBean> arrayList6 = new ArrayList<>();
            for (String str5 : quanItemJsonBean.getRarimgPaths()) {
                ImageBean imageBean2 = new ImageBean();
                String[] split2 = str5.split("@ispt@");
                if (split2.length != 3) {
                    imageBean2.setPath(split2[0]);
                    imageBean2.setHeight(120);
                    imageBean2.setWidth(120);
                    arrayList6.add(imageBean2);
                } else {
                    String str6 = split2[0];
                    int intValue3 = Integer.valueOf(split2[1]).intValue();
                    int intValue4 = Integer.valueOf(split2[2]).intValue();
                    imageBean2.setPath(str6);
                    imageBean2.setHeight(intValue4);
                    imageBean2.setWidth(intValue3);
                    arrayList6.add(imageBean2);
                }
            }
            quanItem.setRarImagePaths(arrayList6);
            ArrayList<ZanEntity> arrayList7 = new ArrayList<>();
            for (ZanEntityJsonBean zanEntityJsonBean : quanItemJsonBean.getZans()) {
                try {
                    simpleDateFormat = simpleDateFormat3;
                    try {
                        date3 = simpleDateFormat.parse(zanEntityJsonBean.getCtm());
                    } catch (ParseException e2) {
                        e = e2;
                        e.printStackTrace();
                        date3 = null;
                        String id2 = zanEntityJsonBean.getId();
                        String msgid = zanEntityJsonBean.getMsgid();
                        String sl_id2 = zanEntityJsonBean.getSl_id();
                        String userid = zanEntityJsonBean.getUserid();
                        String username = zanEntityJsonBean.getUsername();
                        ZanEntity zanEntity = new ZanEntity();
                        zanEntity.setId(id2);
                        zanEntity.setMsgid(msgid);
                        zanEntity.setZanTime(date3);
                        QuanUser quanUser2 = new QuanUser();
                        quanUser2.setUserId(sl_id2 + "_" + userid);
                        quanUser2.setUserName(username);
                        zanEntity.setZanUser(quanUser2);
                        arrayList7.add(zanEntity);
                        simpleDateFormat3 = simpleDateFormat;
                    }
                } catch (ParseException e3) {
                    e = e3;
                    simpleDateFormat = simpleDateFormat3;
                }
                String id22 = zanEntityJsonBean.getId();
                String msgid2 = zanEntityJsonBean.getMsgid();
                String sl_id22 = zanEntityJsonBean.getSl_id();
                String userid2 = zanEntityJsonBean.getUserid();
                String username2 = zanEntityJsonBean.getUsername();
                ZanEntity zanEntity2 = new ZanEntity();
                zanEntity2.setId(id22);
                zanEntity2.setMsgid(msgid2);
                zanEntity2.setZanTime(date3);
                QuanUser quanUser22 = new QuanUser();
                quanUser22.setUserId(sl_id22 + "_" + userid2);
                quanUser22.setUserName(username2);
                zanEntity2.setZanUser(quanUser22);
                arrayList7.add(zanEntity2);
                simpleDateFormat3 = simpleDateFormat;
            }
            SimpleDateFormat simpleDateFormat4 = simpleDateFormat3;
            quanItem.setPrasses(arrayList7);
            ArrayList<QuanComment> arrayList8 = new ArrayList<>();
            for (QuanCommentJsonBean quanCommentJsonBean : quanItemJsonBean.getRepliess()) {
                String id3 = quanCommentJsonBean.getId();
                String content2 = quanCommentJsonBean.getContent();
                try {
                    date2 = simpleDateFormat4.parse(quanCommentJsonBean.getCreateTime());
                } catch (ParseException e4) {
                    e4.printStackTrace();
                    date2 = null;
                }
                QuanUser quanUser3 = new QuanUser();
                String userId2 = quanCommentJsonBean.getUserId();
                String sl_id3 = quanCommentJsonBean.getSl_id();
                quanUser3.setUserId(sl_id3 + "_" + userId2);
                quanUser3.setUserName(quanCommentJsonBean.getUserName());
                QuanUser quanUser4 = new QuanUser();
                String replyId = quanCommentJsonBean.getReplyId();
                String replaySlid = quanCommentJsonBean.getReplaySlid();
                if (IsStringUtil.isEmpty(replyId) || IsStringUtil.isEmpty(replaySlid)) {
                    quanUser4 = null;
                } else {
                    quanUser4.setUserId(replaySlid + "_" + replyId);
                    quanUser4.setUserName(quanCommentJsonBean.getReplayName());
                }
                String msg_id = quanCommentJsonBean.getMsg_id();
                QuanComment quanComment = new QuanComment();
                quanComment.setId(id3);
                quanComment.setContent(content2);
                quanComment.setSendTime(date2);
                quanComment.setTalkId(msg_id);
                quanComment.setSendUser(quanUser3);
                quanComment.setToUser(quanUser4);
                arrayList8.add(quanComment);
            }
            quanItem.setComments(arrayList8);
            quanItem.setIconImages(quanItemJsonBean.getUserIdPic());
            quanItem.setGifts(quanItemJsonBean.getGifts());
            if (!IsStringUtil.isEmpty(quanItem.getContent()) || ((quanItem.getImagePaths() != null && quanItem.getImagePaths().size() > 0) || (quanItem.getRarImagePaths() != null && quanItem.getRarImagePaths().size() > 0))) {
                arrayList = arrayList3;
                arrayList.add(quanItem);
            } else {
                arrayList = arrayList3;
            }
            i2 = i3 + 1;
            result = arrayList2;
            date4 = null;
            i = 0;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> getUserInfo(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        QuanUserConterJsonBean quanUserConterJsonBean = (QuanUserConterJsonBean) new Gson().fromJson(str, QuanUserConterJsonBean.class);
        String username = quanUserConterJsonBean.getUsername();
        int talkcount = quanUserConterJsonBean.getTalkcount();
        String photo = quanUserConterJsonBean.getPhoto();
        int zancount = quanUserConterJsonBean.getZancount();
        hashMap.put("UserName", username);
        hashMap.put("UserPath", photo);
        hashMap.put("quanziCount", Integer.valueOf(talkcount));
        hashMap.put("zanCount", Integer.valueOf(zancount));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<QuanItem> parseQuanConterJson(String str) {
        Date date;
        Date date2;
        Iterator<QuanItemJsonBean> it;
        Date date3;
        String str2;
        String str3;
        ArrayList<QuanItem> arrayList = new ArrayList<>();
        Iterator<QuanItemJsonBean> it2 = ((QuanUserConterJsonBean) new Gson().fromJson(str, QuanUserConterJsonBean.class)).getMessagelist().iterator();
        while (it2.hasNext()) {
            QuanItemJsonBean next = it2.next();
            QuanItem quanItem = new QuanItem();
            String id = next.getId();
            String content = next.getContent();
            String userId = next.getUserId();
            String userName = next.getUserName();
            String userPhoto = next.getUserPhoto();
            String sl_id = next.getSl_id();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS");
            try {
                date = simpleDateFormat.parse(next.getCreateTime());
            } catch (ParseException e) {
                e.printStackTrace();
                date = null;
            }
            int hits = next.getHits();
            String cl_id = next.getCl_id();
            boolean isiIsZan = next.isiIsZan();
            int fileType = next.getFileType();
            quanItem.setId(id);
            quanItem.setContent(content);
            QuanUser quanUser = new QuanUser();
            quanUser.setUserId(sl_id + "_" + userId);
            quanUser.setUserName(userName);
            quanUser.setHeadPath(userPhoto);
            quanItem.setSendUser(quanUser);
            quanItem.setCl_id(cl_id);
            quanItem.setTime(date);
            quanItem.setHits(hits);
            quanItem.setiIsZan(isiIsZan);
            quanItem.setFileType(fileType);
            ArrayList<ImageBean> arrayList2 = new ArrayList<>();
            for (String str4 : next.getImgPaths()) {
                if (str4 != null && (str3 = str4.split("@ispt@")[0]) != null && !str3.equals("")) {
                    ImageBean imageBean = new ImageBean();
                    imageBean.setPath(str3);
                    arrayList2.add(imageBean);
                }
            }
            quanItem.setImagePaths(arrayList2);
            ArrayList<ImageBean> arrayList3 = new ArrayList<>();
            for (String str5 : next.getRarimgPaths()) {
                if (str5 != null && (str2 = str5.split("@ispt@")[0]) != null && !str2.equals("")) {
                    ImageBean imageBean2 = new ImageBean();
                    imageBean2.setPath(str2);
                    arrayList3.add(imageBean2);
                }
            }
            quanItem.setRarImagePaths(arrayList3);
            ArrayList<ZanEntity> arrayList4 = new ArrayList<>();
            for (ZanEntityJsonBean zanEntityJsonBean : next.getZans()) {
                try {
                    date3 = simpleDateFormat.parse(zanEntityJsonBean.getCtm());
                } catch (ParseException e2) {
                    e2.printStackTrace();
                    date3 = null;
                }
                String id2 = zanEntityJsonBean.getId();
                String msgid = zanEntityJsonBean.getMsgid();
                String sl_id2 = zanEntityJsonBean.getSl_id();
                String userid = zanEntityJsonBean.getUserid();
                String username = zanEntityJsonBean.getUsername();
                ZanEntity zanEntity = new ZanEntity();
                zanEntity.setId(id2);
                zanEntity.setMsgid(msgid);
                zanEntity.setZanTime(date3);
                QuanUser quanUser2 = new QuanUser();
                quanUser2.setUserId(sl_id2 + "_" + userid);
                quanUser2.setUserName(username);
                zanEntity.setZanUser(quanUser2);
                arrayList4.add(zanEntity);
            }
            quanItem.setPrasses(arrayList4);
            ArrayList<QuanComment> arrayList5 = new ArrayList<>();
            for (QuanCommentJsonBean quanCommentJsonBean : next.getRepliess()) {
                String id3 = quanCommentJsonBean.getId();
                String content2 = quanCommentJsonBean.getContent();
                try {
                    date2 = simpleDateFormat.parse(quanCommentJsonBean.getCreateTime());
                } catch (ParseException e3) {
                    e3.printStackTrace();
                    date2 = null;
                }
                QuanUser quanUser3 = new QuanUser();
                String userId2 = quanCommentJsonBean.getUserId();
                String sl_id3 = quanCommentJsonBean.getSl_id();
                quanUser3.setUserId(sl_id3 + "_" + userId2);
                quanUser3.setUserName(quanCommentJsonBean.getUserName());
                QuanUser quanUser4 = new QuanUser();
                String replyId = quanCommentJsonBean.getReplyId();
                String replaySlid = quanCommentJsonBean.getReplaySlid();
                if (IsStringUtil.isEmpty(replyId) || IsStringUtil.isEmpty(replaySlid)) {
                    it = it2;
                    quanUser4 = null;
                } else {
                    it = it2;
                    quanUser4.setUserId(replaySlid + "_" + replyId);
                    quanUser4.setUserName(quanCommentJsonBean.getReplayName());
                }
                String msg_id = quanCommentJsonBean.getMsg_id();
                QuanComment quanComment = new QuanComment();
                quanComment.setId(id3);
                quanComment.setContent(content2);
                quanComment.setSendTime(date2);
                quanComment.setTalkId(msg_id);
                quanComment.setSendUser(quanUser3);
                quanComment.setToUser(quanUser4);
                arrayList5.add(quanComment);
                it2 = it;
            }
            quanItem.setComments(arrayList5);
            quanItem.setIconImages(next.getUserIdPic());
            arrayList.add(quanItem);
        }
        return arrayList;
    }

    @Override // com.example.is.model.IQuanModel
    public void uploadQuanzi(String str, String str2, String str3, ArrayList<String> arrayList, final IQuanModel.IUploadCallBack iUploadCallBack, int i, String str4) {
        File bitmap2File;
        ArrayList arrayList2 = new ArrayList();
        RequestConfig requestConfig = new RequestConfig();
        int size = arrayList.size() <= 9 ? arrayList.size() : 9;
        for (int i2 = 0; i2 < size; i2++) {
            if (!arrayList.get(i2).contains("add_flag")) {
                arrayList2.add(new KeyValue("file", new File(arrayList.get(i2))));
                if (i == 2 && (bitmap2File = bitmap2File(getVideoThumb2(arrayList.get(i2)), "abc_img")) != null && bitmap2File.exists()) {
                    arrayList2.add(new KeyValue("img", bitmap2File));
                    arrayList2.add(new KeyValue("localPath", arrayList.get(i2)));
                }
            }
        }
        arrayList2.add(new KeyValue("txt", str3));
        arrayList2.add(new KeyValue("userid", str2));
        arrayList2.add(new KeyValue("fileType", String.valueOf(i)));
        arrayList2.add(new KeyValue("flag", str4));
        requestConfig.setReadTimeout(60000);
        requestConfig.setNeedCache(false);
        ISHttpUtils.upload(str, null, arrayList2, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.11
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onSuccess(String str5) {
                if (((FlagJsonBean) new Gson().fromJson(str5, FlagJsonBean.class)).isFlag()) {
                    iUploadCallBack.onSuccess();
                } else {
                    iUploadCallBack.onFail();
                }
            }

            public void onFail(String str5, String str6) {
                iUploadCallBack.onFail();
            }

            public void onFail(int i3, String str5) {
                iUploadCallBack.onFail();
            }

            public void onProgress(double d) {
                iUploadCallBack.onProgress(d);
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.IQuanModel
    public void getGiftTypeList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean> iBaseCallBackWithListResult) {
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setNeedCache(false);
        requestConfig.setCacheTime(0);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.12
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                iBaseCallBackWithListResult.onSuccess(((QuanGiftListJsonBean) new Gson().fromJson(str2, QuanGiftListJsonBean.class)).getList());
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.IQuanModel
    public void sendGift(String str, final Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setNeedCache(false);
        requestConfig.setCacheTime(0);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.13
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (((FlagJsonBean) new Gson().fromJson(str2, FlagJsonBean.class)).isFlag()) {
                    HashMap hashMap = new HashMap();
                    QuanGiftJsonBean quanGiftJsonBean = new QuanGiftJsonBean();
                    quanGiftJsonBean.setUserName(String.valueOf(map.get("username")));
                    if (String.valueOf(map.get("userid")).split("_").length >= 2) {
                        quanGiftJsonBean.setUserId(String.valueOf(map.get("userid")).split("_")[1]);
                        quanGiftJsonBean.setSl_id(String.valueOf(map.get("userid")).split("_")[0]);
                    }
                    quanGiftJsonBean.setBg_num(Integer.parseInt(String.valueOf(map.get("bg_num"))));
                    quanGiftJsonBean.setPg_id(String.valueOf(map.get("pg_id")));
                    quanGiftJsonBean.setPg_img(String.valueOf(map.get("pg_IMG")));
                    quanGiftJsonBean.setPg_name(String.valueOf(map.get("pg_name")));
                    hashMap.put("talkid", String.valueOf(map.get("talkid")));
                    hashMap.put("gift", quanGiftJsonBean);
                    iBaseCallBackWithMapResult.onSuccess(hashMap);
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResult.onFail();
            }
        }, requestConfig);
    }

    @Override // com.example.is.model.IQuanModel
    public void findActivityList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<QuanActivitiesJsonBean.QuanActivityBean> iBaseCallBackWithListResult) {
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setNeedCache(false);
        requestConfig.setCacheTime(0);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.QuanModel.14
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                QuanActivitiesJsonBean quanActivitiesJsonBean = (QuanActivitiesJsonBean) new Gson().fromJson(str2, QuanActivitiesJsonBean.class);
                if (quanActivitiesJsonBean == null || quanActivitiesJsonBean.getResult() == null || quanActivitiesJsonBean.getResult().size() <= 0) {
                    iBaseCallBackWithListResult.onFail();
                } else {
                    iBaseCallBackWithListResult.onSuccess(quanActivitiesJsonBean.getResult());
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, requestConfig);
    }

    private Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }

    private File bitmap2File(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/image//" + str + ".jpg");
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                try {
                    fileOutputStream.flush();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return file;
            } catch (IOException unused) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.flush();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}