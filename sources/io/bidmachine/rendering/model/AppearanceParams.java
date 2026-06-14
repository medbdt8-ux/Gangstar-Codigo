package io.bidmachine.rendering.model;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.c;
import v9.f;

/* JADX INFO: loaded from: classes9.dex */
public final class AppearanceParams {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f64516r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final HorizontalGravity f64517s = HorizontalGravity.Center;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f64518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f64519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f64520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f64521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Float f64522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Float f64523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final FontStyleType f64524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Boolean f64525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Float f64526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f64527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f64528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Padding f64529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Float f64530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f64531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Float f64532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final HorizontalGravity f64533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Integer f64534q;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public AppearanceParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public static /* synthetic */ int getBackgroundOrDefault$default(AppearanceParams appearanceParams, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return appearanceParams.getBackgroundOrDefault(i10);
    }

    public static /* synthetic */ int getCornerRadiusPxOrDefault$default(AppearanceParams appearanceParams, Context context, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return appearanceParams.getCornerRadiusPxOrDefault(context, i10);
    }

    @Nullable
    public final c getBackground() {
        return this.f64518a;
    }

    @Nullable
    public final Integer getBackgroundColor() {
        return this.f64519b;
    }

    public final int getBackgroundOrDefault(int i10) {
        Integer num = this.f64519b;
        return num != null ? num.intValue() : i10;
    }

    @Nullable
    public final f getBorder(@NotNull Context context) {
        Integer strokeWidthPx;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(this.f64525h, Boolean.TRUE) || this.f64527j == null || (strokeWidthPx = getStrokeWidthPx(context)) == null || strokeWidthPx.intValue() <= 0) {
            return null;
        }
        return new f(strokeWidthPx.intValue(), this.f64527j.intValue());
    }

    @Nullable
    public final Boolean getClickable() {
        return this.f64521d;
    }

    @Nullable
    public final Float getCornerRadius() {
        return this.f64530m;
    }

    @Nullable
    public final Integer getCornerRadiusPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f10 = this.f64530m;
        if (f10 != null) {
            return Integer.valueOf(UtilsKt.dpToPx(context, f10.floatValue()));
        }
        return null;
    }

    public final int getCornerRadiusPxOrDefault(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f10 = this.f64530m;
        return f10 != null ? UtilsKt.dpToPx(context, f10.floatValue()) : i10;
    }

    @Nullable
    public final Integer getFillColor() {
        return this.f64534q;
    }

    @Nullable
    public final Float getFontSize() {
        return this.f64523f;
    }

    @Nullable
    public final FontStyleType getFontStyleType() {
        return this.f64524g;
    }

    @Nullable
    public final Float getOpacity() {
        return this.f64522e;
    }

    @Nullable
    public final Padding getPadding() {
        return this.f64529l;
    }

    @Nullable
    public final Integer getShadowColor() {
        return this.f64528k;
    }

    @Nullable
    public final Integer getStrokeColor() {
        return this.f64527j;
    }

    @Nullable
    public final Float getStrokeWidth() {
        return this.f64526i;
    }

    @Nullable
    public final Integer getStrokeWidthPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f10 = this.f64526i;
        if (f10 != null) {
            return Integer.valueOf(UtilsKt.dpToPx(context, f10.floatValue()));
        }
        return null;
    }

    @NotNull
    public final HorizontalGravity getTextHorizontalGravity() {
        return this.f64533p;
    }

    @Nullable
    public final Float getTextLineSpacing() {
        return this.f64532o;
    }

    @Nullable
    public final Integer getTextLineSpacingPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Float f10 = this.f64532o;
        if (f10 != null) {
            return Integer.valueOf(UtilsKt.dpToPx(context, f10.floatValue()));
        }
        return null;
    }

    @Nullable
    public final Integer getTextMaxLines() {
        return this.f64531n;
    }

    @Nullable
    public final Boolean getVisible() {
        return this.f64520c;
    }

    @Nullable
    public final Boolean isOutlined() {
        return this.f64525h;
    }

    public AppearanceParams(@Nullable c cVar, @Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Float f10, @Nullable Float f11, @Nullable FontStyleType fontStyleType, @Nullable Boolean bool3, @Nullable Float f12, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Padding padding, @Nullable Float f13, @Nullable Integer num5, @Nullable Float f14, @NotNull HorizontalGravity textHorizontalGravity) {
        Intrinsics.checkNotNullParameter(textHorizontalGravity, "textHorizontalGravity");
        this.f64518a = cVar;
        Integer num6 = num;
        this.f64519b = num6;
        this.f64520c = bool;
        this.f64521d = bool2;
        this.f64522e = f10;
        this.f64523f = f11;
        this.f64524g = fontStyleType;
        this.f64525h = bool3;
        this.f64526i = f12;
        this.f64527j = num2;
        this.f64528k = num4;
        this.f64529l = padding;
        this.f64530m = f13;
        this.f64531n = num5;
        this.f64532o = f14;
        this.f64533p = textHorizontalGravity;
        this.f64534q = num3 != null ? num3 : num6;
    }

    public /* synthetic */ AppearanceParams(c cVar, Integer num, Boolean bool, Boolean bool2, Float f10, Float f11, FontStyleType fontStyleType, Boolean bool3, Float f12, Integer num2, Integer num3, Integer num4, Padding padding, Float f13, Integer num5, Float f14, HorizontalGravity horizontalGravity, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : bool2, (i10 & 16) != 0 ? null : f10, (i10 & 32) != 0 ? null : f11, (i10 & 64) != 0 ? null : fontStyleType, (i10 & 128) != 0 ? null : bool3, (i10 & 256) != 0 ? null : f12, (i10 & 512) != 0 ? null : num2, (i10 & 1024) != 0 ? null : num3, (i10 & 2048) != 0 ? null : num4, (i10 & 4096) != 0 ? null : padding, (i10 & 8192) != 0 ? null : f13, (i10 & 16384) != 0 ? null : num5, (i10 & 32768) != 0 ? null : f14, (i10 & 65536) != 0 ? f64517s : horizontalGravity);
    }
}
