package com.mbridge.msdk.tracker.network.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Comparator<byte[]> f45815e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f45816a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<byte[]> f45817b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45818c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45819d;

    class a implements Comparator<byte[]> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public c(int i10) {
        this.f45819d = i10;
    }

    public synchronized byte[] a(int i10) {
        for (int i11 = 0; i11 < this.f45817b.size(); i11++) {
            byte[] bArr = this.f45817b.get(i11);
            if (bArr.length >= i10) {
                this.f45818c -= bArr.length;
                this.f45817b.remove(i11);
                this.f45816a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i10];
    }

    public synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f45819d) {
                this.f45816a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f45817b, bArr, f45815e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f45817b.add(iBinarySearch, bArr);
                this.f45818c += bArr.length;
                a();
            }
        }
    }

    private synchronized void a() {
        while (this.f45818c > this.f45819d) {
            byte[] bArrRemove = this.f45816a.remove(0);
            this.f45817b.remove(bArrRemove);
            this.f45818c -= bArrRemove.length;
        }
    }
}
