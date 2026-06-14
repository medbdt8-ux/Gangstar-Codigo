package com.vungle.ads.internal.network.converters;

import kotlin.io.CloseableKt;
import kotlin.m;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {
    @Override // com.vungle.ads.internal.network.converters.a
    @Nullable
    public Void convert(@Nullable ResponseBody responseBody) {
        if (responseBody != null) {
            try {
                responseBody.close();
                m mVar = m.f77947a;
                CloseableKt.closeFinally(responseBody, null);
            } finally {
            }
        }
        return null;
    }
}
