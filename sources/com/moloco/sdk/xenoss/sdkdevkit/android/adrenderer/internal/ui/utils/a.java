package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f51056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f51057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f51058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f51059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f51060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RoundedCornerShape f51061f;

    static {
        float fM4065constructorimpl = Dp.m4065constructorimpl(24);
        f51056a = fM4065constructorimpl;
        f51057b = Dp.m4065constructorimpl(4);
        f51058c = TextUnit.Companion.m4257getUnspecifiedXSAIIZE();
        f51059d = DpKt.m4087DpSizeYgX7TsA(fM4065constructorimpl, fM4065constructorimpl);
        f51060e = Color.m1830copywmQWz5c$default(Color.Companion.m1861getGray0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
        f51061f = RoundedCornerShapeKt.getCircleShape();
    }

    public static final float a() {
        return f51057b;
    }

    public static final long b() {
        return f51059d;
    }

    public static final float c() {
        return f51056a;
    }

    public static final long d() {
        return f51058c;
    }

    public static final long e() {
        return f51060e;
    }

    @NotNull
    public static final RoundedCornerShape f() {
        return f51061f;
    }
}
