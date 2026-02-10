package com.xckj.base.Utils.ui.customView;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.xckj.base.R;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.yanzhenjie.permission.RequestExecutor;

public class PermissionDialog {
    public static void showPermissionDialog(Context context, String str, final RequestExecutor requestExecutor, ISAlertDialog.OnClickListener onClickListener) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(context, R.style.ISDialogTheme);
        if (iSAlertDialog.getWindow() != null) {
            iSAlertDialog.getWindow().setDimAmount(0.0f);
        }
        iSAlertDialog.setTitle(R.string.toast_tishi);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.PermissionDialog.1
            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                RequestExecutor.this.execute();
            }
        });
        iSAlertDialog.setNegativeButton(R.string.cancel, onClickListener);
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setCloseViewVisible(false);
        iSAlertDialog.show();
    }

    public static void showPermissionDialog(Activity activity, String str, ISAlertDialog.OnClickListener onClickListener, ISAlertDialog.OnClickListener onClickListener2) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(activity, R.style.ISDialogTheme);
        if (iSAlertDialog.getWindow() != null) {
            iSAlertDialog.getWindow().setDimAmount(0.0f);
        }
        iSAlertDialog.setTitle(R.string.toast_tishi);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setPositiveButton(R.string.confirm, onClickListener);
        iSAlertDialog.setNegativeButton(R.string.cancel, onClickListener2);
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setCloseViewVisible(false);
        iSAlertDialog.show();
    }
}