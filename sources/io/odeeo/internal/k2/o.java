package io.odeeo.internal.k2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import io.odeeo.sdk.OdeeoSDK;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o f72891a = new o();

    public static final class a implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LocationManager f72892a;

        public a(LocationManager locationManager) {
            this.f72892a = locationManager;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@NotNull Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            this.f72892a.removeUpdates(this);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@NotNull String provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.f72892a.removeUpdates(this);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@NotNull String provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(@NotNull String provider, int i10, @NotNull Bundle extras) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(extras, "extras");
        }
    }

    public final LocationManager a(Context context) {
        Object systemService = context.getSystemService("location");
        if (systemService != null) {
            return (LocationManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
    }

    public final boolean b(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    @Nullable
    public final Location getLastKnownNetworkLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!b(context) || !OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getPersonalInfo().canCollectPersonalInformation$odeeoSdk_release()) {
            return null;
        }
        try {
            return a(context).getLastKnownLocation("network");
        } catch (SecurityException e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "SecurityException in getLastKnownNetworkLocation");
            return null;
        }
    }

    public final boolean isAnyLocationProviderEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return a(context).isProviderEnabled("network");
        } catch (SecurityException e10) {
            io.odeeo.internal.w1.b.f76269a.d("network permission exception: " + e10);
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void prefetchNetworkLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!b(context)) {
            io.odeeo.internal.w1.b.f76269a.d("NetworkLocation is not available");
            return;
        }
        try {
            LocationManager locationManagerA = a(context);
            if (locationManagerA.isProviderEnabled("network")) {
                locationManagerA.requestLocationUpdates("network", 0L, 0.0f, new a(locationManagerA));
            }
        } catch (SecurityException e10) {
            io.odeeo.internal.w1.b.f76269a.d(e10, "SecurityException in prefetchNetworkLocation");
        } catch (Exception e11) {
            io.odeeo.internal.w1.b.f76269a.d(e11, "Exception in prefetchNetworkLocation");
        }
    }
}
