package io.odeeo.internal.n;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.i;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    void binaryElement(int i10, int i11, i iVar) throws IOException;

    void endMasterElement(int i10) throws g0;

    void floatElement(int i10, double d10) throws g0;

    int getElementType(int i10);

    void integerElement(int i10, long j10) throws g0;

    boolean isLevel1Element(int i10);

    void startMasterElement(int i10, long j10, long j11) throws g0;

    void stringElement(int i10, String str) throws g0;
}
