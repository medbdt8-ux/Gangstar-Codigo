package com.hyprmx.android.sdk.preferences;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32156a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(0);
        this.f32156a = context;
    }

    @Override // oc.a
    public final Object invoke() {
        return this.f32156a.getSharedPreferences("hyprmx_prefs_internal", 0);
    }
}
