package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.services.init.i;
import io.ktor.http.HttpStatusCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class m {
    public static final boolean a(@NotNull l0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.a() instanceof i.b) {
            return a(((i.b) aVar.a()).a());
        }
        return true;
    }

    public static final boolean a(int i10) {
        HttpStatusCode.a aVar = HttpStatusCode.f69446c;
        return i10 == aVar.getTooManyRequests().getValue() || i10 == aVar.getRequestTimeout().getValue() || i10 < 400 || i10 >= 500;
    }
}
