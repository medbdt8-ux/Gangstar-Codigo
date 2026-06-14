package com.tapjoy.internal;

import java.util.ArrayList;
import java.util.Observable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f53355a = new ArrayList();

    @Override // java.util.Observable
    public final void setChanged() {
        super.setChanged();
        notifyObservers();
    }
}
