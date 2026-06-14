package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes5.dex */
public class BuildIdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28765c;

    public BuildIdInfo(String str, String str2, String str3) {
        this.f28763a = str;
        this.f28764b = str2;
        this.f28765c = str3;
    }

    public String getArch() {
        return this.f28764b;
    }

    public String getBuildId() {
        return this.f28765c;
    }

    public String getLibraryName() {
        return this.f28763a;
    }
}
