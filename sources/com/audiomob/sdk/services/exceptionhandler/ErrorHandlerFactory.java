package com.audiomob.sdk.services.exceptionhandler;

import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.audiomob.sdk.managers.NetworkModule;
import com.audiomob.sdk.repositories.SessionRepository;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorHandlerFactory {

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final IAMDebug debug;

    @NotNull
    private final NetworkModule networkModule;

    @NotNull
    private final String packageName;

    @NotNull
    private final SessionRepository sessionRepository;

    public ErrorHandlerFactory(@NotNull IAMDebug debug, @NotNull AudiomobSettings audiomobSettings, @NotNull NetworkModule networkModule, @NotNull SessionRepository sessionRepository, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.debug = debug;
        this.audiomobSettings = audiomobSettings;
        this.networkModule = networkModule;
        this.sessionRepository = sessionRepository;
        this.packageName = packageName;
    }

    @NotNull
    public final ErrorHandler create() {
        return new ErrorHandlerImpl(this.debug, new NetworkErrorReporter(this.audiomobSettings, this.networkModule, this.sessionRepository, this.packageName), null, null, null, 28, null);
    }
}
