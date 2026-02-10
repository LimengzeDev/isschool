package com.xckj.fileselectorlibrary.utils.photoSelect;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.MediaStore;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.model.PhotoFolderInfo;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.FileSelect;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PhotoTools {
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0151, code lost:
        if (r15 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0161, code lost:
        if (r15 == null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0163, code lost:
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0166, code lost:
        r32 = new java.lang.String[]{"_id", "bucket_id", "bucket_display_name", "_data", "datetaken", "_data"};
        r0 = new com.xckj.fileselectorlibrary.model.PhotoFolderInfo();
        r0.setFolderId(0);
        r0.setFolderName(r36.getResources().getString(com.xckj.fileselectorlibrary.R.string.all_video));
        r0.setPhotoList(new java.util.ArrayList());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x019c, code lost:
        if (com.xckj.fileselectorlibrary.utils.FileSelect.getFunctionConfig().isEnableVideo() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x019e, code lost:
        r7.add(1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01a2, code lost:
        r14 = r36.getContentResolver().query(android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI, r32, "", null, "datetaken DESC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b2, code lost:
        if (r14 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01b4, code lost:
        r2 = r14.getColumnIndex("bucket_display_name");
        r4 = r14.getColumnIndex("bucket_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c0, code lost:
        if (r14.moveToNext() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01c2, code lost:
        r14.getInt(r4);
        r14.getString(r2);
        r5 = r14.getColumnIndex("_data");
        r6 = r23;
        r8 = r14.getInt(r14.getColumnIndex(r6));
        r5 = r14.getString(r5);
        r9 = new java.io.File(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01df, code lost:
        if (r11 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01e5, code lost:
        if (r11.contains(r5) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01eb, code lost:
        if (r9.exists() == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01f5, code lost:
        if (r9.length() <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01f7, code lost:
        r9 = new com.xckj.fileselectorlibrary.model.PhotoInfo();
        r9.setPhotoId(r8);
        r9.setPhotoPath(r5);
        r9.setThumbPath(getThumbPath(r36, r8));
        r9.setTypeFlag("video");
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0214, code lost:
        if (r0.getCoverPhoto() != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0216, code lost:
        r0.setCoverPhoto(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0219, code lost:
        r0.getPhotoList().add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0220, code lost:
        if (r10 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0226, code lost:
        if (r10.size() <= 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x022c, code lost:
        if (r10.contains(r5) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x022e, code lost:
        r8 = new java.util.HashMap<>();
        r8.put(r5, r9);
        r37.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x023e, code lost:
        r23 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0242, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0244, code lost:
        if (r14 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0247, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0248, code lost:
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x024a, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x024b, code lost:
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x024c, code lost:
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x024f, code lost:
        if (r14 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0251, code lost:
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0254, code lost:
        r1 = r22;
        r1.addAll(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0259, code lost:
        if (r10 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x025b, code lost:
        r10.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025e, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x025f, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0260, code lost:
        if (r14 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0262, code lost:
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0265, code lost:
        throw r0;
     */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0267: MOVE  (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:100:0x0267 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<PhotoFolderInfo> getAllPhotoFolder(Context context, ArrayList<HashMap<String, PhotoInfo>> arrayList) {
        Cursor cursor;
        String str;
        ArrayList arrayList2;
        Cursor cursor2;
        Cursor cursor3;
        String string;
        String str2 = "_id";
        ArrayList arrayList3 = new ArrayList();
        String[] strArr = {"_id", "bucket_id", "bucket_display_name", "_data", "datetaken", "date_modified", "orientation", "_data"};
        ArrayList arrayList4 = new ArrayList();
        HashMap hashMap = new HashMap();
        PhotoFolderInfo photoFolderInfo = new PhotoFolderInfo();
        photoFolderInfo.setFolderId(0);
        photoFolderInfo.setFolderName(context.getResources().getString(R.string.all_photo));
        photoFolderInfo.setPhotoList(new ArrayList());
        arrayList4.add(0, photoFolderInfo);
        ArrayList<String> selectedList = FileSelect.getFunctionConfig().getSelectedList();
        ArrayList<String> filterList = FileSelect.getFunctionConfig().getFilterList();
        try {
            try {
                cursor2 = MediaStore.Images.Media.query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "", null, "date_modified DESC");
                if (cursor2 != null) {
                    try {
                        int columnIndex = cursor2.getColumnIndex("bucket_display_name");
                        int columnIndex2 = cursor2.getColumnIndex("bucket_id");
                        while (cursor2.moveToNext()) {
                            int i = cursor2.getInt(columnIndex2);
                            String string2 = cursor2.getString(columnIndex);
                            int i2 = columnIndex2;
                            int columnIndex3 = cursor2.getColumnIndex("_data");
                            int i3 = columnIndex;
                            int i4 = cursor2.getInt(cursor2.getColumnIndex(str2));
                            String string3 = cursor2.getString(columnIndex3);
                            arrayList2 = arrayList3;
                            try {
                                string = cursor2.getString(cursor2.getColumnIndex("date_modified"));
                                str = str2;
                            } catch (Exception e) {
                                e = e;
                                str = str2;
                            }
                            try {
                                File file = new File(string3);
                                if ((filterList == null || !filterList.contains(string3)) && file.exists() && file.length() > 0) {
                                    PhotoInfo photoInfo = new PhotoInfo();
                                    photoInfo.setPhotoId(i4);
                                    photoInfo.setPhotoPath(string3);
                                    photoInfo.setTypeFlag("image");
                                    photoInfo.setThumbPath(string3);
                                    photoInfo.setTime(string);
                                    if (photoFolderInfo.getCoverPhoto() == null) {
                                        photoFolderInfo.setCoverPhoto(photoInfo);
                                    }
                                    photoFolderInfo.getPhotoList().add(photoInfo);
                                    PhotoFolderInfo photoFolderInfo2 = (PhotoFolderInfo) hashMap.get(Integer.valueOf(i));
                                    if (photoFolderInfo2 == null) {
                                        photoFolderInfo2 = new PhotoFolderInfo();
                                        photoFolderInfo2.setPhotoList(new ArrayList());
                                        photoFolderInfo2.setFolderId(i);
                                        photoFolderInfo2.setFolderName(string2);
                                        photoFolderInfo2.setCoverPhoto(photoInfo);
                                        hashMap.put(Integer.valueOf(i), photoFolderInfo2);
                                        arrayList4.add(photoFolderInfo2);
                                    }
                                    photoFolderInfo2.getPhotoList().add(photoInfo);
                                    if (selectedList != null && selectedList.size() > 0 && selectedList.contains(string3)) {
                                        HashMap<String, PhotoInfo> hashMap2 = new HashMap<>();
                                        hashMap2.put(string3, photoInfo);
                                        arrayList.add(hashMap2);
                                    }
                                }
                                columnIndex2 = i2;
                                columnIndex = i3;
                                arrayList3 = arrayList2;
                                str2 = str;
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str = str2;
                        arrayList2 = arrayList3;
                    }
                }
                str = str2;
                arrayList2 = arrayList3;
            } catch (Throwable th) {
                th = th;
                cursor = cursor3;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            str = "_id";
            arrayList2 = arrayList3;
            cursor2 = null;
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
    }

    private static String getThumbPath(Context context, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI;
        Cursor query = contentResolver.query(uri, new String[]{"_data", "video_id"}, "video_id=" + i, null, null);
        return query.moveToFirst() ? query.getString(query.getColumnIndex("_data")) : "";
    }

    public static Bitmap getVideoThumb2(String str) {
        return ThumbnailUtils.createVideoThumbnail(str, 1);
    }
}