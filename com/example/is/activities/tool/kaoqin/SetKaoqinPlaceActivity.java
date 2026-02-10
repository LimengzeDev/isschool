package com.example.is.activities.tool.kaoqin;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity;
import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.SetKaoqinPlacePresenter;
import com.example.is.view.ISetKaoqinPlaceView;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseMVPActivity;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class SetKaoqinPlaceActivity extends BaseMVPActivity<ISetKaoqinPlaceView, SetKaoqinPlacePresenter> implements ISetKaoqinPlaceView, GeocodeSearch.OnGeocodeSearchListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private AMap aMap;
    private ISApplication app;
    private EditText dakaPlaceNameEdit;
    private EditText dakaPlaceScopeEdit;
    private int dakaScope;
    private GeocodeSearch geocoderSearch;
    private String kaoqinGroupID;
    private RelativeLayout layout;
    private LatLng mLatLng;
    private AMapLocationClient mLocationClient;
    private String placeInfo;
    private TextView placeInfoView;
    private ArrayList<DakaMapJsonBean.KaoqinPlaceBean> placeList;
    private String schoolID;
    private String schoolIP;
    private TextView title;
    private ImageButton titleBack;
    private String userID;
    private MapView mMapView = null;
    private MarkerOptions markerOption = new MarkerOptions();
    private ArrayList<Circle> circles = new ArrayList<>();
    private boolean isFirstLocation = true;

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onGeocodeSearched(GeocodeResult geocodeResult, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_set_kaoqin_place);
        try {
            this.mLocationClient = new AMapLocationClient(getApplicationContext());
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
        initViews(bundle);
        initData(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission-group.LOCATION") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821557), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    SetKaoqinPlaceActivity.this.finish();
                }
            });
        } else {
            initLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(SetKaoqinPlaceActivity.this).permission(Permission.Group.LOCATION).onGranted(new Action() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$1$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    SetKaoqinPlaceActivity.AnonymousClass1.this.m257lambda$OnClick$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$1$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    SetKaoqinPlaceActivity.AnonymousClass1.this.m259lambda$OnClick$3$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity$1  reason: not valid java name */
        public /* synthetic */ void m257lambda$OnClick$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(List list) {
            SetKaoqinPlaceActivity.this.initLocation();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity$1  reason: not valid java name */
        public /* synthetic */ void m259lambda$OnClick$3$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(SetKaoqinPlaceActivity.this, Permission.Group.LOCATION)) {
                final SettingService permissionSetting = AndPermission.permissionSetting(SetKaoqinPlaceActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(SetKaoqinPlaceActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(SetKaoqinPlaceActivity.this.getString(2131821557));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$1$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        SetKaoqinPlaceActivity.AnonymousClass1.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$1$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        SetKaoqinPlaceActivity.AnonymousClass1.this.m258lambda$OnClick$2$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(SetKaoqinPlaceActivity.this, 2131821557);
            SetKaoqinPlaceActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity$1  reason: not valid java name */
        public /* synthetic */ void m258lambda$OnClick$2$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.cancel();
            SetKaoqinPlaceActivity.this.finish();
        }
    }

    private void initViews(Bundle bundle) {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.title = (TextView) findViewById(2131362902);
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.mMapView = (MapView) findViewById(R.id.map);
        this.dakaPlaceScopeEdit = (EditText) findViewById(R.id.et_kaoqin_fenwei);
        this.dakaPlaceNameEdit = (EditText) findViewById(R.id.et_kaoqin_mingcheng);
        this.placeInfoView = (TextView) findViewById(R.id.text_location);
        UIUtils.setEditTextInhibitInputSpeChat(this.dakaPlaceNameEdit);
        this.placeInfoView.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.mMapView.onCreate(bundle);
        this.dakaPlaceScopeEdit.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (IsStringUtil.isEmpty(editable.toString())) {
                    SetKaoqinPlaceActivity.this.dakaScope = 0;
                    SetKaoqinPlaceActivity.this.showDakaScope();
                    return;
                }
                try {
                    SetKaoqinPlaceActivity.this.dakaScope = Integer.parseInt(editable.toString());
                    if (SetKaoqinPlaceActivity.this.dakaScope < 0) {
                        SetKaoqinPlaceActivity.this.dakaScope = 0;
                        SetKaoqinPlaceActivity.this.dakaPlaceScopeEdit.setText("");
                        return;
                    }
                    SetKaoqinPlaceActivity.this.showDakaScope();
                } catch (Exception e) {
                    SetKaoqinPlaceActivity.this.showToastMsg(R.string.toast_kaoqin_input_true_num);
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.btn_set_kaoqin_place)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetKaoqinPlaceActivity.this.m254lambda$initViews$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m254lambda$initViews$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        if (this.mLatLng == null) {
            showToastMsg(R.string.toast_kaoqin_without_place);
        } else if (this.dakaScope <= 0) {
            showToastMsg(R.string.toast_kaoqin_scope_small);
        } else {
            String obj = this.dakaPlaceNameEdit.getText().toString();
            if (IsStringUtil.isEmpty(obj)) {
                showToastMsg(R.string.toast_kaoqin_place_withoutName);
                return;
            }
            if (IsStringUtil.isEmpty(this.kaoqinGroupID)) {
                showToastMsg(R.string.toast_kaoqin_place_params_error);
            }
            if (IsStringUtil.isEmpty(this.placeInfo)) {
                showToastMsg(R.string.toast_kaoqin_place_params_error);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("ap_group", this.kaoqinGroupID);
            hashMap.put("ap_name", obj);
            hashMap.put("ap_scope", Integer.valueOf(this.dakaScope));
            hashMap.put("ap_longitude", Double.valueOf(this.mLatLng.longitude));
            hashMap.put("ap_latitude", Double.valueOf(this.mLatLng.latitude));
            hashMap.put("ap_site", this.placeInfo);
            hashMap.put("userid", this.userID);
            hashMap.put("sl_id", this.schoolID);
            ((SetKaoqinPlacePresenter) this.p).uploadKaoqinPlace(this.schoolIP + getString(R.string.method_request_set_kaoqin_place), hashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initData(Bundle bundle) {
        ISApplication iSApplication = (ISApplication) getApplication();
        this.app = iSApplication;
        LoginResultInfoBean loginInfo = iSApplication.getLoginInfo();
        this.schoolID = loginInfo.getSchoolID();
        this.userID = loginInfo.getUserID();
        this.schoolIP = loginInfo.getSchoolIp();
        String navicolor = loginInfo.getNavicolor();
        if (bundle != null) {
            this.kaoqinGroupID = bundle.getString("groupid");
        } else if (getIntent() == null) {
            showToastMsg(R.string.toast_no_data);
            finish();
            return;
        } else {
            this.kaoqinGroupID = getIntent().getStringExtra("groupid");
        }
        if (this.aMap == null) {
            this.aMap = this.mMapView.getMap();
        }
        showInLocation();
        this.aMap.moveCamera(CameraUpdateFactory.zoomTo(16.5f));
        this.aMap.setOnMapClickListener(new AMap.OnMapClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda3
            @Override // com.amap.api.maps2d.AMap.OnMapClickListener
            public final void onMapClick(LatLng latLng) {
                SetKaoqinPlaceActivity.this.m250lambda$initData$1$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(latLng);
            }
        });
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this);
            this.geocoderSearch = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
        } catch (Exception unused) {
        }
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        this.title.setText(R.string.title_set_kaoqin_place);
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetKaoqinPlaceActivity.this.m251lambda$initData$2$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(view);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", this.schoolID);
        hashMap.put("userid", this.userID);
        hashMap.put("ap_group", this.kaoqinGroupID);
        ((SetKaoqinPlacePresenter) this.p).getPlaceInfo(this.schoolIP + getString(R.string.method_get_place_info), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$1$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m250lambda$initData$1$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(LatLng latLng) {
        this.mLocationClient.stopLocation();
        this.mLatLng = latLng;
        showDakaScope();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$2$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m251lambda$initData$2$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initLocation() {
        if (!((LocationManager) getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS)) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(R.string.kaoqin_not_open_gps), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda4
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    SetKaoqinPlaceActivity.this.m252lambda$initLocation$3$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda5
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SetKaoqinPlaceActivity.this.m253lambda$initLocation$5$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(dialogInterface);
                }
            });
            createDialog.show();
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setHttpTimeOut(20000L);
        aMapLocationClientOption.setInterval(5000L);
        aMapLocationClientOption.setLocationCacheEnable(true);
        this.mLocationClient.setLocationOption(aMapLocationClientOption);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initLocation$3$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m252lambda$initLocation$3$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this, intent)) {
            startActivityForResult(intent, 0);
        } else {
            ToastUtil.showToast(this, 2131820715);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initLocation$5$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m253lambda$initLocation$5$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity(DialogInterface dialogInterface) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDakaScope() {
        if (this.mLatLng != null) {
            this.aMap.clear();
            showPlaces();
            this.markerOption.position(this.mLatLng).draggable(false);
            this.markerOption.icon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_location)));
            this.aMap.addMarker(this.markerOption);
            this.geocoderSearch.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(this.mLatLng.latitude, this.mLatLng.longitude), 100.0f, GeocodeSearch.AMAP));
        }
        if (this.mLatLng == null || this.dakaScope <= 0) {
            return;
        }
        this.aMap.addCircle(new CircleOptions().center(this.mLatLng).radius(this.dakaScope).fillColor(Color.argb(100, 18, 96, 164)).strokeColor(Color.argb(0, 0, 0, 0)));
    }

    private void showPlaces() {
        try {
            if (this.placeList == null) {
                return;
            }
            this.circles.clear();
            Iterator<DakaMapJsonBean.KaoqinPlaceBean> it = this.placeList.iterator();
            while (it.hasNext()) {
                DakaMapJsonBean.KaoqinPlaceBean next = it.next();
                this.circles.add(this.aMap.addCircle(new CircleOptions().center(new LatLng(Double.parseDouble(next.getAp_latitude()), Double.parseDouble(next.getAp_longitude()))).radius(Double.parseDouble(next.getAp_scope())).fillColor(Color.argb(100, 153, 153, 153)).strokeColor(Color.argb(0, 0, 0, 0))));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$4  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass4 implements LocationSource {
        LocationSource.OnLocationChangedListener mListener;

        AnonymousClass4() {
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
            this.mListener = onLocationChangedListener;
            if (SetKaoqinPlaceActivity.this.app != null) {
                SetKaoqinPlaceActivity.this.mLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$4$$ExternalSyntheticLambda0
                    @Override // com.amap.api.location.AMapLocationListener
                    public final void onLocationChanged(AMapLocation aMapLocation) {
                        SetKaoqinPlaceActivity.AnonymousClass4.this.m261lambda$activate$1$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$4(aMapLocation);
                    }
                });
                SetKaoqinPlaceActivity.this.mLocationClient.startLocation();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$1$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity$4  reason: not valid java name */
        public /* synthetic */ void m261lambda$activate$1$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$4(AMapLocation aMapLocation) {
            if (this.mListener == null || aMapLocation == null) {
                return;
            }
            if (aMapLocation.getErrorCode() == 0) {
                this.mListener.onLocationChanged(aMapLocation);
                SetKaoqinPlaceActivity.this.mLatLng = new LatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                SetKaoqinPlaceActivity.this.placeInfo = aMapLocation.getAddress();
                SetKaoqinPlaceActivity.this.runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$4$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SetKaoqinPlaceActivity.AnonymousClass4.this.m260lambda$activate$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$4();
                    }
                });
                SetKaoqinPlaceActivity.this.showDakaScope();
                if (SetKaoqinPlaceActivity.this.isFirstLocation) {
                    SetKaoqinPlaceActivity.this.aMap.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition(SetKaoqinPlaceActivity.this.mLatLng, 16.5f, 0.0f, 0.0f)));
                    SetKaoqinPlaceActivity.this.isFirstLocation = false;
                    return;
                }
                return;
            }
            Log.e("AmapErr", "failed ," + aMapLocation.getErrorCode() + ": " + aMapLocation.getErrorInfo());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$0$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity$4  reason: not valid java name */
        public /* synthetic */ void m260lambda$activate$0$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity$4() {
            SetKaoqinPlaceActivity.this.placeInfoView.setText(SetKaoqinPlaceActivity.this.placeInfo);
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void deactivate() {
            this.mListener = null;
            if (SetKaoqinPlaceActivity.this.app == null || SetKaoqinPlaceActivity.this.mLocationClient == null) {
                return;
            }
            SetKaoqinPlaceActivity.this.mLocationClient.stopLocation();
            SetKaoqinPlaceActivity.this.mLocationClient.onDestroy();
        }
    }

    private void showInLocation() {
        this.aMap.setLocationSource(new AnonymousClass4());
        this.aMap.setMyLocationType(6);
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.myLocationType(6);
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

    protected void onDestroy() {
        super.onDestroy();
        this.mMapView.onDestroy();
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.mLocationClient.onDestroy();
            this.mLocationClient = null;
        }
    }

    protected void onResume() {
        super.onResume();
        this.mMapView.onResume();
    }

    protected void onPause() {
        super.onPause();
        this.mMapView.onPause();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mMapView.onSaveInstanceState(bundle);
    }

    /* renamed from: createPersenter */
    public SetKaoqinPlacePresenter m256createPersenter() {
        return new SetKaoqinPlacePresenter();
    }

    @Override // com.example.is.view.ISetKaoqinPlaceView
    public void uploadDataSuccess() {
        showToastMsg(R.string.toast_set_kaoqin_place_succ);
        setResult(-1);
        finish();
    }

    @Override // com.example.is.view.ISetKaoqinPlaceView
    public void uploadDataFail(String str) {
        showToastMsg(str);
    }

    @Override // com.example.is.view.ISetKaoqinPlaceView
    public void getPlaceSucc(ArrayList<DakaMapJsonBean.KaoqinPlaceBean> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.placeList = arrayList;
        showInLocation();
        showPlaces();
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onRegeocodeSearched(RegeocodeResult regeocodeResult, int i) {
        if (1000 == i) {
            this.placeInfo = regeocodeResult.getRegeocodeAddress().getFormatAddress();
            runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.kaoqin.SetKaoqinPlaceActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    SetKaoqinPlaceActivity.this.m255lambda$onRegeocodeSearched$6$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity();
                }
            });
            return;
        }
        this.placeInfo = "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onRegeocodeSearched$6$com-example-is-activities-tool-kaoqin-SetKaoqinPlaceActivity  reason: not valid java name */
    public /* synthetic */ void m255lambda$onRegeocodeSearched$6$comexampleisactivitiestoolkaoqinSetKaoqinPlaceActivity() {
        this.placeInfoView.setText(this.placeInfo);
    }

    public static void startMyActivity(Activity activity, String str) {
        Intent intent = new Intent(activity, SetKaoqinPlaceActivity.class);
        intent.putExtra("groupid", str);
        activity.startActivityForResult(intent, 37542);
    }
}