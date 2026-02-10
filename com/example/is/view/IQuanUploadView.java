package com.example.is.view;

import android.content.DialogInterface;
import com.xckj.base.base.IBaseView;

public interface IQuanUploadView extends IBaseView {
    void OnUploadProgress(double d);

    void onUploadSuccess();

    void setUploadState(int i);

    void showDialogWithTwoBtn(String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2);

    void showUploadProgress();
}