package com.moloco.sdk.internal.services.init;

import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49385a = a.f49386a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f49386a = new a();

        @NotNull
        public final g a(@NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            return new h(sharedPreferences, com.moloco.sdk.internal.scheduling.b.a().getIo());
        }
    }

    @Nullable
    Object a(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull Init.SDKInitResponse sDKInitResponse, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    Object a(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super Init.SDKInitResponse> cVar);

    @VisibleForTesting(otherwise = 5)
    @Nullable
    Object a(@NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    Object b(@NotNull com.moloco.sdk.internal.services.init.a aVar, @NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super kotlin.m> cVar);
}
