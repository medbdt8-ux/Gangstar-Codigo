package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.ViewGroup;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;

/* JADX INFO: loaded from: classes5.dex */
public class LocationPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f19437a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f19438b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static double f19439c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static double f19440d = 0.0d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static float f19441e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f19442f = "0";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Location f19443g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Location f19444h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static double f19445i = 30.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static LocationListener f19446j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static LocationManager f19447k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f19448l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f19449m = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationPlugin.initUserLocation();
        }
    }

    class b implements LocationListener {
        b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            int unused = LocationPlugin.f19438b = 0;
            if (location != null) {
                Location locationToTrack = LocationPlugin.getLocationToTrack(location);
                double unused2 = LocationPlugin.f19439c = locationToTrack.getLatitude();
                double unused3 = LocationPlugin.f19440d = locationToTrack.getLongitude();
                float unused4 = LocationPlugin.f19441e = locationToTrack.getAccuracy();
                String unused5 = LocationPlugin.f19442f = String.valueOf(System.currentTimeMillis() - locationToTrack.getTime());
            } else {
                LocationPlugin.resetLocationValues();
            }
            JNIBridge.SetUserLocation(LocationPlugin.f19438b, LocationPlugin.f19439c, LocationPlugin.f19440d, LocationPlugin.f19441e, LocationPlugin.f19442f);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            int unused = LocationPlugin.f19438b = 1;
            LocationPlugin.resetLocationValues();
            JNIBridge.SetUserLocation(LocationPlugin.f19438b, LocationPlugin.f19439c, LocationPlugin.f19440d, LocationPlugin.f19441e, LocationPlugin.f19442f);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            int unused = LocationPlugin.f19438b = 0;
            Location lastKnownLocation = LocationPlugin.f19447k.getLastKnownLocation("network");
            if (lastKnownLocation != null) {
                Location locationToTrack = LocationPlugin.getLocationToTrack(lastKnownLocation);
                double unused2 = LocationPlugin.f19439c = locationToTrack.getLatitude();
                double unused3 = LocationPlugin.f19440d = locationToTrack.getLongitude();
                float unused4 = LocationPlugin.f19441e = locationToTrack.getAccuracy();
                String unused5 = LocationPlugin.f19442f = String.valueOf(System.currentTimeMillis() - locationToTrack.getTime());
            } else {
                LocationPlugin.resetLocationValues();
            }
            JNIBridge.SetUserLocation(LocationPlugin.f19438b, LocationPlugin.f19439c, LocationPlugin.f19440d, LocationPlugin.f19441e, LocationPlugin.f19442f);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
            if (i10 == 0 || i10 == 1) {
                int unused = LocationPlugin.f19438b = 2;
                LocationPlugin.resetLocationValues();
            } else {
                int unused2 = LocationPlugin.f19438b = 0;
            }
            JNIBridge.SetUserLocation(LocationPlugin.f19438b, LocationPlugin.f19439c, LocationPlugin.f19440d, LocationPlugin.f19441e, LocationPlugin.f19442f);
        }
    }

    public static void DisableUserLocation() {
        unregisterLocationListener();
        f19449m = false;
        resetLocationValues();
        f19438b = -1;
        JNIBridge.SetUserLocation(-1, f19439c, f19440d, f19441e, f19442f);
    }

    public static void EnableUserLocation() {
        if (!PermissionPlugin.isLocationPermissionEnabled()) {
            f19438b = 3;
            JNIBridge.SetUserLocation(3, f19439c, f19440d, f19441e, f19442f);
        } else {
            f19438b = -1;
            f19449m = true;
            f19437a.runOnUiThread(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Location getLocationToTrack(Location location) {
        try {
            if (f19443g == null) {
                f19443g = location;
            } else if (location.distanceTo(r0) / 1000.0f <= f19445i) {
                f19443g = location;
                f19444h = null;
            } else {
                if (f19444h == null || location.distanceTo(r0) / 1000.0f > f19445i) {
                    f19444h = location;
                    location = f19443g;
                } else {
                    f19443g = location;
                    f19444h = null;
                }
            }
        } catch (Exception unused) {
        }
        return location;
    }

    public static float getUserLocationAccuracy() {
        return f19441e;
    }

    public static double getUserLocationLatitude() {
        return f19439c;
    }

    public static double getUserLocationLongitude() {
        return f19440d;
    }

    public static int getUserLocationStatus() {
        if (f19438b == -1) {
            if (!PermissionPlugin.isLocationPermissionEnabled()) {
                f19438b = 3;
                resetLocationValues();
                return f19438b;
            }
            initUserLocation();
        }
        return f19438b;
    }

    public static String getUserLocationTime() {
        return f19442f;
    }

    public static String initUserLocation() {
        if (f19449m && f19438b == -1) {
            try {
                LocationManager locationManager = (LocationManager) SUtils.getApplicationContext().getSystemService("location");
                f19447k = locationManager;
                if (locationManager == null || !locationManager.getAllProviders().contains("network")) {
                    f19438b = 2;
                    resetLocationValues();
                    JNIBridge.SetUserLocation(f19438b, f19439c, f19440d, f19441e, f19442f);
                } else {
                    f19446j = new b();
                    registerLocationListener();
                    if (f19447k.isProviderEnabled("network")) {
                        f19438b = 0;
                        Location lastKnownLocation = f19447k.getLastKnownLocation("network");
                        if (lastKnownLocation != null) {
                            Location locationToTrack = getLocationToTrack(lastKnownLocation);
                            f19439c = locationToTrack.getLatitude();
                            f19440d = locationToTrack.getLongitude();
                            f19441e = locationToTrack.getAccuracy();
                            f19442f = String.valueOf(System.currentTimeMillis() - locationToTrack.getTime());
                        } else {
                            resetLocationValues();
                        }
                        JNIBridge.SetUserLocation(f19438b, f19439c, f19440d, f19441e, f19442f);
                    } else {
                        f19438b = 1;
                        resetLocationValues();
                        JNIBridge.SetUserLocation(f19438b, f19439c, f19440d, f19441e, f19442f);
                    }
                }
            } catch (Exception unused) {
                f19438b = 2;
                resetLocationValues();
                JNIBridge.SetUserLocation(f19438b, f19439c, f19440d, f19441e, f19442f);
            }
        }
        return f19439c + ", " + f19440d;
    }

    public static void registerLocationListener() {
        LocationManager locationManager;
        LocationListener locationListener;
        if (!f19449m || (locationManager = f19447k) == null || (locationListener = f19446j) == null || f19448l) {
            return;
        }
        locationManager.requestLocationUpdates("network", 300000L, 0.0f, locationListener);
        f19448l = true;
    }

    public static void resetLocationValues() {
        f19439c = 0.0d;
        f19440d = 0.0d;
        f19441e = 0.0f;
        f19442f = "0";
    }

    public static void unregisterLocationListener() {
        LocationManager locationManager;
        LocationListener locationListener;
        if (!f19449m || (locationManager = f19447k) == null || (locationListener = f19446j) == null || !f19448l) {
            return;
        }
        locationManager.removeUpdates(locationListener);
        f19448l = false;
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        f19437a = activity;
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
        f19443g = null;
        registerLocationListener();
    }

    @Override // u1.a
    public void onPreNativePause() {
        unregisterLocationListener();
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }
}
