package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3432c8 extends Throwable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSourceError f36852a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3432c8(@NotNull IronSourceError error) {
        super(error.getErrorMessage());
        Intrinsics.checkNotNullParameter(error, "error");
        this.f36852a = error;
    }

    @NotNull
    public final IronSourceError a() {
        return this.f36852a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C3432c8.class, obj.getClass())) {
            return false;
        }
        C3432c8 c3432c8 = (C3432c8) obj;
        if (this.f36852a.getErrorCode() != c3432c8.f36852a.getErrorCode()) {
            return false;
        }
        return Intrinsics.areEqual(this.f36852a.getErrorMessage(), c3432c8.f36852a.getErrorMessage());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f36852a.getErrorCode()), this.f36852a.getErrorMessage());
    }
}
