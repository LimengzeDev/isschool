package com.example.is.activities.tool;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.myis.ISFilePreviewWebviewActivity;
import com.example.is.adapter.quan.LatelyFileListAdapter;
import com.example.is.bean.login.LoginResultInfoBean;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.base.BaseActivitySimple;
import com.xckj.fileselectorlibrary.model.FileInfo;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;

public class LatelyFileListActivity extends BaseActivitySimple {
    private ArrayList<FileInfo> fileList;
    private ListView fileListView;
    private LinearLayout linearLayout;
    private String schoolID;
    private String schoolIP;
    private String userID;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_file_lately);
        findViewById();
        initData();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolIP = loginInfo.getSchoolIp();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
    }

    private void findViewById() {
        this.linearLayout = (LinearLayout) findViewById(2131362912);
        this.fileListView = (ListView) findViewById(R.id.list_file);
        ((TextView) findViewById(2131362902)).setText(R.string.file_lately);
        ((ImageButton) findViewById(2131362903)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.LatelyFileListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LatelyFileListActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData() {
        this.fileList = new ArrayList<>();
        String valueOf = String.valueOf(SPUtils.get(this, "fileLately", ""));
        for (String str : valueOf.split("\n")) {
            String[] split = str.split("\t");
            if (split.length >= 3) {
                String str2 = split[0];
                String str3 = split[1];
                String str4 = split[2];
                FileInfo fileInfo = new FileInfo();
                fileInfo.setFileName(str4);
                fileInfo.setFilePath(str2);
                fileInfo.setTime(str3);
                this.fileList.add(fileInfo);
            }
        }
        SPUtils.put(this, "fileLately", valueOf);
        setListUI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setListUI() {
        this.fileListView.setAdapter((ListAdapter) new LatelyFileListAdapter(this.fileList, this));
        this.fileListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.LatelyFileListActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                String formatEncode = BaseStringUtil.formatEncode(URLDecoder.decode(Base64.encodeToString(((FileInfo) LatelyFileListActivity.this.fileList.get(i)).getFilePath().getBytes(), 0)));
                Intent intent = new Intent((Context) LatelyFileListActivity.this, (Class<?>) ISFilePreviewWebviewActivity.class);
                intent.putExtra("url", "https://kkfileview.ispt.com.cn/onlinePreview?url=" + formatEncode);
                intent.putExtra("fileName", ((FileInfo) LatelyFileListActivity.this.fileList.get(i)).getFileName());
                intent.putExtra("fileUrl", ((FileInfo) LatelyFileListActivity.this.fileList.get(i)).getFilePath());
                intent.putExtra("filePath", "");
                LatelyFileListActivity.this.startActivity(intent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void openInOtherApp(File file, String str) {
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