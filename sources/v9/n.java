package v9;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f82936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f82937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f82938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f82939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f82940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0 f82941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f82942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f82943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f82944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f82945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f82946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f82947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f82948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f82949n;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f82950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f82951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f82952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f82953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d0 f82954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d0 f82955f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d0 f82956g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d0 f82957h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f82958i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f82959j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f82960k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f82961l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f82962m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f82963n;

        @NotNull
        public final n build() {
            return new n(this.f82950a, this.f82951b, this.f82952c, this.f82953d, this.f82954e, this.f82955f, this.f82956g, this.f82957h, this.f82958i, this.f82959j, this.f82960k, this.f82961l, this.f82962m, this.f82963n);
        }

        @NotNull
        public final a setBottomSideBindParams(@Nullable d0 d0Var) {
            this.f82957h = d0Var;
            return this;
        }

        @NotNull
        public final a setHeight(float f10) {
            this.f82951b = f10;
            return this;
        }

        @NotNull
        public final a setHeightPercent(float f10) {
            this.f82953d = f10;
            return this;
        }

        @NotNull
        public final a setLeftSideBindParams(@Nullable d0 d0Var) {
            this.f82954e = d0Var;
            return this;
        }

        @NotNull
        public final a setMarginBottom(float f10) {
            this.f82961l = f10;
            return this;
        }

        @NotNull
        public final a setMarginLeft(float f10) {
            this.f82958i = f10;
            return this;
        }

        @NotNull
        public final a setMarginRight(float f10) {
            this.f82960k = f10;
            return this;
        }

        @NotNull
        public final a setMarginTop(float f10) {
            this.f82959j = f10;
            return this;
        }

        @NotNull
        public final a setRightSideBindParams(@Nullable d0 d0Var) {
            this.f82956g = d0Var;
            return this;
        }

        @NotNull
        public final a setTopSideBindParams(@Nullable d0 d0Var) {
            this.f82955f = d0Var;
            return this;
        }

        @NotNull
        public final a setTranslationX(float f10) {
            this.f82962m = f10;
            return this;
        }

        @NotNull
        public final a setTranslationY(float f10) {
            this.f82963n = f10;
            return this;
        }

        @NotNull
        public final a setWidth(float f10) {
            this.f82950a = f10;
            return this;
        }

        @NotNull
        public final a setWidthPercent(float f10) {
            this.f82952c = f10;
            return this;
        }
    }

    public n() {
        this(0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 16383, null);
    }

    @Nullable
    public final d0 getBottomSideBindParams() {
        return this.f82943h;
    }

    public final float getHeight() {
        return this.f82937b;
    }

    public final float getHeightPercent() {
        return this.f82939d;
    }

    public final int getHeightPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82937b);
    }

    @Nullable
    public final d0 getLeftSideBindParams() {
        return this.f82940e;
    }

    public final float getMarginBottom() {
        return this.f82947l;
    }

    public final int getMarginBottomPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82947l);
    }

    public final float getMarginLeft() {
        return this.f82944i;
    }

    public final int getMarginLeftPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82944i);
    }

    public final float getMarginRight() {
        return this.f82946k;
    }

    public final int getMarginRightPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82946k);
    }

    public final float getMarginTop() {
        return this.f82945j;
    }

    public final int getMarginTopPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82945j);
    }

    @Nullable
    public final d0 getRightSideBindParams() {
        return this.f82942g;
    }

    @Nullable
    public final d0 getTopSideBindParams() {
        return this.f82941f;
    }

    public final float getTranslationX() {
        return this.f82948m;
    }

    public final int getTranslationXPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82948m);
    }

    public final float getTranslationY() {
        return this.f82949n;
    }

    public final int getTranslationYPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82949n);
    }

    public final float getWidth() {
        return this.f82936a;
    }

    public final float getWidthPercent() {
        return this.f82938c;
    }

    public final int getWidthPx(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, this.f82936a);
    }

    public n(float f10, float f11, float f12, float f13, @Nullable d0 d0Var, @Nullable d0 d0Var2, @Nullable d0 d0Var3, @Nullable d0 d0Var4, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f82936a = f10;
        this.f82937b = f11;
        this.f82938c = f12;
        this.f82939d = f13;
        this.f82940e = d0Var;
        this.f82941f = d0Var2;
        this.f82942g = d0Var3;
        this.f82943h = d0Var4;
        this.f82944i = f14;
        this.f82945j = f15;
        this.f82946k = f16;
        this.f82947l = f17;
        this.f82948m = f18;
        this.f82949n = f19;
    }

    public /* synthetic */ n(float f10, float f11, float f12, float f13, d0 d0Var, d0 d0Var2, d0 d0Var3, d0 d0Var4, float f14, float f15, float f16, float f17, float f18, float f19, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11, (i10 & 4) != 0 ? 0.0f : f12, (i10 & 8) != 0 ? 0.0f : f13, (i10 & 16) != 0 ? null : d0Var, (i10 & 32) != 0 ? null : d0Var2, (i10 & 64) != 0 ? null : d0Var3, (i10 & 128) == 0 ? d0Var4 : null, (i10 & 256) != 0 ? 0.0f : f14, (i10 & 512) != 0 ? 0.0f : f15, (i10 & 1024) != 0 ? 0.0f : f16, (i10 & 2048) != 0 ? 0.0f : f17, (i10 & 4096) != 0 ? 0.0f : f18, (i10 & 8192) == 0 ? f19 : 0.0f);
    }
}
