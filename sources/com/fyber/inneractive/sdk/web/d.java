package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f18874a;

    public d(i1 i1Var) {
        this.f18874a = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f18874a;
        if (iVar.f18912k) {
            IAlog.a("No user web action detected for : %s blocking.", iVar.f18913l);
            i iVar2 = this.f18874a;
            String strC = iVar2.f18913l.c();
            String strA = this.f18874a.f18913l.a();
            j1 j1Var = iVar2.f18908g;
            if (j1Var != null) {
                j1Var.a(strC, strA);
            }
            this.f18874a.f18913l.b();
            this.f18874a.i();
        } else {
            IAlog.a("User web action detected for: %s", iVar.f18913l);
            this.f18874a.f18913l.d();
        }
        this.f18874a.f18913l = null;
    }
}
