package com.example.is.activities.tool;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.alipay.sdk.util.l;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.jsonbean.JpushOperationJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.utils.net.UploadUtil;
import com.example.is.utils.tool.phoneOperation.PhoneOperationUtil;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.tool.CompressImageUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BaseActivitySimple;
import java.io.File;

public class CommentActivity extends BaseActivitySimple {
    private boolean isStop = false;
    private Handler mHandler2 = new Handler() { // from class: com.example.is.activities.tool.CommentActivity.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                TextView textView = CommentActivity.this.tv_shuw;
                CommentActivity commentActivity = CommentActivity.this;
                textView.setText(commentActivity.getString(R.string.phone_will_shutdown, new Object[]{Integer.valueOf(commentActivity.time_int)}));
                CommentActivity.access$306(CommentActivity.this);
            } else if (i != 2) {
            } else {
                CommentActivity.this.isStop = true;
                CommentActivity.this.shut_dialog.dismiss();
                PhoneOperationUtil.getInstance().shutDown(CommentActivity.this, true);
                CommentActivity.this.finish();
            }
        }
    };
    private String requestScreenShotUrl;
    private Dialog shut_dialog;
    private int time_int;
    private TextView tv_shuw;
    private String userID;

    static /* synthetic */ int access$306(CommentActivity commentActivity) {
        int i = commentActivity.time_int - 1;
        commentActivity.time_int = i;
        return i;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_comment);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        getWindow().setAttributes(attributes);
        initData();
    }

    public void onWindowFocusChanged(boolean z) {
        Intent intent;
        if (z && (intent = getIntent()) != null) {
            gotoOperation(intent);
        }
        super.onWindowFocusChanged(z);
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        String schoolIp = loginInfo.getSchoolIp();
        String schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.requestScreenShotUrl = schoolIp + getString(R.string.upload_screen_url) + "?userid=" + this.userID + "&sl_id=" + schoolID;
    }

    protected void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.shut_dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.shut_dialog.dismiss();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r1 == 1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        if (r1 == 2) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
        com.example.is.utils.tool.phoneOperation.PhoneOperationUtil.getInstance().turnOnEyeComfort(r6, r7.getBooleanExtra("switch", true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
        com.xckj.base.Utils.tool.ScreentShotUtil.requestTakeScreenshot(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void gotoOperation(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("operationFlag");
            char c = 65535;
            int hashCode = stringExtra.hashCode();
            if (hashCode != -1938589620) {
                if (hashCode != 912108215) {
                    if (hashCode == 1945986898 && stringExtra.equals("captureScreen")) {
                        c = 1;
                    }
                } else if (stringExtra.equals("turnOnEyeComfort")) {
                    c = 2;
                }
            } else if (stringExtra.equals("shutdownDevice")) {
                c = 0;
            }
            alert_shutdown();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void onActivityResult(int i, int i2, final Intent intent) {
        if (i2 == -1) {
            if (i != 1635) {
                Log.i("cjqlog", "onActivityResult unknown request");
            } else if (intent == null) {
                return;
            } else {
                String stringExtra = intent.getStringExtra("flag");
                if (IsStringUtil.isEmpty(stringExtra)) {
                    return;
                }
                stringExtra.hashCode();
                if (stringExtra.equals("captureScreen")) {
                    new Thread(new Runnable() { // from class: com.example.is.activities.tool.CommentActivity.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                byte[] byteArrayExtra = intent.getByteArrayExtra(l.c);
                                if (byteArrayExtra.length <= 0) {
                                    return;
                                }
                                String str = ISConstant.FILE_PATH_SYSTEM_IMAGE + (CommentActivity.this.userID + "_10.jpg");
                                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArrayExtra, 0, byteArrayExtra.length);
                                File file = new File(ISConstant.FILE_PATH_SYSTEM_IMAGE);
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                File file2 = new File(str);
                                if (decodeByteArray != null) {
                                    CompressImageUtil.saveToSD(decodeByteArray, str);
                                    UploadUtil.uploadFile(file2, CommentActivity.this.requestScreenShotUrl);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }).start();
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.example.is.activities.tool.CommentActivity$2] */
    public void alert_shutdown() {
        this.isStop = false;
        this.time_int = 5;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.shutdown_alert);
        View inflate = LayoutInflater.from(this).inflate(R.layout.shuwdown_layout, (ViewGroup) null);
        this.tv_shuw = (TextView) inflate.findViewById(R.id.tv_shuw);
        builder.setView(inflate);
        AlertDialog create = builder.create();
        this.shut_dialog = create;
        create.setCancelable(false);
        this.shut_dialog.show();
        new Thread() { // from class: com.example.is.activities.tool.CommentActivity.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                while (!CommentActivity.this.isStop) {
                    try {
                        if (CommentActivity.this.time_int > 0) {
                            CommentActivity.this.mHandler2.sendEmptyMessage(1);
                        } else {
                            CommentActivity.this.mHandler2.sendEmptyMessage(2);
                        }
                        sleep(1000L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }.start();
    }

    public static void startMyActivity(Context context, JpushOperationJsonBean jpushOperationJsonBean) {
        Intent intent = new Intent(context, CommentActivity.class);
        if (!IsStringUtil.isEmpty(jpushOperationJsonBean.getOperationFlag())) {
            intent.putExtra("operationFlag", jpushOperationJsonBean.getOperationFlag());
        }
        intent.putExtra("switch", jpushOperationJsonBean.isSwitch());
        if (!IsStringUtil.isEmpty(jpushOperationJsonBean.getPackageName())) {
            intent.putExtra("packageName", jpushOperationJsonBean.getPackageName());
        }
        if (!IsStringUtil.isEmpty(jpushOperationJsonBean.getClassName())) {
            intent.putExtra("className", jpushOperationJsonBean.getClassName());
        }
        if (!IsStringUtil.isEmpty(jpushOperationJsonBean.getData())) {
            intent.putExtra("data", jpushOperationJsonBean.getData());
        }
        if (jpushOperationJsonBean.getList() != null && jpushOperationJsonBean.getList().size() > 0) {
            intent.putExtra("list", jpushOperationJsonBean.getList());
        }
        context.startActivity(intent);
    }
}