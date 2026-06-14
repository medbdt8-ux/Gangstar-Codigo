package com.moloco.sdk.internal.services.bidtoken;

import android.os.Build;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.a;
import io.ktor.client.HttpClient;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import oc.a;

/* JADX INFO: loaded from: classes8.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f49064a = kotlin.g.lazy(new a() { // from class: com.moloco.sdk.internal.services.bidtoken.d
        @Override // oc.a
        public final Object invoke() {
            return A.a();
        }
    });

    public static final z a() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenService", "Creating BidTokenService instance", null, false, 12, null);
        a.e eVar = a.e.f49592a;
        HttpClient httpClientA = com.moloco.sdk.internal.http.a.a(eVar.h().invoke(), eVar.l().invoke());
        j jVar = new j(2800L, 3, 200L);
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        String str = Build.MANUFACTURER;
        String str2 = str == null ? "" : str;
        String str3 = Build.MODEL;
        String str4 = str3 == null ? "" : str3;
        String str5 = Build.HARDWARE;
        return new z(new c(BuildConfig.SDK_VERSION_NAME, httpClientA, jVar, new g(language, RELEASE, str2, str4, str5 == null ? "" : str5)), CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(com.moloco.sdk.internal.scheduling.b.a().getIo())), a0.f49070a.a(new com.moloco.sdk.internal.bidtoken.c(), new com.moloco.sdk.internal.services.n()));
    }

    public static final z c() {
        return (z) f49064a.getValue();
    }
}
