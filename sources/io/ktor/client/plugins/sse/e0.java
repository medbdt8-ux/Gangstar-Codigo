package io.ktor.client.plugins.sse;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f69056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f69058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69059d;

    public e0() {
        Duration.Companion companion = Duration.f78311b;
        this.f69058c = DurationKt.toDuration(3000, DurationUnit.f78320c);
    }

    public final int getMaxReconnectionAttempts() {
        return this.f69059d;
    }

    /* JADX INFO: renamed from: getReconnectionTime-UwyO8pc, reason: not valid java name */
    public final long m8109getReconnectionTimeUwyO8pc() {
        return this.f69058c;
    }

    public final boolean getShowCommentEvents$ktor_client_core() {
        return this.f69056a;
    }

    public final boolean getShowRetryEvents$ktor_client_core() {
        return this.f69057b;
    }

    public final void setMaxReconnectionAttempts(int i10) {
        this.f69059d = i10;
    }

    /* JADX INFO: renamed from: setReconnectionTime-LRDsOJo, reason: not valid java name */
    public final void m8110setReconnectionTimeLRDsOJo(long j10) {
        this.f69058c = j10;
    }

    public final void setShowCommentEvents$ktor_client_core(boolean z10) {
        this.f69056a = z10;
    }

    public final void setShowRetryEvents$ktor_client_core(boolean z10) {
        this.f69057b = z10;
    }

    public final void showCommentEvents() {
        this.f69056a = true;
    }

    public final void showRetryEvents() {
        this.f69057b = true;
    }
}
