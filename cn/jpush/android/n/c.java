package cn.jpush.android.n;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import com.amap.api.services.geocoder.GeocodeSearch;

public class c {
    private static long a;

    public static Location a(Context context, LocationManager locationManager, boolean z) {
        boolean z2 = !z || System.currentTimeMillis() - a < 30000;
        if (locationManager != null && a(context, locationManager) && z2) {
            a = System.currentTimeMillis();
            Location lastKnownLocation = locationManager.getLastKnownLocation(GeocodeSearch.GPS);
            Location lastKnownLocation2 = locationManager.getLastKnownLocation("network");
            Location lastKnownLocation3 = locationManager.getLastKnownLocation("passive");
            Logger.v("GeoLocHelper", "gpsLocation:" + lastKnownLocation);
            Logger.v("GeoLocHelper", "netLocation:" + lastKnownLocation2);
            Logger.v("GeoLocHelper", "passLocation:" + lastKnownLocation3);
            long time = lastKnownLocation == null ? 0L : lastKnownLocation.getTime();
            long time2 = lastKnownLocation2 == null ? 0L : lastKnownLocation2.getTime();
            long time3 = lastKnownLocation3 != null ? lastKnownLocation3.getTime() : 0L;
            if (time > time2) {
                if (time > time3) {
                    return lastKnownLocation;
                }
            } else if (time2 > time3) {
                return lastKnownLocation2;
            }
            return lastKnownLocation3;
        }
        return null;
    }

    public static boolean a(Context context, LocationManager locationManager) {
        if (!cn.jpush.android.ad.a.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
            Logger.w("GeoLocHelper", "Require the permissionandroid.permission.ACCESS_FINE_LOCATION");
            Logger.dd("GeoLocHelper", "No location permission!");
            return false;
        } else if (!JPushConstants.canGetLbsInBackGround(context)) {
            Logger.ww("GeoLocHelper", "can not get lbs in background");
            return false;
        } else if (!cn.jpush.android.cache.a.n(context)) {
            Logger.ww("GeoLocHelper", "lbs is disable by user");
            return false;
        } else {
            if (locationManager != null) {
                try {
                    if (!locationManager.isProviderEnabled(GeocodeSearch.GPS) && !locationManager.isProviderEnabled("network")) {
                        if (!locationManager.isProviderEnabled("passive")) {
                            return false;
                        }
                    }
                    return true;
                } catch (IllegalArgumentException unused) {
                    Logger.ww("GeoLocHelper", "The provider [gps] is illegal argument!");
                    return false;
                } catch (SecurityException unused2) {
                    Logger.ww("GeoLocHelper", "No suitable permission is present when get GPS_PROVIDER!");
                } catch (Throwable th) {
                    Logger.ww("GeoLocHelper", "Check GPS enable failed:" + th);
                    return false;
                }
            }
            return false;
        }
    }
}