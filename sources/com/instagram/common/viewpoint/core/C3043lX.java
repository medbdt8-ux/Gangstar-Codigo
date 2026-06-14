package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3043lX implements H9 {
    public static String[] A03 = {"omX6mlrNbYq0LGa8KWDQoDOxuY4Jaqsm", "5vCbKZ7gcP1deFubK5J3aMrnVGjcBeMu", "ozZJ4UCdXiLAsxGuZMu8vrfsyQyOy2Qr", "457YRIf4cJgVa", "48ELt3GeP9QgscGCGAyy0GBjQnf8y1ot", "nP9Rki4V9hDzJun2MpMPW2v7tMuO22BO", "splStgYzXsMDywgFYcc1GmuRRae3j1Zq", "jQwA1XKYR4HrKvDtyQbVDHffCNmVjAZf"};
    public static final HD A04 = new HD() { // from class: com.facebook.ads.redexgen.X.lY
        @Override // com.instagram.common.viewpoint.core.HD
        public final H9[] A5N() {
            return C3043lX.A00();
        }

        @Override // com.instagram.common.viewpoint.core.HD
        public final /* synthetic */ H9[] A5O(Uri uri, Map map) {
            return HC.A01(this, uri, map);
        }
    };
    public boolean A00;
    public final C3042lW A02 = new C3042lW();
    public final C15704v A01 = new C15704v(2786);

    public static /* synthetic */ H9[] A00() {
        return new H9[]{new C3043lX()};
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AAC(HA ha2) {
        this.A02.A5c(ha2, new LG(0, 1));
        ha2.A6O();
        ha2.AJ7(new C3109mn(-9223372036854775807L));
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final int AHL(InterfaceC3114ms interfaceC3114ms, HV hv) throws IOException {
        int i10 = interfaceC3114ms.read(this.A01.A0l(), 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.A01.A0f(0);
        this.A01.A0e(i10);
        if (!this.A00) {
            this.A02.AGq(0L, 4);
            this.A00 = true;
        }
        this.A02.A5A(this.A01);
        return 0;
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AHb() {
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AJ6(long j10, long j11) {
        this.A00 = false;
        this.A02.AJ5();
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final boolean AK5(InterfaceC3114ms interfaceC3114ms) throws IOException {
        C15704v c15704v = new C15704v(10);
        int i10 = 0;
        while (true) {
            interfaceC3114ms.AGt(c15704v.A0l(), 0, 10);
            c15704v.A0f(0);
            if (c15704v.A0K() != 4801587) {
                interfaceC3114ms.AIl();
                interfaceC3114ms.A47(i10);
                int i11 = i10;
                int startPosition = 0;
                while (true) {
                    interfaceC3114ms.AGt(c15704v.A0l(), 0, 6);
                    c15704v.A0f(0);
                    int headerPosition = c15704v.A0M();
                    if (headerPosition != 2935) {
                        startPosition = 0;
                        interfaceC3114ms.AIl();
                        i11++;
                        int headerPosition2 = i11 - i10;
                        if (headerPosition2 >= 8192) {
                            return false;
                        }
                        interfaceC3114ms.A47(i11);
                    } else {
                        startPosition++;
                        if (startPosition >= 4) {
                            return true;
                        }
                        int headerPosition3 = AbstractC1858Gr.A05(c15704v.A0l());
                        if (headerPosition3 == -1) {
                            return false;
                        }
                        interfaceC3114ms.A47(headerPosition3 - 6);
                    }
                }
            } else {
                c15704v.A0g(3);
                int length = c15704v.A0H();
                i10 += length + 10;
                String[] strArr = A03;
                if (strArr[2].charAt(6) == strArr[0].charAt(6)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[2] = "eBRvK0YAHsHMNfInXbOwvDfd4dSG53RM";
                strArr2[0] = "womotRNroMOUij9xAXX8qTzQtzDZBBtc";
                interfaceC3114ms.A47(length);
            }
        }
    }
}
