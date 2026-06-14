package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class AG implements InterfaceC3259pF {
    public static String[] A04 = {"DnWOFrWNtrruVDlZPcn7mSzqB1u3fyA1", "4khCAmOyD7V9Z9fo", "Y1he90jrlOSSnjRb2RN33xbae", "sN3uyyiAo7qwm0FA39xGDer", "C", "MIilbOvYRfmfRo2RH", "W4KUp4d37G5W3qTHHFYFOJnsXzg3Y9", "7BjcD7lz4UoePoP5n6bqbpOg1qjeNk3c"};
    public long A00;
    public Uri A01 = Uri.EMPTY;
    public Map<String, List<String>> A02 = Collections.emptyMap();
    public final InterfaceC3259pF A03;

    public AG(InterfaceC3259pF interfaceC3259pF) {
        this.A03 = (InterfaceC3259pF) AbstractC15473y.A01(interfaceC3259pF);
    }

    public final long A00() {
        return this.A00;
    }

    public final Uri A01() {
        return this.A01;
    }

    public final Map<String, List<String>> A02() {
        return this.A02;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final void A43(InterfaceC15945t interfaceC15945t) {
        AbstractC15473y.A01(interfaceC15945t);
        this.A03.A43(interfaceC15945t);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final Map<String, List<String>> A8t() {
        return this.A03.A8t();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final Uri A9P() {
        return this.A03.A9P();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final long AGi(C15835i c15835i) throws IOException {
        this.A01 = c15835i.A06;
        this.A02 = Collections.emptyMap();
        long jAGi = this.A03.AGi(c15835i);
        this.A01 = (Uri) AbstractC15473y.A01(A9P());
        this.A02 = A8t();
        return jAGi;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final void close() throws IOException {
        this.A03.close();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15032c
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.A03.read(bArr, i10, i11);
        if (i12 != -1) {
            long j10 = this.A00;
            long j11 = i12;
            String[] strArr = A04;
            String str = strArr[2];
            String str2 = strArr[1];
            int length = str.length();
            int bytesRead = str2.length();
            if (length == bytesRead) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[2] = "l8Xa62wp4MYShhMptlDz52jvD";
            strArr2[1] = "PdriuKYg1yn0hjm9";
            this.A00 = j10 + j11;
        }
        return i12;
    }
}
