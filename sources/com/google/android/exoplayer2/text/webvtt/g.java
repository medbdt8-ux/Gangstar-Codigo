package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends z2.h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q f24218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c f24219p;

    public g() {
        super("WebvttDecoder");
        this.f24218o = new q();
        this.f24219p = new c();
    }

    private static int u(q qVar) {
        int i10 = -1;
        int position = 0;
        while (i10 == -1) {
            position = qVar.getPosition();
            String line = qVar.readLine();
            i10 = line == null ? 0 : "STYLE".equals(line) ? 2 : line.startsWith("NOTE") ? 1 : 3;
        }
        qVar.setPosition(position);
        return i10;
    }

    private static void v(q qVar) {
        while (!TextUtils.isEmpty(qVar.readLine())) {
        }
    }

    @Override // z2.h
    protected z2.i t(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException {
        e cue;
        this.f24218o.reset(bArr, i10);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.validateWebvttHeaderLine(this.f24218o);
            while (!TextUtils.isEmpty(this.f24218o.readLine())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iU = u(this.f24218o);
                if (iU == 0) {
                    return new i(arrayList2);
                }
                if (iU == 1) {
                    v(this.f24218o);
                } else if (iU == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.f24218o.readLine();
                    arrayList.addAll(this.f24219p.parseBlock(this.f24218o));
                } else if (iU == 3 && (cue = WebvttCueParser.parseCue(this.f24218o, arrayList)) != null) {
                    arrayList2.add(cue);
                }
            }
        } catch (ParserException e10) {
            throw new SubtitleDecoderException(e10);
        }
    }
}
