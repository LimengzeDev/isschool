package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.mapcore2d.au;
import com.amap.api.mapcore2d.bb;
import com.amap.api.mapcore2d.bm;
import com.amap.api.mapcore2d.l;
import com.amap.api.mapcore2d.n;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.Projection;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlay;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.Text;
import com.amap.api.maps2d.model.TextOptions;
import com.amap.api.maps2d.model.TileOverlay;
import com.amap.api.maps2d.model.TileOverlayOptions;
import com.company.NetSDK.CtrlType;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AMapDelegateImpGLSurfaceView.java */
public class b extends View implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener, bb.b, bm.a, l.a, n.a, y {
    private static int aH = Color.rgb(222, (int) CtrlType.SDK_SHIELD_USER, (int) CtrlType.SDK_REJECT_USER);
    private static Paint aI = null;
    private static Bitmap aJ = null;
    private d A;
    private AMap.OnMyLocationChangeListener B;
    private boolean C;
    private bc D;
    private cd E;
    private bk F;
    private LocationSource G;
    private p H;
    private com.amap.api.mapcore2d.a I;
    private boolean J;
    private boolean K;
    private AMap.OnCameraChangeListener L;
    private k M;
    private AMap.CancelableCallback N;
    private av O;
    private boolean P;
    private boolean Q;
    private View R;
    private AMap.OnInfoWindowClickListener S;
    private AMap.InfoWindowAdapter T;
    private ay U;
    private AMap.OnMarkerClickListener V;
    private Drawable W;
    private ah Z;
    az a;
    private float aA;
    private float aB;
    private int aC;
    private int aD;
    private long aE;
    private int aF;
    private int aG;
    private int aK;
    private boolean aL;
    private a aM;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private AMap.OnMarkerDragListener ad;
    private AMap.OnMapTouchListener ae;
    private AMap.OnMapLongClickListener af;
    private AMap.OnMapLoadedListener ag;
    private AMap.OnMapClickListener ah;
    private boolean ai;
    private AMap.OnMapScreenShotListener aj;
    private Timer ak;
    private Thread al;
    private TimerTask am;
    private Handler an;
    private Handler ao;
    private Point ap;
    private GestureDetector aq;
    private bb.a ar;
    private ArrayList<GestureDetector.OnGestureListener> as;
    private ArrayList<bb.b> at;
    private Scroller au;
    private int av;
    private int aw;
    private Matrix ax;
    private float ay;
    private boolean az;
    public aq b;
    float[] c;
    boolean d;
    as e;
    ce f;
    public au g;
    protected al h;
    public bu i;
    public at j;
    final Handler k;
    int l;
    float m;
    private Context n;
    private boolean o;
    private boolean p;
    private Marker q;
    private ab r;
    private final int[] s;
    private boolean t;
    private int u;
    private CameraUpdate v;
    private long w;
    private AMap.CancelableCallback x;
    private ap y;
    private Location z;

    /* compiled from: AMapDelegateImpGLSurfaceView.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static abstract class a {
        public abstract void a(int i, int i2, int i3, int i4);
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(Matrix matrix) {
        return false;
    }

    @Override // com.amap.api.interfaces.IAMap
    public LatLngBounds getMapBounds() {
        return null;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public int q() {
        return 0;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZOrderOnTop(boolean z) throws RemoteException {
    }

    @Override // com.amap.api.mapcore2d.bm.a
    public void u() {
    }

    @Override // com.amap.api.interfaces.IAMap
    public Handler getMainHandler() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        try {
            CameraUpdate cameraUpdate = this.v;
            if (cameraUpdate != null) {
                animateCameraWithDurationAndCallback(cameraUpdate, this.w, this.x);
                this.v = null;
                this.w = 0L;
                this.x = null;
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleUnHandleMessage");
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public az a() {
        return this.a;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapWidth() {
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return 0;
        }
        return this.a.c.c();
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapHeight() {
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return 0;
        }
        return this.a.c.d();
    }

    @Override // com.amap.api.interfaces.IAMap
    public View getView() throws RemoteException {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationOverlay(Location location) {
        if (location == null) {
            return;
        }
        try {
            if (isMyLocationEnabled() && this.G != null) {
                if (this.D == null) {
                    this.D = new bc(this, this.n);
                }
                if (this.D != null && location.getLongitude() != 0.0d && location.getLatitude() != 0.0d) {
                    this.D.a(location);
                }
                AMap.OnMyLocationChangeListener onMyLocationChangeListener = this.B;
                if (onMyLocationChangeListener != null) {
                    onMyLocationChangeListener.onMyLocationChange(location);
                }
                this.z = new Location(location);
                return;
            }
            bc bcVar = this.D;
            if (bcVar != null) {
                bcVar.a();
            }
            this.D = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeGLOverlay(String str) throws RemoteException {
        az azVar = this.a;
        if (azVar == null) {
            return false;
        }
        try {
            return azVar.f.b(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeMarker(String str) {
        ab abVar;
        try {
            abVar = this.j.a(str);
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "removeMarker");
            abVar = null;
        }
        if (abVar != null) {
            return this.j.b(abVar);
        }
        return false;
    }

    public float a(float f) {
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return f;
        }
        if (f < this.a.c.b()) {
            f = this.a.c.b();
        }
        return f > ((float) this.a.c.a()) ? this.a.c.a() : f;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getZoomLevel() {
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return 0.0f;
        }
        try {
            return this.a.c.e();
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "getZoomLevel");
            return 0.0f;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public CameraPosition getCameraPosition() throws RemoteException {
        LatLng E = E();
        if (E == null) {
            return null;
        }
        return CameraPosition.builder().target(E).zoom(getZoomLevel()).build();
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMaxZoomLevel() {
        int i;
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            i = q.c;
        } else {
            i = this.a.c.a();
        }
        return i;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMinZoomLevel() {
        int i;
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            i = q.d;
        } else {
            i = this.a.c.b();
        }
        return i;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void moveCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        this.I.a(cameraUpdate.getCameraUpdateFactoryDelegate());
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        animateCameraWithCallback(cameraUpdate, null);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithCallback(CameraUpdate cameraUpdate, AMap.CancelableCallback cancelableCallback) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        try {
            animateCameraWithDurationAndCallback(cameraUpdate, 250L, cancelableCallback);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate, long j, AMap.CancelableCallback cancelableCallback) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        MapCameraMessage cameraUpdateFactoryDelegate = cameraUpdate.getCameraUpdateFactoryDelegate();
        if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.newLatLngBounds && !cm.a(getWidth(), getHeight())) {
            this.v = cameraUpdate;
            this.w = j;
            this.x = cancelableCallback;
            return;
        }
        aq aqVar = this.b;
        if (aqVar == null) {
            return;
        }
        if (cancelableCallback != null) {
            try {
                this.N = cancelableCallback;
            } catch (Throwable th) {
                cm.a(th, "AMapDelegateImpGLSurfaceView", "animateCameraWithDurationAndCallback");
                return;
            }
        }
        if (aqVar.f()) {
            this.b.g();
        }
        if (cancelableCallback != null) {
            this.N = cancelableCallback;
        }
        if (this.J) {
            this.K = true;
        }
        if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.scrollBy) {
            r();
            if (this.a != null && this.o) {
                this.b.a((int) cameraUpdateFactoryDelegate.xPixel, (int) cameraUpdateFactoryDelegate.yPixel, (int) j);
                postInvalidate();
            }
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.zoomIn) {
            this.b.a((int) j);
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.zoomOut) {
            this.b.b((int) j);
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.zoomTo) {
            this.b.a(cameraUpdateFactoryDelegate.zoom, (int) j);
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.zoomBy) {
            float f = cameraUpdateFactoryDelegate.amount;
            Point point = cameraUpdateFactoryDelegate.focus;
            if (point == null) {
                point = new Point(this.a.c.c() / 2, this.a.c.d() / 2);
            }
            a(f, point, true, j);
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.newCameraPosition) {
            CameraPosition cameraPosition = cameraUpdateFactoryDelegate.cameraPosition;
            this.b.c(cameraPosition.zoom);
            this.b.a(new w((int) (cameraPosition.target.latitude * 1000000.0d), (int) (cameraPosition.target.longitude * 1000000.0d)), (int) j);
        } else if (cameraUpdateFactoryDelegate.nowType == MapCameraMessage.Type.changeCenter) {
            CameraPosition cameraPosition2 = cameraUpdateFactoryDelegate.cameraPosition;
            this.b.a(new w((int) (cameraPosition2.target.latitude * 1000000.0d), (int) (cameraPosition2.target.longitude * 1000000.0d)), (int) j);
        } else {
            if (cameraUpdateFactoryDelegate.nowType != MapCameraMessage.Type.newLatLngBounds && cameraUpdateFactoryDelegate.nowType != MapCameraMessage.Type.newLatLngBoundsWithSize) {
                cameraUpdateFactoryDelegate.isChangeFinished = true;
                this.e.a((m) cameraUpdateFactoryDelegate);
                return;
            }
            r();
            a(cameraUpdateFactoryDelegate, true, j);
        }
    }

    public void a(float f, Point point, boolean z, long j) {
        if (this.b == null || this.a == null) {
            return;
        }
        float zoomLevel = getZoomLevel();
        float b = cm.b(zoomLevel + f);
        if (b - zoomLevel <= 0.0f) {
            return;
        }
        new ae();
        ae F = F();
        if (point == null || F == null) {
            return;
        }
        ae aeVar = new ae();
        a(point.x, point.y, aeVar);
        double d = F.a - aeVar.a;
        double d2 = f;
        double d3 = F.b - aeVar.b;
        F.a = aeVar.a + ((int) ((d / Math.pow(2.0d, d2)) - d));
        F.b = aeVar.b + ((int) ((d3 / Math.pow(2.0d, d2)) - d3));
        w b2 = this.a.h.b(new w(F.b, F.a, false));
        if (z) {
            this.b.a(b, point.x, point.y, (int) j);
            return;
        }
        this.b.a(b2);
        l.a().b();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void stopAnimation() throws RemoteException {
        if (this.b == null) {
            return;
        }
        if (!this.M.a()) {
            this.M.a(true);
            l.a().b();
            AMap.CancelableCallback cancelableCallback = this.N;
            if (cancelableCallback != null) {
                cancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.b.b(true);
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polyline addPolyline(PolylineOptions polylineOptions) throws RemoteException {
        try {
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolyline");
        }
        if (this.a == null) {
            return null;
        }
        ag a2 = a().f.a(polylineOptions);
        postInvalidate();
        if (a2 != null) {
            return new Polyline(a2);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Circle addCircle(CircleOptions circleOptions) throws RemoteException {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addCircle");
        }
        if (azVar == null) {
            return null;
        }
        z a2 = azVar.f.a(circleOptions);
        postInvalidate();
        if (a2 != null) {
            return new Circle(a2);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addGroundOverlay");
        }
        if (azVar == null) {
            return null;
        }
        aa a2 = azVar.f.a(groundOverlayOptions);
        postInvalidate();
        if (a2 != null) {
            return new GroundOverlay(a2);
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polygon addPolygon(PolygonOptions polygonOptions) throws RemoteException {
        az azVar;
        try {
            azVar = this.a;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolygon");
        }
        if (azVar != null && azVar.f != null) {
            af a2 = this.a.f.a(polygonOptions);
            postInvalidate();
            if (a2 != null) {
                return new Polygon(a2);
            }
            return null;
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Marker addMarker(MarkerOptions markerOptions) throws RemoteException {
        if (markerOptions == null) {
            return null;
        }
        try {
            ay ayVar = new ay(markerOptions, this.j);
            this.j.a(ayVar);
            postInvalidate();
            return new Marker(ayVar);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addMarker");
            return null;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) throws RemoteException {
        if (this.a == null) {
            return null;
        }
        bt btVar = new bt(tileOverlayOptions, this.i, this.a.h, this.a, this.n);
        this.i.a(btVar);
        postInvalidate();
        return new TileOverlay(btVar);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void clear() throws RemoteException {
        try {
            e();
            az azVar = this.a;
            if (azVar == null) {
                return;
            }
            azVar.f.a();
            this.j.c();
            this.i.b();
            bc bcVar = this.D;
            if (bcVar != null) {
                bcVar.a();
            }
            postInvalidate();
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "clear");
            Log.d("amapApi", "AMapDelegateImpGLSurfaceView clear erro" + e.getMessage());
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "clear");
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapType() throws RemoteException {
        return this.u;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapType(int i) throws RemoteException {
        if (i == 2) {
            this.u = 2;
            a(true);
            this.E.a(true);
        } else {
            this.u = 1;
            a(false);
            this.E.a(false);
        }
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isTrafficEnabled() throws RemoteException {
        return k();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setTrafficEnabled(boolean z) throws RemoteException {
        b(z);
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isMyLocationEnabled() throws RemoteException {
        return this.C;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationEnabled(boolean z) throws RemoteException {
        try {
            LocationSource locationSource = this.G;
            if (locationSource == null) {
                this.y.a(false);
            } else if (z) {
                locationSource.activate(this.A);
                this.y.a(true);
                if (this.D == null) {
                    this.D = new bc(this, this.n);
                }
            } else {
                bc bcVar = this.D;
                if (bcVar != null) {
                    bcVar.a();
                    this.D = null;
                }
                this.G.deactivate();
                this.y.a(false);
            }
            if (!z) {
                this.h.setMyLocationButtonEnabled(z);
            }
            this.C = z;
        } catch (Throwable th) {
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "setMyLocationEnabled");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationRotateAngle(float f) throws RemoteException {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(f);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) throws RemoteException {
        if (b() == null) {
            this.D = new bc(this, this.n);
        }
        if (this.D != null) {
            if (myLocationStyle.getInterval() < 1000) {
                myLocationStyle.interval(1000L);
            }
            LocationSource locationSource = this.G;
            if (locationSource != null && (locationSource instanceof c)) {
                ((c) locationSource).a(myLocationStyle.getInterval());
                ((c) this.G).a(myLocationStyle.getMyLocationType());
            }
            this.D.a(myLocationStyle);
        }
    }

    public bc b() {
        return this.D;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Location getMyLocation() throws RemoteException {
        d dVar;
        if (this.G == null || (dVar = this.A) == null) {
            return null;
        }
        return dVar.a;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLocationSource(LocationSource locationSource) throws RemoteException {
        if (this.y == null) {
            return;
        }
        LocationSource locationSource2 = this.G;
        if (locationSource2 != null && (locationSource2 instanceof c)) {
            locationSource2.deactivate();
        }
        this.G = locationSource;
        if (locationSource != null) {
            this.y.a(true);
        } else {
            this.y.a(false);
        }
    }

    public al c() throws RemoteException {
        return this.h;
    }

    @Override // com.amap.api.mapcore2d.y
    public bh d() {
        az azVar = this.a;
        if (azVar == null) {
            return null;
        }
        return azVar.b;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapClickListener(AMap.OnMapClickListener onMapClickListener) throws RemoteException {
        this.ah = onMapClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapTouchListener(AMap.OnMapTouchListener onMapTouchListener) throws RemoteException {
        this.ae = onMapTouchListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapLongClickListener(AMap.OnMapLongClickListener onMapLongClickListener) throws RemoteException {
        this.af = onMapLongClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerClickListener(AMap.OnMarkerClickListener onMarkerClickListener) throws RemoteException {
        this.V = onMarkerClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerDragListener(AMap.OnMarkerDragListener onMarkerDragListener) throws RemoteException {
        this.ad = onMarkerDragListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMaploadedListener(AMap.OnMapLoadedListener onMapLoadedListener) throws RemoteException {
        this.ag = onMapLoadedListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnInfoWindowClickListener(AMap.OnInfoWindowClickListener onInfoWindowClickListener) throws RemoteException {
        this.S = onInfoWindowClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setInfoWindowAdapter(AMap.InfoWindowAdapter infoWindowAdapter) throws RemoteException {
        this.T = infoWindowAdapter;
    }

    public void a(ab abVar) throws RemoteException {
        int i;
        int i2;
        AMap.InfoWindowAdapter infoWindowAdapter;
        if (abVar == null) {
            return;
        }
        if (abVar.getTitle() == null && abVar.getSnippet() == null) {
            return;
        }
        e();
        Marker marker = new Marker(abVar);
        AMap.InfoWindowAdapter infoWindowAdapter2 = this.T;
        if (infoWindowAdapter2 != null) {
            this.R = infoWindowAdapter2.getInfoWindow(marker);
        }
        try {
            if (this.W == null) {
                this.W = bd.a(this.n, "infowindow_bg2d.9.png");
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "showInfoWindow");
        }
        if (this.R == null && (infoWindowAdapter = this.T) != null) {
            this.R = infoWindowAdapter.getInfoContents(marker);
        }
        View view = this.R;
        if (view != null) {
            if (view.getBackground() == null) {
                this.R.setBackgroundDrawable(this.W);
            }
        } else {
            LinearLayout linearLayout = new LinearLayout(this.n);
            linearLayout.setBackgroundDrawable(this.W);
            TextView textView = new TextView(this.n);
            textView.setText(abVar.getTitle());
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            TextView textView2 = new TextView(this.n);
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView2.setText(abVar.getSnippet());
            linearLayout.setOrientation(1);
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            this.R = linearLayout;
        }
        ViewGroup.LayoutParams layoutParams = this.R.getLayoutParams();
        this.R.setDrawingCacheEnabled(true);
        this.R.setDrawingCacheQuality(0);
        s b = abVar.b();
        if (layoutParams != null) {
            int i3 = layoutParams.width;
            i2 = layoutParams.height;
            i = i3;
        } else {
            i = -2;
            i2 = -2;
        }
        au.a aVar = new au.a(i, i2, abVar.getRealPosition(), (-((int) b.a)) + (abVar.getWidth() / 2), (-((int) b.b)) + 2, 81);
        this.U = (ay) abVar;
        au auVar = this.g;
        if (auVar != null) {
            auVar.addView(this.R, aVar);
        }
    }

    public boolean b(ab abVar) {
        ay ayVar = this.U;
        if (ayVar == null || this.R == null || abVar == null) {
            return false;
        }
        return ayVar.getId().equals(abVar.getId());
    }

    public void e() {
        View view = this.R;
        if (view != null) {
            view.clearFocus();
            this.R.destroyDrawingCache();
            au auVar = this.g;
            if (auVar != null) {
                auVar.removeView(this.R);
            }
            Drawable background = this.R.getBackground();
            if (background != null) {
                background.setCallback(null);
            }
            this.R = null;
        }
        this.U = null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void redrawInfoWindow() {
        View view = this.R;
        if (view == null || this.U == null) {
            return;
        }
        au.a aVar = (au.a) view.getLayoutParams();
        if (aVar != null) {
            aVar.b = this.U.getRealPosition();
        }
        this.g.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMyLocationChangeListener(AMap.OnMyLocationChangeListener onMyLocationChangeListener) throws RemoteException {
        this.B = onMyLocationChangeListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showZoomControlsEnabled(boolean z) {
        if (z) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationButtonEnabled(boolean z) {
        if (z) {
            this.y.setVisibility(0);
        } else {
            this.y.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showCompassEnabled(boolean z) {
        if (z) {
            this.H.setVisibility(0);
        } else {
            this.H.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showScaleEnabled(boolean z) {
        if (z) {
            this.F.setVisibility(0);
            s();
            return;
        }
        this.F.a("");
        this.F.a(0);
        this.F.setVisibility(8);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void destroy() {
        try {
            Timer timer = this.ak;
            if (timer != null) {
                timer.cancel();
                this.ak = null;
            }
            TimerTask timerTask = this.am;
            if (timerTask != null) {
                timerTask.cancel();
                this.am = null;
            }
            Handler handler = this.ao;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = this.k;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            Thread thread = this.al;
            if (thread != null) {
                thread.interrupt();
                this.al = null;
            }
            LocationSource locationSource = this.G;
            if (locationSource != null) {
                locationSource.deactivate();
                this.G = null;
            }
            n.a().b(this);
            bm.a().a(this);
            l.a().b(this);
            this.f.a();
            this.F.a();
            this.E.b();
            this.y.a();
            this.H.a();
            this.a.f.b();
            this.j.f();
            Drawable drawable = this.W;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            this.g.removeAllViews();
            e();
            bu buVar = this.i;
            if (buVar != null) {
                buVar.f();
            }
            az azVar = this.a;
            if (azVar != null) {
                azVar.d.b();
                z();
            }
            this.G = null;
            this.ah = null;
            q.h = null;
            q.g = null;
            Cdo.b();
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "destroy");
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void getMapScreenShot(AMap.OnMapScreenShotListener onMapScreenShotListener) {
        this.aj = onMapScreenShotListener;
        this.aa = true;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getLogoPosition() {
        return this.E.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLogoPosition(int i) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i);
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i, i2, getMapWidth(), getMapHeight());
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZoomPosition(int i) {
        ce ceVar = this.f;
        if (ceVar != null) {
            ceVar.a(i);
            this.f.postInvalidate();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getScalePerPixel() {
        int width = getWidth();
        s sVar = new s();
        s sVar2 = new s();
        a(0, 0, sVar);
        a(width, 0, sVar2);
        return (float) (cm.a(new LatLng(sVar.b, sVar.a), new LatLng(sVar2.b, sVar2.a)) / width);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onResume() {
        az azVar = this.a;
        if (azVar != null && azVar.d != null) {
            this.a.d.c();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.e();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onPause() {
        az azVar = this.a;
        if (azVar != null && azVar.d != null) {
            this.a.d.d();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.d();
        }
    }

    private void x() {
        Method method;
        Method[] methods = View.class.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            if (method != null && method.getName().equals("setLayerType")) {
                break;
            }
            i++;
        }
        if (method != null) {
            try {
                method.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(null)), null);
            } catch (Exception e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "setLayerType");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Point f() {
        return this.E.d();
    }

    public b(Context context) {
        super(context);
        this.o = false;
        this.p = true;
        this.s = new int[]{10000000, 5000000, 2000000, 1000000, 500000, 200000, 100000, 50000, 30000, com.alipay.sdk.data.a.g, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5};
        this.t = true;
        this.u = 1;
        this.c = new float[2];
        this.d = false;
        this.e = new as(this);
        this.C = true;
        this.I = null;
        this.J = false;
        this.K = false;
        this.N = null;
        this.P = false;
        this.Q = false;
        this.W = null;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ai = false;
        this.aj = null;
        this.ak = null;
        this.al = null;
        this.am = new TimerTask() { // from class: com.amap.api.mapcore2d.b.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    b.this.k.sendEmptyMessage(19);
                } catch (Throwable th) {
                    cm.a(th, "AMapDelegateImpGLSurfaceView", "TimerTask run");
                }
            }
        };
        this.an = new Handler();
        this.ao = new Handler() { // from class: com.amap.api.mapcore2d.b.2
            String a = "onTouchHandler";

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                try {
                    if (b.this.ae != null) {
                        b.this.ae.onTouch((MotionEvent) message.obj);
                    }
                } catch (Throwable th) {
                    cm.a(th, "AMapDelegateImpGLSurfaceView", this.a);
                }
            }
        };
        this.k = new Handler() { // from class: com.amap.api.mapcore2d.b.3
            String a = "handleMessage";

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Bitmap bitmap;
                Bitmap drawingCache;
                Bitmap bitmap2;
                if (message == null || b.this.a == null || b.this.a.c == null) {
                    return;
                }
                try {
                    int i = message.what;
                    if (i == 2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Key验证失败：[");
                        if (message.obj != null) {
                            sb.append(message.obj);
                        } else {
                            sb.append(cr.b);
                        }
                        sb.append("]");
                        Log.w("amapsdk", sb.toString());
                    } else if (i == 13) {
                        if (b.this.M != null && b.this.M.g() && b.this.M.h() == 2) {
                            m a2 = m.a(new ae(b.this.M.b(), b.this.M.c()), b.this.M.d(), b.this.M.e(), b.this.M.f());
                            if (b.this.M.a()) {
                                a2.isChangeFinished = true;
                            }
                            b.this.e.a(a2);
                        }
                    } else if (i == 19) {
                        if (b.this.a == null || b.this.a.d == null) {
                            return;
                        }
                        b.this.a.d.a();
                    } else if (i == 10) {
                        if (b.this.L != null) {
                            b.this.L.onCameraChange(new CameraPosition(b.this.E(), b.this.getZoomLevel(), 0.0f, 0.0f));
                        }
                    } else if (i != 11) {
                        switch (i) {
                            case 15:
                                b.this.D();
                                return;
                            case 16:
                                try {
                                    bitmap2 = (Bitmap) message.obj;
                                } catch (Exception e) {
                                    cm.a(e, "AMapDelegateImpGLSurfaceView", this.a);
                                    bitmap = null;
                                }
                                if (bitmap2.isRecycled()) {
                                    return;
                                }
                                bitmap = Bitmap.createBitmap(bitmap2);
                                if (bitmap == null) {
                                    if (b.this.aj != null) {
                                        b.this.aj.onMapScreenShot(null);
                                    }
                                } else {
                                    Canvas canvas = new Canvas(bitmap);
                                    if (b.this.E != null) {
                                        b.this.E.draw(canvas);
                                    }
                                    if (b.this.R != null && b.this.U != null && (drawingCache = b.this.R.getDrawingCache(true)) != null) {
                                        canvas.drawBitmap(drawingCache, b.this.R.getLeft(), b.this.R.getTop(), new Paint());
                                    }
                                    if (b.this.aj != null) {
                                        b.this.aj.onMapScreenShot(bitmap);
                                    }
                                }
                                b.this.destroyDrawingCache();
                                b.this.aj = null;
                                return;
                            case 17:
                                CameraPosition C = b.this.C();
                                if (b.this.L != null) {
                                    b.this.a(true, C);
                                }
                                if (q.h == null || q.h.trim().length() == 0) {
                                    if (C.zoom < 10.0f || cl.a(C.target.latitude, C.target.longitude)) {
                                        b.this.E.setVisibility(0);
                                    } else {
                                        b.this.E.setVisibility(8);
                                    }
                                }
                                if (b.this.N != null) {
                                    b.this.J = true;
                                    b.this.N.onFinish();
                                    b.this.J = false;
                                }
                                if (!b.this.K) {
                                    b.this.N = null;
                                    return;
                                } else {
                                    b.this.K = false;
                                    return;
                                }
                            default:
                                return;
                        }
                    } else {
                        if (b.this.ag != null) {
                            b.this.ag.onMapLoaded();
                        }
                        b.this.w();
                    }
                } catch (Throwable th) {
                    cm.a(th, "AMapDelegateImpGLSurfaceView", "handle_handleMessage");
                }
            }
        };
        this.l = 0;
        this.as = new ArrayList<>();
        this.at = new ArrayList<>();
        this.av = 0;
        this.aw = 0;
        this.ax = new Matrix();
        this.ay = 1.0f;
        this.az = false;
        this.aE = 0L;
        this.aF = 0;
        this.aG = 0;
        this.aK = 0;
        this.aL = false;
        this.aM = null;
        this.m = -1.0f;
        x();
        setClickable(true);
        a(context, (AttributeSet) null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        q.b = cq.c(context);
        this.n = context;
        try {
            this.al = new g(this.n, this);
            this.Z = new bi(this);
            setBackgroundColor(Color.rgb(222, (int) CtrlType.SDK_SHIELD_USER, (int) CtrlType.SDK_REJECT_USER));
            n.a().a(this);
            l.a().a(this);
            this.I = new com.amap.api.mapcore2d.a(this);
            this.A = new d(this);
            this.M = new k(context);
            this.i = new bu(this.n, this);
            this.a = new az(this.n, this, q.j);
            this.i.a(true);
            this.O = this.a.h;
            this.b = new aq(this.a);
            this.h = new ca(this);
            this.f = new ce(this.n, this.b, this);
            this.g = new au(this.n, this);
            this.y = new ap(this.n, this.e, this);
            this.E = new cd(this.n, this);
            this.F = new bk(this.n, this);
            this.H = new p(this.n, this.e, this);
            this.j = new at(this.n, attributeSet, this);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            y();
            this.g.addView(this.i, layoutParams);
            this.g.addView(this.E, layoutParams);
            this.g.addView(this.F, layoutParams);
            this.g.addView(this.j, new au.a(layoutParams));
            this.g.addView(this.f, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            this.g.addView(this.y, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            try {
                if (!c().isMyLocationButtonEnabled()) {
                    this.y.setVisibility(8);
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "initEnviornment");
            }
            this.H.setVisibility(8);
            this.g.addView(this.H, new au.a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 51));
            this.D = new bc(this, this.n);
            this.f.setId(h.a);
            this.al.setName("AuthThread");
            this.al.start();
            if (this.ak == null) {
                Timer timer = new Timer();
                this.ak = timer;
                timer.schedule(this.am, 10000L, 1000L);
            }
            this.G = new c(this.n);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "initEnviornment");
        }
    }

    public boolean g() {
        return this.p;
    }

    public w h() {
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return null;
        }
        return this.a.c.f();
    }

    public aq i() {
        return this.b;
    }

    private void y() {
        a(this.n);
        this.g.addView(this, 0, new ViewGroup.LayoutParams(-1, -1));
    }

    public void a(boolean z) {
        if (j() == z || this.a == null) {
            return;
        }
        if (!z) {
            a().e.a(a().e.h, false);
            a().e.a(a().e.g, true);
            a().c.a(false, false);
        } else if (a().e.b(a().e.h) != null) {
            a().e.a(a().e.h, true);
            a().c.a(false, false);
        } else {
            an anVar = new an(this.O);
            anVar.q = new bv(this.a, anVar);
            anVar.j = new cb() { // from class: com.amap.api.mapcore2d.b.4
                @Override // com.amap.api.mapcore2d.cb
                public String a(int i, int i2, int i3) {
                    return ax.a().e() + "/appmaptile?z=" + i3 + "&x=" + i + "&y=" + i2 + "&lang=zh_cn&size=1&scale=1&style=6";
                }
            };
            anVar.b = a().e.h;
            anVar.e = true;
            anVar.a(true);
            anVar.f = true;
            anVar.c = q.c;
            anVar.d = q.d;
            a().e.a(anVar, this.n);
            a().e.a(a().e.h, true);
            a().c.a(false, false);
        }
    }

    public boolean j() {
        an b;
        az azVar = this.a;
        if (azVar == null || azVar.e == null || (b = a().e.b(a().e.h)) == null) {
            return false;
        }
        return b.a();
    }

    public void b(boolean z) {
        if (z == k() || this.a == null) {
            return;
        }
        String str = a().e.i;
        if (!z) {
            a().e.a(str, false);
            a().c.a(false, false);
        } else if (a().e.b(str) != null) {
            a().e.a(str, true);
            a().c.a(false, false);
        } else {
            an anVar = new an(this.O);
            anVar.q = new bv(this.a, anVar);
            anVar.g = true;
            anVar.i = 120000L;
            anVar.j = new cb() { // from class: com.amap.api.mapcore2d.b.5
                @Override // com.amap.api.mapcore2d.cb
                public String a(int i, int i2, int i3) {
                    return ax.a().c() + "/trafficengine/mapabc/traffictile?v=w2.61&zoom=" + (17 - i3) + "&x=" + i + "&y=" + i2;
                }
            };
            anVar.b = str;
            anVar.e = false;
            anVar.a(true);
            anVar.f = false;
            anVar.c = 18;
            anVar.d = 9;
            a().e.a(anVar, getContext());
            a().e.a(str, true);
            a().c.a(false, false);
        }
    }

    public boolean k() {
        if (a() == null) {
            return false;
        }
        an b = a().e.b(a().e.i);
        if (b != null) {
            return b.a();
        }
        return false;
    }

    private void z() {
        this.a.a();
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
            this.b.e();
        }
        this.b = null;
        this.a = null;
    }

    private void A() {
        if (this.P) {
            this.P = false;
        }
        if (this.ac) {
            this.ac = false;
            m a2 = m.a();
            a2.isChangeFinished = true;
            this.e.a(a2);
        }
        if (this.Q) {
            this.Q = false;
            m a3 = m.a();
            a3.isChangeFinished = true;
            this.e.a(a3);
        }
        this.ab = false;
        Marker marker = this.q;
        if (marker != null) {
            AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
            if (onMarkerDragListener != null) {
                onMarkerDragListener.onMarkerDragEnd(marker);
            }
            this.q = null;
            this.r = null;
        }
    }

    private void a(MotionEvent motionEvent) {
        if (!this.ab || this.r == null || this.q == null) {
            return;
        }
        s sVar = new s();
        a((int) motionEvent.getX(), (int) (motionEvent.getY() - 60.0f), sVar);
        LatLng latLng = new LatLng(sVar.b, sVar.a);
        ab abVar = this.r;
        if (abVar == null || !abVar.isDraggable()) {
            return;
        }
        this.r.a(latLng);
        AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
        if (onMarkerDragListener != null) {
            onMarkerDragListener.onMarkerDrag(this.q);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.au.computeScrollOffset() && this.au.isFinished()) {
            int currX = this.au.getCurrX() - this.av;
            int currY = this.au.getCurrY() - this.aw;
            this.av = this.au.getCurrX();
            this.aw = this.au.getCurrY();
            w a2 = this.a.b.a(this.a.h.n.x + currX, this.a.h.n.y + currY);
            if (this.au.isFinished()) {
                l.a().b();
                if (this.L != null) {
                    a(true, C());
                }
                this.a.c.a(false, false);
                return;
            }
            this.a.c.b(a2);
            return;
        }
        super.computeScroll();
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.o = z;
        super.setClickable(z);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (this.o) {
            return azVar.e.a(i, keyEvent) || this.b.onKey(this, i, keyEvent);
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (this.o) {
            return azVar.e.b(i, keyEvent) || this.b.onKey(this, i, keyEvent);
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (q.r && this.a != null) {
            if (this.o) {
                if (this.ae != null) {
                    this.ao.removeMessages(1);
                    Message obtainMessage = this.ao.obtainMessage();
                    obtainMessage.what = 1;
                    obtainMessage.obj = MotionEvent.obtain(motionEvent);
                    obtainMessage.sendToTarget();
                }
                if (this.a.e.a(motionEvent)) {
                    return true;
                }
                b(motionEvent);
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return true;
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.h.a(new Point(i / 2, i2 / 2));
        this.a.c.a(i, i2);
        if (this.b.a() != 0.0f && this.b.b() != 0.0f) {
            aq aqVar = this.b;
            aqVar.a(aqVar.a(), this.b.b());
            this.b.a(0.0f);
            this.b.b(0.0f);
        }
        redrawInfoWindow();
        a aVar = this.aM;
        if (aVar != null) {
            aVar.a(i, i2, i3, i4);
        }
    }

    private void a(Context context) {
        this.ap = null;
        this.aq = new GestureDetector(context, this);
        this.ar = bb.a(context, this);
        this.au = new Scroller(context);
        new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
        this.aC = displayMetrics.widthPixels;
        this.aD = displayMetrics.heightPixels;
        this.av = displayMetrics.widthPixels / 2;
        this.aw = displayMetrics.heightPixels / 2;
    }

    public bb l() {
        return this.ar;
    }

    public static int m() {
        return aH;
    }

    public static synchronized Paint n() {
        Paint paint;
        synchronized (b.class) {
            if (aI == null) {
                Paint paint2 = new Paint();
                aI = paint2;
                paint2.setColor(-7829368);
                aI.setAlpha(90);
                aI.setPathEffect(new DashPathEffect(new float[]{2.0f, 2.5f}, 1.0f));
            }
            paint = aI;
        }
        return paint;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            Paint n = n();
            canvas.drawColor(m());
            int width = getWidth();
            int height = getHeight();
            int i = width > height ? width : height;
            float left = getLeft();
            float top = getTop();
            for (int i2 = 0; i2 < i; i2 += 256) {
                float f = i2;
                canvas.drawLine(left, f, left + getWidth(), f, n);
                canvas.drawLine(f, top, f, top + getHeight(), n);
            }
            if (this.aa) {
                setDrawingCacheEnabled(true);
                buildDrawingCache();
                Bitmap drawingCache = getDrawingCache();
                Message obtainMessage = this.k.obtainMessage();
                obtainMessage.what = 16;
                obtainMessage.obj = drawingCache;
                this.k.sendMessage(obtainMessage);
                this.aa = false;
            }
            az azVar = this.a;
            if (azVar != null && azVar.c != null) {
                this.a.c.a(getWidth(), getHeight());
            }
            az azVar2 = this.a;
            if (azVar2 != null && azVar2.e != null) {
                this.a.e.a(canvas, this.ax, this.aA, this.aB);
            }
            if (!this.M.a()) {
                this.k.sendEmptyMessage(13);
            }
            if (this.ai) {
                return;
            }
            this.k.sendEmptyMessage(11);
            this.ai = true;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "onDraw");
        }
    }

    public void b(float f) {
        this.ay = f;
    }

    public float o() {
        return this.ay;
    }

    public void p() {
        this.aA = 0.0f;
        this.aB = 0.0f;
    }

    private void B() {
        Point point = this.ap;
        if (point == null) {
            return;
        }
        int i = point.x - this.aF;
        int i2 = this.ap.y - this.aG;
        this.ap.x = this.aF;
        this.ap.y = this.aG;
        this.b.d(i, i2);
    }

    private void b(int i, int i2) {
        if (this.ap == null) {
            return;
        }
        this.aF = i;
        this.aG = i2;
        B();
    }

    private boolean b(MotionEvent motionEvent) {
        boolean z = false;
        try {
            z = this.ar.a(motionEvent, getWidth(), getHeight());
            if (!z) {
                z = this.aq.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1 && this.ac) {
                l.a().b();
            }
            if (motionEvent.getAction() == 2) {
                a(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                A();
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleTouch");
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraPosition C() {
        w h = h();
        if (h == null) {
            return null;
        }
        return CameraPosition.fromLatLngZoom(new LatLng(h.b() / 1000000.0d, h.a() / 1000000.0d), getZoomLevel());
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.ac = false;
        if (!this.aL && !this.M.a()) {
            this.M.a(true);
            AMap.CancelableCallback cancelableCallback = this.N;
            if (cancelableCallback != null) {
                cancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.aL = false;
        this.aK = 0;
        Point point = this.ap;
        if (point == null) {
            this.ap = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        } else {
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent.getEventTime() - this.ar.o >= 30) {
            postInvalidate();
            this.ac = false;
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onFling");
            }
            this.N = null;
            int i = this.aC;
            int i2 = this.aD;
            this.au.fling(this.av, this.aw, (((int) (-f)) * 3) / 5, (((int) (-f2)) * 3) / 5, -i, i, -i2, i2);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        try {
            this.ac = false;
            if (this.af != null) {
                s sVar = new s();
                a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                this.af.onMapLongClick(new LatLng(sVar.b, sVar.a));
                this.P = true;
            }
            ab a2 = this.j.a(motionEvent);
            this.r = a2;
            if (a2 == null) {
                return;
            }
            this.q = new Marker(a2);
            ab abVar = this.r;
            if (abVar == null || !abVar.isDraggable()) {
                return;
            }
            this.r.a(a(this.r.getRealPosition()));
            this.j.c(this.r);
            AMap.OnMarkerDragListener onMarkerDragListener = this.ad;
            if (onMarkerDragListener != null) {
                onMarkerDragListener.onMarkerDragStart(this.q);
            }
            this.ab = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private LatLng a(LatLng latLng) {
        ae aeVar = new ae();
        b(latLng.latitude, latLng.longitude, aeVar);
        aeVar.b -= 60;
        s sVar = new s();
        a(aeVar.a, aeVar.b, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent2.getEventTime() - this.ar.o >= 30) {
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    this.ac = false;
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onScroll");
            }
            if (this.aK > 1) {
                this.ac = false;
                return true;
            }
            this.ac = true;
            b((int) motionEvent2.getX(), (int) motionEvent2.getY());
            postInvalidate();
            r();
        }
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(float f, float f2) {
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
        }
        if (this.az) {
            this.aA += f;
            this.aB += f2;
        }
        postInvalidate();
        return this.az;
    }

    public boolean c(float f) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        b(f);
        return false;
    }

    public boolean b(Matrix matrix) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        this.ax.set(matrix);
        postInvalidate();
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(float f, PointF pointF) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        az azVar = this.a;
        if (azVar != null && azVar.e != null) {
            this.a.e.c = false;
        }
        r();
        a(f, pointF, this.aA, this.aB);
        this.az = false;
        postInvalidateDelayed(8L);
        this.a.a(true);
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean b(float f, PointF pointF) {
        this.az = false;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "endScale");
        }
        l.a().b();
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb.b
    public boolean a(PointF pointF) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        try {
            if (!c().isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e2) {
            cm.a(e2, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        az azVar = this.a;
        if (azVar != null && azVar.e != null) {
            this.a.a(this.p);
            this.a.e.a(true);
            this.a.e.c = true;
        }
        this.az = true;
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return true;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onDoubleTap");
        }
        if (this.t) {
            if (this.h.isZoomInByScreenCenter()) {
                this.b.c();
            } else {
                this.b.c((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        }
        if (this.aK > 1) {
            return true;
        }
        this.aL = true;
        az azVar = this.a;
        if (azVar != null && azVar.c != null) {
            this.f.a(this.a.c.e() + 1.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        az azVar;
        LatLng realPosition;
        if (this.b == null || (azVar = this.a) == null) {
            return false;
        }
        azVar.e.b(motionEvent);
        Iterator<GestureDetector.OnGestureListener> it = this.as.iterator();
        while (it.hasNext()) {
            it.next().onSingleTapUp(motionEvent);
        }
        this.ac = false;
        if (this.P) {
            this.P = false;
            return true;
        }
        try {
            if (this.R != null) {
                if (this.j.a(new Rect(this.R.getLeft(), this.R.getTop(), this.R.getRight(), this.R.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY()) && this.S != null) {
                    ab e = this.j.e();
                    if (e.isVisible()) {
                        this.S.onInfoWindowClick(new Marker(e));
                        return true;
                    }
                    return true;
                }
            }
            if (this.j.b(motionEvent)) {
                ab e2 = this.j.e();
                if (e2 != null && e2.isVisible()) {
                    Marker marker = new Marker(e2);
                    AMap.OnMarkerClickListener onMarkerClickListener = this.V;
                    if (onMarkerClickListener != null) {
                        if (onMarkerClickListener.onMarkerClick(marker) || this.j.b() <= 0) {
                            this.j.c(e2);
                            return true;
                        } else if (this.j.e() != null && !e2.isViewMode() && (realPosition = e2.getRealPosition()) != null) {
                            this.b.a(cm.a(realPosition));
                            l.a().b();
                        }
                    }
                    a(e2);
                    this.j.c(e2);
                }
                return true;
            }
            if (this.ah != null) {
                s sVar = new s();
                a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                this.ah.onMapClick(new LatLng(sVar.b, sVar.a));
            }
            return true;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
            return true;
        }
    }

    private void a(float f, PointF pointF, float f2, float f3) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "doScale");
        }
        az azVar = this.a;
        if (azVar == null || azVar.c == null) {
            return;
        }
        this.aK = 2;
        int c = this.a.c.c() / 2;
        int d = this.a.c.d() / 2;
        float a2 = a((float) (this.a.c.e() + (Math.log(f) / Math.log(2.0d))));
        if (a2 != this.a.c.e()) {
            float[] fArr = this.c;
            fArr[0] = fArr[1];
            fArr[1] = a2;
            if (fArr[0] != fArr[1]) {
                w a3 = this.a.b.a(c, d);
                this.a.c.a(a2);
                this.a.c.a(a3);
                D();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PointF b(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double atan2 = Math.atan2(d, d2);
        double sqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double q = atan2 - ((q() * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(q) * sqrt) + i);
        pointF2.y = (float) ((sqrt * Math.sin(q)) + i2);
        return pointF2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PointF c(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double atan2 = Math.atan2(d, d2);
        double sqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double q = atan2 + ((q() * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(q) * sqrt) + i);
        pointF2.y = (float) ((sqrt * Math.sin(q)) + i2);
        return pointF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, CameraPosition cameraPosition) {
        if (this.L != null && this.M.a() && isEnabled()) {
            if (cameraPosition == null) {
                try {
                    cameraPosition = getCameraPosition();
                } catch (RemoteException e) {
                    cm.a(e, "AMapDelegateImpGLSurfaceView", "cameraChangeFinish");
                }
            }
            try {
                this.L.onCameraChangeFinish(cameraPosition);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnCameraChangeListener(AMap.OnCameraChangeListener onCameraChangeListener) throws RemoteException {
        this.L = onCameraChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r() {
        this.k.sendEmptyMessage(10);
    }

    @Override // com.amap.api.interfaces.IAMap
    public AMap.OnCameraChangeListener getOnCameraChangeListener() throws RemoteException {
        return this.L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        this.k.sendEmptyMessage(15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        int[] iArr;
        int i;
        if (this.F == null) {
            return;
        }
        if (this.m == -1.0f) {
            int width = getWidth();
            int height = getHeight();
            int i2 = this.n.getResources().getDisplayMetrics().densityDpi;
            int i3 = 50;
            if (i2 > 120) {
                if (i2 <= 160) {
                    if (Math.max(width, height) <= 480) {
                        i3 = 120;
                    }
                } else if (i2 <= 240) {
                    i3 = Math.min(width, height) >= 1000 ? 60 : 70;
                } else if (i2 > 320 && i2 > 480) {
                    i3 = 40;
                }
                this.m = i3 / 100.0f;
            }
            i3 = 100;
            this.m = i3 / 100.0f;
        }
        LatLng E = E();
        if (E == null) {
            return;
        }
        float zoomLevel = getZoomLevel();
        float f = this.m;
        double cos = (float) ((((Math.cos((E.latitude * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, zoomLevel) * 256.0d));
        String a2 = cm.a(this.s[(int) zoomLevel]);
        this.F.a((int) (iArr[i] / (cos * f)));
        this.F.a(a2);
        this.F.postInvalidate();
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2, s sVar) {
        PointF pointF = new PointF(i, i2);
        av avVar = this.O;
        w a2 = avVar.a(pointF, avVar.l, this.O.n, this.O.k, this.O.o);
        if (sVar != null) {
            double a3 = r.a(a2.b());
            double a4 = r.a(a2.a());
            sVar.b = a3;
            sVar.a = a4;
        }
    }

    private void a(int i, int i2, ae aeVar) {
        getZoomLevel();
        PointF pointF = new PointF(i, i2);
        av avVar = this.O;
        w a2 = avVar.a(pointF, avVar.l, this.O.n, this.O.k, this.O.o);
        if (aeVar != null) {
            aeVar.a = (int) a2.e();
            aeVar.b = (int) a2.f();
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, s sVar) {
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.O;
        PointF b = avVar.b(wVar, avVar.l, this.O.n, this.O.k);
        if (sVar != null) {
            sVar.a = b.x;
            sVar.b = b.y;
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, ae aeVar) {
        av avVar = this.O;
        if (avVar == null) {
            return;
        }
        w b = avVar.b(new w((int) (d * 1000000.0d), (int) (d2 * 1000000.0d)));
        aeVar.a = b.a();
        aeVar.b = b.b();
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(int i, int i2, s sVar) {
        if (sVar != null) {
            sVar.a = r.a(i);
            sVar.b = r.a(i2);
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(double d, double d2, ae aeVar) {
        if (this.O == null) {
            return;
        }
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.O;
        PointF b = avVar.b(wVar, avVar.l, this.O.n, this.O.k);
        if (aeVar != null) {
            aeVar.a = (int) b.x;
            aeVar.b = (int) b.y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LatLng E() {
        w h = h();
        if (h == null) {
            return null;
        }
        return new LatLng(r.a(h.b()), r.a(h.a()));
    }

    private ae F() {
        w h = h();
        if (h == null) {
            return null;
        }
        ae aeVar = new ae();
        aeVar.a = (int) h.e();
        aeVar.b = (int) h.f();
        return aeVar;
    }

    @Override // com.amap.api.mapcore2d.n.a
    public void t() {
        AMap.CancelableCallback cancelableCallback = this.N;
        if (cancelableCallback != null) {
            cancelableCallback.onCancel();
            this.N = null;
        }
    }

    @Override // com.amap.api.mapcore2d.l.a
    public void v() {
        this.k.sendEmptyMessage(17);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void AMapInvalidate() {
        postInvalidate();
        this.g.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public List<Marker> getMapScreenMarkers() {
        if (!cm.a(getWidth(), getHeight())) {
            return new ArrayList();
        }
        return this.j.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(MapCameraMessage mapCameraMessage, boolean z, long j) {
        int i;
        int i2;
        float f;
        if (this.b == null) {
            return;
        }
        try {
            LatLngBounds latLngBounds = mapCameraMessage.bounds;
            if (latLngBounds != null && latLngBounds.northeast != null && latLngBounds.southwest != null) {
                if (mapCameraMessage.width == 0) {
                    mapCameraMessage.width = this.a.c.c();
                }
                if (mapCameraMessage.height == 0) {
                    mapCameraMessage.height = this.a.c.d();
                }
                float f2 = (float) ((latLngBounds.northeast.latitude * 1000000.0d) - (latLngBounds.southwest.latitude * 1000000.0d));
                float f3 = (float) ((latLngBounds.northeast.longitude * 1000000.0d) - (latLngBounds.southwest.longitude * 1000000.0d));
                float f4 = f2 == 0.0f ? 1.0f : f2;
                float f5 = f3 == 0.0f ? 1.0f : f3;
                Pair<Float, Boolean> a2 = this.b.a(f4, f5, mapCameraMessage.width, mapCameraMessage.height, mapCameraMessage.paddingLeft + mapCameraMessage.paddingRight, mapCameraMessage.paddingTop + mapCameraMessage.paddingBottom);
                if (a2 != null) {
                    f = ((Float) a2.first).floatValue();
                    ((Boolean) a2.second).booleanValue();
                    ae aeVar = new ae();
                    b(latLngBounds.northeast.latitude, latLngBounds.northeast.longitude, aeVar);
                    ae aeVar2 = new ae();
                    b(latLngBounds.southwest.latitude, latLngBounds.southwest.longitude, aeVar2);
                    int abs = Math.abs(aeVar.a - aeVar2.a);
                    int abs2 = Math.abs(aeVar2.b - aeVar.b);
                    if (abs2 == 0) {
                        abs2 = 1;
                    }
                    if (abs == 0) {
                        abs = 1;
                    }
                    int a3 = (int) a(getZoomLevel(), f, abs);
                    int a4 = (int) a(getZoomLevel(), f, abs2);
                    i = (int) ((latLngBounds.southwest.latitude * 1000000.0d) + ((((mapCameraMessage.paddingTop - mapCameraMessage.paddingBottom) + a4) * f4) / (a4 * 2)));
                    i2 = (int) ((latLngBounds.southwest.longitude * 1000000.0d) + ((((mapCameraMessage.paddingRight - mapCameraMessage.paddingLeft) + a3) * f5) / (a3 * 2)));
                } else {
                    i = (int) (((latLngBounds.northeast.latitude * 1000000.0d) + (latLngBounds.southwest.latitude * 1000000.0d)) / 2.0d);
                    i2 = (int) (((latLngBounds.northeast.longitude * 1000000.0d) + (latLngBounds.southwest.longitude * 1000000.0d)) / 2.0d);
                    f = -1.0f;
                }
                w wVar = new w(i, i2);
                if (z) {
                    this.b.a(wVar, (int) j);
                } else {
                    this.b.a(wVar);
                }
                if (f != -1.0f) {
                    this.b.c(f);
                }
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "newLatLngBoundsWithSize");
        }
    }

    private static float a(float f, float f2, double d) {
        return (float) (d / Math.pow(2.0d, f - f2));
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapLanguage(String str) throws RemoteException {
        az azVar = this.a;
        if (azVar == null || azVar.e == null || j()) {
            return;
        }
        this.a.e.a(str);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache() {
        removecache(null);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache(AMap.OnCacheRemoveListener onCacheRemoveListener) {
        if (this.an != null) {
            try {
                RunnableC0048b runnableC0048b = new RunnableC0048b(this.n, onCacheRemoveListener);
                this.an.removeCallbacks(runnableC0048b);
                this.an.post(runnableC0048b);
            } catch (Throwable th) {
                Cdo.c(th, "AMapDelegateImpGLSurfaceView", "removecache");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AMapDelegateImpGLSurfaceView.java */
    /* renamed from: com.amap.api.mapcore2d.b$b  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class RunnableC0048b implements Runnable {
        private Context b;
        private AMap.OnCacheRemoveListener c;

        public RunnableC0048b(Context context, AMap.OnCacheRemoveListener onCacheRemoveListener) {
            this.b = context;
            this.c = onCacheRemoveListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                cm.a(new File(cm.b(this.b)));
                AMap.OnCacheRemoveListener onCacheRemoveListener = this.c;
                if (onCacheRemoveListener != null) {
                    onCacheRemoveListener.onRemoveCacheFinish(true);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Text addText(TextOptions textOptions) throws RemoteException {
        bp bpVar = new bp(this, textOptions, this.j);
        this.j.a(bpVar);
        postInvalidate();
        return new Text(bpVar);
    }

    @Override // com.amap.api.interfaces.IAMap
    public UiSettings getAMapUiSettings() throws RemoteException {
        return new UiSettings(this.h);
    }

    @Override // com.amap.api.interfaces.IAMap
    public Projection getAMapProjection() throws RemoteException {
        return new Projection(this.Z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationType(int i) {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(i);
        }
    }
}