package com.audiomob.sdk.managers.exceptions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionUnExpectedError extends AudiomobSessionException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionUnExpectedError(@NotNull String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
