package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class zzali implements zzaki {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzalg zzh = new zzalg(30.0f, 1, 1);

    public zzali() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static String[] zzc(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzep.zza;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0379 A[Catch: zzake -> 0x03cf, TryCatch #3 {zzake -> 0x03cf, blocks: (B:168:0x02e2, B:170:0x02fb, B:173:0x0311, B:175:0x0317, B:177:0x031d, B:198:0x0353, B:203:0x037c, B:205:0x0382, B:207:0x038c, B:199:0x0357, B:200:0x0374, B:201:0x0375, B:202:0x0379, B:209:0x038e, B:210:0x038f, B:211:0x03ac, B:172:0x0304, B:212:0x03ad, B:213:0x03ce), top: B:235:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0382 A[Catch: zzake -> 0x03cf, TryCatch #3 {zzake -> 0x03cf, blocks: (B:168:0x02e2, B:170:0x02fb, B:173:0x0311, B:175:0x0317, B:177:0x031d, B:198:0x0353, B:203:0x037c, B:205:0x0382, B:207:0x038c, B:199:0x0357, B:200:0x0374, B:201:0x0375, B:202:0x0379, B:209:0x038e, B:210:0x038f, B:211:0x03ac, B:172:0x0304, B:212:0x03ad, B:213:0x03ce), top: B:235:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x038b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzall zzd(org.xmlpull.v1.XmlPullParser r17, com.google.android.gms.internal.ads.zzall r18) {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzali.zzd(org.xmlpull.v1.XmlPullParser, com.google.android.gms.internal.ads.zzall):com.google.android.gms.internal.ads.zzall");
    }

    private static zzall zze(@Nullable zzall zzallVar) {
        return zzallVar == null ? new zzall() : zzallVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.text.Layout.Alignment zzf(java.lang.String r5) {
        /*
            java.lang.String r5 = com.google.android.gms.internal.ads.zzglm.zza(r5)
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L38;
                case 100571: goto L2e;
                case 3317767: goto L24;
                case 108511772: goto L1a;
                case 109757538: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L42
        L10:
            java.lang.String r0 = "start"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r4
            goto L43
        L1a:
            java.lang.String r0 = "right"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r3
            goto L43
        L24:
            java.lang.String r0 = "left"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = 0
            goto L43
        L2e:
            java.lang.String r0 = "end"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r2
            goto L43
        L38:
            java.lang.String r0 = "center"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L42
            r5 = r1
            goto L43
        L42:
            r5 = -1
        L43:
            if (r5 == 0) goto L55
            if (r5 == r4) goto L55
            if (r5 == r3) goto L52
            if (r5 == r2) goto L52
            if (r5 == r1) goto L4f
            r5 = 0
            return r5
        L4f:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_CENTER
            return r5
        L52:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r5
        L55:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzali.zzf(java.lang.String):android.text.Layout$Alignment");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long zzg(java.lang.String r13, com.google.android.gms.internal.ads.zzalg r14) throws com.google.android.gms.internal.ads.zzake {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzali.zzg(java.lang.String, com.google.android.gms.internal.ads.zzalg):long");
    }

    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i10, int i11, zzakh zzakhVar, zzdg zzdgVar) {
        zzakc.zza(zzb(bArr, i10, i11), zzakhVar, zzdgVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0320 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03ce A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0474 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04c8 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x051c A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x06ee A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, zzake -> 0x06f2, TRY_LEAVE, TryCatch #11 {zzake -> 0x06f2, blocks: (B:390:0x06e9, B:392:0x06ee), top: B:453:0x06e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0183 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #3, #6, #7, #9, #15 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.ads.zzakd zzb(byte[] r49, int r50, int r51) {
        /*
            Method dump skipped, instruction units count: 1978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzali.zzb(byte[], int, int):com.google.android.gms.internal.ads.zzakd");
    }
}
