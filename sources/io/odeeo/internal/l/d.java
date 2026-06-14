package io.odeeo.internal.l;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.x;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f72958a;

    public static final class a extends g0 {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    public d(x xVar) {
        this.f72958a = xVar;
    }

    public abstract boolean a(io.odeeo.internal.s0.x xVar) throws g0;

    public abstract boolean a(io.odeeo.internal.s0.x xVar, long j10) throws g0;

    public final boolean consume(io.odeeo.internal.s0.x xVar, long j10) throws g0 {
        return a(xVar) && a(xVar, j10);
    }

    public abstract void seek();
}
