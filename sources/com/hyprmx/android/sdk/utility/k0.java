package com.hyprmx.android.sdk.utility;

import android.content.Context;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.network.f f32262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f32265e;

    public /* synthetic */ k0(Context context, com.hyprmx.android.sdk.network.f fVar) {
        this(context, fVar, new ConcurrentHashMap(), 3);
    }

    public k0(Context context, com.hyprmx.android.sdk.network.f networkController, Map memoryCache, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(memoryCache, "memoryCache");
        this.f32261a = context;
        this.f32262b = networkController;
        this.f32263c = memoryCache;
        this.f32264d = i10;
        this.f32265e = new HashSet();
    }
}
