package com.example.is.bean.quan;

import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import java.util.ArrayList;
import java.util.Date;

public class QuanItem {
    private String activityId;
    private String activityType;
    private String cl_id;
    private ArrayList<QuanComment> comments;
    private String content;
    private int fileType;
    private ArrayList<QuanGiftJsonBean> gifts;
    private int hits;
    private boolean iIsZan;
    private ArrayList<String> iconImages;
    private String id;
    private ArrayList<ImageBean> imagePaths;
    private String isAttention;
    private ArrayList<String> localPaths;
    private String location;
    private boolean moreState;
    private ArrayList<ZanEntity> prasses;
    private ArrayList<ImageBean> rarImagePaths;
    private QuanUser sendUser;
    private String shareUrl;
    private Date time;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public QuanUser getSendUser() {
        return this.sendUser;
    }

    public void setSendUser(QuanUser quanUser) {
        this.sendUser = quanUser;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public Date getTime() {
        return this.time;
    }

    public void setTime(Date date) {
        this.time = date;
    }

    public ArrayList<ImageBean> getImagePaths() {
        return this.imagePaths;
    }

    public void setImagePaths(ArrayList<ImageBean> arrayList) {
        this.imagePaths = arrayList;
    }

    public ArrayList<ImageBean> getRarImagePaths() {
        return this.rarImagePaths;
    }

    public void setRarImagePaths(ArrayList<ImageBean> arrayList) {
        this.rarImagePaths = arrayList;
    }

    public ArrayList<ZanEntity> getPrasses() {
        return this.prasses;
    }

    public void setPrasses(ArrayList<ZanEntity> arrayList) {
        this.prasses = arrayList;
    }

    public ArrayList<QuanComment> getComments() {
        return this.comments;
    }

    public void setComments(ArrayList<QuanComment> arrayList) {
        this.comments = arrayList;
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

    public ArrayList<String> getIconImages() {
        return this.iconImages;
    }

    public void setIconImages(ArrayList<String> arrayList) {
        this.iconImages = arrayList;
    }

    public ArrayList<QuanGiftJsonBean> getGifts() {
        return this.gifts;
    }

    public void setGifts(ArrayList<QuanGiftJsonBean> arrayList) {
        this.gifts = arrayList;
    }

    public ArrayList<String> getLocalPaths() {
        return this.localPaths;
    }

    public void setLocalPaths(ArrayList<String> arrayList) {
        this.localPaths = arrayList;
    }

    public int getFileType() {
        return this.fileType;
    }

    public void setFileType(int i) {
        this.fileType = i;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public void setActivityId(String str) {
        this.activityId = str;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public void setActivityType(String str) {
        this.activityType = str;
    }

    public boolean isMoreState() {
        return this.moreState;
    }

    public void setMoreState(boolean z) {
        this.moreState = z;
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