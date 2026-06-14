package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    @StabilityInferred(parameters = 1)
    public static final class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52346a;

        public a(int i10) {
            super(null);
            this.f52346a = i10;
        }

        public final int a() {
            return this.f52346a;
        }

        public final int b() {
            return this.f52346a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f52346a == ((a) obj).f52346a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f52346a);
        }

        @NotNull
        public String toString() {
            return "Html(webViewId=" + this.f52346a + ')';
        }

        @NotNull
        public final a a(int i10) {
            return new a(i10);
        }

        public static /* synthetic */ a a(a aVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.f52346a;
            }
            return aVar.a(i10);
        }
    }

    @StabilityInferred(parameters = 1)
    public static final class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f52347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f52348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f52349c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String imageUrl, int i10, int i11) {
            super(null);
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.f52347a = imageUrl;
            this.f52348b = i10;
            this.f52349c = i11;
        }

        @NotNull
        public final String a() {
            return this.f52347a;
        }

        public final int b() {
            return this.f52348b;
        }

        public final int c() {
            return this.f52349c;
        }

        public final int d() {
            return this.f52349c;
        }

        @NotNull
        public final String e() {
            return this.f52347a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f52347a, bVar.f52347a) && this.f52348b == bVar.f52348b && this.f52349c == bVar.f52349c;
        }

        public final int f() {
            return this.f52348b;
        }

        public int hashCode() {
            return (((this.f52347a.hashCode() * 31) + Integer.hashCode(this.f52348b)) * 31) + Integer.hashCode(this.f52349c);
        }

        @NotNull
        public String toString() {
            return "Image(imageUrl=" + this.f52347a + ", w=" + this.f52348b + ", h=" + this.f52349c + ')';
        }

        @NotNull
        public final b a(@NotNull String imageUrl, int i10, int i11) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            return new b(imageUrl, i10, i11);
        }

        public static /* synthetic */ b a(b bVar, String str, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = bVar.f52347a;
            }
            if ((i12 & 2) != 0) {
                i10 = bVar.f52348b;
            }
            if ((i12 & 4) != 0) {
                i11 = bVar.f52349c;
            }
            return bVar.a(str, i10, i11);
        }
    }

    public /* synthetic */ j(kotlin.jvm.internal.l lVar) {
        this();
    }

    public j() {
    }
}
