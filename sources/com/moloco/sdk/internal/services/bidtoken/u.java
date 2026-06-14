package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.service_locator.a;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49247a = a.f49248a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f49248a = new a();

        @NotNull
        public final u a() {
            return new r(a.h.f49611a.h(), s.f49241a.a(), com.moloco.sdk.internal.services.encryption.a.f49299a.a(), com.moloco.sdk.internal.services.bidtoken.providers.l.f49179a.a());
        }
    }

    @Nullable
    Object a(@NotNull MetricsRecorder metricsRecorder, @NotNull String str, @NotNull f fVar, @NotNull jc.c<? super Result<String>> cVar);
}
