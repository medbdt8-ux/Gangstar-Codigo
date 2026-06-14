package io.didomi.sdk;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class lk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final GradientDrawable f66495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f66496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Typeface f66497c;

    public lk(@Nullable GradientDrawable gradientDrawable, @ColorInt int i10, @Nullable Typeface typeface) {
        this.f66495a = gradientDrawable;
        this.f66496b = i10;
        this.f66497c = typeface;
    }

    @NotNull
    public final lk a(@Nullable GradientDrawable gradientDrawable, @ColorInt int i10, @Nullable Typeface typeface) {
        return new lk(gradientDrawable, i10, typeface);
    }

    public final int b() {
        return this.f66496b;
    }

    @Nullable
    public final Typeface c() {
        return this.f66497c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk)) {
            return false;
        }
        lk lkVar = (lk) obj;
        return Intrinsics.areEqual(this.f66495a, lkVar.f66495a) && this.f66496b == lkVar.f66496b && Intrinsics.areEqual(this.f66497c, lkVar.f66497c);
    }

    public int hashCode() {
        GradientDrawable gradientDrawable = this.f66495a;
        int iHashCode = (((gradientDrawable == null ? 0 : gradientDrawable.hashCode()) * 31) + Integer.hashCode(this.f66496b)) * 31;
        Typeface typeface = this.f66497c;
        return iHashCode + (typeface != null ? typeface.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TextTheme(background=" + this.f66495a + ", textColor=" + this.f66496b + ", typeface=" + this.f66497c + ")";
    }

    public static /* synthetic */ lk a(lk lkVar, GradientDrawable gradientDrawable, int i10, Typeface typeface, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gradientDrawable = lkVar.f66495a;
        }
        if ((i11 & 2) != 0) {
            i10 = lkVar.f66496b;
        }
        if ((i11 & 4) != 0) {
            typeface = lkVar.f66497c;
        }
        return lkVar.a(gradientDrawable, i10, typeface);
    }

    @Nullable
    public final GradientDrawable a() {
        return this.f66495a;
    }

    public /* synthetic */ lk(GradientDrawable gradientDrawable, int i10, Typeface typeface, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? null : gradientDrawable, i10, (i11 & 4) != 0 ? null : typeface);
    }
}
