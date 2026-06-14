package com.audiomob.sdk.managers.exceptions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionUnexpectedResponseError extends AudiomobSessionException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionUnexpectedResponseError(@NotNull String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
