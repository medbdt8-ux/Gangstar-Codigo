package com.hyprmx.android.sdk.utility;

import android.content.Context;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements c1 {
    @Override // com.hyprmx.android.sdk.utility.c1
    public final Object a(Context context, String str, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new g(context, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }
}
