package com.hyprmx.android.sdk.preferences;

import android.content.Context;
import androidx.preference.PreferenceManager;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32159a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(0);
        this.f32159a = context;
    }

    @Override // oc.a
    public final Object invoke() {
        return PreferenceManager.getDefaultSharedPreferences(this.f32159a);
    }
}
