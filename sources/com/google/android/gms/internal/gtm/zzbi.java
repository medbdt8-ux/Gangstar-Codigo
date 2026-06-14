package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.VisibleForTesting;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
public final class zzbi extends zzbs {
    public static boolean zza;
    private AdvertisingIdClient.Info zzb;
    private final zzfo zzc;
    private String zzd;
    private boolean zze;
    private final Object zzf;

    zzbi(zzbv zzbvVar) {
        super(zzbvVar);
        this.zze = false;
        this.zzf = new Object();
        this.zzc = new zzfo(zzbvVar.zzr());
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0168 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0012, B:17:0x0032, B:21:0x003c, B:87:0x0165, B:24:0x0044, B:25:0x004e, B:88:0x0168, B:91:0x0178, B:20:0x0038, B:12:0x001f, B:14:0x0023, B:16:0x002c, B:92:0x0179, B:26:0x004f, B:29:0x0054, B:31:0x006c, B:37:0x0085, B:38:0x008e, B:39:0x0093, B:45:0x009d, B:47:0x00b1, B:53:0x00c2, B:55:0x00d0, B:57:0x00db, B:58:0x00df, B:56:0x00d5, B:60:0x00e2, B:62:0x00ec, B:64:0x00f6, B:63:0x00f1, B:51:0x00bc, B:65:0x00fc, B:67:0x010a, B:69:0x0115, B:71:0x011f, B:73:0x0121, B:75:0x0129, B:77:0x012b, B:79:0x0133, B:80:0x0145, B:82:0x0153, B:84:0x015e, B:85:0x0162, B:83:0x0158, B:68:0x010f, B:46:0x00ac), top: B:99:0x0001, inners: #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized com.google.android.gms.ads.identifier.AdvertisingIdClient.Info zzc() {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzbi.zzc():com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    private static String zze(String str) {
        MessageDigest messageDigestZze = zzfs.zze(SameMD5.TAG);
        if (messageDigestZze == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZze.digest(str.getBytes())));
    }

    private final boolean zzf(String str) {
        try {
            String strZze = zze(str);
            zzO("Storing hashed adid.");
            FileOutputStream fileOutputStreamOpenFileOutput = zzo().openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strZze.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.zzd = strZze;
            return true;
        } catch (IOException e10) {
            zzK("Error creating hash file", e10);
            return false;
        }
    }

    public final String zza() {
        zzW();
        AdvertisingIdClient.Info infoZzc = zzc();
        String id2 = infoZzc != null ? infoZzc.getId() : null;
        if (TextUtils.isEmpty(id2)) {
            return null;
        }
        return id2;
    }

    public final boolean zzb() {
        zzW();
        AdvertisingIdClient.Info infoZzc = zzc();
        return (infoZzc == null || infoZzc.isLimitAdTrackingEnabled()) ? false : true;
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
    }
}
