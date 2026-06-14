package io.bidmachine.media3.exoplayer.drm;

import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public final class v implements q7.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f59335d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f59336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f59337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59338c;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        /*
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = android.os.Build.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            java.lang.String r1 = "AFTB"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            io.bidmachine.media3.exoplayer.drm.v.f59335d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.drm.v.<clinit>():void");
    }

    public v(UUID uuid, byte[] bArr) {
        this(uuid, bArr, false);
    }

    @Deprecated
    public v(UUID uuid, byte[] bArr, boolean z10) {
        this.f59336a = uuid;
        this.f59337b = bArr;
        this.f59338c = z10;
    }
}
