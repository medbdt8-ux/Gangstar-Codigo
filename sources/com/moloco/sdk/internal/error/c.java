package com.moloco.sdk.internal.error;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.config.a f47991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.error.api.a f47992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47993c;

    public c(@NotNull com.moloco.sdk.internal.services.config.a configService, @NotNull com.moloco.sdk.internal.error.api.a errorReportingApi) {
        Intrinsics.checkNotNullParameter(configService, "configService");
        Intrinsics.checkNotNullParameter(errorReportingApi, "errorReportingApi");
        this.f47991a = configService;
        this.f47992b = errorReportingApi;
        this.f47993c = "ErrorReportingServiceImpl";
    }

    @Override // com.moloco.sdk.internal.error.b
    public void a(@NotNull String error, @NotNull a errorMetadata) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorMetadata, "errorMetadata");
        if (this.f47991a.a("ReportSDKError")) {
            String strB = this.f47991a.b("ReportSDKError");
            if (strB == null) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f47993c, "Error reporting is enabled but with invalid url", null, false, 12, null);
                return;
            } else {
                this.f47992b.a(error, strB, errorMetadata);
                return;
            }
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, this.f47993c, "Error reporting is disabled. Tried to report error: " + error, null, false, 12, null);
    }
}
