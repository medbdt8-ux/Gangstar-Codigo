package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractExpandedDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r3.a f30701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f30702b;

    AbstractExpandedDecoder(r3.a aVar) {
        this.f30701a = aVar;
        this.f30702b = new q(aVar);
    }

    public static AbstractExpandedDecoder createDecoder(r3.a aVar) {
        if (aVar.get(1)) {
            return new g(aVar);
        }
        if (!aVar.get(2)) {
            return new j(aVar);
        }
        int iG = q.g(aVar, 1, 4);
        if (iG == 4) {
            return new a(aVar);
        }
        if (iG == 5) {
            return new b(aVar);
        }
        int iG2 = q.g(aVar, 1, 5);
        if (iG2 == 12) {
            return new c(aVar);
        }
        if (iG2 == 13) {
            return new d(aVar);
        }
        switch (q.g(aVar, 1, 7)) {
            case 56:
                return new e(aVar, "310", "11");
            case 57:
                return new e(aVar, "320", "11");
            case 58:
                return new e(aVar, "310", "13");
            case 59:
                return new e(aVar, "320", "13");
            case 60:
                return new e(aVar, "310", "15");
            case 61:
                return new e(aVar, "320", "15");
            case 62:
                return new e(aVar, "310", "17");
            case 63:
                return new e(aVar, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: " + aVar);
        }
    }

    protected final q a() {
        return this.f30702b;
    }

    protected final r3.a b() {
        return this.f30701a;
    }

    public abstract String parseInformation() throws NotFoundException, FormatException;
}
