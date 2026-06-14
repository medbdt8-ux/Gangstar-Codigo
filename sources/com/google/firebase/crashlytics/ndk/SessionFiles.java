package com.google.firebase.crashlytics.ndk;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
final class SessionFiles {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeCore f29571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f29572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f29573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f29574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f29575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f29576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f29577g;

    static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private NativeCore f29578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f29579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private File f29580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private File f29581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private File f29582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private File f29583f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private File f29584g;

        Builder() {
        }

        Builder h(File file) {
            this.f29582e = file;
            return this;
        }

        SessionFiles i() {
            return new SessionFiles(this);
        }

        Builder j(File file) {
            this.f29583f = file;
            return this;
        }

        Builder k(File file) {
            this.f29580c = file;
            return this;
        }

        Builder l(NativeCore nativeCore) {
            this.f29578a = nativeCore;
            return this;
        }

        Builder m(File file) {
            this.f29584g = file;
            return this;
        }

        Builder n(File file) {
            this.f29581d = file;
            return this;
        }
    }

    static final class NativeCore {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f29585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CrashlyticsReport.ApplicationExitInfo f29586b;

        NativeCore(File file, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
            this.f29585a = file;
            this.f29586b = applicationExitInfo;
        }

        boolean a() {
            File file = this.f29585a;
            return (file != null && file.exists()) || this.f29586b != null;
        }
    }

    private SessionFiles(Builder builder) {
        this.f29571a = builder.f29578a;
        this.f29572b = builder.f29579b;
        this.f29573c = builder.f29580c;
        this.f29574d = builder.f29581d;
        this.f29575e = builder.f29582e;
        this.f29576f = builder.f29583f;
        this.f29577g = builder.f29584g;
    }
}
