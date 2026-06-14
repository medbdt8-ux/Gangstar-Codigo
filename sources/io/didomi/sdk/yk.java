package io.didomi.sdk;

import io.didomi.sdk.user.model.UserAuth;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class yk {
    @NotNull
    public static final String a(@NotNull UserAuth userAuth) {
        Intrinsics.checkNotNullParameter(userAuth, "<this>");
        return UserAuth.SUFFIX_SEPARATOR + userAuth.hashCode();
    }
}
