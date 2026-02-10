package com.example.is.activities.pay;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.tid.b;
import com.coremedia.iso.boxes.UserBox;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.TabActivity;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.SerializableMap;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.presenter.PayPresenter;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.pay.alipay.PayResult;
import com.example.is.view.IPayView;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.SPUtils;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.ActivityController;
import com.xckj.base.base.BaseMVPActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PayAllActivity extends BaseMVPActivity<IPayView, PayPresenter> implements IPayView {
    private static final String INTENT_KEY_ATTACH = "attach";
    private static final String INTENT_KEY_ATTACH_JSON = "attachJson";
    private static final String INTENT_KEY_CONTENT_STR = "content_str";
    private static final String INTENT_KEY_END_TM = "end_tm";
    private static final String INTENT_KEY_GOODS_TIME = "goodstime";
    private static final String INTENT_KEY_PAY_FOR = "pay_for";
    private static final String INTENT_KEY_PRICE_SUBSTR = "price_substr";
    private static final String INTENT_KEY_START_TM = "start_tm";
    private ImageView aliPayWay;
    private SerializableMap attachBundle;
    private String attachJson;
    private String content_str;
    private String end_tm;
    private String goodstime;
    private LinearLayout linearLayout;
    private IWXAPI msgApi;
    private String price_substr;
    private TextView product_price;
    private TextView product_subject;
    private WXPayReceiver receiver;
    private PayReq req;
    private String schoolid;
    private String schoolname;
    private String start_tm;
    private TextView title;
    private ImageButton titleback;
    private TextView tv_tm;
    private String userNmae;
    private String userPhoto;
    private String userid;
    private ImageView wxPayWay;
    private String payPurpose = "";
    private String payType = ISPayConstant.WX_PAY_TYPE;
    private Handler mHandler = new Handler() { // from class: com.example.is.activities.pay.PayAllActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            String resultStatus = new PayResult((Map) message.obj).getResultStatus();
            if (TextUtils.equals(resultStatus, "9000")) {
                PayAllActivity.this.PaySucc();
            } else if (TextUtils.equals(resultStatus, "6001")) {
                ToastUtil.showToast(PayAllActivity.this, (int) R.string.pay_cancel);
            } else if (TextUtils.equals(resultStatus, "6002")) {
                ToastUtil.showToast(PayAllActivity.this, 2131821470);
            } else if (TextUtils.equals(resultStatus, "8000")) {
                ToastUtil.showToast(PayAllActivity.this, (int) R.string.toast_zhifu_yes);
            } else {
                ToastUtil.showToast(PayAllActivity.this, (int) R.string.toast_zhifu_not);
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.pay_vip);
        init();
        this.msgApi = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912");
        this.req = new PayReq();
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolid = loginInfo.getSchoolID();
        this.userid = loginInfo.getUserID();
        this.userNmae = loginInfo.getChatName();
        this.userPhoto = loginInfo.getUserImage();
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
            this.content_str = bundle.getString(INTENT_KEY_CONTENT_STR);
            this.price_substr = bundle.getString(INTENT_KEY_PRICE_SUBSTR);
            if (!IsStringUtil.isEmpty(bundle.getString(INTENT_KEY_START_TM))) {
                this.start_tm = bundle.getString(INTENT_KEY_START_TM);
                this.end_tm = bundle.getString(INTENT_KEY_END_TM);
                TextView textView = this.tv_tm;
                textView.setText(this.start_tm + getString(R.string.to) + this.end_tm);
            } else {
                String string = bundle.getString(INTENT_KEY_GOODS_TIME);
                this.goodstime = string;
                this.tv_tm.setText(string);
            }
            this.payPurpose = bundle.getString(INTENT_KEY_PAY_FOR);
            this.attachBundle = (SerializableMap) bundle.getSerializable(INTENT_KEY_ATTACH);
            this.attachJson = bundle.getString(INTENT_KEY_ATTACH_JSON);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.content_str = intent.getStringExtra(INTENT_KEY_CONTENT_STR);
                this.price_substr = intent.getStringExtra(INTENT_KEY_PRICE_SUBSTR);
                if (!IsStringUtil.isEmpty(intent.getStringExtra(INTENT_KEY_START_TM))) {
                    String stringExtra = intent.getStringExtra(INTENT_KEY_START_TM);
                    String stringExtra2 = intent.getStringExtra(INTENT_KEY_END_TM);
                    TextView textView2 = this.tv_tm;
                    textView2.setText(stringExtra + getString(R.string.to) + stringExtra2);
                } else {
                    this.tv_tm.setText(intent.getStringExtra(INTENT_KEY_GOODS_TIME));
                }
                this.payPurpose = intent.getStringExtra(INTENT_KEY_PAY_FOR);
                this.attachBundle = (SerializableMap) intent.getSerializableExtra(INTENT_KEY_ATTACH);
                this.attachJson = intent.getStringExtra(INTENT_KEY_ATTACH_JSON);
            } else {
                showToastMsg(R.string.toast_no_data);
                finish();
            }
        }
        this.product_subject.setText(this.content_str);
        TextView textView3 = this.product_price;
        textView3.setText(this.price_substr + getString(R.string.chat_yuan));
        if (IsStringUtil.isEmpty(this.price_substr)) {
            showToastMsg(R.string.pay_no_price);
            finish();
            return;
        }
        ((TableRow) findViewById(R.id.ali_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayAllActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayAllActivity.this.aliPayWay.setImageResource(R.drawable.pay_select);
                PayAllActivity.this.wxPayWay.setImageResource(R.drawable.pay_unselect);
                PayAllActivity.this.payType = ISPayConstant.ALI_PAY_TYPE;
            }
        });
        ((TableRow) findViewById(R.id.wxpay_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayAllActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayAllActivity.this.wxPayWay.setImageResource(R.drawable.pay_select);
                PayAllActivity.this.aliPayWay.setImageResource(R.drawable.pay_unselect);
                PayAllActivity.this.payType = ISPayConstant.WX_PAY_TYPE;
            }
        });
        ((TextView) findViewById(R.id.btn_sure_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayAllActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayAllActivity.this.createOrder();
            }
        });
        this.titleback.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayAllActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayAllActivity.this.finish();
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
        this.tv_tm = (TextView) findViewById(R.id.tv_tm);
        this.product_subject = (TextView) findViewById(R.id.product_subject);
        this.product_price = (TextView) findViewById(R.id.product_price);
        this.aliPayWay = (ImageView) findViewById(R.id.img_ali_pay_isselect);
        this.wxPayWay = (ImageView) findViewById(R.id.img_wxpay_iisselect);
        ((TextView) findViewById(R.id.tv_pay_time)).setText(new SimpleDateFormat("yyyy-MM-dd HH:mm:SS").format(new Date()));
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
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.pay.PayAllActivity.6
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                PayAllActivity.this.finish();
            }
        });
        iSAlertDialog.show();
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
        String str;
        if (!BaseStringUtil.strIsPositiveFloat(this.price_substr) || Double.parseDouble(this.price_substr) <= 0.0d) {
            showToastMsg(R.string.toast_price_format);
            return;
        }
        String versionName = AppInfoUtil.getVersionName(this);
        String str2 = this.payPurpose;
        str2.hashCode();
        char c = 65535;
        switch (str2.hashCode()) {
            case 84989:
                if (str2.equals(ISPayConstant.PAY_FOR_VIP)) {
                    c = 0;
                    break;
                }
                break;
            case 2187568:
                if (str2.equals(ISPayConstant.PAY_FOR_GIFT)) {
                    c = 1;
                    break;
                }
                break;
            case 79238569:
                if (str2.equals(ISPayConstant.PAY_FOR_STUDY)) {
                    c = 2;
                    break;
                }
                break;
            case 438165864:
                if (str2.equals(ISPayConstant.PAY_FOR_SHOPPING)) {
                    c = 3;
                    break;
                }
                break;
        }
        String str3 = "";
        switch (c) {
            case 0:
                str = this.content_str;
                str3 = this.schoolid + "@" + this.schoolname + this.userid;
                break;
            case 1:
                str = this.content_str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("giftId", this.attachBundle.getMap().get("pg_id"));
                    jSONObject.put("talkId", this.attachBundle.getMap().get("talkid"));
                    jSONObject.put("talkUserId", this.attachBundle.getMap().get("talkuserid"));
                    jSONObject.put("giftcount", this.attachBundle.getMap().get("bg_num"));
                    str3 = jSONObject.toString();
                    break;
                } catch (JSONException e) {
                    e.printStackTrace();
                    break;
                }
            case 2:
                str = this.content_str;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("la_uuid", this.attachBundle.getMap().get("productUUid"));
                    jSONObject2.put("u_uuid", this.attachBundle.getMap().get("userUUid"));
                    str3 = jSONObject2.toString();
                    break;
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    break;
                }
            case 3:
                str = this.content_str;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("ua_id", this.attachBundle.getMap().get("addressId"));
                    jSONObject3.put("product_id", this.attachBundle.getMap().get("productId"));
                    jSONObject3.put("uid", this.attachBundle.getMap().get(UserBox.TYPE));
                    str3 = jSONObject3.toString();
                    break;
                } catch (JSONException e3) {
                    e3.printStackTrace();
                    break;
                }
            default:
                str = this.content_str;
                if (!IsStringUtil.isEmpty(this.attachJson)) {
                    str3 = this.attachJson;
                    break;
                }
                break;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("payname", str);
        hashMap.put("appname", "isapp");
        hashMap.put("sl_id", this.schoolid);
        hashMap.put("schoolname", this.schoolname);
        hashMap.put("userid", this.userid);
        hashMap.put("money", this.price_substr);
        hashMap.put("version", versionName);
        hashMap.put("paytype", this.payType);
        hashMap.put("payfor", this.payPurpose);
        hashMap.put(INTENT_KEY_ATTACH, str3);
        ((PayPresenter) this.p).payToCreateOrder(ISConstant.HTML5_URL_CREATE_ORDER, hashMap);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(INTENT_KEY_CONTENT_STR, BaseStringUtil.getUnNullString(this.content_str));
        bundle.putString(INTENT_KEY_PRICE_SUBSTR, BaseStringUtil.getUnNullString(this.price_substr));
        bundle.putString(INTENT_KEY_START_TM, BaseStringUtil.getUnNullString(this.start_tm));
        bundle.putString(INTENT_KEY_END_TM, BaseStringUtil.getUnNullString(this.end_tm));
        bundle.putString(INTENT_KEY_GOODS_TIME, BaseStringUtil.getUnNullString(this.goodstime));
        bundle.putSerializable(INTENT_KEY_ATTACH, this.attachBundle);
        bundle.putString(INTENT_KEY_ATTACH_JSON, this.attachJson);
        bundle.putString(INTENT_KEY_PAY_FOR, this.payPurpose);
        super.onSaveInstanceState(bundle);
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
                this.req.extData = this.payPurpose;
                this.msgApi.registerApp("wx76b33beb9b123912");
                this.msgApi.sendReq(this.req);
            } catch (Exception unused) {
                ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
            }
        } else {
            ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IPayView
    public void PaySucc() {
        char c;
        String str = this.payPurpose;
        str.hashCode();
        switch (str.hashCode()) {
            case 84989:
                if (str.equals(ISPayConstant.PAY_FOR_VIP)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 2187568:
                if (str.equals(ISPayConstant.PAY_FOR_GIFT)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 79238569:
                if (str.equals(ISPayConstant.PAY_FOR_STUDY)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 438165864:
                if (str.equals(ISPayConstant.PAY_FOR_SHOPPING)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                ((ISApplication) getApplication()).getLoginInfo().setIsVip(0);
                SPUtils.put(this, "vipFlag", 0);
                ToastUtil.showToast(this, (int) R.string.toast_yes_pay);
                ActivityController.finishAllWithoutClass(TabActivity.class);
                return;
            case 1:
                Map<String, Object> map = this.attachBundle.getMap();
                Intent intent = new Intent();
                intent.putExtra("bg_num", String.valueOf(map.get("bg_num")));
                intent.putExtra("sl_id", this.schoolid);
                intent.putExtra("pg_id", String.valueOf(map.get("pg_id")));
                intent.putExtra("userid", this.userid);
                intent.putExtra("talkid", String.valueOf(map.get("talkid")));
                intent.putExtra("pg_name", String.valueOf(map.get("pg_name")));
                intent.putExtra("pg_IMG", String.valueOf(map.get("pg_IMG")));
                intent.putExtra("username", this.userNmae);
                intent.putExtra("userphoto", this.userPhoto);
                setResult(-1, intent);
                finish();
                return;
            case 2:
                Intent intent2 = new Intent();
                intent2.putExtra("payfor", this.payPurpose);
                intent2.putExtra("productUUid", String.valueOf(this.attachBundle.getMap().get("productUUid")));
                setResult(-1, intent2);
                finish();
                return;
            case 3:
                Intent intent3 = new Intent();
                intent3.putExtra("payfor", this.payPurpose);
                setResult(-1, intent3);
                finish();
                return;
            default:
                Intent intent4 = new Intent();
                intent4.putExtra("payfor", this.payPurpose);
                setResult(-1, intent4);
                finish();
                return;
        }
    }

    @Override // com.example.is.view.IPayView
    public void createOrderSucc(final Map<String, Object> map) {
        String str = this.payType;
        str.hashCode();
        if (str.equals(ISPayConstant.WX_PAY_TYPE)) {
            callWxPay(String.valueOf(map.get("payresult")));
        } else if (str.equals(ISPayConstant.ALI_PAY_TYPE)) {
            new Thread(new Runnable() { // from class: com.example.is.activities.pay.PayAllActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    Map<String, String> payV2 = new PayTask(PayAllActivity.this).payV2(String.valueOf(map.get("payresult")), true);
                    Message message = new Message();
                    message.what = 0;
                    message.obj = payV2;
                    PayAllActivity.this.mHandler.sendMessage(message);
                }
            }).start();
        }
    }

    /* renamed from: createPersenter */
    public PayPresenter m146createPersenter() {
        return new PayPresenter();
    }

    public static void startPayActivity(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, Map<String, Object> map) {
        Intent intent = new Intent(activity, PayAllActivity.class);
        intent.putExtra(INTENT_KEY_CONTENT_STR, str);
        intent.putExtra(INTENT_KEY_PRICE_SUBSTR, str2);
        intent.putExtra(INTENT_KEY_START_TM, str3);
        intent.putExtra(INTENT_KEY_END_TM, str4);
        intent.putExtra(INTENT_KEY_GOODS_TIME, str5);
        intent.putExtra(INTENT_KEY_PAY_FOR, str6);
        SerializableMap serializableMap = new SerializableMap();
        serializableMap.setMap(map);
        intent.putExtra(INTENT_KEY_ATTACH, serializableMap);
        activity.startActivityForResult(intent, 58285);
    }

    public static void startPayActivity(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intent intent = new Intent(activity, PayAllActivity.class);
        intent.putExtra(INTENT_KEY_CONTENT_STR, str);
        intent.putExtra(INTENT_KEY_PRICE_SUBSTR, str2);
        intent.putExtra(INTENT_KEY_START_TM, str3);
        intent.putExtra(INTENT_KEY_END_TM, str4);
        intent.putExtra(INTENT_KEY_GOODS_TIME, str5);
        intent.putExtra(INTENT_KEY_PAY_FOR, str6);
        intent.putExtra(INTENT_KEY_ATTACH_JSON, str7);
        activity.startActivityForResult(intent, 58285);
    }

    public static void startPayActivity(Fragment fragment, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intent intent = new Intent(fragment.getContext(), PayAllActivity.class);
        intent.putExtra(INTENT_KEY_CONTENT_STR, str);
        intent.putExtra(INTENT_KEY_PRICE_SUBSTR, str2);
        intent.putExtra(INTENT_KEY_START_TM, str3);
        intent.putExtra(INTENT_KEY_END_TM, str4);
        intent.putExtra(INTENT_KEY_GOODS_TIME, str5);
        intent.putExtra(INTENT_KEY_PAY_FOR, str6);
        intent.putExtra(INTENT_KEY_ATTACH_JSON, str7);
        fragment.startActivityForResult(intent, 58285);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class WXPayReceiver extends BroadcastReceiver {
        public WXPayReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PayAllActivity.this.PaySucc();
        }
    }
}