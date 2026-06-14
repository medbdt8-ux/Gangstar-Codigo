package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.l4;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l4[] f60983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t[] f60984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Tracks f60985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f60986e;

    @Deprecated
    public z(l4[] l4VarArr, t[] tVarArr, @Nullable Object obj) {
        this(l4VarArr, tVarArr, Tracks.f57773b, obj);
    }

    public boolean isEquivalent(@Nullable z zVar) {
        if (zVar == null || zVar.f60984c.length != this.f60984c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f60984c.length; i10++) {
            if (!isEquivalent(zVar, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRendererEnabled(int i10) {
        return this.f60983b[i10] != null;
    }

    public z(l4[] l4VarArr, t[] tVarArr, Tracks tracks, @Nullable Object obj) {
        Assertions.checkArgument(l4VarArr.length == tVarArr.length);
        this.f60983b = l4VarArr;
        this.f60984c = (t[]) tVarArr.clone();
        this.f60985d = tracks;
        this.f60986e = obj;
        this.f60982a = l4VarArr.length;
    }

    public boolean isEquivalent(@Nullable z zVar, int i10) {
        return zVar != null && Objects.equals(this.f60983b[i10], zVar.f60983b[i10]) && Objects.equals(this.f60984c[i10], zVar.f60984c[i10]);
    }
}
