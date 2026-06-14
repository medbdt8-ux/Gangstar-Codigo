package com.fyber.inneractive.sdk.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18380a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f18382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f18383d;

    public c3(e3 e3Var) {
        this.f18383d = e3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f18380a + 1 < this.f18383d.f18394b.size()) {
            return true;
        }
        if (!this.f18383d.f18395c.isEmpty()) {
            if (this.f18382c == null) {
                this.f18382c = this.f18383d.f18395c.entrySet().iterator();
            }
            if (this.f18382c.hasNext()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f18381b = true;
        int i10 = this.f18380a + 1;
        this.f18380a = i10;
        if (i10 < this.f18383d.f18394b.size()) {
            return (Map.Entry) this.f18383d.f18394b.get(this.f18380a);
        }
        if (this.f18382c == null) {
            this.f18382c = this.f18383d.f18395c.entrySet().iterator();
        }
        return (Map.Entry) this.f18382c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f18381b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f18381b = false;
        e3 e3Var = this.f18383d;
        int i10 = e3.f18392h;
        e3Var.a();
        if (this.f18380a >= this.f18383d.f18394b.size()) {
            if (this.f18382c == null) {
                this.f18382c = this.f18383d.f18395c.entrySet().iterator();
            }
            this.f18382c.remove();
            return;
        }
        e3 e3Var2 = this.f18383d;
        int i11 = this.f18380a;
        this.f18380a = i11 - 1;
        e3Var2.a();
        Object obj = ((b3) e3Var2.f18394b.remove(i11)).f18376b;
        if (e3Var2.f18395c.isEmpty()) {
            return;
        }
        Iterator it = e3Var2.c().entrySet().iterator();
        e3Var2.f18394b.add(new b3(e3Var2, (Map.Entry) it.next()));
        it.remove();
    }
}
