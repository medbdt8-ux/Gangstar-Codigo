package io.bidmachine.media3.extractor.text.webvtt;

import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f62425a = new v();

    private static Cue a(v vVar, int i10) {
        CharSequence charSequenceP = null;
        Cue.b bVarN = null;
        while (i10 > 0) {
            Assertions.checkArgument(i10 >= 8, "Incomplete vtt cue box header found.");
            int i11 = vVar.readInt();
            int i12 = vVar.readInt();
            int i13 = i11 - 8;
            String strFromUtf8Bytes = Util.fromUtf8Bytes(vVar.getData(), vVar.getPosition(), i13);
            vVar.skipBytes(i13);
            i10 = (i10 - 8) - i13;
            if (i12 == 1937011815) {
                bVarN = WebvttCueParser.n(strFromUtf8Bytes);
            } else if (i12 == 1885436268) {
                charSequenceP = WebvttCueParser.p(null, strFromUtf8Bytes.trim(), Collections.emptyList());
            }
        }
        if (charSequenceP == null) {
            charSequenceP = "";
        }
        return bVarN != null ? bVarN.setText(charSequenceP).build() : WebvttCueParser.newCueForText(charSequenceP);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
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
        this.f62425a.reset(bArr, i11 + i10);
        this.f62425a.setPosition(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f62425a.bytesLeft() > 0) {
            Assertions.checkArgument(this.f62425a.bytesLeft() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int i12 = this.f62425a.readInt();
            if (this.f62425a.readInt() == 1987343459) {
                arrayList.add(a(this.f62425a, i12 - 8));
            } else {
                this.f62425a.skipBytes(i12 - 8);
            }
        }
        hVar.accept(new v8.d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
