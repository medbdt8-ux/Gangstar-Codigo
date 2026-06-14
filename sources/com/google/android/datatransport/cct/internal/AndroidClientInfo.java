package com.google.android.datatransport.cct.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.b;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class AndroidClientInfo {

    public static abstract class a {
        @NonNull
        public abstract AndroidClientInfo build();

        @NonNull
        public abstract a setApplicationBuild(@Nullable String str);

        @NonNull
        public abstract a setCountry(@Nullable String str);

        @NonNull
        public abstract a setDevice(@Nullable String str);

        @NonNull
        public abstract a setFingerprint(@Nullable String str);

        @NonNull
        public abstract a setHardware(@Nullable String str);

        @NonNull
        public abstract a setLocale(@Nullable String str);

        @NonNull
        public abstract a setManufacturer(@Nullable String str);

        @NonNull
        public abstract a setMccMnc(@Nullable String str);

        @NonNull
        public abstract a setModel(@Nullable String str);

        @NonNull
        public abstract a setOsBuild(@Nullable String str);

        @NonNull
        public abstract a setProduct(@Nullable String str);

        @NonNull
        public abstract a setSdkVersion(@Nullable Integer num);
    }

    @NonNull
    public static a builder() {
        return new b.C0293b();
    }

    @Nullable
    public abstract String getApplicationBuild();

    @Nullable
    public abstract String getCountry();

    @Nullable
    public abstract String getDevice();

    @Nullable
    public abstract String getFingerprint();

    @Nullable
    public abstract String getHardware();

    @Nullable
    public abstract String getLocale();

    @Nullable
    public abstract String getManufacturer();

    @Nullable
    public abstract String getMccMnc();

    @Nullable
    public abstract String getModel();

    @Nullable
    public abstract String getOsBuild();

    @Nullable
    public abstract String getProduct();

    @Nullable
    public abstract Integer getSdkVersion();
}
