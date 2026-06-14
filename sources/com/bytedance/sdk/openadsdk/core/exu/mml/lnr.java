package com.bytedance.sdk.openadsdk.core.exu.mml;

import com.bykv.vk.openvk.qdl.qdl.ud.lnr.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k0.a;

/* JADX INFO: loaded from: classes4.dex */
public class lnr extends b {
    private final qdl mml;
    private final List<ud> qdl = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private int f12788ud = 1;
    private int lnr = 1;

    public interface ud extends a.InterfaceC1062a {
        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void lnr(a aVar);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void mml(a aVar);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void mzz(a aVar);

        void qdl(int i10, int i11);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, int i10);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, int i10, int i11);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, int i10, int i11, int i12);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, long j10);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, long j10, long j11);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar2);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void qdl(a aVar, boolean z10);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void ud(a aVar);

        @Override // k0.a.InterfaceC1062a
        /* synthetic */ void ud(a aVar, int i10);
    }

    public lnr() {
        qdl qdlVar = new qdl();
        this.mml = qdlVar;
        super.qdl(qdlVar);
        qdl(500);
    }

    static /* synthetic */ int qdl(lnr lnrVar) {
        int i10 = lnrVar.lnr;
        lnrVar.lnr = i10 + 1;
        return i10;
    }

    public int aaj() {
        return this.lnr;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.b
    public long jtx() {
        return super.jtx() * ((long) this.f12788ud);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.b
    public long yt() {
        long jYt = super.yt();
        return this.f12788ud == 1 ? jYt : jYt + (((long) (this.lnr - 1)) * super.jtx());
    }

    private class qdl implements a.InterfaceC1062a {
        private qdl() {
        }

        @Override // k0.a.InterfaceC1062a
        public void lnr(a aVar) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).lnr(aVar);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void mml(a aVar) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).mml(aVar);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void mzz(a aVar) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).mzz(aVar);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar) {
            lnr.qdl(lnr.this);
            if (lnr.this.lnr > lnr.this.f12788ud) {
                Iterator it = lnr.this.qdl.iterator();
                while (it.hasNext()) {
                    ((ud) it.next()).qdl(aVar);
                }
            } else {
                Iterator it2 = lnr.this.qdl.iterator();
                while (it2.hasNext()) {
                    ((ud) it2.next()).qdl(lnr.this.lnr, lnr.this.f12788ud);
                }
                lnr.this.tvp();
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void ud(a aVar) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).ud(aVar);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void ud(a aVar, int i10) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).ud(aVar, i10);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, long j10) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, j10);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar2) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, aVar2);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, boolean z10) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, z10);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, int i10, int i11) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, i10, i11);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, int i10, int i11, int i12) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, i10, i11, i12);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, int i10) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, i10);
            }
        }

        @Override // k0.a.InterfaceC1062a
        public void qdl(a aVar, long j10, long j11) {
            Iterator it = lnr.this.qdl.iterator();
            while (it.hasNext()) {
                ((ud) it.next()).qdl(aVar, j10, j11);
            }
        }
    }

    public void lnr(int i10) {
        this.f12788ud = Math.max(1, i10);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.b
    public void qdl(a.InterfaceC1062a interfaceC1062a) {
        if (!(interfaceC1062a instanceof ud)) {
            super.qdl(interfaceC1062a);
        } else {
            if (this.qdl.contains(interfaceC1062a)) {
                return;
            }
            this.qdl.add((ud) interfaceC1062a);
        }
    }
}
