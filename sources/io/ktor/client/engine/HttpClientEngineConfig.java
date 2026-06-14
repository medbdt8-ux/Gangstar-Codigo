package io.ktor.client.engine;

import java.net.Proxy;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class HttpClientEngineConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f68689a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CoroutineDispatcher f68690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f68691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Proxy f68692d;

    public static /* synthetic */ void getThreadsCount$annotations() {
    }

    @Nullable
    public final CoroutineDispatcher getDispatcher() {
        return this.f68690b;
    }

    public final boolean getPipelining() {
        return this.f68691c;
    }

    @Nullable
    public final Proxy getProxy() {
        return this.f68692d;
    }

    public final int getThreadsCount() {
        return this.f68689a;
    }

    public final void setDispatcher(@Nullable CoroutineDispatcher coroutineDispatcher) {
        this.f68690b = coroutineDispatcher;
    }

    public final void setPipelining(boolean z10) {
        this.f68691c = z10;
    }

    public final void setProxy(@Nullable Proxy proxy) {
        this.f68692d = proxy;
    }

    public final void setThreadsCount(int i10) {
        this.f68689a = i10;
    }
}
