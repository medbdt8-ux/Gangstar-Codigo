package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f52481c;

    public a(boolean z10, boolean z11, boolean z12) {
        this.f52479a = z10;
        this.f52480b = z11;
        this.f52481c = z12;
    }

    public final boolean a() {
        return this.f52479a;
    }

    public final boolean b() {
        return this.f52480b;
    }

    public final boolean c() {
        return this.f52481c;
    }

    public final boolean d() {
        return this.f52481c;
    }

    public final boolean e() {
        return this.f52479a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f52479a == aVar.f52479a && this.f52480b == aVar.f52480b && this.f52481c == aVar.f52481c;
    }

    public final boolean f() {
        return this.f52480b;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f52479a) * 31) + Boolean.hashCode(this.f52480b)) * 31) + Boolean.hashCode(this.f52481c);
    }

    @NotNull
    public String toString() {
        return "PlayingState(isPlaying=" + this.f52479a + ", isVisible=" + this.f52480b + ", hasMore=" + this.f52481c + ')';
    }

    @NotNull
    public final a a(boolean z10, boolean z11, boolean z12) {
        return new a(z10, z11, z12);
    }

    public static /* synthetic */ a a(a aVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f52479a;
        }
        if ((i10 & 2) != 0) {
            z11 = aVar.f52480b;
        }
        if ((i10 & 4) != 0) {
            z12 = aVar.f52481c;
        }
        return aVar.a(z10, z11, z12);
    }

    public /* synthetic */ a(boolean z10, boolean z11, boolean z12, int i10, l lVar) {
        this(z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12);
    }
}
