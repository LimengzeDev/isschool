package com.example.is.activities.tool;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.adapter.TemperatureAdapter;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.bean.utils.BlueTemperatureBean;
import com.example.is.presenter.TakeTemperaturePresenter;
import com.example.is.view.ITakeTemperatureView;
import com.google.gson.Gson;
import com.telpo.ble.ConvertUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.ImageTextViewUtil;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.base.bean.dbbean.DBTemperature;
import com.xckj.base.db.DBHelper;
import com.xckj.base.db.TemperatureDao;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

public class TemperatureActivity extends BaseMVPActivity<ITakeTemperatureView, TakeTemperaturePresenter> implements ITakeTemperatureView {
    public static final String TARGET_DEVICE_NAME = "Bluetooth BP";
    private TemperatureAdapter adapter;
    private CheckBox checkAllBtn;
    private ImageTextViewUtil dateTitleView;
    private IconFontTextView deleteBtn;
    private View emptyView;
    private ListView infoListView;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothGatt mBluetoothGatt;
    private String navicolor;
    private Button optionBtn;
    private String schoolId;
    private String schoolIp;
    private ImageTextViewUtil temperatureTitleView;
    private IconFontTextView titleView;
    private TextView totalView;
    private IconFontTextView uploadBtn;
    private String userId;
    private static final UUID CCC = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    private static final UUID CMD_LINE_UUID = UUID.fromString("0000fff1-0000-1000-8000-00805f9b34fb");
    private static final UUID DATA_LINE_UUID = UUID.fromString("0000fff2-0000-1000-8000-00805f9b34fb");
    private static final UUID ACS_SERVICE_UUID = UUID.fromString("0000fff0-0000-1000-8000-00805f9b34fb");
    private final int SORT_STATE_DEFAULT = -1;
    private final int SORT_STATE_DATE_UP = 0;
    private final int SORT_STATE_DATE_DOWN = 1;
    private final int SORT_STATE_TEMPERATURE_UP = 2;
    private final int SORT_STATE_TEMPERATURE_DOWN = 3;
    private float abnormalHighTemperature = 37.3f;
    private ArrayList<BluetoothDevice> bluetoothDeviceArrayList = new ArrayList<>();
    private boolean mScanning = false;
    private boolean needScann = true;
    private boolean isFind = false;
    private int nowSortState = -1;
    private boolean editState = false;
    private List<DBTemperature> TemperatureDataList = new ArrayList();
    private BluetoothAdapter.LeScanCallback mLeScanCallback = new BluetoothAdapter.LeScanCallback() { // from class: com.example.is.activities.tool.TemperatureActivity.14
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v11, types: [android.content.Context, com.example.is.activities.tool.TemperatureActivity] */
        /* JADX WARN: Type inference failed for: r4v12, types: [android.content.Context, com.example.is.activities.tool.TemperatureActivity] */
        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            if (bluetoothDevice == 0 || !TemperatureActivity.TARGET_DEVICE_NAME.equals(bluetoothDevice.getName()) || TemperatureActivity.this.isFind) {
                return;
            }
            TemperatureActivity.this.showLoading(R.string.device_is_connecting, true);
            TemperatureActivity.this.needScann = false;
            TemperatureActivity.this.isFind = true;
            TemperatureActivity.this.bluetoothDeviceArrayList.add(bluetoothDevice);
            if (Build.VERSION.SDK_INT >= 23) {
                ?? r4 = TemperatureActivity.this;
                ((TemperatureActivity) r4).mBluetoothGatt = bluetoothDevice.connectGatt(r4, false, ((TemperatureActivity) r4).mGattCallback, 2);
            } else {
                ?? r42 = TemperatureActivity.this;
                ((TemperatureActivity) r42).mBluetoothGatt = bluetoothDevice.connectGatt(r42, false, ((TemperatureActivity) r42).mGattCallback);
            }
            TemperatureActivity.this.stopScan();
        }
    };
    private BluetoothGattCallback mGattCallback = new BluetoothGattCallback() { // from class: com.example.is.activities.tool.TemperatureActivity.15
        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            TemperatureActivity.this.hideLoading();
            if (133 == i) {
                bluetoothGatt.disconnect();
                bluetoothGatt.close();
                TemperatureActivity.this.needScann = true;
                TemperatureActivity.this.isFind = false;
                TemperatureActivity.this.startScan();
                TemperatureActivity.this.showToastMsg(R.string.device_connection_error);
            } else if (i == 0 && 2 == i2) {
                bluetoothGatt.discoverServices();
                Log.e("cjqlog", "onDeviceOpen 搜索到了体温枪设备，准备链接");
            } else if (i2 == 0) {
                bluetoothGatt.disconnect();
                bluetoothGatt.close();
                TemperatureActivity.this.needScann = true;
                TemperatureActivity.this.isFind = false;
                TemperatureActivity.this.startScan();
                Log.e("cjqlog", "onDeviceClose 蓝牙链接断开 ");
                TemperatureActivity.this.changeTitle("", false);
            } else {
                bluetoothGatt.disconnect();
                bluetoothGatt.close();
                TemperatureActivity.this.isFind = false;
                TemperatureActivity.this.showToastMsg(R.string.device_connection_error);
            }
            super.onConnectionStateChange(bluetoothGatt, i, i2);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            if (bluetoothGatt != null) {
                BluetoothGattService service = bluetoothGatt.getService(TemperatureActivity.ACS_SERVICE_UUID);
                if (service == null) {
                    TemperatureActivity.this.startScan();
                    return;
                }
                Log.d("BluetoothLinker", "onServicesDiscovered: 发现服务" + service.toString());
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(TemperatureActivity.CMD_LINE_UUID);
                if (characteristic != null) {
                    TemperatureActivity.this.setCharacteristicNotification(bluetoothGatt, characteristic, true);
                    Log.e("cjqlog", "onDeviceConnect 体温枪链接成功");
                    if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || IsStringUtil.isEmpty(bluetoothGatt.getDevice().getAddress())) {
                        TemperatureActivity.this.changeTitle("", true);
                        return;
                    } else {
                        TemperatureActivity.this.changeTitle(bluetoothGatt.getDevice().getAddress(), true);
                        return;
                    }
                }
                TemperatureActivity.this.startScan();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(final BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (value.length == 4) {
                TemperatureActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.TemperatureActivity.15.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TemperatureActivity.this.syncTime(bluetoothGatt);
                    }
                });
            } else if (value.length >= 16) {
                if (TemperatureActivity.this.progressDialog == null || !TemperatureActivity.this.progressDialog.isShowing()) {
                    TemperatureActivity.this.showLoading(R.string.data_being_receive, false);
                }
                TemperatureActivity.this.mHandler.removeCallbacks(TemperatureActivity.this.mHideLoadingTask);
                TemperatureActivity.this.mHandler.postDelayed(TemperatureActivity.this.mHideLoadingTask, 1000L);
                float f = ((value[9] << 8) | (value[10] & 255)) / 10.0f;
                byte[] bArr = {value[5], value[6], value[7], value[8]};
                String appendDate = TemperatureActivity.this.appendDate(new byte[]{value[11], value[12], value[13], value[14]});
                String hex2dec = ConvertUtil.hex2dec(ConvertUtil.bytes2hex(bArr));
                Log.d("BluetoothLinker", "cardId: " + hex2dec + "  temperature: " + f + " time: " + appendDate);
                TemperatureActivity.this.ParseTemperatureData(hex2dec, f, appendDate);
            }
        }
    };
    private Runnable mScanDeviceTask = new Runnable() { // from class: com.example.is.activities.tool.TemperatureActivity.16
        @Override // java.lang.Runnable
        public void run() {
            Log.i("cjqlog", "run ");
            if (TemperatureActivity.this.bluetoothDeviceArrayList.size() <= 0 && TemperatureActivity.this.needScann) {
                TemperatureActivity.this.scanDevices();
            }
            TemperatureActivity.this.mHandler.postDelayed(this, 10000L);
        }
    };
    private Runnable mHideLoadingTask = new Runnable() { // from class: com.example.is.activities.tool.TemperatureActivity.17
        @Override // java.lang.Runnable
        public void run() {
            TemperatureActivity.this.hideLoading();
        }
    };
    private Handler mHandler = new Handler();

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_take_temperature);
        if (Build.VERSION.SDK_INT >= 31) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == -1) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}, 2);
            } else {
                initActivityAfertPermission();
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821558), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    TemperatureActivity.this.finish();
                }
            });
        } else {
            initActivityAfertPermission();
        }
    }

    /* renamed from: com.example.is.activities.tool.TemperatureActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(TemperatureActivity.this).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).onGranted(new Action() { // from class: com.example.is.activities.tool.TemperatureActivity.1.2
                public void onAction(List<String> list) {
                    TemperatureActivity.this.initActivityAfertPermission();
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.TemperatureActivity.1.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(TemperatureActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(TemperatureActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(TemperatureActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131822020);
                        iSAlertDialog2.setMessage(TemperatureActivity.this.getString(2131821558));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.1.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.1.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                            }
                        });
                        iSAlertDialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.tool.TemperatureActivity.1.1.3
                            @Override // android.content.DialogInterface.OnDismissListener
                            public void onDismiss(DialogInterface dialogInterface) {
                                TemperatureActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast(TemperatureActivity.this, 2131821558);
                    TemperatureActivity.this.finish();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initActivityAfertPermission() {
        initData();
        initViews();
        if (!((LocationManager) getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS)) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(R.string.temperature_not_open_gps), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.3
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                    if (AppInfoUtil.isIntentAvaileble(TemperatureActivity.this, intent)) {
                        TemperatureActivity.this.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.showToast(TemperatureActivity.this, 2131820715);
                    }
                }
            }, 2131820897, (ISAlertDialog.OnClickListener) null);
            createDialog.setCancelable(false);
            createDialog.show();
            return;
        }
        openBluetoothAndScan();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void openBluetoothAndScan() {
        initBlueToothAdapter();
        if (!this.mBluetoothAdapter.isEnabled()) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131822020);
            iSAlertDialog.setMessage(getString(2131821549));
            iSAlertDialog.setCancelable(false);
            iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.4
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    if (!TemperatureActivity.this.mBluetoothAdapter.enable()) {
                        TemperatureActivity.this.finish();
                        return;
                    }
                    TemperatureActivity.this.showLoading(R.string.device_is_connecting, true);
                    TemperatureActivity.this.mHandler.post(TemperatureActivity.this.mScanDeviceTask);
                }
            });
            iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.5
                public void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                    iSAlertDialog2.dismiss();
                    TemperatureActivity.this.finish();
                }
            });
            iSAlertDialog.show();
            return;
        }
        showLoading(R.string.device_is_connecting, true);
        this.mHandler.post(this.mScanDeviceTask);
    }

    /* renamed from: createPersenter */
    public TakeTemperaturePresenter m174createPersenter() {
        return new TakeTemperaturePresenter();
    }

    private void initData() {
        LoginResultInfoBean loginInfo = ((ISApplication) getApplication()).getLoginInfo();
        this.schoolId = loginInfo.getSchoolID();
        this.schoolIp = loginInfo.getSchoolIp();
        this.userId = loginInfo.getUserID();
        this.navicolor = loginInfo.getNavicolor();
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolId);
        ((TakeTemperaturePresenter) this.p).getTemperatureScope(this.schoolIp + getString(R.string.method_temperature_scope), hashMap);
        refreshDataBySort();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews() {
        LinearLayout linearLayout = (LinearLayout) findViewById(2131362912);
        this.titleView = findViewById(2131362902);
        this.optionBtn = (Button) findViewById(2131362559);
        ImageButton imageButton = (ImageButton) findViewById(2131362903);
        this.infoListView = (ListView) findViewById(R.id.list_view_info);
        this.totalView = (TextView) findViewById(R.id.text_view_total);
        this.dateTitleView = findViewById(R.id.text_view_date_title);
        this.temperatureTitleView = findViewById(R.id.text_view_temperature_title);
        this.emptyView = findViewById(R.id.emptyView);
        this.checkAllBtn = (CheckBox) findViewById(R.id.all_check_temperature);
        this.deleteBtn = findViewById(R.id.textView_delete_temperature);
        this.uploadBtn = findViewById(R.id.textView_upload_temperature);
        changeTitle("", false);
        StatusBarUtil.initSystemBar(this, linearLayout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor = this.navicolor.replace("0x", "#");
        } else {
            linearLayout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.optionBtn.setText(R.string.edit);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TemperatureActivity.this.finish();
            }
        });
        this.optionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TemperatureActivity.this.editState) {
                    TemperatureActivity.this.editState = false;
                    TemperatureActivity.this.optionBtn.setText(R.string.edit);
                    if (TemperatureActivity.this.adapter != null) {
                        TemperatureActivity.this.adapter.setCanSelect(false);
                    }
                    TemperatureActivity.this.checkAllBtn.setVisibility(8);
                    TemperatureActivity.this.deleteBtn.setVisibility(8);
                    TemperatureActivity.this.emptyView.setVisibility(8);
                    return;
                }
                TemperatureActivity.this.editState = true;
                TemperatureActivity.this.optionBtn.setText(R.string.finish);
                if (TemperatureActivity.this.adapter != null) {
                    TemperatureActivity.this.adapter.setCanSelect(true);
                }
                TemperatureActivity.this.checkAllBtn.setVisibility(0);
                TemperatureActivity.this.deleteBtn.setVisibility(0);
                TemperatureActivity.this.emptyView.setVisibility(0);
            }
        });
        TemperatureAdapter temperatureAdapter = new TemperatureAdapter(this, this.TemperatureDataList, this.abnormalHighTemperature, new TemperatureAdapter.OnCheckChangeListener() { // from class: com.example.is.activities.tool.TemperatureActivity.8
            @Override // com.example.is.adapter.TemperatureAdapter.OnCheckChangeListener
            public void onCheckChange() {
                if (TemperatureActivity.this.TemperatureDataList.size() != TemperatureActivity.this.adapter.getSelectList().size()) {
                    TemperatureActivity.this.checkAllBtn.setChecked(false);
                } else {
                    TemperatureActivity.this.checkAllBtn.setChecked(true);
                }
            }
        });
        this.adapter = temperatureAdapter;
        this.infoListView.setAdapter((ListAdapter) temperatureAdapter);
        refreshTotalView();
        this.dateTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TemperatureActivity.this.nowSortState != 1) {
                    TemperatureActivity.this.nowSortState = 1;
                    TemperatureActivity.this.changBtnState(0, true);
                } else {
                    TemperatureActivity.this.nowSortState = 0;
                    TemperatureActivity.this.changBtnState(0, false);
                }
                TemperatureActivity.this.refreshDataBySort();
                TemperatureActivity.this.adapter.notifyDataSetChanged();
            }
        });
        this.temperatureTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TemperatureActivity.this.nowSortState != 3) {
                    TemperatureActivity.this.nowSortState = 3;
                    TemperatureActivity.this.changBtnState(1, true);
                } else {
                    TemperatureActivity.this.nowSortState = 2;
                    TemperatureActivity.this.changBtnState(1, false);
                }
                TemperatureActivity.this.refreshDataBySort();
                TemperatureActivity.this.adapter.notifyDataSetChanged();
            }
        });
        this.checkAllBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TemperatureActivity.this.adapter != null) {
                    TemperatureActivity.this.adapter.setAllSelect(TemperatureActivity.this.TemperatureDataList.size() != TemperatureActivity.this.adapter.getSelectList().size());
                }
            }
        });
        this.deleteBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TemperatureActivity.this.adapter != null) {
                    final ArrayList<DBTemperature> selectList = TemperatureActivity.this.adapter.getSelectList();
                    if (selectList == null || selectList.size() <= 0) {
                        TemperatureActivity.this.showToastMsg(R.string.no_choose_info);
                        return;
                    }
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(TemperatureActivity.this, 2131886361);
                    iSAlertDialog.setTitle(2131820695);
                    iSAlertDialog.setMessage(TemperatureActivity.this.getString(R.string.temperature_confirm_delete_data, new Object[]{Integer.valueOf(selectList.size())}));
                    iSAlertDialog.setCancelable(false);
                    iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.12.1
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            iSAlertDialog2.dismiss();
                            TemperatureActivity.this.TemperatureDataList.removeAll(selectList);
                            DBHelper.getInstance(TemperatureActivity.this).deleteTemperatureList(selectList);
                            TemperatureActivity.this.adapter.setAllSelect(false);
                            TemperatureActivity.this.refreshTotalView();
                        }
                    });
                    iSAlertDialog.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
                    iSAlertDialog.show();
                }
            }
        });
        this.uploadBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.TemperatureActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList<DBTemperature> arrayList;
                if (TemperatureActivity.this.editState) {
                    if (TemperatureActivity.this.adapter != null) {
                        arrayList = TemperatureActivity.this.adapter.getSelectList();
                        if (arrayList == null || arrayList.size() <= 0) {
                            TemperatureActivity.this.showToastMsg(R.string.no_choose_info);
                            return;
                        }
                    } else {
                        arrayList = null;
                    }
                } else {
                    arrayList = (ArrayList) TemperatureActivity.this.TemperatureDataList;
                }
                if (arrayList == null || arrayList.size() <= 0) {
                    TemperatureActivity.this.showToastMsg(R.string.no_choose_info);
                    return;
                }
                Iterator<DBTemperature> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().setState(1);
                }
                DBHelper.getInstance(TemperatureActivity.this).updateTemperature(arrayList);
                TemperatureActivity.this.adapter.notifyDataSetChanged();
                TemperatureActivity.this.updateTemperatureData(arrayList);
            }
        });
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 0) {
            openBluetoothAndScan();
        }
        super.onActivityResult(i, i2, intent);
    }

    private void initBlueToothAdapter() {
        BluetoothManager bluetoothManager = (BluetoothManager) getSystemService("bluetooth");
        if (Build.VERSION.SDK_INT >= 18) {
            this.mBluetoothAdapter = bluetoothManager.getAdapter();
        } else {
            this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scanDevices() {
        this.mScanning = true;
        this.mBluetoothAdapter.startLeScan(this.mLeScanCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCharacteristicNotification(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
        if (this.mBluetoothAdapter != null && bluetoothGatt != null) {
            bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z);
            BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(CCC);
            descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
            bluetoothGatt.writeDescriptor(descriptor);
            return;
        }
        Log.d("BluetoothLinker", "BluetoothAdapter not initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScan() {
        this.mScanning = true;
        this.bluetoothDeviceArrayList.clear();
        this.mBluetoothAdapter.startLeScan(this.mLeScanCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScan() {
        if (this.mScanning) {
            this.mHandler.removeCallbacksAndMessages(null);
            this.mScanning = false;
            this.mBluetoothAdapter.stopLeScan(this.mLeScanCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncTime(BluetoothGatt bluetoothGatt) {
        BluetoothGattCharacteristic characteristic;
        Calendar calendar = Calendar.getInstance();
        byte[] bArr = {-2, -6, (byte) (calendar.get(1) - 2000), (byte) (calendar.get(2) + 1), (byte) calendar.get(5), (byte) calendar.get(11), (byte) calendar.get(12), (byte) calendar.get(13), 13, 10};
        Log.d("BluetoothLinker", "syncTime: " + ConvertUtil.bytes2hex(bArr));
        if (bluetoothGatt == null || (characteristic = bluetoothGatt.getService(ACS_SERVICE_UUID).getCharacteristic(DATA_LINE_UUID)) == null) {
            return;
        }
        characteristic.setValue(bArr);
        characteristic.setWriteType(2);
        bluetoothGatt.writeCharacteristic(characteristic);
        Log.d("BluetoothLinker", "syncTime: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void changeTitle(String str, boolean z) {
        String str2;
        if (z) {
            if (IsStringUtil.isEmpty(str)) {
                str2 = getString(2131821124) + getString(2131820906);
            } else {
                str2 = getString(2131821124) + getString(2131820906) + "（" + str + "）";
            }
            int indexOf = str2.indexOf(getString(2131821124));
            int indexOf2 = str2.indexOf(getString(2131820906)) + getString(2131820906).length();
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(this, (int) R.color.temperature_connection_successful)), indexOf, indexOf2, 18);
            this.titleView.setText(spannableString);
            return;
        }
        String str3 = getString(2131821123) + getString(2131820905);
        int indexOf3 = str3.indexOf(getString(2131821123));
        int indexOf4 = str3.indexOf(getString(2131820905)) + getString(2131820905).length();
        SpannableString spannableString2 = new SpannableString(str3);
        spannableString2.setSpan(new ForegroundColorSpan(UIUtils.getColor(this, (int) R.color.temperature_connection_is_disconnected)), indexOf3, indexOf4, 18);
        this.titleView.setText(spannableString2);
    }

    protected void onDestroy() {
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            this.mBluetoothGatt.close();
        }
        this.needScann = false;
        stopScan();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String appendDate(byte[] bArr) {
        String bytes2hex = ConvertUtil.bytes2hex(bArr);
        StringBuilder sb = new StringBuilder();
        int intValue = Integer.valueOf(bytes2hex, 16).intValue();
        sb.append(((byte) (intValue >> 26)) + 2000);
        sb.append("-");
        byte b = (byte) ((intValue >> 22) & 15);
        if (b < 10) {
            sb.append(0);
        }
        sb.append((int) b);
        sb.append("-");
        byte b2 = (byte) ((intValue >> 17) & 31);
        if (b2 < 10) {
            sb.append(0);
        }
        sb.append((int) b2);
        sb.append(" ");
        byte b3 = (byte) ((intValue >> 12) & 31);
        if (b3 < 10) {
            sb.append(0);
        }
        sb.append((int) b3);
        sb.append(":");
        byte b4 = (byte) ((intValue >> 6) & 63);
        if (b4 < 10) {
            sb.append(0);
        }
        sb.append((int) b4);
        sb.append(":");
        byte b5 = (byte) (intValue & 63);
        if (b5 < 10) {
            sb.append(0);
        }
        sb.append((int) b5);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ParseTemperatureData(String str, float f, String str2) {
        Log.e("cjqlog", "onDeviceTemperatureWithCardIdReceive 收到了刷卡体温枪的数据 体温: " + f + " 时间：" + str2 + " 卡片id：" + str);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MM-dd HH:mm");
        long j = 0;
        try {
            Date parse = simpleDateFormat.parse(str2);
            j = parse.getTime();
            str2 = simpleDateFormat2.format(parse);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String valueOf = String.valueOf(f);
        DBTemperature dBTemperature = new DBTemperature(valueOf, str, str2, 0, this.schoolId + "_" + this.userId, j);
        dBTemperature.setId(Long.valueOf(DBHelper.getInstance(this).addTemperature(dBTemperature)));
        if (this.TemperatureDataList == null) {
            this.TemperatureDataList = new ArrayList();
        }
        this.TemperatureDataList.add(0, dBTemperature);
        runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.TemperatureActivity.18
            @Override // java.lang.Runnable
            public void run() {
                if (TemperatureActivity.this.adapter != null) {
                    TemperatureActivity.this.refreshTotalView();
                    ArrayList<DBTemperature> selectList = TemperatureActivity.this.adapter.getSelectList();
                    if (TemperatureActivity.this.checkAllBtn.isChecked() && TemperatureActivity.this.TemperatureDataList.size() != selectList.size()) {
                        TemperatureActivity.this.checkAllBtn.setChecked(false);
                    }
                    TemperatureActivity.this.adapter.notifyDataSetChanged();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void refreshTotalView() {
        int size = this.TemperatureDataList.size();
        Database database = ISApplication.getDaoSession(this).getTemperatureDao().getDatabase();
        Cursor rawQuery = database.rawQuery("SELECT COUNT(ID) FROM TEMPERATURE WHERE TEMPERATUREVALUE > " + this.abnormalHighTemperature + " AND STATE = 0 AND IDENTIFICA = \"" + this.schoolId + "_" + this.userId + "\"", (String[]) null);
        int i = 0;
        while (rawQuery.moveToNext()) {
            i = rawQuery.getInt(0);
        }
        rawQuery.close();
        String string = getString(R.string.temperature_total, new Object[]{Integer.valueOf(size), Integer.valueOf(i)});
        SpannableString spannableString = new SpannableString(string);
        int indexOf = string.indexOf(getString(R.string.temperature_total_cut)) + getString(R.string.temperature_total_cut).length();
        spannableString.setSpan(new ForegroundColorSpan(UIUtils.getColor(this, 2131100101)), indexOf, String.valueOf(i).length() + indexOf, 18);
        this.totalView.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void refreshDataBySort() {
        List list;
        int i = this.nowSortState;
        if (i == 0) {
            QueryBuilder queryBuilder = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
            Property property = TemperatureDao.Properties.identifica;
            list = queryBuilder.where(property.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(0L)}).orderAsc(new Property[]{TemperatureDao.Properties.timestamp}).list();
        } else if (i == 1) {
            QueryBuilder queryBuilder2 = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
            Property property2 = TemperatureDao.Properties.identifica;
            list = queryBuilder2.where(property2.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(0L)}).orderDesc(new Property[]{TemperatureDao.Properties.timestamp}).list();
        } else if (i == 2) {
            QueryBuilder queryBuilder3 = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
            Property property3 = TemperatureDao.Properties.identifica;
            list = queryBuilder3.where(property3.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(0L)}).orderAsc(new Property[]{TemperatureDao.Properties.temperatureValue}).orderDesc(new Property[]{TemperatureDao.Properties.timestamp}).list();
        } else if (i == 3) {
            QueryBuilder queryBuilder4 = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
            Property property4 = TemperatureDao.Properties.identifica;
            list = queryBuilder4.where(property4.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(0L)}).orderDesc(new Property[]{TemperatureDao.Properties.temperatureValue, TemperatureDao.Properties.timestamp}).list();
        } else {
            QueryBuilder queryBuilder5 = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
            Property property5 = TemperatureDao.Properties.identifica;
            list = queryBuilder5.where(property5.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(0L)}).orderDesc(new Property[]{TemperatureDao.Properties.temperatureValue, TemperatureDao.Properties.timestamp}).list();
        }
        this.TemperatureDataList.clear();
        this.TemperatureDataList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changBtnState(int i, boolean z) {
        if (i == 0) {
            this.dateTitleView.setBackgroundResource((int) R.drawable.shape_white_fill);
            if (z) {
                this.dateTitleView.setImageInView(2, (int) R.drawable.temperature_order_up);
            } else {
                this.dateTitleView.setImageInView(2, (int) R.drawable.temperature_order_down);
            }
            this.temperatureTitleView.setBackground((Drawable) null);
            this.temperatureTitleView.setImageInView(2, (int) R.drawable.temperature_order);
        } else if (i == 1) {
            this.dateTitleView.setBackground((Drawable) null);
            this.dateTitleView.setImageInView(2, (int) R.drawable.temperature_order);
            this.temperatureTitleView.setBackgroundResource((int) R.drawable.shape_white_fill);
            if (z) {
                this.temperatureTitleView.setImageInView(2, (int) R.drawable.temperature_order_up);
            } else {
                this.temperatureTitleView.setImageInView(2, (int) R.drawable.temperature_order_down);
            }
        } else {
            this.dateTitleView.setBackground((Drawable) null);
            this.dateTitleView.setImageInView(2, (int) R.drawable.temperature_order);
            this.temperatureTitleView.setBackground((Drawable) null);
            this.temperatureTitleView.setImageInView(2, (int) R.drawable.temperature_order);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTemperatureData(ArrayList<DBTemperature> arrayList) {
        String str = this.schoolIp + getString(R.string.method_scan_update_user_temperature);
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolId);
        hashMap.put("userid", this.userId);
        ArrayList arrayList2 = new ArrayList();
        Iterator<DBTemperature> it = arrayList.iterator();
        while (it.hasNext()) {
            DBTemperature next = it.next();
            BlueTemperatureBean blueTemperatureBean = new BlueTemperatureBean();
            blueTemperatureBean.setTemperatureValue(next.getTemperatureValue());
            blueTemperatureBean.setCardId(next.getCardId());
            blueTemperatureBean.setDate(String.valueOf(next.getTimestamp()));
            arrayList2.add(blueTemperatureBean);
        }
        hashMap.put("data", new Gson().toJson(arrayList2));
        ((TakeTemperaturePresenter) this.p).updateTemperatureData(str, hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ITakeTemperatureView
    public void updateSuccess() {
        Log.e("cjqlog", "updateSuccess 上傳成功");
        QueryBuilder queryBuilder = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
        Property property = TemperatureDao.Properties.identifica;
        List<DBTemperature> list = queryBuilder.where(property.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(1L)}).orderDesc(new Property[]{TemperatureDao.Properties.timestamp}).list();
        for (DBTemperature dBTemperature : list) {
            dBTemperature.setState(2);
        }
        DBHelper.getInstance(this).updateTemperature(list);
        refreshDataBySort();
        this.adapter.setAllSelect(false);
        refreshTotalView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.ITakeTemperatureView
    public void updateFailed() {
        Log.e("cjqlog", "updateSuccess 上傳失败");
        QueryBuilder queryBuilder = ISApplication.getDaoSession(this).queryBuilder(DBTemperature.class);
        Property property = TemperatureDao.Properties.identifica;
        List<DBTemperature> list = queryBuilder.where(property.eq(this.schoolId + "_" + this.userId), new WhereCondition[]{TemperatureDao.Properties.state.eq(1L)}).orderDesc(new Property[]{TemperatureDao.Properties.timestamp}).list();
        for (DBTemperature dBTemperature : list) {
            dBTemperature.setState(0);
        }
        DBHelper.getInstance(this).updateTemperature(list);
        refreshDataBySort();
        this.adapter.notifyDataSetChanged();
    }

    @Override // com.example.is.view.ITakeTemperatureView
    public void getTemperatureScopeSuccess(Map<String, Object> map) {
        this.abnormalHighTemperature = Float.parseFloat(String.valueOf(map.get("AbnormalHighTemperature")));
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, TemperatureActivity.class));
    }
}