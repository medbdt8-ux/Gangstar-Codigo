package io.bidmachine.media3.extractor.mkv;

import io.bidmachine.media3.common.ParserException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void binaryElement(int i10, int i11, e8.f fVar) throws IOException;

    void endMasterElement(int i10) throws ParserException;

    void floatElement(int i10, double d10) throws ParserException;

    int getElementType(int i10);

    void integerElement(int i10, long j10) throws ParserException;

    boolean isLevel1Element(int i10);

    void startMasterElement(int i10, long j10, long j11) throws ParserException;

    void stringElement(int i10, String str) throws ParserException;
}
