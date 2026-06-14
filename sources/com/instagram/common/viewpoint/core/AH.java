package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class AH implements InterfaceC3259pF {
    public static byte[] A03;
    public final int A00;
    public final AbstractC15283d A01;
    public final InterfaceC3259pF A02;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{1, 3, 0, -12, -10, -10, -11, -32, 3, -27, -7, 3, 0, 8};
    }

    public AH(InterfaceC3259pF interfaceC3259pF, AbstractC15283d abstractC15283d, int i10) {
        this.A02 = (InterfaceC3259pF) AbstractC15473y.A01(interfaceC3259pF);
        AbstractC15473y.A01(abstractC15283d);
        this.A01 = null;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final void A43(InterfaceC15945t interfaceC15945t) {
        AbstractC15473y.A01(interfaceC15945t);
        this.A02.A43(interfaceC15945t);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final Map<String, List<String>> A8t() {
        return this.A02.A8t();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final Uri A9P() {
        return this.A02.A9P();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final long AGi(C15835i c15835i) throws IOException {
        throw new NullPointerException(A00(0, 14, 104));
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3259pF
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15032c
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        throw new NullPointerException(A00(0, 14, 104));
    }
}
