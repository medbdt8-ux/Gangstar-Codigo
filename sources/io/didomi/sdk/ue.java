package io.didomi.sdk;

import io.didomi.sdk.models.LoadUserStatusResult;
import io.didomi.sdk.te;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ue {
    @Nullable
    public static final LoadUserStatusResult.Error a(@NotNull te.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar == te.a.f67864b || aVar == te.a.f67865c) {
            return LoadUserStatusResult.Error.DcsSignatureFailed;
        }
        return null;
    }
}
