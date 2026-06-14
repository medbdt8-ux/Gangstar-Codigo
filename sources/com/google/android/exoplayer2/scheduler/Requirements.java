package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23579a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public Requirements[] newArray(int i10) {
            return new Requirements[i10];
        }
    }

    public Requirements(int i10) {
        this.f23579a = (i10 & 2) != 0 ? i10 | 1 : i10;
    }

    private int c(Context context) {
        if (!isNetworkRequired()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.checkNotNull(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && f(connectivityManager)) ? (isUnmeteredNetworkRequired() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f23579a & 3;
    }

    private boolean d(Context context) {
        Intent intentRegisterReceiverNotExported = Util.registerReceiverNotExported(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiverNotExported == null) {
            return false;
        }
        int intExtra = intentRegisterReceiverNotExported.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean e(Context context) {
        PowerManager powerManager = (PowerManager) Assertions.checkNotNull(context.getSystemService("power"));
        int i10 = Util.f25287a;
        return i10 >= 23 ? powerManager.isDeviceIdleMode() : i10 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean f(ConnectivityManager connectivityManager) {
        if (Util.f25287a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    private boolean g(Context context) {
        return Util.registerReceiverNotExported(context, null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public boolean checkRequirements(Context context) {
        return getNotMetRequirements(context) == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f23579a == ((Requirements) obj).f23579a;
    }

    public Requirements filterRequirements(int i10) {
        int i11 = this.f23579a;
        int i12 = i10 & i11;
        return i12 == i11 ? this : new Requirements(i12);
    }

    public int getNotMetRequirements(Context context) {
        int iC = c(context);
        if (isChargingRequired() && !d(context)) {
            iC |= 8;
        }
        if (isIdleRequired() && !e(context)) {
            iC |= 4;
        }
        return (!isStorageNotLowRequired() || g(context)) ? iC : iC | 16;
    }

    public int getRequirements() {
        return this.f23579a;
    }

    public int hashCode() {
        return this.f23579a;
    }

    public boolean isChargingRequired() {
        return (this.f23579a & 8) != 0;
    }

    public boolean isIdleRequired() {
        return (this.f23579a & 4) != 0;
    }

    public boolean isNetworkRequired() {
        return (this.f23579a & 1) != 0;
    }

    public boolean isStorageNotLowRequired() {
        return (this.f23579a & 16) != 0;
    }

    public boolean isUnmeteredNetworkRequired() {
        return (this.f23579a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23579a);
    }
}
