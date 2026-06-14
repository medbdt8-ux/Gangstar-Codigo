package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import i2.u1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(18)
public final class FrameworkMediaDrm implements t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t.g f21869d = new t.g() { // from class: com.google.android.exoplayer2.drm.w
        @Override // com.google.android.exoplayer2.drm.t.g
        public final t acquireExoMediaDrm(UUID uuid) {
            return FrameworkMediaDrm.p(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f21870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f21871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21872c;

    @RequiresApi(31)
    private static class Api31 {
        @DoNotInline
        public static boolean requiresSecureDecoder(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        @DoNotInline
        public static void setLogSessionIdOnMediaDrmSession(MediaDrm mediaDrm, byte[] bArr, u1 u1Var) {
            LogSessionId logSessionId = u1Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            androidx.media3.exoplayer.drm.v.a(Assertions.checkNotNull(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionId);
        }
    }

    private FrameworkMediaDrm(UUID uuid) {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(!C.f21023b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f21870a = uuid;
        MediaDrm mediaDrm = new MediaDrm(j(uuid));
        this.f21871b = mediaDrm;
        this.f21872c = 1;
        if (C.f21025d.equals(uuid) && q()) {
            k(mediaDrm);
        }
    }

    private static byte[] e(byte[] bArr) {
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(bArr);
        int littleEndianInt = qVar.readLittleEndianInt();
        short littleEndianShort = qVar.readLittleEndianShort();
        short littleEndianShort2 = qVar.readLittleEndianShort();
        if (littleEndianShort != 1 || littleEndianShort2 != 1) {
            Log.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short littleEndianShort3 = qVar.readLittleEndianShort();
        Charset charset = com.google.common.base.a.f26139e;
        String string = qVar.readString(littleEndianShort3, charset);
        if (string.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = string.indexOf("</DATA>");
        if (iIndexOf == -1) {
            Log.w("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = string.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + string.substring(iIndexOf);
        int i10 = littleEndianInt + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(littleEndianShort);
        byteBufferAllocate.putShort(littleEndianShort2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private static String f(String str) {
        return "<LA_URL>https://x</LA_URL>".equals(str) ? "" : (Util.f25287a == 33 && "https://default.url".equals(str)) ? "" : str;
    }

    private static byte[] g(UUID uuid, byte[] bArr) {
        return C.f21024c.equals(uuid) ? ClearKeyUtil.adjustRequestData(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] h(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = com.google.android.exoplayer2.C.f21026e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = e(r4)
            byte[] r4 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.buildPsshAtom(r0, r4)
        L18:
            int r1 = com.google.android.exoplayer2.util.Util.f25287a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = com.google.android.exoplayer2.C.f21025d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.f25289c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.f25290d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.FrameworkMediaDrm.h(java.util.UUID, byte[]):byte[]");
    }

    private static String i(UUID uuid, String str) {
        return (Util.f25287a < 26 && C.f21024c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    public static boolean isCryptoSchemeSupported(UUID uuid) {
        return MediaDrm.isCryptoSchemeSupported(j(uuid));
    }

    private static UUID j(UUID uuid) {
        return (Util.f25287a >= 27 || !C.f21024c.equals(uuid)) ? uuid : C.f21023b;
    }

    private static void k(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData l(UUID uuid, List list) {
        if (!C.f21025d.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (Util.f25287a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int length = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i10);
                byte[] bArr = (byte[]) Assertions.checkNotNull(schemeData2.f21865f);
                if (Util.areEqual(schemeData2.f21864e, schemeData.f21864e) && Util.areEqual(schemeData2.f21863c, schemeData.f21863c) && PsshAtomUtil.isPsshAtom(bArr)) {
                    length += bArr.length;
                }
            }
            byte[] bArr2 = new byte[length];
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                byte[] bArr3 = (byte[]) Assertions.checkNotNull(((DrmInitData.SchemeData) list.get(i12)).f21865f);
                int length2 = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i11, length2);
                i11 += length2;
            }
            return schemeData.copyWithData(bArr2);
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i13);
            int version = PsshAtomUtil.parseVersion((byte[]) Assertions.checkNotNull(schemeData3.f21865f));
            int i14 = Util.f25287a;
            if (i14 < 23 && version == 0) {
                return schemeData3;
            }
            if (i14 >= 23 && version == 1) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(t.d dVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        dVar.onEvent(this, bArr, i10, i11, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(t.e eVar, MediaDrm mediaDrm, byte[] bArr, long j10) {
        eVar.a(this, bArr, j10);
    }

    public static FrameworkMediaDrm newInstance(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new UnsupportedDrmException(1, e10);
        } catch (Exception e11) {
            throw new UnsupportedDrmException(2, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(t.f fVar, MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaDrm.KeyStatus keyStatus = (MediaDrm.KeyStatus) it.next();
            arrayList.add(new t.c(keyStatus.getStatusCode(), keyStatus.getKeyId()));
        }
        fVar.a(this, bArr, arrayList, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t p(UUID uuid) {
        try {
            return newInstance(uuid);
        } catch (UnsupportedDrmException unused) {
            Log.e("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new DummyExoMediaDrm();
        }
    }

    private static boolean q() {
        return "ASUS_Z00AD".equals(Util.f25290d);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public synchronized void acquire() {
        Assertions.checkState(this.f21872c > 0);
        this.f21872c++;
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void closeSession(byte[] bArr) {
        this.f21871b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public int getCryptoType() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.t
    @SuppressLint({"WrongConstant"})
    public t.b getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataL;
        byte[] bArrH;
        String strI;
        if (list != null) {
            schemeDataL = l(this.f21870a, list);
            bArrH = h(this.f21870a, (byte[]) Assertions.checkNotNull(schemeDataL.f21865f));
            strI = i(this.f21870a, schemeDataL.f21864e);
        } else {
            schemeDataL = null;
            bArrH = null;
            strI = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f21871b.getKeyRequest(bArr, bArrH, strI, i10, map);
        byte[] bArrG = g(this.f21870a, keyRequest.getData());
        String strF = f(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strF) && schemeDataL != null && !TextUtils.isEmpty(schemeDataL.f21863c)) {
            strF = schemeDataL.f21863c;
        }
        return new t.b(bArrG, strF, Util.f25287a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.t
    @Nullable
    public PersistableBundle getMetrics() {
        if (Util.f25287a < 28) {
            return null;
        }
        return this.f21871b.getMetrics();
    }

    @Override // com.google.android.exoplayer2.drm.t
    public byte[] getPropertyByteArray(String str) {
        return this.f21871b.getPropertyByteArray(str);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public String getPropertyString(String str) {
        return this.f21871b.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public t.h getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f21871b.getProvisionRequest();
        return new t.h(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.t
    public byte[] openSession() throws MediaDrmException {
        return this.f21871b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.t
    @Nullable
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C.f21024c.equals(this.f21870a)) {
            bArr2 = ClearKeyUtil.adjustResponseData(bArr2);
        }
        return this.f21871b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f21871b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.f21871b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public synchronized void release() {
        int i10 = this.f21872c - 1;
        this.f21872c = i10;
        if (i10 == 0) {
            this.f21871b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        if (Util.f25287a >= 31) {
            return Api31.requiresSecureDecoder(this.f21871b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f21870a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f21871b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setOnEventListener(@Nullable final t.d dVar) {
        this.f21871b.setOnEventListener(dVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.y
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                this.f21924a.m(dVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.t
    @RequiresApi(23)
    public void setOnExpirationUpdateListener(@Nullable final t.e eVar) {
        if (Util.f25287a < 23) {
            throw new UnsupportedOperationException();
        }
        this.f21871b.setOnExpirationUpdateListener(eVar == null ? null : new MediaDrm.OnExpirationUpdateListener(eVar) { // from class: com.google.android.exoplayer2.drm.x
            @Override // android.media.MediaDrm.OnExpirationUpdateListener
            public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j10) {
                this.f21923a.n(null, mediaDrm, bArr, j10);
            }
        }, (Handler) null);
    }

    @Override // com.google.android.exoplayer2.drm.t
    @RequiresApi(23)
    public void setOnKeyStatusChangeListener(@Nullable final t.f fVar) {
        if (Util.f25287a < 23) {
            throw new UnsupportedOperationException();
        }
        this.f21871b.setOnKeyStatusChangeListener(fVar == null ? null : new MediaDrm.OnKeyStatusChangeListener(fVar) { // from class: com.google.android.exoplayer2.drm.v
            @Override // android.media.MediaDrm.OnKeyStatusChangeListener
            public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
                this.f21922a.o(null, mediaDrm, bArr, list, z10);
            }
        }, (Handler) null);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setPlayerIdForSession(byte[] bArr, u1 u1Var) {
        if (Util.f25287a >= 31) {
            try {
                Api31.setLogSessionIdOnMediaDrmSession(this.f21871b, bArr, u1Var);
            } catch (UnsupportedOperationException unused) {
                Log.w("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setPropertyByteArray(String str, byte[] bArr) {
        this.f21871b.setPropertyByteArray(str, bArr);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public void setPropertyString(String str, String str2) {
        this.f21871b.setPropertyString(str, str2);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public u createCryptoConfig(byte[] bArr) throws MediaCryptoException {
        return new u(j(this.f21870a), bArr, Util.f25287a < 21 && C.f21025d.equals(this.f21870a) && "L3".equals(getPropertyString("securityLevel")));
    }
}
