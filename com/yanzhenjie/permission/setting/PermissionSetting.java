package com.yanzhenjie.permission.setting;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.Constant.BlockConstant;
import com.yanzhenjie.permission.SettingService;
import com.yanzhenjie.permission.source.Source;

public class PermissionSetting implements SettingService {
    private static final String MARK = Build.MANUFACTURER.toLowerCase();
    private Source mSource;

    @Override // com.yanzhenjie.permission.SettingService
    public void cancel() {
    }

    public PermissionSetting(Source source) {
        this.mSource = source;
    }

    @Override // com.yanzhenjie.permission.SettingService
    public void execute() {
        Intent defaultApi;
        String str = MARK;
        if (str.contains("huawei")) {
            defaultApi = huaweiApi(this.mSource.getContext());
        } else if (str.contains("xiaomi")) {
            defaultApi = xiaomiApi(this.mSource.getContext());
        } else if (str.contains("oppo")) {
            defaultApi = oppoApi(this.mSource.getContext());
        } else if (str.contains("vivo")) {
            defaultApi = vivoApi(this.mSource.getContext());
        } else if (str.contains("samsung")) {
            defaultApi = samsungApi(this.mSource.getContext());
        } else if (str.contains("meizu")) {
            defaultApi = meizuApi(this.mSource.getContext());
        } else if (str.contains("smartisan")) {
            defaultApi = smartisanApi(this.mSource.getContext());
        } else {
            defaultApi = defaultApi(this.mSource.getContext());
        }
        try {
            this.mSource.startActivity(defaultApi);
        } catch (Exception unused) {
            Source source = this.mSource;
            source.startActivity(defaultApi(source.getContext()));
        }
    }

    private static Intent defaultApi(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    private static Intent huaweiApi(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return defaultApi(context);
        }
        Intent intent = new Intent();
        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
        return intent;
    }

    private static Intent xiaomiApi(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        intent.putExtra("extra_pkgname", context.getPackageName());
        return intent;
    }

    private static Intent vivoApi(Context context) {
        Intent intent = new Intent();
        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        intent.putExtra("packagename", context.getPackageName());
        if (Build.VERSION.SDK_INT >= 25) {
            intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
        } else {
            intent.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.safeguard.SoftPermissionDetailActivity"));
        }
        return intent;
    }

    private static Intent oppoApi(Context context) {
        return defaultApi(context);
    }

    private static Intent meizuApi(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            return defaultApi(context);
        }
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.setFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
        intent.putExtra(BlockConstant.KEY_BLOCK_PACKAGE_NAME, context.getPackageName());
        intent.setComponent(new ComponentName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity"));
        return intent;
    }

    private static Intent smartisanApi(Context context) {
        return defaultApi(context);
    }

    private static Intent samsungApi(Context context) {
        return defaultApi(context);
    }
}