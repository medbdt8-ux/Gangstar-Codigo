package com.bytedance.sdk.component.wd.ud;

import android.text.TextUtils;
import com.bytedance.sdk.component.ud.qdl.fs;
import com.bytedance.sdk.component.ud.qdl.rq;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends lnr {
    public File qdl;
    private volatile boolean to;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    public File f12379ud;

    public qdl(rq rqVar) {
        super(rqVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long mo(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean mzz(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean wd(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    public void qdl(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.qdl = new File(str, str2);
        this.f12379ud = new File(str, str2 + ".temp");
    }

    @Override // com.bytedance.sdk.component.wd.ud.lnr
    public void ud() {
        this.to = true;
        super.ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mzz() {
        try {
            this.qdl.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f12379ud.delete();
        } catch (Throwable unused2) {
        }
    }

    public void qdl(final com.bytedance.sdk.component.wd.qdl.qdl qdlVar) {
        File file = this.qdl;
        if (file == null || this.f12379ud == null) {
            if (qdlVar != null) {
                qdlVar.qdl(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.qdl.length() != 0 && qdlVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.wd.ud udVar = new com.bytedance.sdk.component.wd.ud(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            udVar.qdl(this.qdl);
            qdlVar.qdl(this, udVar);
            return;
        }
        long length = this.f12379ud.length();
        final long j10 = length >= 0 ? length : 0L;
        fs.qdl qdlVar2 = new fs.qdl();
        qdlVar2.qdl((Object) lnr());
        ud(Command.HTTP_HEADER_RANGE, "bytes=" + j10 + "-");
        if (TextUtils.isEmpty(this.jpc)) {
            qdlVar.qdl(this, new IOException("Url is Empty"));
            return;
        }
        try {
            qdlVar2.ud(this.jpc);
            if (!TextUtils.isEmpty(this.mzz)) {
                qdlVar2.qdl(this.mzz);
            }
            int i10 = this.mo;
            if (i10 > 0) {
                qdlVar2.qdl(i10);
            }
            qdl(qdlVar2);
            com.bytedance.sdk.component.ud.qdl.ud udVarQdl = this.lnr.qdl(qdlVar2.qdl().ud());
            if (udVarQdl == null) {
                qdlVar.qdl(this, new IOException("new call error"));
            } else {
                udVarQdl.qdl(new com.bytedance.sdk.component.ud.qdl.lnr() { // from class: com.bytedance.sdk.component.wd.ud.qdl.1
                    @Override // com.bytedance.sdk.component.ud.qdl.lnr
                    public void qdl(com.bytedance.sdk.component.ud.qdl.ud udVar2, IOException iOException) {
                        com.bytedance.sdk.component.wd.qdl.qdl qdlVar3 = qdlVar;
                        if (qdlVar3 != null) {
                            qdlVar3.qdl(qdl.this, iOException);
                        }
                        qdl.this.mzz();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:143:0x0195 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x015b  */
                    @Override // com.bytedance.sdk.component.ud.qdl.lnr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void qdl(com.bytedance.sdk.component.ud.qdl.ud r19, com.bytedance.sdk.component.ud.qdl.rdp r20) throws java.io.IOException {
                        /*
                            Method dump skipped, instruction units count: 597
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.wd.ud.qdl.AnonymousClass1.qdl(com.bytedance.sdk.component.ud.qdl.ud, com.bytedance.sdk.component.ud.qdl.rdp):void");
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            qdlVar.qdl(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a2 A[Catch: all -> 0x0232, TryCatch #10 {all -> 0x0232, blocks: (B:66:0x0183, B:68:0x0189, B:70:0x018d, B:71:0x0193, B:72:0x019a, B:74:0x01a2, B:76:0x01b2, B:81:0x01c5, B:84:0x01ce, B:85:0x01d5, B:80:0x01bb, B:88:0x01db, B:96:0x01f3, B:98:0x01fb, B:100:0x0205, B:102:0x020f, B:110:0x0225, B:93:0x01e9), top: B:166:0x0183 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.wd.ud qdl() {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.wd.ud.qdl.qdl():com.bytedance.sdk.component.wd.ud");
    }
}
