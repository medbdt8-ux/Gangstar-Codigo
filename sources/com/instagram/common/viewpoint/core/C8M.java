package com.instagram.common.viewpoint.core;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class C8M implements InterfaceC3062lq {
    public static String[] A06 = {"A1ZwXb6JdBVxSPYV1ZzpyUVQy2gRfJA9", "vkvPFBYHwcZnb4NzphHjmgFJFbjiYwSo", "W7sj7Up3ABI8RZFTAAZOEHe7srfTkl57", "fls3PiASqtk6GqNgTZFqwBZFoYeyHn2V", "1yDmXHBn42mad7W8CPx8A7RWKYn1BqT7", "CjPJSc8sfbO2R56Y3Yx9Z137FYjSqvlb", "2KSypf5DjPiLYF3nQ7brfSsHONTUzR5A", "k5ePLg8NJJ"};
    public long A00;
    public long A01;
    public C1V A02;
    public final ArrayDeque<C1V> A03 = new ArrayDeque<>();
    public final ArrayDeque<C8P> A04;
    public final PriorityQueue<C1V> A05;

    public abstract C3053lh A0Z();

    public abstract void A0b(C8S c8s);

    public abstract boolean A0d();

    public C8M() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.A03.add(new C1V());
        }
        this.A04 = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            ArrayDeque<C8P> arrayDeque = this.A04;
            final AnonymousClass64 anonymousClass64 = new AnonymousClass64() { // from class: com.facebook.ads.redexgen.X.li
                @Override // com.instagram.common.viewpoint.core.AnonymousClass64
                public final void AHj(AbstractC3243oz abstractC3243oz) {
                    this.A00.A0c((C1U) abstractC3243oz);
                }
            };
            arrayDeque.add(new C8P(anonymousClass64) { // from class: com.facebook.ads.redexgen.X.1U
                public AnonymousClass64<C1U> A00;

                /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.64 != com.facebook.ads.androidx.media3.decoder.DecoderOutputBuffer$Owner<com.facebook.ads.androidx.media3.extractor.text.cea.CeaDecoder$CeaOutputBuffer> */
                {
                    this.A00 = anonymousClass64;
                }

                @Override // com.instagram.common.viewpoint.core.C8P, com.instagram.common.viewpoint.core.AbstractC3243oz
                public final void A0B() {
                    this.A00.AHj(this);
                }
            });
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0U(C1V c1v) {
        c1v.A0A();
        this.A03.add(c1v);
    }

    public final long A0V() {
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass60
    /* JADX INFO: renamed from: A0W, reason: merged with bridge method [inline-methods] */
    public C8S A5r() throws C3055lj {
        AbstractC15473y.A08(this.A02 == null);
        if (this.A03.isEmpty()) {
            return null;
        }
        this.A02 = this.A03.pollFirst();
        return this.A02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f7, code lost:
    
        return null;
     */
    @Override // com.instagram.common.viewpoint.core.AnonymousClass60
    /* JADX INFO: renamed from: A0X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.instagram.common.viewpoint.core.C8P A5t() throws com.instagram.common.viewpoint.core.C3055lj {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C8M.A5t():com.facebook.ads.redexgen.X.8P");
    }

    public final C8P A0Y() {
        return this.A04.pollFirst();
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass60
    /* JADX INFO: renamed from: A0a, reason: merged with bridge method [inline-methods] */
    public void AHJ(C8S c8s) throws C3055lj {
        AbstractC15473y.A07(c8s == this.A02);
        C1V c1v = (C1V) c8s;
        if (c1v.A04()) {
            A0U(c1v);
        } else {
            long j10 = this.A01;
            this.A01 = 1 + j10;
            c1v.A00 = j10;
            this.A05.add(c1v);
        }
        if (A06[7].length() != 10) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[0] = "rj1eyhsOe6SuoM1rYy40tvsoNCkJE80J";
        strArr[1] = "ibYLffFAaVDMN4cD1vowu1tbJEM8Lkom";
        this.A02 = null;
    }

    public final void A0c(C8P c8p) {
        c8p.A0A();
        this.A04.add(c8p);
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass60
    public void AHb() {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3062lq
    public void AJh(long j10) {
        this.A00 = j10;
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass60
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0U((C1V) C5C.A0f(this.A05.poll()));
        }
        if (this.A02 != null) {
            A0U(this.A02);
            this.A02 = null;
        }
    }
}
