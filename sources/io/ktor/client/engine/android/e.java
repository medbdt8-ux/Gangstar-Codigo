package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngineConfig;
import java.net.HttpURLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends HttpClientEngineConfig {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68718e = 100000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68719f = 100000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f68720g = new l() { // from class: io.ktor.client.engine.android.c
        @Override // oc.l
        public final Object invoke(Object obj) {
            return e.d((HttpsURLConnection) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l f68721h = new l() { // from class: io.ktor.client.engine.android.d
        @Override // oc.l
        public final Object invoke(Object obj) {
            return e.c((HttpURLConnection) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(HttpsURLConnection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m.f77947a;
    }

    public final int getConnectTimeout() {
        return this.f68718e;
    }

    @NotNull
    public final l getRequestConfig() {
        return this.f68721h;
    }

    public final int getSocketTimeout() {
        return this.f68719f;
    }

    @NotNull
    public final l getSslManager() {
        return this.f68720g;
    }

    public final void setConnectTimeout(int i10) {
        this.f68718e = i10;
    }

    public final void setRequestConfig(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f68721h = lVar;
    }

    public final void setSocketTimeout(int i10) {
        this.f68719f = i10;
    }

    public final void setSslManager(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f68720g = lVar;
    }
}
