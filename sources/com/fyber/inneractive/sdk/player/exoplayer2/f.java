package com.fyber.inneractive.sdk.player.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.fyber.inneractive.sdk.player.controller.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f17574a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Looper looper) {
        super(looper);
        this.f17574a = gVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        g gVar = this.f17574a;
        gVar.getClass();
        switch (message.what) {
            case 0:
                gVar.f17586l--;
                return;
            case 1:
                gVar.f17584j = message.arg1;
                Iterator it = gVar.f17579e.iterator();
                while (it.hasNext()) {
                    ((b0) it.next()).a(gVar.f17584j, gVar.f17583i);
                }
                return;
            case 2:
                Iterator it2 = gVar.f17579e.iterator();
                while (it2.hasNext()) {
                    ((b0) it2.next()).getClass();
                }
                return;
            case 3:
                if (gVar.f17586l == 0) {
                    com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVar = (com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j) message.obj;
                    gVar.f17582h = true;
                    z zVar = jVar.f17869a;
                    gVar.f17589o = jVar.f17870b;
                    com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i iVar = gVar.f17575a;
                    Object obj = jVar.f17871c;
                    ((com.fyber.inneractive.sdk.player.exoplayer2.trackselection.g) iVar).getClass();
                    Iterator it3 = gVar.f17579e.iterator();
                    while (it3.hasNext()) {
                        ((b0) it3.next()).getClass();
                    }
                    return;
                }
                return;
            case 4:
                int i10 = gVar.f17585k - 1;
                gVar.f17585k = i10;
                if (i10 == 0) {
                    gVar.f17591q = (i) message.obj;
                    if (message.arg1 != 0) {
                        Iterator it4 = gVar.f17579e.iterator();
                        while (it4.hasNext()) {
                            ((b0) it4.next()).getClass();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (gVar.f17585k == 0) {
                    gVar.f17591q = (i) message.obj;
                    Iterator it5 = gVar.f17579e.iterator();
                    while (it5.hasNext()) {
                        ((b0) it5.next()).getClass();
                    }
                    return;
                }
                return;
            case 6:
                k kVar = (k) message.obj;
                gVar.f17585k -= kVar.f17622d;
                if (gVar.f17586l == 0) {
                    gVar.f17587m = kVar.f17619a;
                    gVar.f17588n = kVar.f17620b;
                    gVar.f17591q = kVar.f17621c;
                    Iterator it6 = gVar.f17579e.iterator();
                    while (it6.hasNext()) {
                        ((b0) it6.next()).getClass();
                    }
                    return;
                }
                return;
            case 7:
                s sVar = (s) message.obj;
                if (gVar.f17590p.equals(sVar)) {
                    return;
                }
                gVar.f17590p = sVar;
                Iterator it7 = gVar.f17579e.iterator();
                while (it7.hasNext()) {
                    ((b0) it7.next()).getClass();
                }
                return;
            case 8:
                d dVar = (d) message.obj;
                for (b0 b0Var : gVar.f17579e) {
                    com.fyber.inneractive.sdk.player.controller.f fVar = (com.fyber.inneractive.sdk.player.controller.f) b0Var.f16417a.get();
                    if (fVar != null && (dVar.getCause() instanceof com.fyber.inneractive.sdk.player.exoplayer2.audio.n) && (b0Var.f16418b || (fVar.D && fVar.A))) {
                        fVar.f16435v = true;
                        g gVar2 = fVar.f16432s;
                        if (gVar2 != null) {
                            gVar2.f17578d.d();
                            gVar2.f17577c.removeCallbacksAndMessages(null);
                            fVar.f16432s = null;
                        }
                        fVar.a(false);
                        fVar.a(fVar.C);
                        fVar.f16462i.post(new com.fyber.inneractive.sdk.player.controller.k(fVar, false));
                    } else if (fVar == null || !fVar.A || b0Var.f16418b || !com.fyber.inneractive.sdk.player.cache.n.f16406f.f16409c || !com.fyber.inneractive.sdk.util.s.a() || fVar.E >= fVar.f16429p) {
                        com.fyber.inneractive.sdk.player.mediaplayer.o oVar = new com.fyber.inneractive.sdk.player.mediaplayer.o(dVar, dVar.getCause() == null ? "empty" : dVar.getCause().getMessage());
                        IAlog.a("%sonPlayerError called with %s for sendErrorState", b0Var.a(), oVar);
                        com.fyber.inneractive.sdk.player.controller.f fVar2 = (com.fyber.inneractive.sdk.player.controller.f) com.fyber.inneractive.sdk.util.v.a(b0Var.f16417a);
                        if (fVar2 != null) {
                            fVar2.a(com.fyber.inneractive.sdk.player.enums.b.Error);
                            IAlog.a("%sonPlayerError called with: %s for onPlayerError", IAlog.a(fVar2), oVar);
                            fVar2.f16462i.post(new com.fyber.inneractive.sdk.player.controller.j(fVar2, oVar));
                            fVar2.k();
                        }
                    } else {
                        g gVar3 = fVar.f16432s;
                        if (gVar3 != null) {
                            gVar3.f17578d.d();
                            gVar3.f17577c.removeCallbacksAndMessages(null);
                            fVar.f16432s = null;
                        }
                        fVar.a(true);
                        fVar.a(fVar.C);
                        fVar.E++;
                        fVar.f16462i.post(new com.fyber.inneractive.sdk.player.controller.k(fVar, true));
                    }
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
