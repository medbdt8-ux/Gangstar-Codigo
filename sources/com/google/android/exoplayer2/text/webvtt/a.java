package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends z2.h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q f24192o;

    public a() {
        super("Mp4WebvttDecoder");
        this.f24192o = new q();
    }

    private static z2.b u(q qVar, int i10) throws SubtitleDecoderException {
        CharSequence charSequenceP = null;
        b.C1140b c1140bN = null;
        while (i10 > 0) {
            if (i10 < 8) {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
            int i11 = qVar.readInt();
            int i12 = qVar.readInt();
            int i13 = i11 - 8;
            String strFromUtf8Bytes = Util.fromUtf8Bytes(qVar.getData(), qVar.getPosition(), i13);
            qVar.skipBytes(i13);
            i10 = (i10 - 8) - i13;
            if (i12 == 1937011815) {
                c1140bN = WebvttCueParser.n(strFromUtf8Bytes);
            } else if (i12 == 1885436268) {
                charSequenceP = WebvttCueParser.p(null, strFromUtf8Bytes.trim(), Collections.emptyList());
            }
        }
        if (charSequenceP == null) {
            charSequenceP = "";
        }
        return c1140bN != null ? c1140bN.setText(charSequenceP).build() : WebvttCueParser.l(charSequenceP);
    }

    @Override // z2.h
    protected z2.i t(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        this.f24192o.reset(bArr, i10);
        ArrayList arrayList = new ArrayList();
        while (this.f24192o.bytesLeft() > 0) {
            if (this.f24192o.bytesLeft() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int i11 = this.f24192o.readInt();
            if (this.f24192o.readInt() == 1987343459) {
                arrayList.add(u(this.f24192o, i11 - 8));
            } else {
                this.f24192o.skipBytes(i11 - 8);
            }
        }
        return new b(arrayList);
    }
}
