package com.example.is.bean.jsonbean;

import com.amap.api.services.district.DistrictSearchQuery;
import com.google.gson.annotations.SerializedName;
import com.xckj.base.Utils.BaseStringUtil;
import java.util.ArrayList;
import java.util.List;

public class QuanItemJsonBean {
    @SerializedName("activity_id")
    private String activity_id;
    @SerializedName("activity_type")
    private String activity_type;
    @SerializedName("cl_id")
    private String cl_id;
    @SerializedName("content")
    private String content;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("fileType")
    private String fileType;
    @SerializedName("gifts")
    private ArrayList<QuanGiftJsonBean> gifts;
    @SerializedName("hits")
    private int hits;
    @SerializedName("iIsZan")
    private boolean iIsZan;
    @SerializedName("id")
    private String id;
    @SerializedName("imgPaths")
    private List<String> imgPaths;
    @SerializedName("isfollowed")
    private String isAttention;
    @SerializedName("localPath")
    private String localPath;
    @SerializedName(DistrictSearchQuery.KEYWORDS_DISTRICT)
    private String location;
    @SerializedName("rarimgPaths")
    private List<String> rarimgPaths;
    @SerializedName("repliess")
    private List<QuanCommentJsonBean> repliess;
    @SerializedName("shareUrl")
    private String shareUrl;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("sl_name")
    private String sl_name;
    @SerializedName("userId")
    private String userId;
    @SerializedName("userIdPic")
    private ArrayList<String> userIdPic;
    @SerializedName("userName")
    private String userName;
    @SerializedName("userPhoto")
    private String userPhoto;
    @SerializedName("zans")
    private List<ZanEntityJsonBean> zans;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public int getHits() {
        return this.hits;
    }

    public void setHits(int i) {
        this.hits = i;
    }

    public String getCl_id() {
        return this.cl_id;
    }

    public void setCl_id(String str) {
        this.cl_id = str;
    }

    public boolean isiIsZan() {
        return this.iIsZan;
    }

    public void setiIsZan(boolean z) {
        this.iIsZan = z;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String getSl_name() {
        return this.sl_name;
    }

    public void setSl_name(String str) {
        this.sl_id = str;
    }

    public String getUserPhoto() {
        return this.userPhoto;
    }

    public void setUserPhoto(String str) {
        this.userPhoto = str;
    }

    public List<String> getImgPaths() {
        return this.imgPaths;
    }

    public void setImgPaths(List<String> list) {
        this.imgPaths = list;
    }

    public List<String> getRarimgPaths() {
        return this.rarimgPaths;
    }

    public void setRarimgPaths(List<String> list) {
        this.rarimgPaths = list;
    }

    public List<ZanEntityJsonBean> getZans() {
        return this.zans;
    }

    public void setZans(List<ZanEntityJsonBean> list) {
        this.zans = list;
    }

    public List<QuanCommentJsonBean> getRepliess() {
        return this.repliess;
    }

    public void setRepliess(List<QuanCommentJsonBean> list) {
        this.repliess = list;
    }

    public ArrayList<String> getUserIdPic() {
        return this.userIdPic;
    }

    public void setUserIdPic(ArrayList<String> arrayList) {
        this.userIdPic = arrayList;
    }

    public ArrayList<QuanGiftJsonBean> getGifts() {
        return this.gifts;
    }

    public void setGifts(ArrayList<QuanGiftJsonBean> arrayList) {
        this.gifts = arrayList;
    }

    public int getFileType() {
        if (BaseStringUtil.isNumeric(this.fileType)) {
            return Integer.parseInt(this.fileType);
        }
        return -1;
    }

    public void setFileType(String str) {
        this.fileType = str;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public String getActivity_id() {
        return this.activity_id;
    }

    public void setActivity_id(String str) {
        this.activity_id = str;
    }

    public String getActivity_type() {
        return this.activity_type;
    }

    public void setActivity_type(String str) {
        this.activity_type = str;
    }

    public String getIsAttention() {
        return this.isAttention;
    }

    public void setIsAttention(String str) {
        this.isAttention = str;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }
}