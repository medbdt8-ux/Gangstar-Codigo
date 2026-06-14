package com.fyber.inneractive.sdk.player.exoplayer2.source;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f17848d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y[] f17850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17851c;

    static {
        new z(new y[0]);
    }

    public z(y... yVarArr) {
        this.f17850b = yVarArr;
        this.f17849a = yVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return this.f17849a == zVar.f17849a && Arrays.equals(this.f17850b, zVar.f17850b);
    }

    public final int hashCode() {
        if (this.f17851c == 0) {
            this.f17851c = Arrays.hashCode(this.f17850b);
        }
        return this.f17851c;
    }
}
