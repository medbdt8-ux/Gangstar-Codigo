package com.hyprmx.android.sdk.network;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f32003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f32005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CoroutineDispatcher f32006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f32007e;

    public /* synthetic */ i(f fVar, com.hyprmx.android.sdk.core.js.a aVar, s sVar) {
        this(fVar, aVar, sVar, Dispatchers.getIO());
    }

    @RetainMethodSignature
    public void abortRequest(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Job job = (Job) this.f32007e.get(id2);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f32007e.put(id2, null);
    }

    @RetainMethodSignature
    public void request(@NotNull String id2, @NotNull String url, @Nullable String str, @NotNull String method, @NotNull String connectionConfiguration, @NotNull String callback) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(connectionConfiguration, "connectionConfiguration");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f32007e.put(id2, BuildersKt__Builders_commonKt.launch$default(this.f32005c, this.f32006d, null, new h(id2, url, method, this, str, connectionConfiguration, callback, null), 2, null));
    }

    public i(f networkController, com.hyprmx.android.sdk.core.js.a jsEngine, s coroutineScope, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f32003a = networkController;
        this.f32004b = jsEngine;
        this.f32005c = coroutineScope;
        this.f32006d = ioDispatcher;
        this.f32007e = new LinkedHashMap();
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRNativeNetworkController", this);
    }
}
