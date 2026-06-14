package io.bidmachine.rendering.internal.animation;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f63597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f63598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f63599c;

    public f(float f10, float f11, float f12) {
        this.f63597a = f10;
        this.f63598b = f11;
        this.f63599c = f12;
    }

    public final float a() {
        return this.f63597a;
    }

    public final float b() {
        return this.f63598b;
    }

    public final float c() {
        return this.f63599c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f63597a, fVar.f63597a) == 0 && Float.compare(this.f63598b, fVar.f63598b) == 0 && Float.compare(this.f63599c, fVar.f63599c) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f63597a) * 31) + Float.hashCode(this.f63598b)) * 31) + Float.hashCode(this.f63599c);
    }

    public String toString() {
        return "AdAnimationValues(alpha=" + this.f63597a + ", translationX=" + this.f63598b + ", translationY=" + this.f63599c + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(View view) {
        this(view.getAlpha(), view.getTranslationX(), view.getTranslationY());
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
