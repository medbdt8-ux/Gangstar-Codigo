package com.audiomob.sdk.data.responses;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorReportSuccessResponse {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f10351id;

    public ErrorReportSuccessResponse(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f10351id = id2;
    }

    public static /* synthetic */ ErrorReportSuccessResponse copy$default(ErrorReportSuccessResponse errorReportSuccessResponse, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorReportSuccessResponse.f10351id;
        }
        return errorReportSuccessResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f10351id;
    }

    @NotNull
    public final ErrorReportSuccessResponse copy(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new ErrorReportSuccessResponse(id2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ErrorReportSuccessResponse) && Intrinsics.areEqual(this.f10351id, ((ErrorReportSuccessResponse) obj).f10351id);
    }

    @NotNull
    public final String getId() {
        return this.f10351id;
    }

    public int hashCode() {
        return this.f10351id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ErrorReportSuccessResponse(id=" + this.f10351id + ')';
    }
}
