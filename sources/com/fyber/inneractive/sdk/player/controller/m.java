package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.player.enums.b f16451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f16452b;

    public m(q qVar, com.fyber.inneractive.sdk.player.enums.b bVar) {
        this.f16452b = qVar;
        this.f16451a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        com.fyber.inneractive.sdk.player.enums.b bVar;
        try {
            try {
                Iterator it = this.f16452b.f16455b.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).a(this.f16451a);
                }
                bVar = this.f16451a;
            } catch (Exception e10) {
                if (IAlog.f18772a <= 3) {
                    q qVar2 = this.f16452b;
                    qVar2.getClass();
                    IAlog.a("%sonPlayerStateChanged callback threw an exception!", e10, IAlog.a(qVar2));
                }
                com.fyber.inneractive.sdk.player.enums.b bVar2 = this.f16451a;
                if (bVar2 != com.fyber.inneractive.sdk.player.enums.b.Idle && bVar2 != com.fyber.inneractive.sdk.player.enums.b.Error) {
                    return;
                }
                com.fyber.inneractive.sdk.util.v.a(this.f16452b.f16463j);
                qVar = this.f16452b;
                qVar.f16463j = null;
            }
            if (bVar == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar == com.fyber.inneractive.sdk.player.enums.b.Error) {
                com.fyber.inneractive.sdk.util.v.a(this.f16452b.f16463j);
                qVar = this.f16452b;
                qVar.f16463j = null;
                qVar.f16464k = null;
            }
        } catch (Throwable th) {
            com.fyber.inneractive.sdk.player.enums.b bVar3 = this.f16451a;
            if (bVar3 == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar3 == com.fyber.inneractive.sdk.player.enums.b.Error) {
                com.fyber.inneractive.sdk.util.v.a(this.f16452b.f16463j);
                q qVar3 = this.f16452b;
                qVar3.f16463j = null;
                qVar3.f16464k = null;
            }
            throw th;
        }
    }
}
