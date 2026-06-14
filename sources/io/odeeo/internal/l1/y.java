package io.odeeo.internal.l1;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface y {

    public static final class a implements y {
        @Override // io.odeeo.internal.l1.y
        @NotNull
        public b getDisplayMetrics() {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            return new b(displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.density);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f73146c;

        public b(int i10, int i11, float f10) {
            this.f73144a = i10;
            this.f73145b = i11;
            this.f73146c = f10;
        }

        public static /* synthetic */ b copy$default(b bVar, int i10, int i11, float f10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = bVar.f73144a;
            }
            if ((i12 & 2) != 0) {
                i11 = bVar.f73145b;
            }
            if ((i12 & 4) != 0) {
                f10 = bVar.f73146c;
            }
            return bVar.copy(i10, i11, f10);
        }

        public final int component1() {
            return this.f73144a;
        }

        public final int component2() {
            return this.f73145b;
        }

        public final float component3() {
            return this.f73146c;
        }

        @NotNull
        public final b copy(int i10, int i11, float f10) {
            return new b(i10, i11, f10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f73144a == bVar.f73144a && this.f73145b == bVar.f73145b && Intrinsics.areEqual((Object) Float.valueOf(this.f73146c), (Object) Float.valueOf(bVar.f73146c));
        }

        public final float getDensity() {
            return this.f73146c;
        }

        public final int getHeightPixels() {
            return this.f73145b;
        }

        public final int getWidthPixels() {
            return this.f73144a;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f73144a) * 31) + Integer.hashCode(this.f73145b)) * 31) + Float.hashCode(this.f73146c);
        }

        @NotNull
        public String toString() {
            return "DisplayMetrics(widthPixels=" + this.f73144a + ", heightPixels=" + this.f73145b + ", density=" + this.f73146c + ')';
        }
    }

    @NotNull
    b getDisplayMetrics();
}
