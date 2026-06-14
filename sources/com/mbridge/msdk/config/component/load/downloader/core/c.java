package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes7.dex */
public class c extends FutureTask<h> implements Comparable<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f40813a;

    c(h hVar) {
        super(hVar, null);
        this.f40813a = hVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        h hVar = this.f40813a;
        com.mbridge.msdk.config.component.load.downloader.c cVar2 = hVar.f40869a;
        h hVar2 = cVar.f40813a;
        com.mbridge.msdk.config.component.load.downloader.c cVar3 = hVar2.f40869a;
        return cVar2 == cVar3 ? hVar.f40870b - hVar2.f40870b : cVar3.ordinal() - cVar2.ordinal();
    }
}
