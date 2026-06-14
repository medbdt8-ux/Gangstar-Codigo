package com.fyber.inneractive.sdk.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class w2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f18545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e3 f18546c;

    public w2(e3 e3Var) {
        this.f18546c = e3Var;
        this.f18544a = e3Var.f18394b.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f18544a;
        if (i10 <= 0 || i10 > this.f18546c.f18394b.size()) {
            if (this.f18545b == null) {
                this.f18545b = this.f18546c.f18398f.entrySet().iterator();
            }
            if (!this.f18545b.hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f18545b == null) {
            this.f18545b = this.f18546c.f18398f.entrySet().iterator();
        }
        if (this.f18545b.hasNext()) {
            if (this.f18545b == null) {
                this.f18545b = this.f18546c.f18398f.entrySet().iterator();
            }
            return (Map.Entry) this.f18545b.next();
        }
        List list = this.f18546c.f18394b;
        int i10 = this.f18544a - 1;
        this.f18544a = i10;
        return (Map.Entry) list.get(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
