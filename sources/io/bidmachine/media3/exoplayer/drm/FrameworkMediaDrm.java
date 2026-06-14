package io.bidmachine.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.drm.u;
import io.bidmachine.media3.extractor.mp4.PsshAtomUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class FrameworkMediaDrm implements u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u.f f59259d = new u.f() { // from class: io.bidmachine.media3.exoplayer.drm.z
        @Override // io.bidmachine.media3.exoplayer.drm.u.f
        public final u acquireExoMediaDrm(UUID uuid) {
            return FrameworkMediaDrm.r(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f59260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f59261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59262c;

    @RequiresApi(31)
    private static class Api31 {
        public static boolean requiresSecureDecoder(MediaDrm mediaDrm, String str, int i10) {
            return mediaDrm.requiresSecureDecoder(str, i10);
        }

        public static void setLogSessionIdOnMediaDrmSession(MediaDrm mediaDrm, byte[] bArr, b2 b2Var) {
            LogSessionId logSessionId = b2Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            androidx.media3.exoplayer.drm.v.a(Assertions.checkNotNull(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionId);
        }
    }

    private FrameworkMediaDrm(UUID uuid) {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(!C.f57223b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f59260a = uuid;
        MediaDrm mediaDrm = new MediaDrm(j(uuid));
        this.f59261b = mediaDrm;
        this.f59262c = 1;
        if (C.f57225d.equals(uuid) && s()) {
            l(mediaDrm);
        }
    }

    private static byte[] e(byte[] bArr) {
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(bArr);
        int littleEndianInt = vVar.readLittleEndianInt();
        short littleEndianShort = vVar.readLittleEndianShort();
        short littleEndianShort2 = vVar.readLittleEndianShort();
        if (littleEndianShort != 1 || littleEndianShort2 != 1) {
            Log.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short littleEndianShort3 = vVar.readLittleEndianShort();
        Charset charset = StandardCharsets.UTF_16LE;
        String string = vVar.readString(littleEndianShort3, charset);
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

    private String f(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Util.f58026a >= 33 && "https://default.url".equals(str)) {
            String propertyString = getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] g(UUID uuid, byte[] bArr) {
        return C.f57224c.equals(uuid) ? ClearKeyUtil.adjustRequestData(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] h(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = io.bidmachine.media3.common.C.f57226e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = io.bidmachine.media3.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = e(r4)
            byte[] r4 = io.bidmachine.media3.extractor.mp4.PsshAtomUtil.buildPsshAtom(r0, r4)
        L18:
            boolean r1 = k(r3)
            if (r1 == 0) goto L2e
            io.bidmachine.media3.extractor.mp4.PsshAtomUtil$a r1 = io.bidmachine.media3.extractor.mp4.PsshAtomUtil.parsePsshAtom(r4)
            if (r1 == 0) goto L2e
            java.util.UUID r4 = io.bidmachine.media3.common.C.f57223b
            java.util.UUID[] r2 = r1.f62029d
            byte[] r1 = r1.f62028c
            byte[] r4 = io.bidmachine.media3.extractor.mp4.PsshAtomUtil.buildPsshAtom(r4, r2, r1)
        L2e:
            int r1 = io.bidmachine.media3.common.util.Util.f58026a
            r2 = 23
            if (r1 >= r2) goto L3c
            java.util.UUID r1 = io.bidmachine.media3.common.C.f57225d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L6e
        L3c:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L75
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = android.os.Build.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L75
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6e
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6e
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6e
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L75
        L6e:
            byte[] r3 = io.bidmachine.media3.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r3 == 0) goto L75
            return r3
        L75:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.drm.FrameworkMediaDrm.h(java.util.UUID, byte[]):byte[]");
    }

    private static String i(UUID uuid, String str) {
        return (Util.f58026a < 26 && C.f57224c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    public static boolean isCryptoSchemeSupported(UUID uuid) {
        return MediaDrm.isCryptoSchemeSupported(j(uuid));
    }

    private static UUID j(UUID uuid) {
        return k(uuid) ? C.f57223b : uuid;
    }

    private static boolean k(UUID uuid) {
        return Util.f58026a < 27 && Objects.equals(uuid, C.f57224c);
    }

    private static void l(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData m(UUID uuid, List list) {
        if (!C.f57225d.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (Util.f58026a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int length = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i10);
                byte[] bArr = (byte[]) Assertions.checkNotNull(schemeData2.f57269f);
                if (Objects.equals(schemeData2.f57268e, schemeData.f57268e) && Objects.equals(schemeData2.f57267c, schemeData.f57267c) && PsshAtomUtil.isPsshAtom(bArr)) {
                    length += bArr.length;
                }
            }
            byte[] bArr2 = new byte[length];
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                byte[] bArr3 = (byte[]) Assertions.checkNotNull(((DrmInitData.SchemeData) list.get(i12)).f57269f);
                int length2 = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i11, length2);
                i11 += length2;
            }
            return schemeData.copyWithData(bArr2);
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i13);
            int version = PsshAtomUtil.parseVersion((byte[]) Assertions.checkNotNull(schemeData3.f57269f));
            int i14 = Util.f58026a;
            if (i14 < 23 && version == 0) {
                return schemeData3;
            }
            if (i14 >= 23 && version == 1) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    private boolean n() {
        if (!this.f59260a.equals(C.f57225d)) {
            return this.f59260a.equals(C.f57224c);
        }
        String propertyString = getPropertyString("version");
        return (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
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
    public /* synthetic */ void o(u.c cVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        cVar.onEvent(this, bArr, i10, i11, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(u.d dVar, MediaDrm mediaDrm, byte[] bArr, long j10) {
        dVar.a(this, bArr, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(u.e eVar, MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaDrm.KeyStatus keyStatus = (MediaDrm.KeyStatus) it.next();
            arrayList.add(new u.b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
        }
        eVar.a(this, bArr, arrayList, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ u r(UUID uuid) {
        try {
            return newInstance(uuid);
        } catch (UnsupportedDrmException unused) {
            Log.e("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new DummyExoMediaDrm();
        }
    }

    private static boolean s() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public synchronized void acquire() {
        Assertions.checkState(this.f59262c > 0);
        this.f59262c++;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void closeSession(byte[] bArr) {
        this.f59261b.closeSession(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public int getCryptoType() {
        return 2;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @SuppressLint({"WrongConstant"})
    public u.a getKeyRequest(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i10, @Nullable HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM;
        byte[] bArrH;
        String strI;
        if (list != null) {
            schemeDataM = m(this.f59260a, list);
            bArrH = h(this.f59260a, (byte[]) Assertions.checkNotNull(schemeDataM.f57269f));
            strI = i(this.f59260a, schemeDataM.f57268e);
        } else {
            schemeDataM = null;
            bArrH = null;
            strI = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f59261b.getKeyRequest(bArr, bArrH, strI, i10, map);
        byte[] bArrG = g(this.f59260a, keyRequest.getData());
        String strF = f(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strF) && schemeDataM != null && !TextUtils.isEmpty(schemeDataM.f57267c)) {
            strF = schemeDataM.f57267c;
        }
        return new u.a(bArrG, strF, Util.f58026a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @Nullable
    public PersistableBundle getMetrics() {
        if (Util.f58026a < 28) {
            return null;
        }
        return this.f59261b.getMetrics();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @RequiresApi(29)
    public List<byte[]> getOfflineLicenseKeySetIds() {
        if (Util.f58026a >= 29) {
            return this.f59261b.getOfflineLicenseKeySetIds();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public byte[] getPropertyByteArray(String str) {
        return this.f59261b.getPropertyByteArray(str);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public String getPropertyString(String str) {
        return this.f59261b.getPropertyString(str);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public u.g getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f59261b.getProvisionRequest();
        return new u.g(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public byte[] openSession() throws MediaDrmException {
        return this.f59261b.openSession();
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @Nullable
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C.f57224c.equals(this.f59260a)) {
            bArr2 = ClearKeyUtil.adjustResponseData(bArr2);
        }
        return this.f59261b.provideKeyResponse(bArr, bArr2);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f59261b.provideProvisionResponse(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.f59261b.queryKeyStatus(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public synchronized void release() {
        int i10 = this.f59262c - 1;
        this.f59262c = i10;
        if (i10 == 0) {
            this.f59261b.release();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @RequiresApi(29)
    public void removeOfflineLicense(byte[] bArr) {
        if (Util.f58026a < 29) {
            throw new UnsupportedOperationException();
        }
        this.f59261b.removeOfflineLicense(bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public boolean requiresSecureDecoder(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        MediaCrypto mediaCrypto;
        if (Util.f58026a >= 31 && n()) {
            MediaDrm mediaDrm = this.f59261b;
            return Api31.requiresSecureDecoder(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto(j(this.f59260a), bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            zRequiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            zRequiresSecureDecoderComponent = !this.f59260a.equals(C.f57224c);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
        return zRequiresSecureDecoderComponent;
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f59261b.restoreKeys(bArr, bArr2);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setOnEventListener(@Nullable final u.c cVar) {
        this.f59261b.setOnEventListener(cVar == null ? null : new MediaDrm.OnEventListener() { // from class: io.bidmachine.media3.exoplayer.drm.a0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                this.f59271a.o(cVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @RequiresApi(23)
    public void setOnExpirationUpdateListener(@Nullable final u.d dVar) {
        if (Util.f58026a < 23) {
            throw new UnsupportedOperationException();
        }
        this.f59261b.setOnExpirationUpdateListener(dVar == null ? null : new MediaDrm.OnExpirationUpdateListener(dVar) { // from class: io.bidmachine.media3.exoplayer.drm.b0
            @Override // android.media.MediaDrm.OnExpirationUpdateListener
            public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j10) {
                this.f59273a.p(null, mediaDrm, bArr, j10);
            }
        }, (Handler) null);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    @RequiresApi(23)
    public void setOnKeyStatusChangeListener(@Nullable final u.e eVar) {
        if (Util.f58026a < 23) {
            throw new UnsupportedOperationException();
        }
        this.f59261b.setOnKeyStatusChangeListener(eVar == null ? null : new MediaDrm.OnKeyStatusChangeListener(eVar) { // from class: io.bidmachine.media3.exoplayer.drm.c0
            @Override // android.media.MediaDrm.OnKeyStatusChangeListener
            public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
                this.f59275a.q(null, mediaDrm, bArr, list, z10);
            }
        }, (Handler) null);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setPlayerIdForSession(byte[] bArr, b2 b2Var) {
        if (Util.f58026a >= 31) {
            try {
                Api31.setLogSessionIdOnMediaDrmSession(this.f59261b, bArr, b2Var);
            } catch (UnsupportedOperationException unused) {
                Log.w("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setPropertyByteArray(String str, byte[] bArr) {
        this.f59261b.setPropertyByteArray(str, bArr);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public void setPropertyString(String str, String str2) {
        this.f59261b.setPropertyString(str, str2);
    }

    @Override // io.bidmachine.media3.exoplayer.drm.u
    public v createCryptoConfig(byte[] bArr) throws MediaCryptoException {
        return new v(j(this.f59260a), bArr);
    }
}
