package com.instagram.common.viewpoint.core;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C16849n extends AbstractC3178nv implements DI {
    public long A00;
    public InterfaceC15945t A01;
    public InterfaceC3004ku<InterfaceExecutorC1817Fb> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final AnonymousClass32 A07;
    public final C3312q7 A08;
    public final C5Y A09;
    public final A6 A0A;
    public final DC A0B;
    public final FF A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ku != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization("Allow for passing a new drmSessionManager")
    public C16849n(C3312q7 c3312q7, C5Y c5y, DC dc2, A6 a62, FF ff, int i10, InterfaceC3004ku<InterfaceExecutorC1817Fb> interfaceC3004ku) {
        this.A07 = (AnonymousClass32) AbstractC15473y.A01(c3312q7.A03);
        this.A08 = c3312q7;
        this.A09 = c5y;
        this.A0B = dc2;
        this.A0A = a62 == null ? A6.A00 : a62;
        this.A0C = ff;
        this.A06 = i10;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = interfaceC3004ku;
    }

    private void A00() {
        final Timeline c16839m = new C16839m(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C9t(c16839m) { // from class: com.facebook.ads.redexgen.X.1e
                @Override // com.instagram.common.viewpoint.core.C9t, com.facebook.ads.androidx.media3.common.Timeline
                public final C3290pl A0I(int i10, C3290pl c3290pl, boolean z10) {
                    super.A0I(i10, c3290pl, z10);
                    c3290pl.A05 = true;
                    return c3290pl;
                }

                @Override // com.instagram.common.viewpoint.core.C9t, com.facebook.ads.androidx.media3.common.Timeline
                public final C3288pj A0L(int i10, C3288pj c3288pj, long j10) {
                    super.A0L(i10, c3288pj, j10);
                    c3288pj.A0F = true;
                    return c3288pj;
                }
            };
            c16839m = timeline;
        }
        A05(c16839m);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3178nv
    public final void A09() {
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC3178nv
    public final void A0A(InterfaceC15945t interfaceC15945t) {
        this.A01 = interfaceC15945t;
        this.A0A.AH4();
        this.A0A.AJe((Looper) AbstractC15473y.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1761Cx
    @MetaExoPlayerCustomization("PlayerId needs to be set")
    public final InterfaceC3172np A5W(C3171no c3171no, F0 f02, long j10) {
        InterfaceExecutorC1817Fb interfaceExecutorC1817Fb;
        InterfaceC3259pF interfaceC3259pFA5I = this.A09.A5I();
        if (this.A01 != null) {
            interfaceC3259pFA5I.A43(this.A01);
        }
        Uri uri = this.A07.A00;
        DD ddA5X = this.A0B.A5X(C8O.A03);
        A6 a62 = this.A0A;
        A1 a1A01 = A01(c3171no);
        FF ff = this.A0C;
        D8 d8A02 = A02(c3171no);
        String str = this.A07.A04;
        int i10 = this.A06;
        if (this.A02 != null) {
            interfaceExecutorC1817Fb = this.A02.get();
        } else {
            interfaceExecutorC1817Fb = null;
        }
        return new C16869p(uri, interfaceC3259pFA5I, ddA5X, a62, a1A01, ff, d8A02, this, f02, str, i10, interfaceExecutorC1817Fb);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1761Cx
    public final void ACT() {
    }

    @Override // com.instagram.common.viewpoint.core.DI
    public final void AG0(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.A00;
        }
        if (!this.A04 && this.A00 == j10 && this.A05 == z10 && this.A03 == z11) {
            return;
        }
        this.A00 = j10;
        this.A05 = z10;
        this.A03 = z11;
        this.A04 = false;
        A00();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1761Cx
    public final void AHk(InterfaceC3172np interfaceC3172np) {
        ((C16869p) interfaceC3172np).A0a();
    }
}
