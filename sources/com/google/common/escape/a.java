package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[][] f27447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char f27449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f27450e;

    protected a(Map map, char c10, char c11) {
        this(ArrayBasedEscaperMap.create(map), c10, c11);
    }

    @Override // com.google.common.escape.b
    protected final char[] a(char c10) {
        char[] cArr;
        if (c10 < this.f27448c && (cArr = this.f27447b[c10]) != null) {
            return cArr;
        }
        if (c10 < this.f27449d || c10 > this.f27450e) {
            return d(c10);
        }
        return null;
    }

    protected abstract char[] d(char c10);

    @Override // com.google.common.escape.b, j3.b
    public final String escape(String str) {
        Preconditions.checkNotNull(str);
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ((cCharAt < this.f27448c && this.f27447b[cCharAt] != null) || cCharAt > this.f27450e || cCharAt < this.f27449d) {
                return b(str, i10);
            }
        }
        return str;
    }

    protected a(ArrayBasedEscaperMap arrayBasedEscaperMap, char c10, char c11) {
        Preconditions.checkNotNull(arrayBasedEscaperMap);
        char[][] cArrB = arrayBasedEscaperMap.b();
        this.f27447b = cArrB;
        this.f27448c = cArrB.length;
        if (c11 < c10) {
            c11 = 0;
            c10 = 65535;
        }
        this.f27449d = c10;
        this.f27450e = c11;
    }
}
