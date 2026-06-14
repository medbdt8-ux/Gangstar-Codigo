package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final h f22065a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(h hVar) {
        this.f22065a = hVar;
    }

    protected abstract boolean a(q qVar);

    protected abstract boolean b(q qVar, long j10);

    public final boolean consume(q qVar, long j10) throws ParserException {
        return a(qVar) && b(qVar, j10);
    }

    public abstract void seek();
}
