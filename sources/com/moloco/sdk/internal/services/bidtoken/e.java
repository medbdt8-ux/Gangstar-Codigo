package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.BidToken;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f49099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f49100b;

    static {
        f fVar = new f(false);
        f49099a = fVar;
        f49100b = new k("", "", fVar);
    }

    @NotNull
    public static final f a() {
        return f49099a;
    }

    @NotNull
    public static final k b() {
        return f49100b;
    }

    @NotNull
    public static final f a(@NotNull BidToken.BidTokenResponseV3 bidTokenResponseV3) {
        Intrinsics.checkNotNullParameter(bidTokenResponseV3, "<this>");
        return bidTokenResponseV3.hasClientTokenConfigs() ? new f(bidTokenResponseV3.getClientTokenConfigs().getEnableDbt()) : f49099a;
    }
}
