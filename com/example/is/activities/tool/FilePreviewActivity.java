package com.example.is.activities.tool;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Environment;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.chat.ChatActivity;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.chat.ChatOperationUtil;
import com.example.is.utils.chat.ChatShareUtil;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.tbs.reader.ITbsReaderCallback;
import com.tencent.tbs.reader.TbsFileInterfaceImpl;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class FilePreviewActivity extends BaseActivitySimple {
    private static final String TAG = "FileDisplayActivity";
    private String btnColor;
    private int canCount;
    private String chatImg;
    private String chatName;
    private String chatType;
    private String fileName;
    private String filePath;
    private FrameLayout filePreViewLayout;
    private String fileUrl;
    private String navicolor;
    private RelativeLayout noSupportLayout;
    private TextView noSupportNameView;
    private Button noSupportOpenBtn;
    private TextView noSupportSizeView;
    private TextView noSupportTypeView;
    private ArrayList<Map<String, Object>> oList;
    private int openCount;
    private Button optBtn;
    private PopupWindow popupWindow;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String userType;
    private static final String OPT_LATELY = "最近打开";
    private static final String OPT_SHARE_CHAT = "文件转发";
    private static final String OPT_SHARE_OTHER = "文件分享";
    private static final String OPT_ADD_FAVORITE = "添加收藏";
    private static final String OPT_OTHER_APP = "外部查看";
    private static final String[] OPT_STRS = {OPT_LATELY, OPT_SHARE_CHAT, OPT_SHARE_OTHER, OPT_ADD_FAVORITE, OPT_OTHER_APP};
    private static final int[] OPT_ICON_RES_IDS = {2131821131, 2131821132, 2131821133, 2131821130, 2131821187};
    private boolean isSupport = true;
    private boolean isOpening = false;
    private AdapterView.OnItemClickListener clickListener = new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.6
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            String valueOf = String.valueOf(((Map) FilePreviewActivity.this.oList.get(i)).get("strList"));
            valueOf.hashCode();
            char c = 65535;
            switch (valueOf.hashCode()) {
                case 715917784:
                    if (valueOf.equals(FilePreviewActivity.OPT_OTHER_APP)) {
                        c = 0;
                        break;
                    }
                    break;
                case 794394612:
                    if (valueOf.equals(FilePreviewActivity.OPT_SHARE_OTHER)) {
                        c = 1;
                        break;
                    }
                    break;
                case 794883188:
                    if (valueOf.equals(FilePreviewActivity.OPT_SHARE_CHAT)) {
                        c = 2;
                        break;
                    }
                    break;
                case 821714846:
                    if (valueOf.equals(FilePreviewActivity.OPT_LATELY)) {
                        c = 3;
                        break;
                    }
                    break;
                case 859930142:
                    if (valueOf.equals(FilePreviewActivity.OPT_ADD_FAVORITE)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    FilePreviewActivity.this.openInOtherApp(new File(FilePreviewActivity.this.filePath), FilePreviewActivity.this.fileUrl);
                    break;
                case 1:
                    IWXAPI createWXAPI = WXAPIFactory.createWXAPI(FilePreviewActivity.this, "wx76b33beb9b123912", false);
                    WXFileObject wXFileObject = new WXFileObject();
                    wXFileObject.filePath = FileUtils.getWeiChartFileUri(FilePreviewActivity.this, new File(FilePreviewActivity.this.filePath));
                    WXMediaMessage wXMediaMessage = new WXMediaMessage(wXFileObject);
                    wXMediaMessage.title = FilePreviewActivity.this.fileName;
                    SendMessageToWX.Req req = new SendMessageToWX.Req();
                    req.transaction = System.currentTimeMillis() + "";
                    req.message = wXMediaMessage;
                    req.scene = 0;
                    createWXAPI.sendReq(req);
                    break;
                case 2:
                    if (!"1".equals(FilePreviewActivity.this.chatType) && !PushConstants.PUSH_FLYME_3_CHANGE_VERSION_START.equals(FilePreviewActivity.this.chatType) && (!PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(FilePreviewActivity.this.chatType) || !"教师".equals(FilePreviewActivity.this.userType))) {
                        if ("2".equals(FilePreviewActivity.this.chatType) || (PushConstants.PUSH_TYPE_WITHDRAW_NOTIFICATION.equals(FilePreviewActivity.this.chatType) && !"教师".equals(FilePreviewActivity.this.userType))) {
                            FilePreviewActivity.this.showToastMsg(R.string.no_pay_for_chat);
                            break;
                        } else {
                            FilePreviewActivity.this.showToastMsg("未知的类型");
                            break;
                        }
                    } else {
                        ChatShareUtil.NEED_SEND_TO_CHAT = true;
                        ChatShareUtil.MSG_TYPE_NEED_SEND = ChatShareUtil.MSG_TYPE.MSG_TYPE_FILE;
                        ChatShareUtil.MSG_DATA_NEED_SEND = FilePreviewActivity.this.filePath;
                        FilePreviewActivity.this.opChatActivity();
                        break;
                    }
                    break;
                case 3:
                    FilePreviewActivity.this.startActivity(new Intent((Context) FilePreviewActivity.this, (Class<?>) LatelyFileListActivity.class));
                    break;
                case 4:
                    FilePreviewActivity.this.showFileNameConfirmAlert();
                    break;
            }
            FilePreviewActivity.this.popupWindow.dismiss();
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_file_preview);
        if (!QbSdk.isTbsCoreInited()) {
            Log.e("cjqlog", "onCreate 进入重新初始化");
            QbSdk.initX5Environment(getApplicationContext(), (QbSdk.PreInitCallback) null);
        }
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.userID = loginInfo.getUserID();
        this.userType = loginInfo.getUserType();
        this.chatName = loginInfo.getChatName();
        this.schoolID = loginInfo.getSchoolID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.navicolor = loginInfo.getNavicolor();
        this.btnColor = loginInfo.getBtnColor();
        this.chatImg = loginInfo.getChatPhoto();
        this.chatType = loginInfo.getChatType();
        View findViewById = findViewById(2131362912);
        StatusBarUtil.initSystemBar(this, findViewById);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            findViewById.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        TextView textView = (TextView) findViewById.findViewById(2131362902);
        textView.setText(R.string.file_preview);
        Button button = (Button) findViewById.findViewById(2131362559);
        this.optBtn = button;
        button.setBackgroundResource(R.drawable.android_btn_opt);
        this.optBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FilePreviewActivity.this.showOptWindow();
            }
        });
        ((ImageButton) findViewById.findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TbsFileInterfaceImpl.getInstance().closeFileReader();
                FilePreviewActivity.this.finish();
            }
        });
        this.filePreViewLayout = (FrameLayout) findViewById(R.id.layout_content);
        this.noSupportLayout = (RelativeLayout) findViewById(R.id.layout_file_no_support);
        this.noSupportTypeView = (TextView) findViewById(R.id.text_file_type);
        this.noSupportNameView = (TextView) findViewById(R.id.text_file_name);
        this.noSupportSizeView = (TextView) findViewById(R.id.text_file_size);
        this.noSupportOpenBtn = (Button) findViewById(R.id.btn_open_by_other);
        if (bundle != null) {
            this.fileName = bundle.getString("fileName");
            this.fileUrl = bundle.getString("url");
            this.filePath = bundle.getString("path");
            this.isSupport = bundle.getBoolean("isSupport", true);
            this.canCount = bundle.getInt("canCount", -1);
            this.openCount = bundle.getInt("openCount", -1);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("fileName");
                this.fileName = stringExtra;
                if (!IsStringUtil.isEmpty(stringExtra)) {
                    textView.setText(this.fileName);
                }
                this.fileUrl = intent.getStringExtra("url");
                this.filePath = intent.getStringExtra("path");
                this.isSupport = intent.getBooleanExtra("isSupport", true);
                this.canCount = intent.getIntExtra("canCount", -1);
                this.openCount = intent.getIntExtra("openCount", -1);
            }
        }
        if (IsStringUtil.isEmpty(this.filePath)) {
            return;
        }
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/TbsReaderTemp");
        if (file.exists()) {
            return;
        }
        Log.d(TAG, "准备创建/sdcard/TbsReaderTemp！！");
        if (file.mkdir()) {
            return;
        }
        Log.e(TAG, "创建/sdcard/TbsReaderTemp失败！！！！！");
    }

    protected void onResume() {
        if (this.isSupport) {
            if (!this.isOpening) {
                openFile();
            }
        } else {
            showNoSupportView();
        }
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void openFile() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("filePath", this.filePath);
        bundle.putString("fileExt", getFileType(this.filePath));
        bundle.putString("tempPath", getCacheDir().getAbsolutePath());
        bundle.putBoolean("file_reader_goto_last_pos", true);
        int openFileReader = TbsFileInterfaceImpl.getInstance().openFileReader(this, bundle, new ITbsReaderCallback() { // from class: com.example.is.activities.tool.FilePreviewActivity.3
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                Log.e(FilePreviewActivity.TAG, "onCallBackAction: integer=" + num + "---------o=" + obj + "-----------o1=" + obj2);
            }
        }, this.filePreViewLayout);
        Log.e(TAG, "openFile: bool=" + openFileReader);
        this.filePreViewLayout.setVisibility(0);
        this.noSupportLayout.setVisibility(8);
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131822020);
        int i2 = this.openCount;
        if (i2 >= 0 && (i = this.canCount) > 0) {
            String string = getString(R.string.alert_open_file_warning_with_count, new Object[]{Integer.valueOf(i + i2), Integer.valueOf(this.canCount)});
            SpannableString spannableString = new SpannableString(string);
            int indexOf = string.indexOf(String.valueOf(this.canCount + this.openCount));
            int lastIndexOf = string.lastIndexOf(String.valueOf(this.canCount));
            spannableString.setSpan(new StyleSpan(3), indexOf, String.valueOf(this.canCount + this.openCount).length() + indexOf, 18);
            spannableString.setSpan(new StyleSpan(3), lastIndexOf, String.valueOf(this.canCount).length() + lastIndexOf, 18);
            iSAlertDialog.setMessage(spannableString);
        } else {
            iSAlertDialog.setMessage(getString(R.string.alert_open_file_warning));
        }
        iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
        iSAlertDialog.show();
        if (openFileReader != 0) {
            this.isOpening = false;
            if (QbSdk.isTbsCoreInited()) {
                ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this, 2131886361);
                iSAlertDialog2.setTitle(2131822020);
                getString(R.string.open_file_failed_uninstall);
                iSAlertDialog2.setPositiveButton((int) R.string.open_file_by_local_app, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.4
                    /* JADX WARN: Type inference failed for: r3v7, types: [android.content.Context, com.example.is.activities.tool.FilePreviewActivity] */
                    public void OnClick(ISAlertDialog iSAlertDialog3, View view) {
                        iSAlertDialog3.dismiss();
                        File file = new File(FilePreviewActivity.this.filePath);
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW");
                            if ("*/*".equals(FileUtils.geiFileMineType(file.getName()))) {
                                intent.setData(FileUtils.getFileUri(FilePreviewActivity.this, file));
                            } else {
                                intent.setDataAndType(FileUtils.getFileUri(FilePreviewActivity.this, file), FileUtils.geiFileMineType(file.getName()));
                            }
                            intent.setFlags(1);
                            intent.addFlags(268435456);
                            if (AppInfoUtil.isIntentAvaileble(FilePreviewActivity.this, intent)) {
                                FilePreviewActivity.this.startActivity(intent);
                            } else {
                                FilePreviewActivity.this.showToastMsg(2131820715);
                            }
                            FilePreviewActivity.this.finish();
                        } catch (ActivityNotFoundException unused) {
                            if (!IsStringUtil.isEmpty(FilePreviewActivity.this.fileUrl)) {
                                try {
                                    ?? r3 = FilePreviewActivity.this;
                                    AppInfoUtil.getBrowserApp((Context) r3, ((FilePreviewActivity) r3).fileUrl);
                                    FilePreviewActivity.this.finish();
                                    return;
                                } catch (Exception unused2) {
                                    FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                                    FilePreviewActivity.this.finish();
                                    return;
                                }
                            }
                            FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                            FilePreviewActivity.this.finish();
                        }
                    }
                });
                iSAlertDialog2.setCancelable(false);
                iSAlertDialog2.setCloseViewVisible(true);
                iSAlertDialog2.show();
                return;
            }
            showToastMsg(R.string.open_file_failed_nonsupport);
            finish();
            return;
        }
        this.isOpening = true;
        insertOpenData();
    }

    private void showNoSupportView() {
        this.filePreViewLayout.setVisibility(8);
        this.noSupportLayout.setVisibility(0);
        final File file = new File(this.filePath);
        String[] split = this.filePath.split("\\.");
        this.noSupportTypeView.setText(split[split.length - 1].toUpperCase());
        this.noSupportNameView.setText(file.getName());
        this.noSupportSizeView.setText(FileUtils.formetFileSize(file.length()));
        this.noSupportOpenBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.5
            /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context, com.example.is.activities.tool.FilePreviewActivity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if ("*/*".equals(FileUtils.geiFileMineType(file.getName()))) {
                        intent.setData(FileUtils.getFileUri(FilePreviewActivity.this, file));
                    } else {
                        intent.setDataAndType(FileUtils.getFileUri(FilePreviewActivity.this, file), FileUtils.geiFileMineType(file.getName()));
                    }
                    intent.setFlags(1);
                    intent.addFlags(268435456);
                    if (AppInfoUtil.isIntentAvaileble(FilePreviewActivity.this, intent)) {
                        FilePreviewActivity.this.startActivity(intent);
                    } else {
                        FilePreviewActivity.this.showToastMsg(2131820715);
                    }
                    FilePreviewActivity.this.finish();
                } catch (ActivityNotFoundException unused) {
                    if (!IsStringUtil.isEmpty(FilePreviewActivity.this.fileUrl)) {
                        try {
                            ?? r3 = FilePreviewActivity.this;
                            AppInfoUtil.getBrowserApp((Context) r3, ((FilePreviewActivity) r3).fileUrl);
                            FilePreviewActivity.this.finish();
                            return;
                        } catch (Exception unused2) {
                            FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                            FilePreviewActivity.this.finish();
                            return;
                        }
                    }
                    FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                    FilePreviewActivity.this.finish();
                }
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("fileName", this.fileName);
        bundle.putString("url", this.fileUrl);
        bundle.putString("path", this.filePath);
        bundle.putBoolean("isSupport", this.isSupport);
        bundle.putInt("canCount", this.canCount);
        bundle.putInt("openCount", this.openCount);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void insertOpenData() {
        String valueOf = String.valueOf(SPUtils.get(this, "fileLately", ""));
        if (valueOf != null) {
            if (valueOf.contains("\n" + this.filePath + "\t")) {
                return;
            }
        }
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        SPUtils.put(this, "fileLately", valueOf + "\n" + this.filePath + "\t" + format);
    }

    private String getFileType(String str) {
        if (IsStringUtil.isEmpty(str)) {
            Log.d(TAG, "paramString---->null");
            return "";
        }
        Log.d(TAG, "paramString:" + str);
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf <= -1) {
            Log.d(TAG, "i <= -1");
            return "";
        }
        String substring = str.substring(lastIndexOf + 1);
        Log.d(TAG, "paramString.substring(i + 1)------>" + substring);
        return substring;
    }

    protected void onStop() {
        super.onStop();
    }

    protected void onDestroy() {
        super.onDestroy();
        onStopDisplay();
    }

    public void onStopDisplay() {
        TbsFileInterfaceImpl.getInstance().closeFileReader();
        this.isOpening = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showOptWindow() {
        this.oList = new ArrayList<>();
        int i = 0;
        while (true) {
            String[] strArr = OPT_STRS;
            if (i >= strArr.length) {
                break;
            }
            String str = strArr[i];
            int[] iArr = OPT_ICON_RES_IDS;
            String string = iArr.length > i ? getString(iArr[i]) : "";
            HashMap hashMap = new HashMap();
            hashMap.put("strList", str);
            hashMap.put("strIcon", string);
            this.oList.add(hashMap);
            i++;
        }
        SimpleAdapter simpleAdapter = new SimpleAdapter(this, this.oList, R.layout.layout_file_preview_opt_item, new String[]{"strList", "strIcon"}, new int[]{2131362828, R.id.icon_view});
        ListView listView = new ListView(this);
        listView.setAdapter((ListAdapter) simpleAdapter);
        listView.setOnItemClickListener(this.clickListener);
        listView.setOverScrollMode(2);
        String str2 = this.btnColor;
        if (str2 != null && str2.contains("#")) {
            listView.setBackgroundColor(Color.parseColor(this.btnColor));
        } else {
            listView.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
        }
        listView.setDivider(new ColorDrawable(-1));
        listView.setDividerHeight(2);
        this.popupWindow = new PopupWindow((Context) this);
        listView.measure(0, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = (int) (windowManager.getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.popupWindow.setWidth((int) (width / 3.0f));
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.showAsDropDown(this.optBtn, 0, 0);
    }

    private int getListHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            View view = adapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            i += view.getMeasuredHeight();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showFileNameConfirmAlert() {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131822020);
        iSAlertDialog.setMessage(getString(R.string.need_set_favorite_name));
        iSAlertDialog.setEditVisibility(true);
        iSAlertDialog.getEditView().setText(this.fileName);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.7
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                String obj = iSAlertDialog2.getEditView().getText().toString();
                if (IsStringUtil.isEmpty(obj)) {
                    FilePreviewActivity.this.showToastMsg(R.string.need_set_favorite_name);
                    return;
                }
                iSAlertDialog2.dismiss();
                FilePreviewActivity.this.uploadFileToFavorites(obj, new File(FilePreviewActivity.this.filePath));
            }
        });
        iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.FilePreviewActivity.8
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void opChatActivity() {
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog(this);
        }
        this.progressDialog.setMessage(getString(R.string.chat_init_loading));
        this.progressDialog.setCancelable(false);
        this.progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("nickname", this.chatName);
        hashMap.put("userid", this.userID);
        hashMap.put("slid", this.schoolID);
        ChatOperationUtil.initChat(this, this.schoolIP, hashMap, new IBaseModel.IBaseCallBack() { // from class: com.example.is.activities.tool.FilePreviewActivity.9
            public void onProgress() {
            }

            public void onSuccess() {
                if (FilePreviewActivity.this.progressDialog != null) {
                    FilePreviewActivity.this.progressDialog.dismiss();
                }
                ChatActivity.startChatActivity(FilePreviewActivity.this);
                FilePreviewActivity.this.finish();
            }

            public void onFail() {
                if (FilePreviewActivity.this.progressDialog != null) {
                    FilePreviewActivity.this.progressDialog.dismiss();
                }
                FilePreviewActivity.this.showToastMsg(2131821470);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFileToFavorites(String str, File file) {
        if (file == null) {
            showToastMsg(R.string.file_not_exist_or_is_null);
        } else if (IsStringUtil.isEmpty(str)) {
            showToastMsg(R.string.need_set_favorite_name);
        } else {
            showLoading(2131821266, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new KeyValue("file", file));
            arrayList.add(new KeyValue("sl_id", this.schoolID));
            arrayList.add(new KeyValue("userid", this.userID));
            arrayList.add(new KeyValue("fileName", str));
            arrayList.add(new KeyValue("fileExt", this.fileName));
            ISHttpUtils.upload(this.schoolIP + getString(R.string.method_file_add_favorite), null, arrayList, new CommonHttpCallback<String>() { // from class: com.example.is.activities.tool.FilePreviewActivity.10
                public void onCancelled() {
                }

                public void onProgress(double d) {
                }

                public void onSuccess(String str2) {
                    IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str2, IntFlagJsonBean.class);
                    if (intFlagJsonBean == null || IsStringUtil.isEmpty(intFlagJsonBean.getMsg())) {
                        return;
                    }
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(FilePreviewActivity.this, 2131886361);
                    iSAlertDialog.setTitle(2131822020);
                    iSAlertDialog.setMessage(intFlagJsonBean.getMsg());
                    iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
                    iSAlertDialog.setCloseViewVisible(true);
                    iSAlertDialog.show();
                }

                public void onFail(String str2, String str3) {
                    FilePreviewActivity.this.showToastMsg(str2);
                }

                public void onFail(int i, String str2) {
                    FilePreviewActivity.this.showToastMsg(i);
                }

                public void onFinish() {
                    FilePreviewActivity.this.hideLoading();
                }
            }, new Object[0]);
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private class OpenFileByOtherClickableSpan extends ClickableSpan {
        private OpenFileByOtherClickableSpan() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
            textPaint.setTextSize(textPaint.getTextSize() * 1.2f);
            textPaint.setColor(UIUtils.getColor(FilePreviewActivity.this, (int) R.color.text_user_blue));
        }

        /* JADX WARN: Type inference failed for: r4v7, types: [android.content.Context, com.example.is.activities.tool.FilePreviewActivity] */
        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            File file = new File(FilePreviewActivity.this.filePath);
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                if ("*/*".equals(FileUtils.geiFileMineType(file.getName()))) {
                    intent.setData(FileUtils.getFileUri(FilePreviewActivity.this, file));
                } else {
                    intent.setDataAndType(FileUtils.getFileUri(FilePreviewActivity.this, file), FileUtils.geiFileMineType(file.getName()));
                }
                intent.setFlags(1);
                intent.addFlags(268435456);
                if (AppInfoUtil.isIntentAvaileble(FilePreviewActivity.this, intent)) {
                    FilePreviewActivity.this.startActivity(intent);
                } else {
                    FilePreviewActivity.this.showToastMsg(2131820715);
                }
                FilePreviewActivity.this.finish();
            } catch (ActivityNotFoundException unused) {
                if (!IsStringUtil.isEmpty(FilePreviewActivity.this.fileUrl)) {
                    try {
                        ?? r4 = FilePreviewActivity.this;
                        AppInfoUtil.getBrowserApp((Context) r4, ((FilePreviewActivity) r4).fileUrl);
                        FilePreviewActivity.this.finish();
                        return;
                    } catch (Exception unused2) {
                        FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                        FilePreviewActivity.this.finish();
                        return;
                    }
                }
                FilePreviewActivity.this.showToastMsg(R.string.open_file_failed_nonsupport);
                FilePreviewActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void openInOtherApp(File file, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(FileUtils.getFileUri(this, file));
            intent.setFlags(1);
            intent.addFlags(268435456);
            if (AppInfoUtil.isIntentAvaileble(this, intent)) {
                startActivity(intent);
            } else {
                ToastUtil.showToast(this, 2131820715);
            }
        } catch (ActivityNotFoundException unused) {
            AppInfoUtil.getBrowserApp(this, str);
        }
    }
}