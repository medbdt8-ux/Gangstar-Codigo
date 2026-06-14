package com.instagram.common.viewpoint.core;

import java.io.ByteArrayInputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3001kq implements InterfaceC1981Ll {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public C3001kq(byte[] bArr) {
        this.A01 = bArr;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1981Ll
    public final void AGj(int i10) throws C2998kn {
        this.A00 = new ByteArrayInputStream(this.A01);
        this.A00.skip(i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1981Ll
    public final void close() throws C2998kn {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1981Ll
    public final int length() throws C2998kn {
        return this.A01.length;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1981Ll
    public final int read(byte[] bArr) throws C2998kn {
        return this.A00.read(bArr, 0, bArr.length);
    }
}
