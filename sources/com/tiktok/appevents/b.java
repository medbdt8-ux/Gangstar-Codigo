package com.tiktok.appevents;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f53677c;

    public b(String str, long j10, long j11) {
        this.f53675a = str;
        this.f53676b = j10;
        this.f53677c = j11;
    }

    public String getGoogleInstallReferrer() {
        return this.f53675a;
    }

    public long getGpReferrerClickTs() {
        return this.f53677c;
    }

    public long getGpReferrerInstallTs() {
        return this.f53676b;
    }

    public void setGoogleInstallReferrer(String str) {
        this.f53675a = str;
    }

    public void setGpReferrerClickTs(long j10) {
        this.f53677c = j10;
    }

    public void setGpReferrerInstallTs(long j10) {
        this.f53676b = j10;
    }
}
