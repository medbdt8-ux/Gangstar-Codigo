package io.bidmachine.media3.extractor.flv;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;

/* JADX INFO: loaded from: classes9.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final k f61674a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(k kVar) {
        this.f61674a = kVar;
    }

    protected abstract boolean a(v vVar);

    protected abstract boolean b(v vVar, long j10);

    public final boolean consume(v vVar, long j10) throws ParserException {
        return a(vVar) && b(vVar, j10);
    }

    public abstract void seek();
}
