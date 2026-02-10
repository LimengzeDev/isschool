package com.example.is.activities.tool.fence;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.PersistableBundle;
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
import com.amap.api.services.help.Tip;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity;
import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteSetBean;
import com.example.is.bean.login.LoginResultInfoBean;
import com.example.is.presenter.HomeSchoolRouteMapPresenter;
import com.example.is.view.IHomeSchoolRouteMapView;
import com.google.gson.Gson;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.AppInfoUtil;
import com.xckj.base.Utils.tool.FastDoubleClickUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.IconFontTextView;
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

public class HomeSchoolRouteMapActivity extends BaseMVPActivity<IHomeSchoolRouteMapView, HomeSchoolRouteMapPresenter> implements IHomeSchoolRouteMapView, GeocodeSearch.OnGeocodeSearchListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private AMap aMap;
    private ISApplication app;
    private String areaName;
    private String areaType;
    private String cityInfo;
    private String fenceId;
    private EditText fenceNameEdit;
    private int fenceScope;
    private EditText fenceScopeEdit;
    private GeocodeSearch geocoderSearch;
    private boolean isEdit;
    private RelativeLayout layout;
    private IconFontTextView locationView;
    private LatLng mLatLng;
    private AMapLocationClient mLocationClient;
    private LatLng mLocationLatLng;
    private String placeInfo;
    private TextView placeInfoView;
    private HomeSchoolRouteDataItem placeItem;
    private String schoolID;
    private String schoolIP;
    private IconFontTextView searchView;
    private TextView title;
    private ImageButton titleBack;
    private String userID;
    private MapView mMapView = null;
    private MarkerOptions markerOption = new MarkerOptions();
    private ArrayList<Circle> circles = new ArrayList<>();
    private int locationNum = 0;
    private boolean haveData = false;

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onGeocodeSearched(GeocodeResult geocodeResult, int i) {
    }

    static /* synthetic */ int access$812(HomeSchoolRouteMapActivity homeSchoolRouteMapActivity, int i) {
        int i2 = homeSchoolRouteMapActivity.locationNum + i;
        homeSchoolRouteMapActivity.locationNum = i2;
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_set_route_place);
        try {
            this.mLocationClient = new AMapLocationClient(getApplicationContext());
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
        findViews();
        initData(bundle);
        initViews(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission-group.LOCATION") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821557), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    HomeSchoolRouteMapActivity.this.finish();
                }
            });
        } else {
            initLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(HomeSchoolRouteMapActivity.this).permission(Permission.Group.LOCATION).onGranted(new Action() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$1$$ExternalSyntheticLambda2
                public final void onAction(List list) {
                    HomeSchoolRouteMapActivity.AnonymousClass1.this.m188lambda$OnClick$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$1$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    HomeSchoolRouteMapActivity.AnonymousClass1.this.m190lambda$OnClick$3$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m188lambda$OnClick$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(List list) {
            HomeSchoolRouteMapActivity.this.initLocation();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$3$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m190lambda$OnClick$3$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(HomeSchoolRouteMapActivity.this, Permission.Group.LOCATION)) {
                final SettingService permissionSetting = AndPermission.permissionSetting(HomeSchoolRouteMapActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(HomeSchoolRouteMapActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(HomeSchoolRouteMapActivity.this.getString(2131821557));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$1$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        HomeSchoolRouteMapActivity.AnonymousClass1.lambda$OnClick$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$1$$ExternalSyntheticLambda0
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        HomeSchoolRouteMapActivity.AnonymousClass1.this.m189lambda$OnClick$2$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(HomeSchoolRouteMapActivity.this, 2131821557);
            HomeSchoolRouteMapActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m189lambda$OnClick$2$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.cancel();
            HomeSchoolRouteMapActivity.this.finish();
        }
    }

    private void findViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.title = (TextView) findViewById(2131362902);
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.mMapView = (MapView) findViewById(R.id.map);
        this.fenceScopeEdit = (EditText) findViewById(R.id.et_kaoqin_fenwei);
        this.fenceNameEdit = (EditText) findViewById(R.id.et_kaoqin_mingcheng);
        this.placeInfoView = (TextView) findViewById(R.id.text_location);
        this.searchView = findViewById(R.id.search_btn);
        this.locationView = findViewById(R.id.location_btn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews(Bundle bundle) {
        Button button = (Button) findViewById(R.id.btn_set_kaoqin_place);
        UIUtils.setEditTextInhibitInputSpeChat(this.fenceNameEdit);
        this.placeInfoView.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.mMapView.onCreate(bundle);
        this.fenceScopeEdit.addTextChangedListener(new TextWatcher() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (IsStringUtil.isEmpty(editable.toString())) {
                    HomeSchoolRouteMapActivity.this.fenceScope = 0;
                    HomeSchoolRouteMapActivity.this.showDakaScope();
                    return;
                }
                try {
                    HomeSchoolRouteMapActivity.this.fenceScope = Integer.parseInt(editable.toString());
                    if (HomeSchoolRouteMapActivity.this.fenceScope < 0) {
                        HomeSchoolRouteMapActivity.this.fenceScope = 0;
                        HomeSchoolRouteMapActivity.this.fenceScopeEdit.setText("");
                        return;
                    }
                    HomeSchoolRouteMapActivity.this.showDakaScope();
                } catch (Exception e) {
                    HomeSchoolRouteMapActivity.this.showToastMsg(R.string.toast_kaoqin_input_true_num);
                    e.printStackTrace();
                }
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRouteMapActivity.this.m184lambda$initViews$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(view);
            }
        });
        this.searchView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity.4
            /* JADX WARN: Type inference failed for: r2v1, types: [com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r2 = HomeSchoolRouteMapActivity.this;
                InputTipsActivity.startMyActivity(r2, ((HomeSchoolRouteMapActivity) r2).cityInfo);
            }
        });
        this.locationView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeSchoolRouteMapActivity.this.mLocationClient.startLocation();
            }
        });
        this.aMap.moveCamera(CameraUpdateFactory.zoomTo(17.5f));
        this.aMap.getUiSettings().setMyLocationButtonEnabled(false);
        this.aMap.getUiSettings().setZoomControlsEnabled(false);
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this);
            this.geocoderSearch = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
        } catch (Exception unused) {
        }
        if (this.isEdit) {
            button.setVisibility(0);
            this.locationView.setVisibility(0);
            this.searchView.setVisibility(0);
            this.fenceScopeEdit.setEnabled(true);
            this.fenceNameEdit.setEnabled(true);
            this.aMap.setOnMapClickListener(new AMap.OnMapClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda3
                @Override // com.amap.api.maps2d.AMap.OnMapClickListener
                public final void onMapClick(LatLng latLng) {
                    HomeSchoolRouteMapActivity.this.m185lambda$initViews$1$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(latLng);
                }
            });
            return;
        }
        this.searchView.setVisibility(8);
        this.locationView.setVisibility(8);
        button.setVisibility(8);
        this.fenceScopeEdit.setEnabled(false);
        this.fenceNameEdit.setEnabled(false);
        this.aMap.setOnMapClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m184lambda$initViews$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        if (this.mLatLng == null) {
            showToastMsg(R.string.toast_kaoqin_without_place);
        } else if (this.fenceScope <= 0) {
            showToastMsg(R.string.toast_kaoqin_scope_small);
        } else if (IsStringUtil.isEmpty(this.fenceNameEdit.getText().toString())) {
            showToastMsg(R.string.toast_kaoqin_place_withoutName);
        } else {
            if (IsStringUtil.isEmpty(this.placeInfo)) {
                showToastMsg(R.string.toast_kaoqin_place_params_error);
            }
            String str = this.schoolIP + getString(R.string.method_home_school_guardian_set);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HomeSchoolRouteSetBean.LocationVOS("0", String.valueOf(this.mLatLng.longitude), String.valueOf(this.mLatLng.latitude)));
            HomeSchoolRouteSetBean homeSchoolRouteSetBean = new HomeSchoolRouteSetBean(this.areaType, this.fenceNameEdit.getText().toString(), this.fenceScopeEdit.getText().toString(), this.placeInfo, this.schoolID, this.userID, arrayList);
            if (!IsStringUtil.isEmpty(this.fenceId)) {
                homeSchoolRouteSetBean.setId(this.fenceId);
            }
            hashMap.put("param", new Gson().toJson(homeSchoolRouteSetBean));
            ((HomeSchoolRouteMapPresenter) this.p).setFenceItem(str, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$1$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m185lambda$initViews$1$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(LatLng latLng) {
        this.mLocationClient.stopLocation();
        this.mLatLng = latLng;
        this.geocoderSearch.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(this.mLatLng.latitude, this.mLatLng.longitude), 100.0f, GeocodeSearch.AMAP));
        showDakaScope();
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
            this.fenceId = bundle.getString("fenceID");
            this.areaType = bundle.getString("areaType");
            this.areaName = bundle.getString("areaName");
            this.isEdit = bundle.getBoolean("isEdit");
        } else if (getIntent() == null) {
            showToastMsg(R.string.toast_no_data);
            finish();
            return;
        } else {
            this.fenceId = getIntent().getStringExtra("fenceID");
            this.areaType = getIntent().getStringExtra("areaType");
            this.areaName = getIntent().getStringExtra("areaName");
            this.isEdit = getIntent().getBooleanExtra("isEdit", true);
        }
        if (this.aMap == null) {
            this.aMap = this.mMapView.getMap();
        }
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
        if (!IsStringUtil.isEmpty(this.areaName)) {
            this.title.setText(getString(R.string.button_add) + this.areaName);
        } else {
            this.title.setText(R.string.add_fence);
        }
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRouteMapActivity.this.m181lambda$initData$2$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(view);
            }
        });
        if (!IsStringUtil.isEmpty(this.fenceId)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.userID);
            hashMap.put("slId", this.schoolID);
            hashMap.put("areaType", this.areaType);
            hashMap.put("id", this.fenceId);
            hashMap.put("pageNo", 1);
            ((HomeSchoolRouteMapPresenter) this.p).requestFenceData(this.schoolIP + getString(R.string.method_home_school_guardian_data), hashMap);
            this.haveData = true;
        }
        if (this.isEdit) {
            showInLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initData$2$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m181lambda$initData$2$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(View view) {
        finish();
    }

    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.putString("fenceID", this.fenceId);
        bundle.putString("areaType", this.areaType);
        bundle.putString("areaName", this.areaName);
        bundle.putBoolean("isEdit", this.isEdit);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 32860) {
            Tip tip = (Tip) intent.getParcelableExtra("tip");
            this.mLocationClient.stopLocation();
            this.mLatLng = new LatLng(tip.getPoint().getLatitude(), tip.getPoint().getLongitude());
            this.placeInfo = tip.getName();
            this.placeInfoView.setText(tip.getName());
            showDakaScope();
            this.aMap.moveCamera(CameraUpdateFactory.changeLatLng(this.mLatLng));
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initLocation() {
        if (!((LocationManager) getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS)) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(R.string.kaoqin_not_open_gps), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda4
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    HomeSchoolRouteMapActivity.this.m182lambda$initLocation$3$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda5
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    HomeSchoolRouteMapActivity.this.m183lambda$initLocation$5$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(dialogInterface);
                }
            });
            createDialog.show();
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setOnceLocation(true);
        aMapLocationClientOption.setHttpTimeOut(20000L);
        aMapLocationClientOption.setInterval(5000L);
        aMapLocationClientOption.setLocationCacheEnable(true);
        this.mLocationClient.setLocationOption(aMapLocationClientOption);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: lambda$initLocation$3$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m182lambda$initLocation$3$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this, intent)) {
            startActivityForResult(intent, 0);
        } else {
            ToastUtil.showToast(this, 2131820715);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initLocation$5$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m183lambda$initLocation$5$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity(DialogInterface dialogInterface) {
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
        if (this.mLatLng == null || this.fenceScope <= 0) {
            return;
        }
        this.aMap.addCircle(new CircleOptions().center(this.mLatLng).radius(this.fenceScope).fillColor(Color.argb(100, 18, 96, 164)).strokeColor(Color.argb(0, 0, 0, 0)));
    }

    private void showPlaces() {
        try {
            HomeSchoolRouteDataItem homeSchoolRouteDataItem = this.placeItem;
            if (homeSchoolRouteDataItem != null && homeSchoolRouteDataItem.getAreaLocationVOS() != null) {
                this.aMap.clear();
                this.circles.clear();
                Iterator<HomeSchoolRouteDataItem.LocationVOS> it = this.placeItem.getAreaLocationVOS().iterator();
                while (it.hasNext()) {
                    HomeSchoolRouteDataItem.LocationVOS next = it.next();
                    this.circles.add(this.aMap.addCircle(new CircleOptions().center(new LatLng(Double.parseDouble(next.getLatitude()), Double.parseDouble(next.getLongitude()))).radius(Double.parseDouble(this.placeItem.getAreaScope())).fillColor(Color.argb(100, 153, 153, 153)).strokeColor(Color.argb(0, 0, 0, 0))));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setMapData(HomeSchoolRouteDataItem homeSchoolRouteDataItem) {
        if (homeSchoolRouteDataItem == null || homeSchoolRouteDataItem.getAreaLocationVOS() == null || homeSchoolRouteDataItem.getAreaLocationVOS().size() <= 0) {
            return;
        }
        LatLng latLng = new LatLng(Double.parseDouble(String.valueOf(homeSchoolRouteDataItem.getAreaLocationVOS().get(0).getLatitude())), Double.parseDouble(String.valueOf(homeSchoolRouteDataItem.getAreaLocationVOS().get(0).getLongitude())));
        this.mLatLng = latLng;
        this.markerOption.position(latLng).draggable(false);
        this.markerOption.icon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_location)));
        this.aMap.addMarker(this.markerOption);
        this.geocoderSearch.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(latLng.latitude, latLng.longitude), 100.0f, GeocodeSearch.AMAP));
        this.aMap.moveCamera(CameraUpdateFactory.changeLatLng(latLng));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$6  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass6 implements LocationSource {
        LocationSource.OnLocationChangedListener mListener;

        AnonymousClass6() {
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
            this.mListener = onLocationChangedListener;
            if (HomeSchoolRouteMapActivity.this.app != null) {
                HomeSchoolRouteMapActivity.this.mLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$6$$ExternalSyntheticLambda0
                    @Override // com.amap.api.location.AMapLocationListener
                    public final void onLocationChanged(AMapLocation aMapLocation) {
                        HomeSchoolRouteMapActivity.AnonymousClass6.this.m191lambda$activate$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$6(aMapLocation);
                    }
                });
                HomeSchoolRouteMapActivity.this.mLocationClient.startLocation();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$0$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity$6  reason: not valid java name */
        public /* synthetic */ void m191lambda$activate$0$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity$6(AMapLocation aMapLocation) {
            if (this.mListener == null || aMapLocation == null) {
                return;
            }
            if (aMapLocation.getErrorCode() == 0) {
                HomeSchoolRouteMapActivity.this.mLocationLatLng = new LatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                if (HomeSchoolRouteMapActivity.this.locationNum > 2 || !HomeSchoolRouteMapActivity.this.haveData) {
                    this.mListener.onLocationChanged(aMapLocation);
                    HomeSchoolRouteMapActivity.this.mLatLng = new LatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                    HomeSchoolRouteMapActivity.this.placeInfo = aMapLocation.getAddress();
                    HomeSchoolRouteMapActivity.this.showDakaScope();
                    HomeSchoolRouteMapActivity.this.aMap.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition(HomeSchoolRouteMapActivity.this.mLatLng, 16.5f, 0.0f, 0.0f)));
                    return;
                }
                HomeSchoolRouteMapActivity.access$812(HomeSchoolRouteMapActivity.this, 1);
                return;
            }
            Log.e("AmapErr", "failed ," + aMapLocation.getErrorCode() + ": " + aMapLocation.getErrorInfo());
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void deactivate() {
            this.mListener = null;
            if (HomeSchoolRouteMapActivity.this.app == null || HomeSchoolRouteMapActivity.this.mLocationClient == null) {
                return;
            }
            HomeSchoolRouteMapActivity.this.mLocationClient.stopLocation();
            HomeSchoolRouteMapActivity.this.mLocationClient.onDestroy();
        }
    }

    private void showInLocation() {
        this.aMap.setLocationSource(new AnonymousClass6());
        this.aMap.setMyLocationType(0);
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.myLocationType(0);
        myLocationStyle.showMyLocation(true);
        myLocationStyle.strokeColor(0);
        myLocationStyle.radiusFillColor(0);
        myLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_location)));
        this.aMap.setMyLocationStyle(myLocationStyle);
        this.aMap.setMyLocationEnabled(true);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: createPersenter */
    public HomeSchoolRouteMapPresenter m187createPersenter() {
        return new HomeSchoolRouteMapPresenter(this);
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onRegeocodeSearched(RegeocodeResult regeocodeResult, int i) {
        if (1000 == i) {
            this.placeInfo = regeocodeResult.getRegeocodeAddress().getFormatAddress();
            this.cityInfo = regeocodeResult.getRegeocodeAddress().getCity();
            runOnUiThread(new Runnable() { // from class: com.example.is.activities.tool.fence.HomeSchoolRouteMapActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    HomeSchoolRouteMapActivity.this.m186lambda$onRegeocodeSearched$6$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity();
                }
            });
            return;
        }
        this.placeInfo = "";
        this.cityInfo = "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$onRegeocodeSearched$6$com-example-is-activities-tool-fence-HomeSchoolRouteMapActivity  reason: not valid java name */
    public /* synthetic */ void m186lambda$onRegeocodeSearched$6$comexampleisactivitiestoolfenceHomeSchoolRouteMapActivity() {
        this.placeInfoView.setText(this.placeInfo);
    }

    @Override // com.example.is.view.IHomeSchoolRouteMapView
    public void getDataSucc(HomeSchoolRouteDataItem homeSchoolRouteDataItem) {
        if (homeSchoolRouteDataItem == null) {
            return;
        }
        this.placeItem = homeSchoolRouteDataItem;
        this.fenceNameEdit.setText(homeSchoolRouteDataItem.getAreaName());
        this.fenceScopeEdit.setText(homeSchoolRouteDataItem.getAreaScope());
        this.title.setText(homeSchoolRouteDataItem.getAreaName());
        showPlaces();
        setMapData(homeSchoolRouteDataItem);
    }

    @Override // com.example.is.view.IHomeSchoolRouteMapView
    public void setFenceSucc() {
        showToastMsg(R.string.delete_fence_set_success);
        setResult(-1);
        finish();
    }

    public static void startMyActivity(Activity activity, String str, String str2, String str3, boolean z) {
        Intent intent = new Intent(activity, HomeSchoolRouteMapActivity.class);
        intent.putExtra("fenceID", str);
        intent.putExtra("areaType", str2);
        intent.putExtra("areaName", str3);
        intent.putExtra("isEdit", z);
        activity.startActivityForResult(intent, 37542);
    }
}