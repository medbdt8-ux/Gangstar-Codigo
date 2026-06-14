package com.gameloft.olplatform;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
class a implements LocationListener {
    a() {
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        LocationDetector.OnLocationChanged(location);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        LocationDetector.OnProviderDisabled(str);
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        LocationDetector.OnProviderEnabled(str);
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i10, Bundle bundle) {
        LocationDetector.OnStatusChanged(str, i10, bundle);
    }
}
