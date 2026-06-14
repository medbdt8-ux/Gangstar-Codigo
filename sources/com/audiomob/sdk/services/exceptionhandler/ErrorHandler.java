package com.audiomob.sdk.services.exceptionhandler;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ErrorHandler {

    public static final class DefaultImpls {
        public static /* synthetic */ void recordError$default(ErrorHandler errorHandler, Exception exc, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordError");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            errorHandler.recordError(exc, str, str2);
        }
    }

    void close();

    @NotNull
    Set<AudiomobError> getUniqueErrors();

    void recordError(@NotNull Exception exc, @Nullable String str, @Nullable String str2);
}
