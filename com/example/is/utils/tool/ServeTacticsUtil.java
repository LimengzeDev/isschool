package com.example.is.utils.tool;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import cn.jiguang.api.utils.JCollectionAuth;
import com.example.is.R;
import com.example.is.activities.myis.ISNormalWebviewActivity;
import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;

public class ServeTacticsUtil {
    private static final String TACTICS_STR1 = "本应用隐私授权策略声明";
    private static final String TACTICS_URL1 = "http://app.ispt.com.cn:8084/isschool/phone/commons/privacyPolicyContent.view";

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ServeTacticsCallBack {
        void onFailed();

        void onSuccess();
    }

    public static void showServeTacticsAlert(final Activity activity, String str, final ServeTacticsCallBack serveTacticsCallBack) {
        if (((Boolean) SPUtils.get(activity, "isAgreeTactics", false)).booleanValue()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.TacticsDialogTheme);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.layout_server_tactics, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.title_view);
        TextView textView2 = (TextView) inflate.findViewById(R.id.permission_tactics_view);
        TextView textView3 = (TextView) inflate.findViewById(R.id.text_tactics_agree);
        Button button = (Button) inflate.findViewById(2131361798);
        Button button2 = (Button) inflate.findViewById(2131361799);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.check_agree_tactics);
        textView2.setText(activity.getString(R.string.tactics_content, new Object[]{"ischool"}));
        textView2.setMovementMethod(ScrollingMovementMethod.getInstance());
        if (!IsStringUtil.isEmpty(str)) {
            textView.setText(str);
        }
        SpannableString spannableString = new SpannableString(textView3.getText());
        int indexOf = textView3.getText().toString().indexOf(TACTICS_STR1);
        int i = indexOf + 11;
        spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(activity, (int) R.color.text_user_blue)), indexOf, i, 18);
        spannableString.setSpan(new NoLineClickSpan(activity, "http://app.ispt.com.cn:8084/isschool/phone/commons/privacyPolicyContent.view?appname=isapp"), indexOf, i, 18);
        textView3.setText(spannableString);
        textView3.setMovementMethod(LinkMovementMethod.getInstance());
        builder.setView(inflate);
        builder.setCancelable(false);
        final AlertDialog create = builder.create();
        Window window = create.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.tool.ServeTacticsUtil.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                JCollectionAuth.setAuth(activity, false);
                ServeTacticsCallBack serveTacticsCallBack2 = serveTacticsCallBack;
                if (serveTacticsCallBack2 != null) {
                    serveTacticsCallBack2.onFailed();
                }
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.tool.ServeTacticsUtil.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (checkBox.isChecked()) {
                    create.dismiss();
                    SPUtils.put(activity, "isAgreeTactics", true);
                    MobSDK.submitPolicyGrantResult(true, (OperationCallback) null);
                    JCollectionAuth.setAuth(activity, true);
                    ServeTacticsCallBack serveTacticsCallBack2 = serveTacticsCallBack;
                    if (serveTacticsCallBack2 != null) {
                        serveTacticsCallBack2.onSuccess();
                        return;
                    }
                    return;
                }
                ToastUtil.showToast(activity, (int) R.string.please_agree);
            }
        });
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class NoLineClickSpan extends ClickableSpan {
        Context mContext;
        String url;

        NoLineClickSpan(Context context, String str) {
            this.url = str;
            this.mContext = context;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intent intent = new Intent(this.mContext, ISNormalWebviewActivity.class);
            intent.putExtra("url", this.url);
            this.mContext.startActivity(intent);
        }
    }
}