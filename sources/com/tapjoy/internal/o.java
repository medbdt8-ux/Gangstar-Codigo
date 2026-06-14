package com.tapjoy.internal;

import java.util.Observable;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends Observable {
    @Override // java.util.Observable
    public final void notifyObservers() {
        setChanged();
        super.notifyObservers();
    }

    @Override // java.util.Observable
    public final void notifyObservers(Object obj) {
        setChanged();
        super.notifyObservers(obj);
    }
}
