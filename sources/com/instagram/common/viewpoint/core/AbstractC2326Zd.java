package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdClosedListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC2326Zd extends FrameLayout {
    public static String[] A0E = {"5RNIIKEidNz4CxH4JgV5654XoKm2WCRJ", "1p9zA", "TyFhTVOKfwCiarLUW0", "qGg1KSsP6zNQFhXHIMmjZGXDOHal5qmq", "ysvkaelauuCqE6L7ICudiIGq1Ejo0wOd", "BlsqFJOSCgQfST", "dpiEaUs9Aor9er1WGZ", "tfv9H94"};
    public int A00;
    public AdClosedListener A01;
    public EnumC2055Oi A02;
    public C2056Oj A03;
    public C2057Ok A04;
    public InterfaceC2325Zc A05;
    public final C2053Og A06;
    public final C2763gi A07;
    public final VA A08;
    public final InterfaceC2304Yh A09;
    public final InterfaceC2305Yi A0A;
    public final String A0B;
    public final C2033Nm A0C;
    public final InterfaceC2328Zf A0D;

    public abstract void A0O();

    public abstract void A0P();

    public abstract void A0R(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi);

    public abstract boolean A0S();

    public AbstractC2326Zd(C2763gi c2763gi, VA va2, String str) {
        this(c2763gi, va2, str, null, null, null);
    }

    public AbstractC2326Zd(C2763gi c2763gi, VA va2, String str, C2033Nm c2033Nm, InterfaceC2305Yi interfaceC2305Yi, InterfaceC2304Yh interfaceC2304Yh) {
        super(c2763gi);
        this.A00 = 0;
        this.A02 = EnumC2055Oi.A05;
        this.A04 = null;
        this.A0D = new MF(this);
        this.A07 = c2763gi;
        this.A08 = va2;
        this.A0A = interfaceC2305Yi;
        this.A09 = interfaceC2304Yh;
        this.A0B = str;
        this.A0C = c2033Nm;
        this.A06 = AbstractC2054Oh.A00(this.A07.A02());
    }

    public static /* synthetic */ int A02(AbstractC2326Zd abstractC2326Zd) {
        int i10 = abstractC2326Zd.A00;
        abstractC2326Zd.A00 = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int A03(AbstractC2326Zd abstractC2326Zd) {
        int i10 = abstractC2326Zd.A00;
        abstractC2326Zd.A00 = i10 - 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E() {
        if (this.A03.A0A()) {
            this.A08.AB3(this.A0B, this.A03.A02());
            this.A03.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F() {
        this.A04 = null;
        this.A03.A05();
        A0O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(C2057Ok c2057Ok) {
        this.A03.A08(this.A02);
        A0Q(c2057Ok, this.A02);
        N8.A01(this.A07).A0L();
        if (A0S()) {
            A0E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C2057Ok c2057Ok) {
        this.A04 = c2057Ok;
        this.A03.A09(this.A02, this.A00);
        A0R(c2057Ok, this.A02);
    }

    public final void A0M() {
        A0E();
    }

    public final void A0N() {
        this.A03 = new C2056Oj(new VI(this.A0B, this.A08));
        if (this.A0A != null) {
            InterfaceC2305Yi interfaceC2305Yi = this.A0A;
            if (A0E[0].charAt(22) == 'O') {
                throw new RuntimeException();
            }
            A0E[7] = "FLAi4P2";
            interfaceC2305Yi.AFA(true);
        }
        if (this.A05 != null) {
            this.A05.ACs();
        }
        A0F();
    }

    public void A0Q(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi) {
        if (this.A01 != null) {
            this.A07.A0F().ABV();
            this.A01.onAdClosed();
        }
    }

    public void setAdReportingCallbackListener(InterfaceC2325Zc interfaceC2325Zc) {
        this.A05 = interfaceC2325Zc;
    }

    public void setOnAdClosedListener(AdClosedListener adClosedListener) {
        this.A01 = adClosedListener;
    }
}
