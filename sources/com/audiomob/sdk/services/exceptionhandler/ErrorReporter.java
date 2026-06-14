package com.audiomob.sdk.services.exceptionhandler;

import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.responses.ErrorReportSuccessResponse;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public interface ErrorReporter {

    public static final class DefaultImpls {
        public static /* synthetic */ Object reportError$default(ErrorReporter errorReporter, AudiomobError audiomobError, String str, String str2, c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportError");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            return errorReporter.reportError(audiomobError, str, str2, cVar);
        }
    }

    @Nullable
    Object reportError(@NotNull AudiomobError audiomobError, @Nullable String str, @Nullable String str2, @NotNull c<? super Resource<Response<ErrorReportSuccessResponse>>> cVar);
}
