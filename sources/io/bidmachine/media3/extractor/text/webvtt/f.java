package io.bidmachine.media3.extractor.text.webvtt;

import android.text.TextUtils;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.LegacySubtitleUtil;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements SubtitleParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f62450a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f62451b = new b();

    private static int a(v vVar) {
        int i10 = -1;
        int position = 0;
        while (i10 == -1) {
            position = vVar.getPosition();
            String line = vVar.readLine();
            i10 = line == null ? 0 : "STYLE".equals(line) ? 2 : line.startsWith("NOTE") ? 1 : 3;
        }
        vVar.setPosition(position);
        return i10;
    }

    private static void b(v vVar) {
        while (!TextUtils.isEmpty(vVar.readLine())) {
        }
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void parse(byte[] bArr, SubtitleParser.OutputOptions outputOptions, io.bidmachine.media3.common.util.h hVar) {
        super.parse(bArr, outputOptions, hVar);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        return super.parseToLegacySubtitle(bArr, i10, i11);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, io.bidmachine.media3.common.util.h hVar) {
        d cue;
        this.f62450a.reset(bArr, i11 + i10);
        this.f62450a.setPosition(i10);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.validateWebvttHeaderLine(this.f62450a);
            while (!TextUtils.isEmpty(this.f62450a.readLine())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iA = a(this.f62450a);
                if (iA == 0) {
                    LegacySubtitleUtil.toCuesWithTiming(new h(arrayList2), outputOptions, hVar);
                    return;
                }
                if (iA == 1) {
                    b(this.f62450a);
                } else if (iA == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f62450a.readLine();
                    arrayList.addAll(this.f62451b.parseBlock(this.f62450a));
                } else if (iA == 3 && (cue = WebvttCueParser.parseCue(this.f62450a, arrayList)) != null) {
                    arrayList2.add(cue);
                }
            }
        } catch (ParserException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
