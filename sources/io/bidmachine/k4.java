package io.bidmachine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f57113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f57114d;

    public k4(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        this.f57111a = str;
        this.f57112b = str2;
        this.f57113c = str3;
        this.f57114d = str4;
    }

    @NonNull
    public String getAdapterVersion() {
        return this.f57112b;
    }

    @NonNull
    public String getClasspath() {
        return this.f57113c;
    }

    @NonNull
    public String getName() {
        return this.f57111a;
    }

    @NonNull
    public String getSdkVersion() {
        return this.f57114d;
    }
}
