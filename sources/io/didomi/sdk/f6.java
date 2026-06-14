package io.didomi.sdk;

import io.didomi.sdk.events.ErrorType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f6 {
    public static final void a(@NotNull DidomiInitializeParameters didomiInitializeParameters) throws Exception {
        Intrinsics.checkNotNullParameter(didomiInitializeParameters, "<this>");
        if (!fd.f65735a.l().matches(didomiInitializeParameters.apiKey)) {
            throw new w8("Invalid Didomi API key", ErrorType.INVALID_API_KEY, null, 4, null);
        }
    }
}
