package com.instagram.common.viewpoint.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3050le implements InterfaceC1927Jj {
    public static String[] A02 = {"HEj97KvUnOVi99GyCemBfj1IlRVMCYKa", "bKpF78P6yplIZiN4oLHJNmT5FnU1SEKu", "7Sc49g8U0pFUCwWrHEqt4gm3cHokAbZL", "cD1aak7SOkYBFQ5WYMuE6fCzYSMr5rzP", "nFSB3U7GisPQJq8UC8oIR6SGnDGaOjWF", "F8IIvOctPHFdHQL4x7ywQ6I9IFbldSVz", "cjwMlxT4uAsHz8zserTiMsrkd8r9G7hR", "hk7t5bmYHUtAqM49rcYSiap2RmT4cwS9"};
    public final List<Long> A00;
    public final List<List<C3273pT>> A01;

    public C3050le(List<List<C3273pT>> list, List<Long> cueTimesUs) {
        this.A01 = list;
        this.A00 = cueTimesUs;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final List<C3273pT> A7X(long j10) {
        int iA0H = C5C.A0H(this.A00, Long.valueOf(j10), true, false);
        if (iA0H == -1) {
            return Collections.emptyList();
        }
        List<C3273pT> list = this.A01.get(iA0H);
        if (A02[7].charAt(14) == 'Q') {
            throw new RuntimeException();
        }
        A02[7] = "T22AU4Idz2xqABMljk02WspyVqHPQCmG";
        return list;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final long A83(int i10) {
        boolean z10 = true;
        AbstractC15473y.A07(i10 >= 0);
        if (i10 >= this.A00.size()) {
            z10 = false;
        }
        AbstractC15473y.A07(z10);
        return this.A00.get(i10).longValue();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final int A84() {
        return this.A00.size();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final int A8a(long j10) {
        int iA0G = C5C.A0G(this.A00, Long.valueOf(j10), false, false);
        int index = this.A00.size();
        if (iA0G < index) {
            return iA0G;
        }
        return -1;
    }
}
