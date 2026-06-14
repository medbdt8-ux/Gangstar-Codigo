package com.moloco.sdk.internal.ilrd;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.Init;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.service_locator.a;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f48137c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48138d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f48140b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    public h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f48139a = context;
    }

    @Nullable
    public final e a() {
        return this.f48140b;
    }

    @NotNull
    public final Object b(@NotNull Init.SDKInitResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f48140b != null) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(m.f77947a);
        }
        Init.SDKInitResponse.ILRDConfig iLRDConfigA = a(response);
        if (iLRDConfigA == null) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("No ILRD configuration found")));
        }
        List<Init.SDKInitResponse.SupportedNetworks> supportedNetworksList = iLRDConfigA.getSupportedNetworksList();
        if (!iLRDConfigA.getEnabled()) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Publisher has not opted into ILRD collection")));
        }
        if (supportedNetworksList.isEmpty()) {
            Result.a aVar4 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("No ILRD supported networks available")));
        }
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        IlrdEventsRepository ilrdEventsRepositoryA = a(sVarCoroutineScope, iLRDConfigA, response);
        Intrinsics.checkNotNull(supportedNetworksList);
        a(sVarCoroutineScope, ilrdEventsRepositoryA, supportedNetworksList);
        Result.a aVar5 = Result.f77513a;
        return Result.m8231constructorimpl(m.f77947a);
    }

    public final Init.SDKInitResponse.ILRDConfig a(Init.SDKInitResponse sDKInitResponse) {
        if (sDKInitResponse.hasIlrdConfig()) {
            return sDKInitResponse.getIlrdConfig();
        }
        return null;
    }

    public final IlrdEventsRepository a(s sVar, Init.SDKInitResponse.ILRDConfig iLRDConfig, Init.SDKInitResponse sDKInitResponse) {
        String rawImpUrl = iLRDConfig.getRawImpUrl();
        Intrinsics.checkNotNullExpressionValue(rawImpUrl, "getRawImpUrl(...)");
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVarC = a.i.f49618a.c();
        Duration.Companion companion = Duration.f78311b;
        int sessionExp = iLRDConfig.getSessionExp();
        DurationUnit durationUnit = DurationUnit.f78321e;
        long duration = DurationKt.toDuration(sessionExp, durationUnit);
        int maxBatchSize = iLRDConfig.getMaxBatchSize();
        long duration2 = DurationKt.toDuration(iLRDConfig.getUploadInterval(), durationUnit);
        long duration3 = DurationKt.toDuration(iLRDConfig.getMaxSessionLen(), durationUnit);
        a.h hVar = a.h.f49611a;
        com.moloco.sdk.internal.services.l lVarH = hVar.h();
        Lifecycle lifecycle = ProcessLifecycleOwner.Companion.get().getLifecycle();
        r rVarD = hVar.d();
        String publisherId = sDKInitResponse.getPublisherId();
        Intrinsics.checkNotNullExpressionValue(publisherId, "getPublisherId(...)");
        String appId = sDKInitResponse.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
        return new IlrdEventsRepository(sVar, rawImpUrl, mVarC, duration, maxBatchSize, duration2, duration3, lVarH, lifecycle, rVarD, publisherId, appId, a.j.f49624a.b(), null, null, null, 57344, null);
    }

    public final e a(s sVar, IlrdEventsRepository ilrdEventsRepository, List<? extends Init.SDKInitResponse.SupportedNetworks> list) {
        e eVar = new e(sVar, this.f48139a, ilrdEventsRepository, list);
        this.f48140b = eVar;
        eVar.c();
        return eVar;
    }
}
