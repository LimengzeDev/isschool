package com.example.is.activities.pay;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.tid.b;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.presenter.PayJifenPresenter;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.pay.alipay.PayResult;
import com.example.is.view.IPayJifenView;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.ui.SoftInputUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseMVPActivity;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PayJifenActivity extends BaseMVPActivity<IPayJifenView, PayJifenPresenter> implements IPayJifenView {
    private static final String INTENT_KEY_CONTENT_STR = "content_str";
    private static final String INTENT_KEY_END_TM = "end_tm";
    private static final String INTENT_KEY_GOODS_TIME = "goodstime";
    private static final String INTENT_KEY_START_TM = "start_tm";
    private static final String sendZhifuState = "sendZhifuState";
    private ImageView aliPayWay;
    private ProgressDialog becomVIPDialog;
    private TextView chong_10;
    private TextView chong_50;
    private TextView chong_edit;
    private EditText edit_num;
    private RelativeLayout edit_num_layout;
    private TextView gotoPay;
    private TextView jifen_num;
    private LinearLayout linearLayout;
    private IWXAPI msgApi;
    private String price_substr;
    private WXPayReceiver receiver;
    private PayReq req;
    private String schoolid;
    private String schoolname;
    private TextView title;
    private ImageButton titleback;
    private String userid;
    private String uuid;
    private ImageView wxPayWay;
    private String payType = ISPayConstant.WX_PAY_TYPE;
    private Handler mHandler = new Handler() { // from class: com.example.is.activities.pay.PayJifenActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            PayResult payResult = new PayResult((Map) message.obj);
            payResult.getResult();
            String resultStatus = payResult.getResultStatus();
            if (TextUtils.equals(resultStatus, "9000")) {
                PayJifenActivity.this.addJifenSucc();
            } else if (TextUtils.equals(resultStatus, "6001")) {
                ToastUtil.showToast(PayJifenActivity.this, (int) R.string.pay_cancel);
            } else if (TextUtils.equals(resultStatus, "6002")) {
                ToastUtil.showToast(PayJifenActivity.this, 2131821470);
            } else if (TextUtils.equals(resultStatus, "8000")) {
                ToastUtil.showToast(PayJifenActivity.this, (int) R.string.toast_zhifu_yes);
            } else {
                ToastUtil.showToast(PayJifenActivity.this, (int) R.string.toast_zhifu_not);
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.pay_jifen);
        init();
        this.msgApi = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912");
        this.req = new PayReq();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        loginInfo.getSchoolIp();
        this.schoolid = loginInfo.getSchoolID();
        this.userid = loginInfo.getUserID();
        String navicolor = loginInfo.getNavicolor();
        this.schoolname = loginInfo.getSchoolName();
        StatusBarUtil.initSystemBar(this, this.linearLayout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.title.setText(getString(R.string.alipay_alert));
        if (bundle != null) {
            this.uuid = bundle.getString("u_uuid");
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.uuid = intent.getStringExtra("u_uuid");
            } else {
                showToastMsg(R.string.toast_no_data);
                finish();
            }
        }
        ((TableRow) findViewById(R.id.ali_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.aliPayWay.setImageResource(R.drawable.pay_select);
                PayJifenActivity.this.wxPayWay.setImageResource(R.drawable.pay_unselect);
                PayJifenActivity.this.payType = ISPayConstant.ALI_PAY_TYPE;
            }
        });
        ((TableRow) findViewById(R.id.wxpay_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.wxPayWay.setImageResource(R.drawable.pay_select);
                PayJifenActivity.this.aliPayWay.setImageResource(R.drawable.pay_unselect);
                PayJifenActivity.this.payType = ISPayConstant.WX_PAY_TYPE;
            }
        });
        TextView textView = (TextView) findViewById(R.id.btn_sure_pay);
        this.gotoPay = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.createOrder();
            }
        });
        this.chong_10.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.edit_num_layout.setVisibility(4);
                PayJifenActivity.this.chong_10.setBackgroundResource(R.drawable.shape_btn_blue);
                PayJifenActivity.this.chong_50.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_edit.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_10.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131100174));
                PayJifenActivity.this.chong_50.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.chong_edit.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.edit_num.setText("");
                SoftInputUtil.hideSoftInput(PayJifenActivity.this, (View) null);
                PayJifenActivity.this.price_substr = "10";
                PayJifenActivity.this.jifen_num.setText(String.valueOf(Double.parseDouble(PayJifenActivity.this.price_substr) * 100.0d));
            }
        });
        this.chong_50.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.edit_num_layout.setVisibility(4);
                PayJifenActivity.this.chong_50.setBackgroundResource(R.drawable.shape_btn_blue);
                PayJifenActivity.this.chong_10.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_edit.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_50.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131100174));
                PayJifenActivity.this.chong_10.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.chong_edit.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.edit_num.setText("");
                SoftInputUtil.hideSoftInput(PayJifenActivity.this, (View) null);
                PayJifenActivity.this.price_substr = "50";
                PayJifenActivity.this.jifen_num.setText(String.valueOf(Double.parseDouble(PayJifenActivity.this.price_substr) * 100.0d));
            }
        });
        this.chong_edit.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.7
            /* JADX WARN: Type inference failed for: r5v18, types: [android.content.Context, com.example.is.activities.pay.PayJifenActivity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.edit_num_layout.setVisibility(0);
                PayJifenActivity.this.chong_edit.setBackgroundResource(R.drawable.shape_btn_blue);
                PayJifenActivity.this.chong_10.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_50.setBackgroundResource(R.drawable.shape_btn_gray);
                PayJifenActivity.this.chong_edit.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131100174));
                PayJifenActivity.this.chong_10.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.chong_50.setTextColor(UIUtils.getColor(PayJifenActivity.this, 2131099697));
                PayJifenActivity.this.edit_num.setText("");
                PayJifenActivity.this.price_substr = "0";
                ?? r5 = PayJifenActivity.this;
                SoftInputUtil.showSoftInput((Context) r5, ((PayJifenActivity) r5).edit_num);
                PayJifenActivity.this.jifen_num.setText(String.valueOf(Double.parseDouble(PayJifenActivity.this.price_substr) * 100.0d));
            }
        });
        this.edit_num.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.pay.PayJifenActivity.8
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.length() <= 0) {
                    PayJifenActivity.this.price_substr = "0";
                    PayJifenActivity.this.jifen_num.setText(String.valueOf(Double.parseDouble(PayJifenActivity.this.price_substr) * 100.0d));
                } else if (charSequence.charAt(0) == '.') {
                    String sb = new StringBuilder(charSequence).insert(0, "0").toString();
                    PayJifenActivity.this.edit_num.setText(sb);
                    PayJifenActivity.this.edit_num.setSelection(sb.length());
                } else {
                    String[] split = charSequence.toString().split("\\.");
                    if (BaseStringUtil.strIsPositiveFloat(charSequence.toString()) && (split.length <= 1 || split[1].length() <= 2)) {
                        PayJifenActivity.this.price_substr = charSequence.toString();
                        PayJifenActivity.this.gotoPay.setEnabled(true);
                        PayJifenActivity.this.jifen_num.setText(String.valueOf(new DecimalFormat("#0.00").format(Double.parseDouble(PayJifenActivity.this.price_substr) * 100.0d)));
                        return;
                    }
                    PayJifenActivity.this.showToastMsg(R.string.toast_price_format);
                    PayJifenActivity.this.gotoPay.setEnabled(false);
                }
            }
        });
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayJifenActivity.this.finish();
            }
        });
        this.receiver = new WXPayReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.setPriority(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        intentFilter.addAction(ISBroadcastConstant.WX_PAY_CALLBACK);
        registerReceiver(this.receiver, intentFilter);
    }

    private void init() {
        this.linearLayout = (LinearLayout) findViewById(2131362912);
        this.title = (TextView) findViewById(2131362902);
        this.titleback = (ImageButton) findViewById(2131362903);
        this.aliPayWay = (ImageView) findViewById(R.id.img_ali_pay_isselect);
        this.wxPayWay = (ImageView) findViewById(R.id.img_wxpay_iisselect);
        this.chong_10 = (TextView) findViewById(R.id.chong_10);
        this.chong_50 = (TextView) findViewById(R.id.chong_50);
        this.chong_edit = (TextView) findViewById(R.id.chong_edit);
        this.edit_num = (EditText) findViewById(R.id.edit_num);
        this.jifen_num = (TextView) findViewById(R.id.jifen_num);
        this.edit_num_layout = (RelativeLayout) findViewById(R.id.edit_num_layout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super.onPause();
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) getSystemService("activity")).getRunningTasks(1);
        if (runningTasks == null || !runningTasks.get(0).topActivity.getPackageName().equalsIgnoreCase(getPackageName())) {
            return;
        }
        ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
        iSAlertDialog.setTitle(2131820695);
        iSAlertDialog.setMessage("检测到窗口被劫持");
        iSAlertDialog.setCancelable(false);
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.pay.PayJifenActivity.10
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                PayJifenActivity.this.finish();
            }
        });
        iSAlertDialog.show();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("u_uuid", this.uuid);
        super.onSaveInstanceState(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        WXPayReceiver wXPayReceiver = this.receiver;
        if (wXPayReceiver != null) {
            unregisterReceiver(wXPayReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void createOrder() {
        if (!BaseStringUtil.strIsPositiveFloat(this.price_substr) || Double.parseDouble(this.price_substr) <= 0.0d) {
            showToastMsg(R.string.toast_price_format);
            return;
        }
        String versionName = AppInfoUtil.getVersionName(this);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("u_uuid", this.uuid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("payname", getString(R.string.recharge) + String.valueOf(Double.parseDouble(this.price_substr) * 100.0d) + getString(R.string.is_jifen));
        hashMap.put("appname", "isapp");
        hashMap.put("sl_id", this.schoolid);
        hashMap.put("schoolname", this.schoolname);
        hashMap.put("userid", this.userid);
        hashMap.put("money", this.price_substr);
        hashMap.put("version", versionName);
        hashMap.put("paytype", this.payType);
        hashMap.put("payfor", ISPayConstant.PAY_FOR_JIFEN);
        hashMap.put("attach", jSONObject.toString());
        ((PayJifenPresenter) this.p).payToSendRedPacket(ISConstant.HTML5_URL_CREATE_ORDER, hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void callWxPay(String str) {
        if (!AppInfoUtil.isContainApp(this, "com.tencent.mm")) {
            ToastUtil.showToast(this, (int) R.string.install_weChat);
        } else if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.req.appId = jSONObject.optString("appid");
                this.req.partnerId = jSONObject.optString("partnerid");
                this.req.prepayId = jSONObject.optString("prepayid");
                this.req.nonceStr = jSONObject.optString("noncestr");
                this.req.timeStamp = jSONObject.optString(b.f);
                this.req.packageValue = jSONObject.optString("package");
                this.req.sign = jSONObject.optString("sign");
                this.req.extData = ISPayConstant.PAY_FOR_JIFEN;
                this.msgApi.registerApp("wx76b33beb9b123912");
                this.msgApi.sendReq(this.req);
            } catch (Exception unused) {
                ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
            }
        } else {
            ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
        }
    }

    public static void startPayActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, PayJifenActivity.class);
        intent.putExtra("u_uuid", str);
        activity.startActivityForResult(intent, 49587);
    }

    @Override // com.example.is.view.IPayJifenView
    public void addJifenSucc() {
        setResult(-1);
        finish();
    }

    @Override // com.example.is.view.IPayJifenView
    public void createOrderSucc(final Map<String, Object> map) {
        String str = this.payType;
        str.hashCode();
        if (str.equals(ISPayConstant.WX_PAY_TYPE)) {
            callWxPay(String.valueOf(map.get("payresult")));
        } else if (str.equals(ISPayConstant.ALI_PAY_TYPE)) {
            new Thread(new Runnable() { // from class: com.example.is.activities.pay.PayJifenActivity.11
                @Override // java.lang.Runnable
                public void run() {
                    Map<String, String> payV2 = new PayTask(PayJifenActivity.this).payV2(String.valueOf(map.get("payresult")), true);
                    Message message = new Message();
                    message.what = 0;
                    message.obj = payV2;
                    PayJifenActivity.this.mHandler.sendMessage(message);
                }
            }).start();
        }
    }

    /* renamed from: createPersenter */
    public PayJifenPresenter m148createPersenter() {
        return new PayJifenPresenter();
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class WXPayReceiver extends BroadcastReceiver {
        public WXPayReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PayJifenActivity.this.addJifenSucc();
        }
    }
}