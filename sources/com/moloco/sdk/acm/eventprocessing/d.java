package com.moloco.sdk.acm.eventprocessing;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.ironsource.N6;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.acm.a f47755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f47756b;

    public d(@NotNull com.moloco.sdk.acm.a config, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f47755a = config;
        this.f47756b = context;
    }

    @Override // com.moloco.sdk.acm.eventprocessing.c
    public void a() {
        Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
        Data dataA = e.a(o0.mapOf(TuplesKt.to("url", this.f47755a.g()), TuplesKt.to("AppKey", this.f47755a.f().get("AppKey")), TuplesKt.to("AppBundle", this.f47755a.f().get("AppBundle")), TuplesKt.to("AppVersion", this.f47755a.f().get("AppVersion")), TuplesKt.to("OS", this.f47755a.f().get("OS")), TuplesKt.to(N6.G, this.f47755a.f().get(N6.G)), TuplesKt.to("SdkVersion", this.f47755a.f().get("SdkVersion")), TuplesKt.to("Mediator", this.f47755a.f().get("Mediator"))));
        if (dataA == null) {
            return;
        }
        WorkManager.getInstance(this.f47756b).enqueue(new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) DBRequestWorker.class).setConstraints(constraintsBuild).setInputData(dataA).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).build());
    }
}
