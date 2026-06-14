package com.hyprmx.android.sdk.tracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {
    public a() {
        MutexKt.Mutex$default(false, 1, null);
        Intrinsics.checkNotNullExpressionValue(Collections.synchronizedList(new ArrayList()), "synchronizedList(mutableListOf())");
        Intrinsics.checkNotNullExpressionValue(Collections.synchronizedSet(new LinkedHashSet()), "synchronizedSet(mutableSetOf())");
    }
}
