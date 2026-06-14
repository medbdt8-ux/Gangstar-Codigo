package io.didomi.sdk;

import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.ErrorType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w8 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f68311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ErrorType f68312b;

    public /* synthetic */ w8(String str, ErrorType errorType, Exception exc, int i10, kotlin.jvm.internal.l lVar) {
        this(str, errorType, (i10 & 4) != 0 ? null : exc);
    }

    @NotNull
    public final ErrorEvent a() {
        return new ErrorEvent(this.f68311a, this.f68312b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(@NotNull String errorMessage, @NotNull ErrorType type, @Nullable Exception exc) {
        super("Didomi Error : " + errorMessage, exc);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f68311a = errorMessage;
        this.f68312b = type;
    }
}
