package com.example.is.utils.tool;

import android.app.Activity;
import android.content.DialogInterface;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;

public class ISWebChromeClient extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        if (webView.getContext() != null && (webView.getContext() instanceof Activity) && !((Activity) webView.getContext()).isFinishing()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(webView.getContext(), 2131886361);
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(str2);
            iSAlertDialog.setCloseViewVisible(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.1
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    jsResult.confirm();
                }
            });
            iSAlertDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.2
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    Log.v("onJsAlert", "keyCode==" + i + "event=" + keyEvent);
                    return true;
                }
            });
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        if (webView.getContext() != null && (webView.getContext() instanceof Activity) && !((Activity) webView.getContext()).isFinishing()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(webView.getContext(), 2131886361);
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(str2);
            iSAlertDialog.setCloseViewVisible(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.3
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    jsResult.confirm();
                }
            });
            iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.4
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    jsResult.cancel();
                }
            });
            iSAlertDialog.show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, final JsPromptResult jsPromptResult) {
        if (webView.getContext() != null && (webView.getContext() instanceof Activity) && !((Activity) webView.getContext()).isFinishing()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(webView.getContext(), 2131886361);
            iSAlertDialog.getEditView().setHint(str3);
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(str2);
            iSAlertDialog.setEditVisibility(true);
            iSAlertDialog.setCloseViewVisible(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.5
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    jsPromptResult.confirm(iSAlertDialog2.getEditView().toString());
                }
            });
            iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.utils.tool.ISWebChromeClient.6
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    jsPromptResult.cancel();
                }
            });
            iSAlertDialog.show();
            return true;
        }
        jsPromptResult.cancel();
        return true;
    }
}