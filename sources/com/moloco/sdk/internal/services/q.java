package com.moloco.sdk.internal.services;

import android.content.Context;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49447b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49448c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49449a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49449a = context;
    }

    @Override // com.moloco.sdk.internal.services.p
    public boolean a() {
        return Settings.Secure.getInt(this.f49449a.getContentResolver(), "reduce_bright_colors_activated") == 1;
    }

    @Override // com.moloco.sdk.internal.services.p
    public boolean b() {
        Object systemService = this.f49449a.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return ((AccessibilityManager) systemService).isEnabled() && Settings.Secure.getInt(this.f49449a.getContentResolver(), "accessibility_large_pointer_icon", 0) == 1;
    }

    @Override // com.moloco.sdk.internal.services.p
    public boolean c() {
        try {
            Object systemService = this.f49449a.getSystemService("captioning");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.CaptioningManager");
            return ((CaptioningManager) systemService).isEnabled();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.moloco.sdk.internal.services.p
    public float getFontScale() {
        Object systemService = this.f49449a.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (((AccessibilityManager) systemService).isEnabled()) {
            return this.f49449a.getResources().getConfiguration().fontScale;
        }
        return 1.0f;
    }
}
