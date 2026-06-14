package com.fyber.inneractive.sdk.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18450a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f18452c;

    public l(s sVar) {
        this.f18452c = sVar;
        this.f18451b = sVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18450a < this.f18451b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f18450a;
        if (i10 >= this.f18451b) {
            throw new NoSuchElementException();
        }
        this.f18450a = i10 + 1;
        return Byte.valueOf(this.f18452c.d(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
