package com.audiomob.sdk.managers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.audiomob.sdk.interfaces.managers.ILocationManager;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobLocationManager implements ILocationManager {

    @NotNull
    private AudiomobSettings audiomobSettings;

    @Nullable
    private FusedLocationProviderClient client;

    @Nullable
    private Location lastLocation;

    public AudiomobLocationManager(@NotNull AudiomobSettings audiomobSettings) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        this.audiomobSettings = audiomobSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void getCurrentLocation() {
        Task<Location> currentLocation;
        FusedLocationProviderClient fusedLocationProviderClient = this.client;
        if (fusedLocationProviderClient == null || (currentLocation = fusedLocationProviderClient.getCurrentLocation(100, new CancellationTokenSource().getToken())) == null) {
            return;
        }
        final oc.l lVar = new oc.l() { // from class: com.audiomob.sdk.managers.AudiomobLocationManager.getCurrentLocation.1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Location) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(Location location) {
                if (location != null) {
                    AudiomobLocationManager.this.lastLocation = location;
                    AudiomobLocationManager.this.audiomobSettings.setGeoLocation(AudiomobLocationManager.this.lastLocation);
                }
            }
        };
        currentLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.audiomob.sdk.managers.b
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                AudiomobLocationManager.getCurrentLocation$lambda$1(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentLocation$lambda$1(oc.l tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"MissingPermission"})
    private final void getLastKnownLocation() {
        Task<Location> lastLocation;
        FusedLocationProviderClient fusedLocationProviderClient = this.client;
        if (fusedLocationProviderClient == null || (lastLocation = fusedLocationProviderClient.getLastLocation()) == null) {
            return;
        }
        final oc.l lVar = new oc.l() { // from class: com.audiomob.sdk.managers.AudiomobLocationManager.getLastKnownLocation.1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Location) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(Location location) {
                if (location == null) {
                    AudiomobLocationManager.this.getCurrentLocation();
                } else {
                    AudiomobLocationManager.this.lastLocation = location;
                    AudiomobLocationManager.this.audiomobSettings.setGeoLocation(AudiomobLocationManager.this.lastLocation);
                }
            }
        };
        lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.audiomob.sdk.managers.a
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                AudiomobLocationManager.getLastKnownLocation$lambda$0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLastKnownLocation$lambda$0(oc.l tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.audiomob.sdk.interfaces.managers.ILocationManager
    public void getGeoLocations(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.audiomobSettings.getSendGeoLocation()) {
            this.lastLocation = null;
        } else {
            this.client = LocationServices.getFusedLocationProviderClient(context);
            getLastKnownLocation();
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.ILocationManager
    public boolean getSendGeoLocation() {
        return this.audiomobSettings.getSendGeoLocation();
    }

    @Override // com.audiomob.sdk.interfaces.managers.ILocationManager
    public void setSendGeoLocation(boolean z10) {
        this.audiomobSettings.setSendGeoLocation(z10);
        if (z10) {
            return;
        }
        this.lastLocation = null;
        this.audiomobSettings.setGeoLocation(null);
    }
}
