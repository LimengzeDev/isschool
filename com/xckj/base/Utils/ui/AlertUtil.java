package com.xckj.base.Utils.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.xckj.base.R;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;

public class AlertUtil {
    public static void showConfirmAlert(Context context, int i, int i2, int i3) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(context, R.style.ISDialogTheme);
        iSAlertDialog.setTitle(i);
        iSAlertDialog.setMessage(context.getString(i2));
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(i3, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.ui.AlertUtil.1
            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
            }
        });
        iSAlertDialog.show();
    }

    public static void showConfirmAlertWithClickListener(Context context, int i, int i2, int i3, final DialogInterface.OnClickListener onClickListener) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(context, R.style.ISDialogTheme);
        iSAlertDialog.setTitle(i);
        iSAlertDialog.setMessage(context.getString(i2));
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(i3, new ISAlertDialog.OnClickListener() { // from class: com.xckj.base.Utils.ui.AlertUtil.2
            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                DialogInterface.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(iSAlertDialog2, -1);
                }
            }
        });
        iSAlertDialog.show();
    }
}