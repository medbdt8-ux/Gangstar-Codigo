package io.ktor.client.plugins.observer;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ResponseObserverConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f68986a = new ResponseObserverConfig$responseHandler$1(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f68987b;

    public final void filter(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68987b = block;
    }

    @Nullable
    public final l getFilter$ktor_client_core() {
        return this.f68987b;
    }

    @NotNull
    public final p getResponseHandler$ktor_client_core() {
        return this.f68986a;
    }

    public final void onResponse(@NotNull p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68986a = block;
    }

    public final void setFilter$ktor_client_core(@Nullable l lVar) {
        this.f68987b = lVar;
    }

    public final void setResponseHandler$ktor_client_core(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.f68986a = pVar;
    }
}
