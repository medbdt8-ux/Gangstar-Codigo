package b8;

import io.bidmachine.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes9.dex */
final class b extends v8.g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SubtitleParser f4944p;

    public b(String str, SubtitleParser subtitleParser) {
        super(str);
        this.f4944p = subtitleParser;
    }

    @Override // v8.g
    protected v8.h u(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f4944p.reset();
        }
        return this.f4944p.parseToLegacySubtitle(bArr, 0, i10);
    }
}
