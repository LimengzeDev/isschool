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
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.tid.b;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.broadcast.ISBroadcastConstant;
import com.example.is.presenter.SendPacketPresenter;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.example.is.utils.thirdparty.pay.alipay.PayResult;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import com.example.is.view.ISendRedPacketView;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.ui.NaviBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.base.BaseMVPActivity;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PayRedPacketActivity extends BaseMVPActivity<ISendRedPacketView, SendPacketPresenter> implements ISendRedPacketView {
    ImageView aliPayWay;
    TextView allMoneyText;
    Button btnPayToSendRp;
    private String chatID;
    private String chatName;
    private String conversationID;
    EditText editMoneyNum;
    EditText editRpNum;
    LinearLayout layout;
    private IWXAPI msgApi;
    private String price_substr;
    private WXPayReceiver receiver;
    private int redPacketNum;
    private String school_name;
    private String schoolid;
    private String sendRedPacketUrl;
    TextView title;
    ImageButton titleBack;
    private String userImg;
    private String userid;
    ImageView wxPayWay;
    private int editReadyFlag = -1;
    private String payType = ISPayConstant.WX_PAY_TYPE;
    private Map<String, Object> resultMap = new HashMap();
    private Handler mHandler = new Handler() { // from class: com.example.is.activities.pay.PayRedPacketActivity.10
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            String resultStatus = new PayResult((Map) message.obj).getResultStatus();
            if (TextUtils.equals(resultStatus, "9000")) {
                PayRedPacketActivity payRedPacketActivity = PayRedPacketActivity.this;
                payRedPacketActivity.senRedPacketSucc(payRedPacketActivity.resultMap);
                ToastUtil.showToast(PayRedPacketActivity.this, (int) R.string.toast_yes_pay);
            } else if (TextUtils.equals(resultStatus, "6001")) {
                ToastUtil.showToast(PayRedPacketActivity.this, (int) R.string.pay_cancel);
            } else if (TextUtils.equals(resultStatus, "6002")) {
                ToastUtil.showToast(PayRedPacketActivity.this, 2131821470);
            } else if (TextUtils.equals(resultStatus, "8000")) {
                ToastUtil.showToast(PayRedPacketActivity.this, (int) R.string.toast_zhifu_yes);
            } else {
                ToastUtil.showToast(PayRedPacketActivity.this, (int) R.string.toast_zhifu_not);
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.pay_red_packet);
        NaviBarUtil.initSystemBarWithColor(this, (int) R.color.hongbao_bg_red, true);
        findViews();
        this.msgApi = WXAPIFactory.createWXAPI(this, "wx76b33beb9b123912");
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolid = loginInfo.getSchoolID();
        this.userid = loginInfo.getUserID();
        this.chatID = loginInfo.getChatID();
        this.chatName = loginInfo.getChatName();
        this.userImg = loginInfo.getUserImage();
        this.school_name = loginInfo.getSchoolName();
        String schoolIp = loginInfo.getSchoolIp();
        this.sendRedPacketUrl = schoolIp + getString(R.string.method_send_hongbao);
        Intent intent = getIntent();
        if (intent != null) {
            this.conversationID = intent.getStringExtra("conversationID");
        } else {
            this.conversationID = bundle.getString("conversationID");
        }
        this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.hongbao_bg_red));
        this.title.setText(getString(R.string.chat_send_hongbao));
        this.btnPayToSendRp.setAlpha(0.2f);
        this.btnPayToSendRp.setEnabled(false);
        ((TableRow) findViewById(R.id.ali_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayRedPacketActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayRedPacketActivity.this.aliPayWay.setImageResource(R.drawable.pay_select);
                PayRedPacketActivity.this.wxPayWay.setImageResource(R.drawable.pay_unselect);
                PayRedPacketActivity.this.payType = ISPayConstant.ALI_PAY_TYPE;
            }
        });
        ((TableRow) findViewById(R.id.wxpay_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayRedPacketActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayRedPacketActivity.this.wxPayWay.setImageResource(R.drawable.pay_select);
                PayRedPacketActivity.this.aliPayWay.setImageResource(R.drawable.pay_unselect);
                PayRedPacketActivity.this.payType = ISPayConstant.WX_PAY_TYPE;
            }
        });
        this.editMoneyNum.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.pay.PayRedPacketActivity.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.length() <= 0) {
                    PayRedPacketActivity.this.price_substr = "0";
                    TextView textView = PayRedPacketActivity.this.allMoneyText;
                    PayRedPacketActivity payRedPacketActivity = PayRedPacketActivity.this;
                    textView.setText(payRedPacketActivity.getString(R.string.chat_redpacket_price_show, new Object[]{String.valueOf(Double.parseDouble(payRedPacketActivity.price_substr))}));
                    PayRedPacketActivity payRedPacketActivity2 = PayRedPacketActivity.this;
                    payRedPacketActivity2.setButtonState(payRedPacketActivity2.editMoneyNum, false);
                } else if (charSequence.charAt(0) == '.') {
                    String sb = new StringBuilder(charSequence).insert(0, "0").toString();
                    PayRedPacketActivity.this.editMoneyNum.setText(sb);
                    PayRedPacketActivity.this.editMoneyNum.setSelection(sb.length());
                } else {
                    String[] split = charSequence.toString().split("\\.");
                    if (BaseStringUtil.strIsPositiveFloat(charSequence.toString())) {
                        if (split.length == 2 && split[1].length() > 2) {
                            charSequence = charSequence.subSequence(0, i);
                            PayRedPacketActivity.this.editMoneyNum.setText(charSequence);
                            PayRedPacketActivity.this.editMoneyNum.setSelection(charSequence.length());
                        }
                        if (Double.parseDouble(charSequence.toString()) <= 9000000.0d) {
                            PayRedPacketActivity.this.price_substr = charSequence.toString();
                            DecimalFormat decimalFormat = new DecimalFormat("#0.00");
                            TextView textView2 = PayRedPacketActivity.this.allMoneyText;
                            PayRedPacketActivity payRedPacketActivity3 = PayRedPacketActivity.this;
                            textView2.setText(payRedPacketActivity3.getString(R.string.chat_redpacket_price_show, new Object[]{String.valueOf(decimalFormat.format(Double.parseDouble(payRedPacketActivity3.price_substr)))}));
                            PayRedPacketActivity payRedPacketActivity4 = PayRedPacketActivity.this;
                            payRedPacketActivity4.setButtonState(payRedPacketActivity4.editMoneyNum, true);
                            return;
                        }
                        PayRedPacketActivity.this.editMoneyNum.setText("9000000");
                        PayRedPacketActivity.this.editMoneyNum.setSelection("9000000".length());
                        return;
                    }
                    PayRedPacketActivity.this.showToastMsg(R.string.toast_price_format);
                    PayRedPacketActivity payRedPacketActivity5 = PayRedPacketActivity.this;
                    payRedPacketActivity5.setButtonState(payRedPacketActivity5.editMoneyNum, false);
                }
            }
        });
        this.editRpNum.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.pay.PayRedPacketActivity.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence.length() <= 0) {
                    PayRedPacketActivity.this.redPacketNum = 0;
                    PayRedPacketActivity payRedPacketActivity = PayRedPacketActivity.this;
                    payRedPacketActivity.setButtonState(payRedPacketActivity.editRpNum, false);
                } else if (charSequence.charAt(0) == '.') {
                    PayRedPacketActivity.this.editRpNum.setText("");
                    PayRedPacketActivity.this.editRpNum.setSelection(charSequence.length());
                } else if (BaseStringUtil.isNumeric(charSequence.toString()) && Integer.parseInt(charSequence.toString()) <= 1000 && Integer.parseInt(charSequence.toString()) > 0) {
                    PayRedPacketActivity.this.redPacketNum = Integer.parseInt(charSequence.toString());
                    PayRedPacketActivity payRedPacketActivity2 = PayRedPacketActivity.this;
                    payRedPacketActivity2.setButtonState(payRedPacketActivity2.editRpNum, true);
                } else {
                    PayRedPacketActivity.this.showToastMsg(R.string.chat_toast_rp_num_format);
                    PayRedPacketActivity payRedPacketActivity3 = PayRedPacketActivity.this;
                    payRedPacketActivity3.setButtonState(payRedPacketActivity3.editRpNum, false);
                }
            }
        });
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayRedPacketActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayRedPacketActivity.this.finish();
            }
        });
        this.btnPayToSendRp.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.pay.PayRedPacketActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!BaseStringUtil.strIsPositiveFloat(PayRedPacketActivity.this.price_substr) || Double.parseDouble(PayRedPacketActivity.this.price_substr) <= 0.0d || Double.parseDouble(PayRedPacketActivity.this.price_substr) / PayRedPacketActivity.this.redPacketNum < 0.01d) {
                    PayRedPacketActivity.this.showToastMsg(R.string.toast_price_format);
                    return;
                }
                String versionName = AppInfoUtil.getVersionName(PayRedPacketActivity.this);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("rpcount", PayRedPacketActivity.this.redPacketNum);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                HashMap hashMap = new HashMap();
                StringBuilder sb = new StringBuilder();
                sb.append("ischool");
                PayRedPacketActivity payRedPacketActivity = PayRedPacketActivity.this;
                sb.append(payRedPacketActivity.getString(R.string.chat_redpacket_price_show, new Object[]{payRedPacketActivity.price_substr}));
                sb.append(PayRedPacketActivity.this.getString(R.string.attach_red_packet));
                hashMap.put("payname", sb.toString());
                hashMap.put("appname", "isapp");
                hashMap.put("sl_id", PayRedPacketActivity.this.schoolid);
                hashMap.put("schoolname", PayRedPacketActivity.this.school_name);
                hashMap.put("userid", PayRedPacketActivity.this.userid);
                hashMap.put("money", PayRedPacketActivity.this.price_substr);
                hashMap.put("version", versionName);
                hashMap.put("paytype", PayRedPacketActivity.this.payType);
                hashMap.put("payfor", ISPayConstant.PAY_FOR_REDPACKET);
                hashMap.put("attach", jSONObject.toString());
                ((SendPacketPresenter) PayRedPacketActivity.this.p).payToSendRedPacket(ISConstant.HTML5_URL_CREATE_ORDER, hashMap);
            }
        });
        this.receiver = new WXPayReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.setPriority(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        intentFilter.addAction(ISBroadcastConstant.WX_PAY_CALLBACK);
        registerReceiver(this.receiver, intentFilter);
    }

    private void findViews() {
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.title = (TextView) findViewById(2131362902);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.editMoneyNum = (EditText) findViewById(R.id.edit_money_num);
        this.editRpNum = (EditText) findViewById(R.id.edit_rp_num);
        this.allMoneyText = (TextView) findViewById(R.id.all_money_text);
        this.btnPayToSendRp = (Button) findViewById(R.id.btn_pay_to_send_rp);
        this.wxPayWay = (ImageView) findViewById(R.id.img_wxpay_iisselect);
        this.aliPayWay = (ImageView) findViewById(R.id.img_ali_pay_isselect);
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
        iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.pay.PayRedPacketActivity.7
            public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                iSAlertDialog2.dismiss();
                PayRedPacketActivity.this.finish();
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
    public void setButtonState(final EditText editText, final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.pay.PayRedPacketActivity.8
            /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                boolean z2;
                int i = PayRedPacketActivity.this.editReadyFlag;
                if (i != -1) {
                    if (i == 0) {
                        if (!z) {
                            if (editText == PayRedPacketActivity.this.editMoneyNum) {
                                PayRedPacketActivity.this.editReadyFlag = 2;
                            } else if (editText == PayRedPacketActivity.this.editRpNum) {
                                PayRedPacketActivity.this.editReadyFlag = 1;
                            }
                        }
                        z2 = true;
                    } else if (i != 1) {
                        if (i == 2) {
                            if (editText == PayRedPacketActivity.this.editRpNum) {
                                if (!z) {
                                    PayRedPacketActivity.this.editReadyFlag = -1;
                                }
                            } else if (editText == PayRedPacketActivity.this.editMoneyNum && z) {
                                PayRedPacketActivity.this.editReadyFlag = 0;
                                z2 = true;
                            }
                        }
                    } else if (editText == PayRedPacketActivity.this.editMoneyNum) {
                        if (!z) {
                            PayRedPacketActivity.this.editReadyFlag = -1;
                        }
                    } else if (editText == PayRedPacketActivity.this.editRpNum && z) {
                        PayRedPacketActivity.this.editReadyFlag = 0;
                        z2 = true;
                    }
                    if (!z2) {
                        PayRedPacketActivity.this.btnPayToSendRp.setAlpha(1.0f);
                        PayRedPacketActivity.this.btnPayToSendRp.setEnabled(true);
                        return;
                    }
                    PayRedPacketActivity.this.btnPayToSendRp.setAlpha(0.2f);
                    PayRedPacketActivity.this.btnPayToSendRp.setEnabled(false);
                    return;
                } else if (z) {
                    if (editText == PayRedPacketActivity.this.editMoneyNum) {
                        PayRedPacketActivity.this.editReadyFlag = 1;
                    } else if (editText == PayRedPacketActivity.this.editRpNum) {
                        PayRedPacketActivity.this.editReadyFlag = 2;
                    }
                }
                z2 = false;
                if (!z2) {
                }
            }
        });
    }

    /* renamed from: createPersenter */
    public SendPacketPresenter m149createPersenter() {
        return new SendPacketPresenter();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString("conversationID", this.conversationID);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.example.is.view.ISendRedPacketView
    public void createRedPacketSucc(final Map<String, Object> map) {
        this.resultMap.put("sendRedPacketUrl", this.sendRedPacketUrl);
        this.resultMap.put("money", this.price_substr);
        this.resultMap.put(NewHtcHomeBadger.COUNT, String.valueOf(this.redPacketNum));
        this.resultMap.put("userid", this.userid);
        this.resultMap.put("username", this.chatName);
        this.resultMap.put("sl_id", this.schoolid);
        this.resultMap.put("sl_name", this.school_name);
        this.resultMap.put("userphoto", this.userImg);
        this.resultMap.put("paynum", String.valueOf(map.get("payresult")));
        this.resultMap.put("chatroomid", this.conversationID);
        this.resultMap.put("rp_id", String.valueOf(map.get("rp_id")));
        this.resultMap.put("chatID", this.chatID);
        this.resultMap.put("chatName", this.chatName);
        String str = this.payType;
        str.hashCode();
        if (str.equals(ISPayConstant.WX_PAY_TYPE)) {
            callWxPay(String.valueOf(map.get("payresult")));
        } else if (str.equals(ISPayConstant.ALI_PAY_TYPE)) {
            new Thread(new Runnable() { // from class: com.example.is.activities.pay.PayRedPacketActivity.9
                @Override // java.lang.Runnable
                public void run() {
                    Map<String, String> payV2 = new PayTask(PayRedPacketActivity.this).payV2(String.valueOf(map.get("payresult")), true);
                    Message message = new Message();
                    message.what = 0;
                    message.obj = payV2;
                    PayRedPacketActivity.this.mHandler.sendMessage(message);
                }
            }).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void callWxPay(String str) {
        if (!AppInfoUtil.isContainApp(this, "com.tencent.mm")) {
            ToastUtil.showToast(this, (int) R.string.install_weChat);
        } else if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                PayReq payReq = new PayReq();
                payReq.appId = jSONObject.optString("appid");
                payReq.partnerId = jSONObject.optString("partnerid");
                payReq.prepayId = jSONObject.optString("prepayid");
                payReq.nonceStr = jSONObject.optString("noncestr");
                payReq.timeStamp = jSONObject.optString(b.f);
                payReq.packageValue = jSONObject.optString("package");
                payReq.sign = jSONObject.optString("sign");
                payReq.extData = ISPayConstant.PAY_FOR_REDPACKET;
                this.msgApi.registerApp("wx76b33beb9b123912");
                this.msgApi.sendReq(payReq);
            } catch (Exception unused) {
                ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
            }
        } else {
            ToastUtil.showToast(this, (int) R.string.toast_create_order_failed);
        }
    }

    @Override // com.example.is.view.ISendRedPacketView
    public void senRedPacketSucc(Map<String, Object> map) {
        Intent intent = new Intent();
        intent.putExtra("sendRedPacketUrl", this.sendRedPacketUrl);
        intent.putExtra("money", this.price_substr);
        intent.putExtra(NewHtcHomeBadger.COUNT, String.valueOf(this.redPacketNum));
        intent.putExtra("userid", this.userid);
        intent.putExtra("username", this.chatName);
        intent.putExtra("sl_id", this.schoolid);
        intent.putExtra("sl_name", this.school_name);
        intent.putExtra("userphoto", this.userImg);
        intent.putExtra("paynum", String.valueOf(map.get("paynum")));
        intent.putExtra("chatroomid", this.conversationID);
        intent.putExtra("rp_id", String.valueOf(map.get("rp_id")));
        intent.putExtra("chatID", this.chatID);
        intent.putExtra("chatName", this.chatName);
        setResult(-1, intent);
        finish();
    }

    public static void startPayActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, PayRedPacketActivity.class);
        intent.putExtra("conversationID", str);
        activity.startActivityForResult(intent, 12475);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class WXPayReceiver extends BroadcastReceiver {
        public WXPayReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PayRedPacketActivity payRedPacketActivity = PayRedPacketActivity.this;
            payRedPacketActivity.senRedPacketSucc(payRedPacketActivity.resultMap);
        }
    }
}