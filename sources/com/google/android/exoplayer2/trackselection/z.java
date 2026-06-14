package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i3;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.x3;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i3[] f24402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f24403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x3 f24404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f24405e;

    @Deprecated
    public z(i3[] i3VarArr, q[] qVarArr, @Nullable Object obj) {
        this(i3VarArr, qVarArr, x3.f25635b, obj);
    }

    public boolean isEquivalent(@Nullable z zVar) {
        if (zVar == null || zVar.f24403c.length != this.f24403c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f24403c.length; i10++) {
            if (!isEquivalent(zVar, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRendererEnabled(int i10) {
        return this.f24402b[i10] != null;
    }

    public z(i3[] i3VarArr, q[] qVarArr, x3 x3Var, @Nullable Object obj) {
        this.f24402b = i3VarArr;
        this.f24403c = (q[]) qVarArr.clone();
        this.f24404d = x3Var;
        this.f24405e = obj;
        this.f24401a = i3VarArr.length;
    }

    public boolean isEquivalent(@Nullable z zVar, int i10) {
        return zVar != null && Util.areEqual(this.f24402b[i10], zVar.f24402b[i10]) && Util.areEqual(this.f24403c[i10], zVar.f24403c[i10]);
    }
}
