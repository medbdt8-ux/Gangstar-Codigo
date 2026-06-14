package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: loaded from: classes5.dex */
public class Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SessionData f29510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FeatureFlagData f29511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f29515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f29516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f29517h;

    public static class FeatureFlagData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f29518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f29519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29520c;

        public FeatureFlagData(boolean z10, boolean z11, boolean z12) {
            this.f29518a = z10;
            this.f29519b = z11;
            this.f29520c = z12;
        }
    }

    public static class SessionData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29522b;

        public SessionData(int i10, int i11) {
            this.f29521a = i10;
            this.f29522b = i11;
        }
    }

    public Settings(long j10, SessionData sessionData, FeatureFlagData featureFlagData, int i10, int i11, double d10, double d11, int i12) {
        this.f29512c = j10;
        this.f29510a = sessionData;
        this.f29511b = featureFlagData;
        this.f29513d = i10;
        this.f29514e = i11;
        this.f29515f = d10;
        this.f29516g = d11;
        this.f29517h = i12;
    }

    public boolean isExpired(long j10) {
        return this.f29512c < j10;
    }
}
