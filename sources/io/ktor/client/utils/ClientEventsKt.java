package io.ktor.client.utils;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ClientEventsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ma.a f69232a = new ma.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ma.a f69233b = new ma.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ma.a f69234c = new ma.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ma.a f69235d = new ma.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ma.a f69236e = new ma.a();

    @NotNull
    public static final ma.a getHttpRequestCreated() {
        return f69232a;
    }

    @NotNull
    public static final ma.a getHttpRequestIsReadyForSending() {
        return f69233b;
    }

    @NotNull
    public static final ma.a getHttpResponseCancelled() {
        return f69236e;
    }

    @NotNull
    public static final ma.a getHttpResponseReceiveFailed() {
        return f69235d;
    }

    @NotNull
    public static final ma.a getHttpResponseReceived() {
        return f69234c;
    }
}
