package com.example.is.activities.tool.fence;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.PersistableBundle;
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
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.help.Tip;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity;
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
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.SettingService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class HomeSchoolRoutePolygonMapActivity extends BaseMVPActivity<IHomeSchoolRouteMapView, HomeSchoolRouteMapPresenter> implements IHomeSchoolRouteMapView, GeocodeSearch.OnGeocodeSearchListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private AMap aMap;
    private ISApplication app;
    private String areaName;
    private String areaType;
    private String cityInfo;
    private String fenceId;
    private EditText fenceNameEdit;
    private GeocodeSearch geocoderSearch;
    private boolean isEdit;
    private RelativeLayout layout;
    private IconFontTextView locationView;
    private LatLng mLatLng;
    private AMapLocationClient mLocationClient;
    private String placeInfo;
    private HomeSchoolRouteDataItem placeItem;
    private String schoolID;
    private String schoolIP;
    private IconFontTextView searchView;
    private TextView title;
    private ImageButton titleBack;
    private String userID;
    private final String MARK_TITLE_PEAK = "peak";
    private final String MARK_TITLE_CENTRE = "centre";
    private MapView mMapView = null;
    private MarkerOptions markerOption = new MarkerOptions();
    private int locationNum = 0;
    private boolean haveData = false;
    private ArrayList<LatLng> mPeakList = new ArrayList<>();
    private ArrayList<LatLng> mCentreList = new ArrayList<>();
    private AMap.OnMarkerDragListener markerDragListener = new AMap.OnMarkerDragListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity.6
        @Override // com.amap.api.maps2d.AMap.OnMarkerDragListener
        public void onMarkerDragEnd(Marker marker) {
        }

        @Override // com.amap.api.maps2d.AMap.OnMarkerDragListener
        public void onMarkerDragStart(Marker marker) {
            String title = marker.getTitle();
            title.hashCode();
            if (title.equals("centre")) {
                int parseInt = Integer.parseInt(marker.getSnippet()) + 1;
                HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(parseInt, marker.getPosition());
                marker.setSnippet(String.valueOf(parseInt));
            } else if (title.equals("peak")) {
                int parseInt2 = Integer.parseInt(marker.getSnippet());
                HomeSchoolRoutePolygonMapActivity.this.mPeakList.remove(parseInt2);
                HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(parseInt2, marker.getPosition());
            }
        }

        @Override // com.amap.api.maps2d.AMap.OnMarkerDragListener
        public void onMarkerDrag(Marker marker) {
            int parseInt = Integer.parseInt(marker.getSnippet());
            HomeSchoolRoutePolygonMapActivity.this.mPeakList.remove(parseInt);
            HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(parseInt, marker.getPosition());
            HomeSchoolRoutePolygonMapActivity.this.setCentreMarker();
            HomeSchoolRoutePolygonMapActivity.this.showMapScope();
        }
    };

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onGeocodeSearched(GeocodeResult geocodeResult, int i) {
    }

    static /* synthetic */ int access$412(HomeSchoolRoutePolygonMapActivity homeSchoolRoutePolygonMapActivity, int i) {
        int i2 = homeSchoolRoutePolygonMapActivity.locationNum + i;
        homeSchoolRoutePolygonMapActivity.locationNum = i2;
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_set_route_polygon_place);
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
            PermissionDialog.showPermissionDialog(this, getString(2131821557), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    HomeSchoolRoutePolygonMapActivity.this.finish();
                }
            });
        } else {
            initLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(HomeSchoolRoutePolygonMapActivity.this).permission(Permission.Group.LOCATION).rationale(new Rationale() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda5
                public final void showRationale(Context context, List list, RequestExecutor requestExecutor) {
                    HomeSchoolRoutePolygonMapActivity.AnonymousClass1.this.m198lambda$OnClick$1$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(context, list, requestExecutor);
                }
            }).onGranted(new Action() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda3
                public final void onAction(List list) {
                    HomeSchoolRoutePolygonMapActivity.AnonymousClass1.this.m199lambda$OnClick$2$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(list);
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda4
                public final void onAction(List list) {
                    HomeSchoolRoutePolygonMapActivity.AnonymousClass1.this.m201lambda$OnClick$5$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(list);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity, android.content.Context] */
        /* renamed from: lambda$OnClick$1$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m198lambda$OnClick$1$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(Context context, List list, RequestExecutor requestExecutor) {
            ?? r2 = HomeSchoolRoutePolygonMapActivity.this;
            PermissionDialog.showPermissionDialog((Context) r2, r2.getString(2131821557), requestExecutor, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda0
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    HomeSchoolRoutePolygonMapActivity.AnonymousClass1.this.m197lambda$OnClick$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(iSAlertDialog, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$0$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m197lambda$OnClick$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            HomeSchoolRoutePolygonMapActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$2$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m199lambda$OnClick$2$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(List list) {
            HomeSchoolRoutePolygonMapActivity.this.initLocation();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$5$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m201lambda$OnClick$5$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(List list) {
            if (AndPermission.hasAlwaysDeniedPermission(HomeSchoolRoutePolygonMapActivity.this, Permission.Group.LOCATION)) {
                final SettingService permissionSetting = AndPermission.permissionSetting(HomeSchoolRoutePolygonMapActivity.this);
                ISAlertDialog iSAlertDialog = new ISAlertDialog(HomeSchoolRoutePolygonMapActivity.this, 2131886361);
                iSAlertDialog.setTitle(2131822020);
                iSAlertDialog.setMessage(HomeSchoolRoutePolygonMapActivity.this.getString(2131821557));
                iSAlertDialog.setCancelable(false);
                iSAlertDialog.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda2
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        HomeSchoolRoutePolygonMapActivity.AnonymousClass1.lambda$OnClick$3(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$1$$ExternalSyntheticLambda1
                    public final void OnClick(ISAlertDialog iSAlertDialog2, View view) {
                        HomeSchoolRoutePolygonMapActivity.AnonymousClass1.this.m200lambda$OnClick$4$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(permissionSetting, iSAlertDialog2, view);
                    }
                });
                iSAlertDialog.show();
                return;
            }
            ToastUtil.showToast(HomeSchoolRoutePolygonMapActivity.this, 2131821557);
            HomeSchoolRoutePolygonMapActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$OnClick$3(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.execute();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$OnClick$4$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$1  reason: not valid java name */
        public /* synthetic */ void m200lambda$OnClick$4$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$1(SettingService settingService, ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            settingService.cancel();
            HomeSchoolRoutePolygonMapActivity.this.finish();
        }
    }

    private void findViews() {
        this.layout = (RelativeLayout) findViewById(R.id.web_title_layout);
        this.title = (TextView) findViewById(2131362902);
        this.titleBack = (ImageButton) findViewById(2131362903);
        this.mMapView = (MapView) findViewById(R.id.map);
        this.searchView = findViewById(R.id.search_btn);
        this.locationView = findViewById(R.id.location_btn);
        this.fenceNameEdit = (EditText) findViewById(R.id.et_kaoqin_mingcheng);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViews(Bundle bundle) {
        UIUtils.setEditTextInhibitInputSpeChat(this.fenceNameEdit);
        this.mMapView.onCreate(bundle);
        ((Button) findViewById(R.id.btn_set_kaoqin_place)).setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRoutePolygonMapActivity.this.m195lambda$initViews$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(view);
            }
        });
        this.searchView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity.3
            /* JADX WARN: Type inference failed for: r2v1, types: [com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ?? r2 = HomeSchoolRoutePolygonMapActivity.this;
                InputTipsActivity.startMyActivity(r2, ((HomeSchoolRoutePolygonMapActivity) r2).cityInfo);
            }
        });
        this.locationView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeSchoolRoutePolygonMapActivity.this.mLocationClient.startLocation();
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
            this.locationView.setVisibility(0);
            this.searchView.setVisibility(0);
            return;
        }
        this.searchView.setVisibility(8);
        this.locationView.setVisibility(8);
        this.aMap.setOnMapClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initViews$0$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity  reason: not valid java name */
    public /* synthetic */ void m195lambda$initViews$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(View view) {
        if (FastDoubleClickUtil.fastDoubleClick()) {
            return;
        }
        ArrayList<LatLng> arrayList = this.mPeakList;
        if (arrayList == null || arrayList.size() <= 0) {
            showToastMsg(R.string.toast_area_place_without_latlng);
        } else if (IsStringUtil.isEmpty(this.fenceNameEdit.getText().toString())) {
            showToastMsg(R.string.toast_area_place_without_name);
        } else {
            String str = this.schoolIP + getString(R.string.method_home_school_guardian_set);
            HashMap hashMap = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator<LatLng> it = this.mPeakList.iterator();
            while (it.hasNext()) {
                LatLng next = it.next();
                arrayList2.add(new HomeSchoolRouteSetBean.LocationVOS("1", String.valueOf(next.longitude), String.valueOf(next.latitude)));
            }
            HomeSchoolRouteSetBean homeSchoolRouteSetBean = new HomeSchoolRouteSetBean(this.areaType, this.fenceNameEdit.getText().toString(), "0", this.placeInfo, this.schoolID, this.userID, arrayList2);
            if (!IsStringUtil.isEmpty(this.fenceId)) {
                homeSchoolRouteSetBean.setId(this.fenceId);
            }
            hashMap.put("param", new Gson().toJson(homeSchoolRouteSetBean));
            ((HomeSchoolRouteMapPresenter) this.p).setFenceItem(str, hashMap);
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
            this.fenceNameEdit.setHint(getString(R.string.hint_edit_polygon_name, new Object[]{this.areaName}));
        } else {
            this.title.setText(R.string.add_fence);
            this.fenceNameEdit.setHint(getString(R.string.hint_edit_polygon_name, new Object[]{""}));
        }
        this.titleBack.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeSchoolRoutePolygonMapActivity.this.m192lambda$initData$1$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(view);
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
    /* renamed from: lambda$initData$1$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity  reason: not valid java name */
    public /* synthetic */ void m192lambda$initData$1$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(View view) {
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
            this.mPeakList.clear();
            this.mPeakList.add(new LatLng(this.mLatLng.latitude + 0.0023d, this.mLatLng.longitude));
            this.mPeakList.add(new LatLng(this.mLatLng.latitude - 0.001d, this.mLatLng.longitude - 0.002d));
            this.mPeakList.add(new LatLng(this.mLatLng.latitude - 0.001d, this.mLatLng.longitude + 0.002d));
            setCentreMarker();
            this.placeInfo = tip.getName();
            showDakaScope();
            this.aMap.moveCamera(CameraUpdateFactory.changeLatLng(this.mLatLng));
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initLocation() {
        if (!((LocationManager) getSystemService("location")).isProviderEnabled(GeocodeSearch.GPS)) {
            ISAlertDialog createDialog = ISAlertDialog.createDialog(this, 2131820695, getString(R.string.kaoqin_not_open_gps), 2131821516, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$$ExternalSyntheticLambda3
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    HomeSchoolRoutePolygonMapActivity.this.m193lambda$initLocation$2$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(iSAlertDialog, view);
                }
            }, 2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$$ExternalSyntheticLambda4
                public final void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                }
            });
            createDialog.setCancelable(false);
            createDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    HomeSchoolRoutePolygonMapActivity.this.m194lambda$initLocation$4$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(dialogInterface);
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
    /* renamed from: lambda$initLocation$2$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity  reason: not valid java name */
    public /* synthetic */ void m193lambda$initLocation$2$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(ISAlertDialog iSAlertDialog, View view) {
        iSAlertDialog.dismiss();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        if (AppInfoUtil.isIntentAvaileble(this, intent)) {
            startActivityForResult(intent, 0);
        } else {
            ToastUtil.showToast(this, 2131820715);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$initLocation$4$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity  reason: not valid java name */
    public /* synthetic */ void m194lambda$initLocation$4$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity(DialogInterface dialogInterface) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDakaScope() {
        showMapScope();
        this.aMap.setOnMarkerDragListener(this.markerDragListener);
        this.aMap.setOnMarkerClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMapScope() {
        this.aMap.clear();
        if (this.mLatLng != null) {
            this.aMap.addMarker(this.markerOption);
            this.geocoderSearch.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(this.mLatLng.latitude, this.mLatLng.longitude), 100.0f, GeocodeSearch.AMAP));
        }
        PolygonOptions polygonOptions = new PolygonOptions();
        polygonOptions.addAll(this.mPeakList);
        polygonOptions.strokeWidth(0.0f).strokeColor(Color.argb(0, 1, 1, 1)).fillColor(Color.argb(100, 18, 96, 164));
        this.aMap.addPolygon(polygonOptions);
        for (int i = 0; i <= this.mPeakList.size() - 1; i++) {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.position(this.mPeakList.get(i));
            markerOptions.title("peak");
            markerOptions.snippet(String.valueOf(i));
            markerOptions.anchor(0.5f, 0.5f);
            markerOptions.draggable(true);
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_peak_dot)));
            this.aMap.addMarker(markerOptions);
        }
        for (int i2 = 0; i2 <= this.mCentreList.size() - 1; i2++) {
            MarkerOptions markerOptions2 = new MarkerOptions();
            markerOptions2.position(this.mCentreList.get(i2));
            markerOptions2.title("centre");
            markerOptions2.snippet(String.valueOf(i2));
            markerOptions2.anchor(0.5f, 0.5f);
            markerOptions2.draggable(true);
            markerOptions2.icon(BitmapDescriptorFactory.fromBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.map_centre_dot)));
            this.aMap.addMarker(markerOptions2);
        }
    }

    private void setMapData(HomeSchoolRouteDataItem homeSchoolRouteDataItem) {
        if (homeSchoolRouteDataItem == null || homeSchoolRouteDataItem.getAreaLocationVOS() == null || homeSchoolRouteDataItem.getAreaLocationVOS().size() <= 0) {
            return;
        }
        Iterator<HomeSchoolRouteDataItem.LocationVOS> it = homeSchoolRouteDataItem.getAreaLocationVOS().iterator();
        while (it.hasNext()) {
            HomeSchoolRouteDataItem.LocationVOS next = it.next();
            this.mPeakList.add(new LatLng(Double.parseDouble(String.valueOf(next.getLatitude())), Double.parseDouble(String.valueOf(next.getLongitude()))));
        }
        setCentreMarker();
        showDakaScope();
        ArrayList<LatLng> arrayList = this.mPeakList;
        if (arrayList == null || arrayList.size() <= 0 || this.aMap == null) {
            return;
        }
        this.aMap.moveCamera(CameraUpdateFactory.newLatLngBounds(getLatLngBounds(this.mPeakList), 50));
    }

    private LatLngBounds getLatLngBounds(List<LatLng> list) {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (int i = 0; i < list.size(); i++) {
            builder.include(list.get(i));
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class AnonymousClass5 implements LocationSource {
        LocationSource.OnLocationChangedListener mListener;

        AnonymousClass5() {
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
            this.mListener = onLocationChangedListener;
            if (HomeSchoolRoutePolygonMapActivity.this.app != null) {
                HomeSchoolRoutePolygonMapActivity.this.mLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.example.is.activities.tool.fence.HomeSchoolRoutePolygonMapActivity$5$$ExternalSyntheticLambda0
                    @Override // com.amap.api.location.AMapLocationListener
                    public final void onLocationChanged(AMapLocation aMapLocation) {
                        HomeSchoolRoutePolygonMapActivity.AnonymousClass5.this.m202lambda$activate$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$5(aMapLocation);
                    }
                });
                HomeSchoolRoutePolygonMapActivity.this.mLocationClient.startLocation();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$activate$0$com-example-is-activities-tool-fence-HomeSchoolRoutePolygonMapActivity$5  reason: not valid java name */
        public /* synthetic */ void m202lambda$activate$0$comexampleisactivitiestoolfenceHomeSchoolRoutePolygonMapActivity$5(AMapLocation aMapLocation) {
            if (this.mListener == null || aMapLocation == null) {
                return;
            }
            if (aMapLocation.getErrorCode() == 0) {
                if (HomeSchoolRoutePolygonMapActivity.this.locationNum > 2 || !HomeSchoolRoutePolygonMapActivity.this.haveData) {
                    this.mListener.onLocationChanged(aMapLocation);
                    HomeSchoolRoutePolygonMapActivity.this.mLatLng = new LatLng(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                    HomeSchoolRoutePolygonMapActivity.this.placeInfo = aMapLocation.getAddress();
                    HomeSchoolRoutePolygonMapActivity.this.mPeakList.clear();
                    HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(new LatLng(HomeSchoolRoutePolygonMapActivity.this.mLatLng.latitude + 0.0023d, HomeSchoolRoutePolygonMapActivity.this.mLatLng.longitude));
                    HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(new LatLng(HomeSchoolRoutePolygonMapActivity.this.mLatLng.latitude - 0.001d, HomeSchoolRoutePolygonMapActivity.this.mLatLng.longitude - 0.002d));
                    HomeSchoolRoutePolygonMapActivity.this.mPeakList.add(new LatLng(HomeSchoolRoutePolygonMapActivity.this.mLatLng.latitude - 0.001d, HomeSchoolRoutePolygonMapActivity.this.mLatLng.longitude + 0.002d));
                    HomeSchoolRoutePolygonMapActivity.this.setCentreMarker();
                    HomeSchoolRoutePolygonMapActivity.this.showDakaScope();
                    HomeSchoolRoutePolygonMapActivity.this.aMap.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition(HomeSchoolRoutePolygonMapActivity.this.mLatLng, 17.5f, 0.0f, 0.0f)));
                    return;
                }
                HomeSchoolRoutePolygonMapActivity.access$412(HomeSchoolRoutePolygonMapActivity.this, 1);
                return;
            }
            Log.e("AmapErr", "failed ," + aMapLocation.getErrorCode() + ": " + aMapLocation.getErrorInfo());
        }

        @Override // com.amap.api.maps2d.LocationSource
        public void deactivate() {
            this.mListener = null;
            if (HomeSchoolRoutePolygonMapActivity.this.app == null || HomeSchoolRoutePolygonMapActivity.this.mLocationClient == null) {
                return;
            }
            HomeSchoolRoutePolygonMapActivity.this.mLocationClient.stopLocation();
            HomeSchoolRoutePolygonMapActivity.this.mLocationClient.onDestroy();
        }
    }

    private void showInLocation() {
        this.aMap.setLocationSource(new AnonymousClass5());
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
    public HomeSchoolRouteMapPresenter m196createPersenter() {
        return new HomeSchoolRouteMapPresenter(this);
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onRegeocodeSearched(RegeocodeResult regeocodeResult, int i) {
        if (1000 == i) {
            this.placeInfo = regeocodeResult.getRegeocodeAddress().getFormatAddress();
            this.cityInfo = regeocodeResult.getRegeocodeAddress().getCity();
            return;
        }
        this.placeInfo = "";
        this.cityInfo = "";
    }

    @Override // com.example.is.view.IHomeSchoolRouteMapView
    public void getDataSucc(HomeSchoolRouteDataItem homeSchoolRouteDataItem) {
        if (homeSchoolRouteDataItem == null) {
            return;
        }
        this.placeItem = homeSchoolRouteDataItem;
        this.fenceNameEdit.setText(homeSchoolRouteDataItem.getAreaName());
        this.fenceNameEdit.setSelection(homeSchoolRouteDataItem.getAreaName().length());
        this.title.setText(homeSchoolRouteDataItem.getAreaName());
        setMapData(homeSchoolRouteDataItem);
    }

    @Override // com.example.is.view.IHomeSchoolRouteMapView
    public void setFenceSucc() {
        showToastMsg(R.string.delete_fence_set_success);
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCentreMarker() {
        LatLng latLng;
        LatLng latLng2;
        this.mCentreList.clear();
        for (int i = 0; i <= this.mPeakList.size() - 1; i++) {
            if (i == this.mPeakList.size() - 1) {
                latLng = this.mPeakList.get(i);
                latLng2 = this.mPeakList.get(0);
            } else {
                latLng = this.mPeakList.get(i);
                latLng2 = this.mPeakList.get(i + 1);
            }
            LatLng latLng3 = latLng2;
            this.mCentreList.add(new LatLng(latLng.latitude + ((latLng3.latitude - latLng.latitude) / 2.0d), latLng.longitude + ((latLng3.longitude - latLng.longitude) / 2.0d)));
        }
    }

    public static void startMyActivity(Activity activity, String str, String str2, String str3, boolean z) {
        Intent intent = new Intent(activity, HomeSchoolRoutePolygonMapActivity.class);
        intent.putExtra("fenceID", str);
        intent.putExtra("areaType", str2);
        intent.putExtra("areaName", str3);
        intent.putExtra("isEdit", z);
        activity.startActivityForResult(intent, 37542);
    }
}