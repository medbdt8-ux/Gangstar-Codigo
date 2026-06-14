package io.ktor.client.engine.android;

import io.ktor.client.plugins.k0;
import io.ktor.client.plugins.sse.c0;
import io.ktor.http.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AndroidClientEngine extends io.ktor.client.engine.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f68708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f68709g;

    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f68710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HttpURLConnection f68711b;

        public a(boolean z10, HttpURLConnection httpURLConnection) {
            this.f68710a = z10;
            this.f68711b = httpURLConnection;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (String) obj2);
            return m.f77947a;
        }

        public final void invoke(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.f68710a && Intrinsics.areEqual(key, HttpHeaders.f69372a.getContentLength())) {
                return;
            }
            this.f68711b.addRequestProperty(key, value);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngine$execute$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.android.AndroidClientEngine", f = "AndroidClientEngine.kt", i = {0, 1, 1, 1, 1}, l = {38, 80, 83}, m = "execute", n = {"data", "data", "callContext", "requestTime", "outgoingContent"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidClientEngine.this.execute(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidClientEngine(@NotNull e config) {
        super("ktor-android");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f68708f = config;
        this.f68709g = s0.setOf((Object[]) new io.ktor.client.engine.e[]{k0.f68977a, c0.f69041a});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final la.x f(kotlin.coroutines.CoroutineContext r11, la.u r12, io.ktor.http.content.OutgoingContent r13, io.ktor.util.date.GMTDate r14, java.net.HttpURLConnection r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.AndroidClientEngine.f(kotlin.coroutines.CoroutineContext, la.u, io.ktor.http.content.OutgoingContent, io.ktor.util.date.GMTDate, java.net.HttpURLConnection):la.x");
    }

    private final HttpURLConnection g(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection;
        URL url = new URL(str);
        Proxy proxy = getConfig().getProxy();
        if (proxy == null || (uRLConnectionOpenConnection = url.openConnection(proxy)) == null) {
            uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNullExpressionValue(uRLConnectionOpenConnection, "openConnection(...)");
        }
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ad A[PHI: r1
      0x01ad: PHI (r1v11 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:54:0x01aa, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // io.ktor.client.engine.d, io.ktor.client.engine.HttpClientEngine
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(@org.jetbrains.annotations.NotNull la.u r18, @org.jetbrains.annotations.NotNull jc.c<? super la.x> r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.android.AndroidClientEngine.execute(la.u, jc.c):java.lang.Object");
    }

    @Override // io.ktor.client.engine.d, io.ktor.client.engine.HttpClientEngine
    @NotNull
    public Set<io.ktor.client.engine.e> getSupportedCapabilities() {
        return this.f68709g;
    }

    @Override // io.ktor.client.engine.d, io.ktor.client.engine.HttpClientEngine
    @NotNull
    public e getConfig() {
        return this.f68708f;
    }
}
