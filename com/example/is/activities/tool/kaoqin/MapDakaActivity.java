package com.example.is.activities.tool.kaoqin;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceClient;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.MapsInitializer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.coremedia.iso.boxes.UserBox;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.kaoqin.MapDakaActivity;
import com.example.is.adapter.PopNoImageAdapter;
import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.MapDakaPresenter;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.view.IMapDakaView;
import com.google.gson.Gson;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import com.xckj.base.Utils.tool.PhoneInfoUtil;
import com.xckj.base.Utils.ui.AlertUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.activities.CameraActivity;
import com.xckj.base.base.BaseMVPActivity;
import com.xckj.base.bean.utils.PhoneInfo;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.Request;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MapDakaActivity extends BaseMVPActivity<IMapDakaView, MapDakaPresenter> implements IMapDakaView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String ADMIN_STATE_FALSE = "0";
    public static final String ADMIN_STATE_TRUE = "1";
    public static final String DAKA_FLAG_TRUE = "1";
    public static final String GEOFENCE_BROADCAST_ACTION = "com.location.apis.isapp.broadcast";
    private static final String MAP_ID = "mapID";
    private static final String MAP_NAME = "strList";
    private static final String VALUE_MAP_ID_HISTORY = "history";
    private static final String VALUE_MAP_ID_SET = "set";
    private static final String VALUE_MAP_UOLOAD_PHONE = "upload_phone";
    AMap aMap;
    private ISApplication app;
    private String dakaFlag;
    private Button gotoDakaBtn;
    private String kaoqinSetID;
    private String kaoqingGroupID;
    private RelativeLayout layout;
    private String locationInfo;
    private TextView locationNameText;
    private GeoFenceClient mGeoFenceClient;
    private LatLng mLatLng;
    private AMapLocationClient mLocationClient;
    private String navicolor;
    private ImageButton optionBtn;
    private RelativeLayout outOfPlaceLayout;
    private String photosFlag;
    private PopupWindow popupWindow;
    private String schoolID;
    private String schoolIP;
    private String userID;
    private String uuid;
    private final String UUID_SAVE_FILE_NAME = "StoreAttendance.log";
    MapView mMapView = null;
    private boolean firstLocationFinish = false;
    private ArrayList<PlaceBean> nowPlaceList = new ArrayList<>();
    private ArrayList<Map<String, Object>> optionList = new ArrayList<>();
    private BroadcastReceiver mGeoFenceReceiver = new BroadcastReceiver() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            if (intent == null || intent.getAction() == null || !intent.getAction().equals(MapDakaActivity.GEOFENCE_BROADCAST_ACTION) || (extras = intent.getExtras()) == null) {
                return;
            }
            int i = extras.getInt("event");
            PlaceBean placeBean = (PlaceBean) new Gson().fromJson(extras.getString(GeoFence.BUNDLE_KEY_CUSTOMID), PlaceBean.class);
            if (1 == i) {
                MapDakaActivity.this.nowPlaceList.add(placeBean);
            } else if (2 == i) {
                Iterator it = MapDakaActivity.this.nowPlaceList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PlaceBean placeBean2 = (PlaceBean) it.next();
                    if (placeBean2.placeID.equals(placeBean.placeID)) {
                        MapDakaActivity.this.nowPlaceList.remove(placeBean2);
                        break;
                    }
                }
            }
            if (MapDakaActivity.this.nowPlaceList == null || MapDakaActivity.this.nowPlaceList.size() <= 0) {
                MapDakaActivity.this.outOfPlaceLayout.setVisibility(0);
            } else {
                MapDakaActivity.this.outOfPlaceLayout.setVisibility(4);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initViews$2(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_map_daka);
        try {
            MapsInitializer.initialize(this);
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction(GEOFENCE_BROADCAST_ACTION);
            registerReceiver(this.mGeoFenceReceiver, intentFilter);
            try {
                this.mLocationClient = new AMapLocationClient(getApplicationContext());
            } catch (Exception e) {
                e.printStackTrace();
                finish();
            }
            initViews(bundle);
            initData(bundle);
            this.app = (ISApplication) getApplication();
            if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                PermissionDialog.showPermissionDialog(this, getString(2131821557), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity.2
                    public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                        iSAlertDialog.dismiss();
                        MapDakaActivity.this.finish();
                    }
                });
            } else {
                initLocation();
            }
        } catch (RemoteException e2) {
            showToastMsg(R.string.kaoqin_map_error);
            e2.printStackTrace();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.MapDakaActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(MapDakaActivity.this).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE"}).onGranted(new Action() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$1$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    MapDakaActivity.AnonymousClass1.this.m242lambda$OnClick$0$comexampleisactivitiestoolkaoqinMapDakaActivity$1(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$1$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    MapDakaActivity.AnonymousClass1.this.m245lambda$OnClick$3$comexampleisactivitiestoolkaoqinMapDakaActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-kaoqin-MapDakaActivity$1  reason: not valid java name */
        public /* synthetic */ void m242lambda$OnClick$0$comexampleisactivitiestoolkaoqinMapDakaActivity$1(List list) {
            MapDakaActivity.this.initLocation();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-activities-tool-kaoqin-MapDakaActivity$1  reason: not valid java name */
        public /* synthetic */ void m245lambda$OnClick$3$comexampleisactivitiestoolkaoqinMapDakaActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(MapDakaActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_EXTERNAL_STORAGE"})) {
                final SettingService permissionSetting = AndPermission.permissionSetting(MapDakaActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(MapDakaActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131820695);
                iSAlertDialog.setMessage(MapDakaActivity.this.getString(2131821557));
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$1$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        MapDakaActivity.AnonymousClass1.this.m243lambda$OnClick$1$comexampleisactivitiestoolkaoqinMapDakaActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$1$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        MapDakaActivity.AnonymousClass1.this.m244lambda$OnClick$2$comexampleisactivitiestoolkaoqinMapDakaActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setCloseViewVisible(false);
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(MapDakaActivity.this, 2131821557);
            MapDakaActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-tool-kaoqin-MapDakaActivity$1  reason: not valid java name */
        public /* synthetic */ void m243lambda$OnClick$1$comexampleisactivitiestoolkaoqinMapDakaActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            MapDakaActivity.this.finish();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-tool-kaoqin-MapDakaActivity$1  reason: not valid java name */
        public /* synthetic */ void m244lambda$OnClick$2$comexampleisactivitiestoolkaoqinMapDakaActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.cancel();
            MapDakaActivity.this.finish();
        }
    }

    private void initViews(Bundle bundle) {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        TextView textView = (TextView) findViewById(2131362902);
        ImageButton imageButton = (ImageButton) findViewById(2131362903);
        this.optionBtn = (ImageButton) findViewById(2131362559);
        this.gotoDakaBtn = (Button) findViewById(R.id.daka_btn);
        IconFontTextView findViewById = findViewById(R.id.icon_location);
        this.locationNameText = (TextView) findViewById(R.id.text_location);
        this.outOfPlaceLayout = (RelativeLayout) findViewById(R.id.layout_out_of_kaoqin_place);
        this.locationNameText.setMovementMethod(ScrollingMovementMethod.getInstance());
        MapView mapView = (MapView) findViewById(R.id.map);
        this.mMapView = mapView;
        mapView.onCreate(bundle);
        if (this.aMap == null) {
            this.aMap = this.mMapView.getMap();
        }
        this.aMap.moveCamera(CameraUpdateFactory.zoomTo(16.5f));
        this.optionBtn.setVisibility(8);
        this.optionBtn.setBackgroundResource(R.drawable.android_btn_opt);
        this.optionBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDakaActivity.this.m234lambda$initViews$0$comexampleisactivitiestoolkaoqinMapDakaActivity(view);
            }
        });
        textView.setText(R.string.kaoqin_kaoqindaka);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDakaActivity.this.m235lambda$initViews$1$comexampleisactivitiestoolkaoqinMapDakaActivity(view);
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDakaActivity.lambda$initViews$2(view);
            }
        });
        this.gotoDakaBtn.setEnabled(false);
        this.gotoDakaBtn.setBackground(getResources().getDrawable(R.drawable.shape_btn_kaoqin_invalid));
        this.gotoDakaBtn.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapDakaActivity.this.m237lambda$initViews$4$comexampleisactivitiestoolkaoqinMapDakaActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m234lambda$initViews$0$comexampleisactivitiestoolkaoqinMapDakaActivity(View view) {
        ArrayList<Map<String, Object>> arrayList = this.optionList;
        if (arrayList != null && arrayList.size() > 0) {
            showPopupWindow(this.optionBtn, 0, 10, 2.5f, false);
        } else {
            showToastMsg(R.string.toast_not_group);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m235lambda$initViews$1$comexampleisactivitiestoolkaoqinMapDakaActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initViews$4$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m237lambda$initViews$4$comexampleisactivitiestoolkaoqinMapDakaActivity(View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        if (this.nowPlaceList.size() <= 0) {
            ISAlertDialog iSAlertDialog = new ISAlertDialog(this, 2131886361);
            iSAlertDialog.setTitle(2131820695);
            iSAlertDialog.setMessage(getString(R.string.kaoqin_isnot_in_place));
            iSAlertDialog.setPositiveButton(2131820897, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog.show();
        } else if (this.nowPlaceList.size() > 1) {
            ISAlertDialog iSAlertDialog2 = new ISAlertDialog(this, 2131886361);
            iSAlertDialog2.setTitle(2131820695);
            iSAlertDialog2.setMessage(getString(R.string.kaoqin_have_more_place));
            iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda1
                public final void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                    MapDakaActivity.this.m236lambda$initViews$3$comexampleisactivitiestoolkaoqinMapDakaActivity(iSAlertDialog3, view2);
                }
            });
            iSAlertDialog2.setNegativeButton(2131820797, (ISAlertDialog.OnClickListener) null);
            iSAlertDialog2.show();
        } else {
            gotoDaka(this.nowPlaceList.get(0).placeID);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$3$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m236lambda$initViews$3$comexampleisactivitiestoolkaoqinMapDakaActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        showPlaceSelectView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        boolean z;
        GeoFenceClient geoFenceClient = new GeoFenceClient(getApplicationContext());
        this.mGeoFenceClient = geoFenceClient;
        geoFenceClient.setActivateAction(7);
        this.mGeoFenceClient.setGeoFenceListener(new GeoFenceListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda12
            @Override // com.amap.api.fence.GeoFenceListener
            public final void onGeoFenceCreateFinished(List list, int i, String str) {
                MapDakaActivity.this.m231lambda$initData$5$comexampleisactivitiestoolkaoqinMapDakaActivity(list, i, str);
            }
        });
        ISApplication iSApplication = (ISApplication) getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.schoolIP = loginInfo.getSchoolIp();
        this.navicolor = loginInfo.getNavicolor();
        this.uuid = FileUtils.readFileText((ISConstant.ISPT_PATH + (MDCodingUtil.md5Coding("isphone" + this.schoolID) + "/")) + "StoreAttendance.log");
        if (this.aMap == null) {
            this.aMap = this.mMapView.getMap();
        }
        if (bundle != null) {
            this.kaoqingGroupID = bundle.getString("groupid");
        } else {
            Intent intent = getIntent();
            if (intent == null) {
                showToastMsg(R.string.toast_no_data);
                finish();
                return;
            }
            this.kaoqingGroupID = intent.getStringExtra("groupid");
        }
        this.optionBtn.setVisibility(0);
        Iterator<Map<String, Object>> it = this.optionList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (VALUE_MAP_UOLOAD_PHONE.equals(it.next().get(MAP_ID))) {
                z = true;
                break;
            }
        }
        if (!z) {
            HashMap hashMap = new HashMap();
            hashMap.put(MAP_ID, VALUE_MAP_UOLOAD_PHONE);
            hashMap.put(MAP_NAME, getString(R.string.kaoqin_upload_phone_only));
            this.optionList.add(0, hashMap);
        }
        StatusBarUtil.initSystemBar(this, this.layout);
        String str = this.navicolor;
        if (str != null && str.contains("0x")) {
            this.navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        showInLocation();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("sl_id", this.schoolID);
        hashMap2.put("userid", this.userID);
        hashMap2.put("ap_group", this.kaoqingGroupID);
        ((MapDakaPresenter) this.p).getPlaceInfo(this.schoolIP + getString(R.string.method_get_place_info), hashMap2);
        this.mGeoFenceClient.createPendingIntent(GEOFENCE_BROADCAST_ACTION);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$5$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m231lambda$initData$5$comexampleisactivitiestoolkaoqinMapDakaActivity(List list, int i, String str) {
        if (i == 0) {
            Log.i("cjqlog", "onGeoFenceCreateFinished success!!");
            return;
        }
        Log.i("cjqlog", "onGeoFenceCreateFinished failed!!");
        showToastMsg(R.string.kaoqin_have_not_GeoFence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showPlaceSelectView() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.kaoqin_title_place_list);
        String[] strArr = new String[this.nowPlaceList.size()];
        for (int i = 0; i < this.nowPlaceList.size(); i++) {
            strArr[i] = this.nowPlaceList.get(i).placeName;
        }
        builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                MapDakaActivity.this.m238lambda$showPlaceSelectView$6$comexampleisactivitiestoolkaoqinMapDakaActivity(dialogInterface, i2);
            }
        });
        builder.setNegativeButton(2131820797, (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$showPlaceSelectView$6$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m238lambda$showPlaceSelectView$6$comexampleisactivitiestoolkaoqinMapDakaActivity(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ArrayList<PlaceBean> arrayList = this.nowPlaceList;
        if (arrayList == null || arrayList.size() < i) {
            showToastMsg(2131820918);
        } else {
            gotoDaka(this.nowPlaceList.get(i).placeID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initLocation() {
        LocationManager locationManager = (LocationManager) getSystemService("location");
        if (locationManager != null && !locationManager.isProviderEnabled(GeocodeSearch.GPS)) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(R.string.kaoqin_not_open_gps), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda13
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    MapDakaActivity.this.m232lambda$initLocation$7$comexampleisactivitiestoolkaoqinMapDakaActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    MapDakaActivity.this.m233lambda$initLocation$9$comexampleisactivitiestoolkaoqinMapDakaActivity(dialogInterface);
                }
            });
            createDialog.show();
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationPurpose(AMapLocationClientOption.AMapLocationPurpose.SignIn);
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setHttpTimeOut(20000L);
        aMapLocationClientOption.setInterval(5000L);
        aMapLocationClientOption.setLocationCacheEnable(false);
        this.mLocationClient.setLocationOption(aMapLocationClientOption);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initLocation$7$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m232lambda$initLocation$7$comexampleisactivitiestoolkaoqinMapDakaActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this, intent)) {
            startActivityForResult(intent, 0);
        } else {
            ToastUtil.showToast(this, 2131820715);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initLocation$9$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m233lambda$initLocation$9$comexampleisactivitiestoolkaoqinMapDakaActivity(DialogInterface dialogInterface) {
        finish();
    }

    private void showDakaScope(DakaMapJsonBean.KaoqinPlaceBean kaoqinPlaceBean) {
        try {
            this.aMap.addCircle(new CircleOptions().center(new LatLng(Double.parseDouble(kaoqinPlaceBean.getAp_latitude()), Double.parseDouble(kaoqinPlaceBean.getAp_longitude()))).radius(Double.parseDouble(kaoqinPlaceBean.getAp_scope())).fillColor(Color.argb(100, 18, 96, 164)).strokeColor(Color.argb(0, 0, 0, 0)));
            DPoint dPoint = new DPoint();
            dPoint.setLatitude(Double.parseDouble(kaoqinPlaceBean.getAp_latitude()));
            dPoint.setLongitude(Double.parseDouble(kaoqinPlaceBean.getAp_longitude()));
            Gson gson = new Gson();
            PlaceBean placeBean = new PlaceBean(this, null);
            placeBean.placeID = kaoqinPlaceBean.getAp_id();
            placeBean.placeName = kaoqinPlaceBean.getAp_name();
            this.mGeoFenceClient.addGeoFence(dPoint, Float.parseFloat(kaoqinPlaceBean.getAp_scope()), gson.toJson(placeBean));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gotoDaka(String str) {
        if (this.mLatLng == null) {
            showToastMsg(R.string.kaoqin_have_not_location);
        } else if ("1".equals(this.photosFlag)) {
            CameraActivity.startActivity(this, 0, str, true, 1528);
        } else {
            sendDakaRequest(str, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sendDakaRequest(String str, File file) {
        String str2;
        String str3 = this.schoolIP + getString(R.string.method_request_location_daka);
        ArrayList arrayList = new ArrayList();
        if (file != null && file.exists() && file.isFile()) {
            arrayList.add(new KeyValue("files", file));
        }
        arrayList.add(new KeyValue("sl_id", this.schoolID));
        arrayList.add(new KeyValue("userid", this.userID));
        arrayList.add(new KeyValue("groupid", this.kaoqingGroupID));
        arrayList.add(new KeyValue("ap_id", str));
        arrayList.add(new KeyValue("longitude", Double.valueOf(this.mLatLng.longitude)));
        arrayList.add(new KeyValue("latitude", Double.valueOf(this.mLatLng.latitude)));
        arrayList.add(new KeyValue("site", this.locationInfo));
        arrayList.add(new KeyValue("kaoqinsetid", this.kaoqinSetID));
        arrayList.add(new KeyValue("phonemac", PhoneInfoUtil.getPhoneInfo(this).getPhoneID()));
        arrayList.add(new KeyValue(UserBox.TYPE, this.uuid));
        if (Build.MODEL == null) {
            str2 = getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str2 = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str2 = Build.MODEL;
        } else {
            str2 = Build.MANUFACTURER + " " + Build.MODEL;
        }
        arrayList.add(new KeyValue("phonetype", str2));
        arrayList.add(new KeyValue("version", ISMsgConstant.KAOQIN_VERSION_NUM));
        ((MapDakaPresenter) this.p).gotoDaka(str3, arrayList);
    }

    private void showInLocation() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient == null) {
            showToastMsg(R.string.toast_no_data);
            return;
        }
        if (aMapLocationClient.isStarted()) {
            this.mLocationClient.stopLocation();
        }
        this.aMap.setLocationSource(new AnonymousClass3());
        this.aMap.setMyLocationType(2);
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.myLocationType(2);
        myLocationStyle.showMyLocation(true);
        myLocationStyle.interval(5000L);
        myLocationStyle.strokeColor(0);
        myLocationStyle.radiusFillColor(0);
        myLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_location)));
        this.aMap.setMyLocationStyle(myLocationStyle);
        this.aMap.setMyLocationEnabled(true);
        this.aMap.getUiSettings().setMyLocationButtonEnabled(true);
        this.aMap.getUiSettings().setZoomControlsEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.MapDakaActivity$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass3 implements LocationSource {
        LocationSource.OnLocationChangedListener mListener;

        AnonymousClass3() {
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
            this.mListener = onLocationChangedListener;
            if (MapDakaActivity.this.app != null) {
                MapDakaActivity.this.mLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$3$$ExternalSyntheticLambda0
                    @Override // com.amap.api.location.AMapLocationListener
                    public final void onLocationChanged(AMapLocation aMapLocation) {
                        MapDakaActivity.AnonymousClass3.this.m247lambda$activate$1$comexampleisactivitiestoolkaoqinMapDakaActivity$3(aMapLocation);
                    }
                });
                MapDakaActivity.this.mLocationClient.startLocation();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$1$com-example-is-activities-tool-kaoqin-MapDakaActivity$3  reason: not valid java name */
        public /* synthetic */ void m247lambda$activate$1$comexampleisactivitiestoolkaoqinMapDakaActivity$3(final AMapLocation aMapLocation) {
            if ("1".equals(MapDakaActivity.this.dakaFlag) && !MapDakaActivity.this.firstLocationFinish) {
                MapDakaActivity.this.gotoDakaBtn.setEnabled(true);
                MapDakaActivity.this.gotoDakaBtn.setBackground(MapDakaActivity.this.getResources().getDrawable(R.drawable.shape_btn_login));
            }
            MapDakaActivity.this.firstLocationFinish = true;
            if (this.mListener == null || aMapLocation == null) {
                return;
            }
            if (aMapLocation.getErrorCode() == 0) {
                this.mListener.onLocationChanged(aMapLocation);
                MapDakaActivity.this.mLatLng = new LatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                MapDakaActivity.this.locationInfo = aMapLocation.getAddress();
                MapDakaActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$3$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MapDakaActivity.AnonymousClass3.this.m246lambda$activate$0$comexampleisactivitiestoolkaoqinMapDakaActivity$3(aMapLocation);
                    }
                });
                return;
            }
            Log.e("AmapErr", "failed ," + aMapLocation.getErrorCode() + ": " + aMapLocation.getErrorInfo());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$0$com-example-is-activities-tool-kaoqin-MapDakaActivity$3  reason: not valid java name */
        public /* synthetic */ void m246lambda$activate$0$comexampleisactivitiestoolkaoqinMapDakaActivity$3(AMapLocation aMapLocation) {
            MapDakaActivity.this.locationNameText.setText(aMapLocation.getAddress());
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void deactivate() {
            this.mListener = null;
            if (MapDakaActivity.this.app == null || MapDakaActivity.this.mLocationClient == null) {
                return;
            }
            MapDakaActivity.this.mLocationClient.stopLocation();
            MapDakaActivity.this.mLocationClient.onDestroy();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.mMapView.onDestroy();
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.mLocationClient.onDestroy();
            this.mLocationClient = null;
        }
        this.mGeoFenceClient.removeGeoFence();
        unregisterReceiver(this.mGeoFenceReceiver);
    }

    protected void onResume() {
        super.onResume();
        this.mMapView.onResume();
        this.mLocationClient.startLocation();
    }

    protected void onPause() {
        super.onPause();
        this.mMapView.onPause();
        this.mLocationClient.stopLocation();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mMapView.onSaveInstanceState(bundle);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i != 1528) {
                if (i != 37542) {
                    return;
                }
                initData(null);
            } else if (i2 != -1 || intent == null) {
                showToastMsg(R.string.take_photo_fail);
            } else {
                int intExtra = intent.getIntExtra("file_type", 0);
                String stringExtra = intent.getStringExtra("file_path");
                String stringExtra2 = intent.getStringExtra("camera_extra");
                if (IsStringUtil.isEmpty(stringExtra) || intExtra != 1) {
                    showToastMsg(R.string.take_photo_fail);
                    return;
                }
                File file = new File(stringExtra);
                if (file.exists() && file.isFile()) {
                    if (!FileUtils.isBitmapFile(stringExtra)) {
                        showToastMsg(R.string.toast_image_nonsupport);
                    } else {
                        sendDakaRequest(stringExtra2, file);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showPopupWindow(View view, int i, int i2, float f, boolean z) {
        this.popupWindow = new PopupWindow((Context) this);
        PopNoImageAdapter popNoImageAdapter = new PopNoImageAdapter(this.optionList, this);
        ListView listView = new ListView(this);
        listView.setAdapter((ListAdapter) popNoImageAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda11
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i3, long j) {
                MapDakaActivity.this.m239lambda$showPopupWindow$10$comexampleisactivitiestoolkaoqinMapDakaActivity(adapterView, view2, i3, j);
            }
        });
        listView.setOverScrollMode(2);
        if (z) {
            listView.setBackgroundResource(R.drawable.shape_title_popup_bg);
            listView.setDividerHeight(0);
        } else {
            String str = this.navicolor;
            if (str != null && str.contains("#")) {
                listView.setBackgroundColor(Color.parseColor(this.navicolor));
            } else {
                listView.setBackgroundColor(getResources().getColor(R.color.zhuangtailan));
            }
            listView.setDivider(new ColorDrawable(-1));
            listView.setDividerHeight(2);
        }
        listView.measure(0, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = (int) (windowManager.getDefaultDisplay().getHeight() * 0.6d);
        if (getListHeight(listView) <= height) {
            this.popupWindow.setHeight(-2);
        } else {
            this.popupWindow.setHeight(height);
        }
        this.popupWindow.setWidth((int) (width / f));
        this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setFocusable(true);
        this.popupWindow.setContentView(listView);
        this.popupWindow.showAsDropDown(view, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showPopupWindow$10$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m239lambda$showPopupWindow$10$comexampleisactivitiestoolkaoqinMapDakaActivity(AdapterView adapterView, View view, int i, long j) {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
        String valueOf = String.valueOf(this.optionList.get(i).get(MAP_ID));
        valueOf.hashCode();
        if (valueOf.equals(VALUE_MAP_UOLOAD_PHONE)) {
            showSendInfoAlert();
        } else if (valueOf.equals(VALUE_MAP_ID_SET)) {
            SetKaoqinPlaceActivity.startMyActivity(this, this.kaoqingGroupID);
        }
    }

    private int getListHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            View view = adapter.getView(i2, null, listView);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            i += view.getMeasuredHeight();
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showSendInfoAlert() {
        final PhoneInfo phoneInfo = PhoneInfoUtil.getPhoneInfo(this);
        ISAlertDialog.createDialog(this, 2131820695, getString(R.string.alert_phone_only) + phoneInfo.getPhoneID(), (int) R.string.alert_send_to_admin, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda2
            public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                MapDakaActivity.this.m240lambda$showSendInfoAlert$11$comexampleisactivitiestoolkaoqinMapDakaActivity(phoneInfo, iSAlertDialog, view);
            }
        }, 2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda4
            public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                iSAlertDialog.dismiss();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$showSendInfoAlert$11$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m240lambda$showSendInfoAlert$11$comexampleisactivitiestoolkaoqinMapDakaActivity(PhoneInfo phoneInfo, ISAlertDialog iSAlertDialog, View view) {
        String str;
        iSAlertDialog.dismiss();
        String str2 = this.schoolIP + getString(R.string.method_send_phone_only);
        HashMap hashMap = new HashMap();
        hashMap.put("phoneNum", PhoneInfoUtil.getPhoneNumber(this));
        hashMap.put("imsiNo", PhoneInfoUtil.getImsi(this));
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userID", this.userID);
        hashMap.put("mac", phoneInfo.getPhoneID());
        if (Build.MODEL == null) {
            str = getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str = Build.MODEL;
        } else {
            str = Build.MANUFACTURER + " " + Build.MODEL;
        }
        hashMap.put("phoneType", str);
        hashMap.put("version", ISMsgConstant.KAOQIN_VERSION_NUM);
        ISHttpUtils.post(str2, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    ToastUtil.showToast(MapDakaActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                } else {
                    ToastUtil.showToast(MapDakaActivity.this, BaseStringUtil.getUnNullString(intFlagJsonBean.getMsg()));
                }
            }

            public void onFail(String str3, String str4) {
                ToastUtil.showToast(MapDakaActivity.this, str3);
            }

            public void onFail(int i, String str3) {
                ToastUtil.showToast(MapDakaActivity.this, i);
            }
        }, new Object[0]);
    }

    public static void startMyActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, MapDakaActivity.class);
        intent.putExtra("groupid", str);
        activity.startActivityForResult(intent, 8916);
    }

    /* renamed from: createPersenter */
    public MapDakaPresenter m241createPersenter() {
        return new MapDakaPresenter();
    }

    @Override // com.example.is.view.IMapDakaView
    public void getDataSucc(Map<String, Object> map) {
        this.dakaFlag = String.valueOf(map.get("dakaflag"));
        this.kaoqinSetID = String.valueOf(map.get("kaoqinsetid"));
        String valueOf = String.valueOf(map.get("kaoqinset"));
        this.photosFlag = String.valueOf(map.get("photosFlag"));
        ArrayList arrayList = (ArrayList) map.get("lplist");
        if ("1".equals(this.dakaFlag) && this.firstLocationFinish) {
            this.gotoDakaBtn.setEnabled(true);
            this.gotoDakaBtn.setBackground(getResources().getDrawable(R.drawable.shape_btn_login));
        } else {
            this.gotoDakaBtn.setEnabled(false);
            this.gotoDakaBtn.setBackground(getResources().getDrawable(R.drawable.shape_btn_kaoqin_invalid));
        }
        this.gotoDakaBtn.setText(valueOf);
        if (arrayList != null) {
            this.aMap.clear();
            this.nowPlaceList.clear();
            showInLocation();
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    showDakaScope((DakaMapJsonBean.KaoqinPlaceBean) it.next());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IMapDakaView
    public void dakaSucc(String str) {
        this.dakaFlag = str;
        if ("1".equals(str)) {
            this.gotoDakaBtn.setEnabled(true);
            this.gotoDakaBtn.setBackground(getResources().getDrawable(R.drawable.shape_btn_login));
        } else {
            this.gotoDakaBtn.setEnabled(false);
            this.gotoDakaBtn.setBackground(getResources().getDrawable(R.drawable.shape_btn_kaoqin_invalid));
        }
        AlertUtil.showConfirmAlertWithClickListener(this, 2131820695, (int) R.string.kaoqin_daka_succ, 2131820897, new DialogInterface.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MapDakaActivity.this.m230lambda$dakaSucc$13$comexampleisactivitiestoolkaoqinMapDakaActivity(dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$dakaSucc$13$com-example-is-activities-tool-kaoqin-MapDakaActivity  reason: not valid java name */
    public /* synthetic */ void m230lambda$dakaSucc$13$comexampleisactivitiestoolkaoqinMapDakaActivity(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    @Override // com.example.is.view.IMapDakaView
    public void checkPhoneId(String str) {
        if ("false".equals(str)) {
            showSendInfoAlert();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.is.view.IMapDakaView
    public void saveKaoqinUUID(String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            StringBuilder sb = new StringBuilder();
            sb.append(MDCodingUtil.md5Coding("isphone" + this.schoolID));
            sb.append("/");
            String sb2 = sb.toString();
            if (!FileUtils.saveFileText(ISConstant.ISPT_PATH + sb2, "StoreAttendance.log", str)) {
                showToastMsg(R.string.kaoqin_save_uuid_file);
            }
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821562), new AnonymousClass5(str), (ISAlertDialog.OnClickListener) null);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(MDCodingUtil.md5Coding("isphone" + this.schoolID));
            sb3.append("/");
            String sb4 = sb3.toString();
            if (!FileUtils.saveFileText(ISConstant.ISPT_PATH + sb4, "StoreAttendance.log", str)) {
                showToastMsg(R.string.kaoqin_save_uuid_file);
            }
        }
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.MapDakaActivity$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 implements ISAlertDialog.OnClickListener {
        final /* synthetic */ String val$kaoqinUUID;

        AnonymousClass5(String str) {
            this.val$kaoqinUUID = str;
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            Request rationale = AndPermission.with(MapDakaActivity.this).permission(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).rationale(new Rationale() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$5$$ExternalSyntheticLambda4
                public final void showRationale(Context context, List list, RequestExecutor requestExecutor) {
                    PermissionDialog.showPermissionDialog(context, context.getString(2131821562), requestExecutor, (ISAlertDialog.OnClickListener) null);
                }
            });
            final String str = this.val$kaoqinUUID;
            rationale.onGranted(new Action() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$5$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    MapDakaActivity.AnonymousClass5.this.m248lambda$OnClick$1$comexampleisactivitiestoolkaoqinMapDakaActivity$5(str, list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$5$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    MapDakaActivity.AnonymousClass5.this.m249lambda$OnClick$4$comexampleisactivitiestoolkaoqinMapDakaActivity$5(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-tool-kaoqin-MapDakaActivity$5  reason: not valid java name */
        public /* synthetic */ void m248lambda$OnClick$1$comexampleisactivitiestoolkaoqinMapDakaActivity$5(String str, List list) {
            StringBuilder sb = new StringBuilder();
            sb.append(MDCodingUtil.md5Coding("isphone" + MapDakaActivity.this.schoolID));
            sb.append("/");
            String sb2 = sb.toString();
            if (FileUtils.saveFileText(ISConstant.ISPT_PATH + sb2, "StoreAttendance.log", str)) {
                return;
            }
            MapDakaActivity.this.showToastMsg(R.string.kaoqin_save_uuid_file);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$4$com-example-is-activities-tool-kaoqin-MapDakaActivity$5  reason: not valid java name */
        public /* synthetic */ void m249lambda$OnClick$4$comexampleisactivitiestoolkaoqinMapDakaActivity$5(List list) {
            if (list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                final SettingService permissionSetting = AndPermission.permissionSetting(MapDakaActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(MapDakaActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(MapDakaActivity.this.getString(2131821562));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$5$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        MapDakaActivity.AnonymousClass5.lambda$OnClick$2(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.MapDakaActivity$5$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        MapDakaActivity.AnonymousClass5.lambda$OnClick$3(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$2(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.execute();
            iSAlertDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$3(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            settingService.cancel();
            iSAlertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class PlaceBean {
        String placeID;
        String placeName;

        private PlaceBean() {
        }

        /* synthetic */ PlaceBean(MapDakaActivity mapDakaActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}