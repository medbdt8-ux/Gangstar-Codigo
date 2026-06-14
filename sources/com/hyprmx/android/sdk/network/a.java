package com.hyprmx.android.sdk.network;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f31977d;

    public /* synthetic */ a(int i10, int i11) {
        this((i11 & 1) != 0, (i11 & 2) != 0 ? 30000 : 0, (i11 & 4) != 0 ? 30000 : i10, (i11 & 8) != 0 ? new HashMap() : null);
    }

    public a(boolean z10, int i10, int i11, Map additionalHeaders) {
        Intrinsics.checkNotNullParameter(additionalHeaders, "additionalHeaders");
        this.f31974a = z10;
        this.f31975b = i10;
        this.f31976c = i11;
        this.f31977d = additionalHeaders;
    }
}
