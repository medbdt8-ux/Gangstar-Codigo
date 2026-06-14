package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzcm;
import com.google.android.gms.internal.consent_sdk.zzcu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ConsentDebugSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25921b;

    public static class Builder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f25923b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f25925d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f25922a = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25924c = 0;

        public Builder(@RecentlyNonNull Context context) {
            this.f25923b = context.getApplicationContext();
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f25922a.add(str);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z10 = true;
            if (!zzcu.zza(true) && !this.f25922a.contains(zzcm.zza(this.f25923b)) && !this.f25925d) {
                z10 = false;
            }
            return new ConsentDebugSettings(z10, this, null);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i10) {
            this.f25924c = i10;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z10) {
            this.f25925d = z10;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    /* synthetic */ ConsentDebugSettings(boolean z10, Builder builder, zza zzaVar) {
        this.f25920a = z10;
        this.f25921b = builder.f25924c;
    }

    public int getDebugGeography() {
        return this.f25921b;
    }

    public boolean isTestDevice() {
        return this.f25920a;
    }
}
