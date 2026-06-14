package io.odeeo.internal.k2;

import io.odeeo.sdk.OdeeoSDK;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f72872a = Dispatchers.getIO();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f72873b = Dispatchers.getDefault();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f72874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f72875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CoroutineDispatcher f72876e;

    public d() {
        OdeeoSDK odeeoSDK = OdeeoSDK.INSTANCE;
        this.f72874c = odeeoSDK.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release();
        this.f72875d = odeeoSDK.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release().getImmediate();
        this.f72876e = Dispatchers.getUnconfined();
    }

    @Override // io.odeeo.internal.k2.g
    @NotNull
    public CoroutineDispatcher getDefault() {
        return this.f72873b;
    }

    @Override // io.odeeo.internal.k2.g
    @NotNull
    public CoroutineDispatcher getIo() {
        return this.f72872a;
    }

    @Override // io.odeeo.internal.k2.g
    @NotNull
    public CoroutineDispatcher getMain() {
        return this.f72874c;
    }

    @Override // io.odeeo.internal.k2.g
    @NotNull
    public CoroutineDispatcher getMainImmediate() {
        return this.f72875d;
    }

    @Override // io.odeeo.internal.k2.g
    @NotNull
    public CoroutineDispatcher getUnconfined() {
        return this.f72876e;
    }
}
