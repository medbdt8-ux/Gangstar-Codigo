package com.ironsource.adqualitysdk.sdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class ik {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2551 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2552;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2553;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static final String[] f2554;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final SQLiteDatabase f2555;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final e f2556;

    static class e extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f2557 = 0;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2558 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f2559 = 35304702;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2560 = 16;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static byte[] f2561 = {-122, 107, -67, 109, -125, 117, -120, 126, -121, 125, -118, 122, 112, Utf8.REPLACEMENT_BYTE, -90, -115, 127, 127, -106, 123, 98, 75, -92, 70, -125, 3, -68, 92, -31, 67, 100, -93, 77, -100, 112, -80, -90, 67, -77, 64, -75, -121, 123, 75, -92, 70, -125, 16, -93, 77, -12, 116, 68, -76, 76, -74, -93, 94, -68, -4, 122, 72, -74, -67, 70, -92, -110, 123, -78, -74, -103, 109, 74, -98, 108, 78, -67, -74, 90, -125, 108, 70, -92, 75, 68, -72, 0, 0};

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static short[] f2562 = null;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f2563 = 1858036428;

        public e(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m7097(int i10, short s10, int i11, byte b10, int i12) {
            String string;
            synchronized (o.f2973) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    int i13 = f2560;
                    int i14 = i12 + i13;
                    int i15 = i14 == -1 ? 1 : 0;
                    if (i15 != 0) {
                        byte[] bArr = f2561;
                        i14 = bArr != null ? (byte) (bArr[f2559 + i10] + i13) : (short) (f2562[f2559 + i10] + i13);
                    }
                    if (i14 > 0) {
                        o.f2975 = ((i10 + i14) - 2) + f2559 + i15;
                        o.f2977 = b10;
                        char c10 = (char) (i11 + f2563);
                        o.f2976 = c10;
                        sb2.append(c10);
                        o.f2978 = o.f2976;
                        o.f2974 = 1;
                        while (o.f2974 < i14) {
                            byte[] bArr2 = f2561;
                            if (bArr2 != null) {
                                int i16 = o.f2975;
                                o.f2975 = i16 - 1;
                                o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                            } else {
                                short[] sArr = f2562;
                                int i17 = o.f2975;
                                o.f2975 = i17 - 1;
                                o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                            }
                            sb2.append(o.f2976);
                            o.f2978 = o.f2976;
                            o.f2974++;
                        }
                    }
                    string = sb2.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return string;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            int i10 = f2557 + 41;
            f2558 = i10 % 128;
            if (i10 % 2 == 0) {
                sQLiteDatabase.isReadOnly();
                throw null;
            }
            if (!sQLiteDatabase.isReadOnly()) {
                sQLiteDatabase.execSQL(m7097((-35304703) - MotionEvent.axisFromString(""), (short) Color.green(0), Color.red(0) - 1858036348, (byte) (KeyEvent.keyCodeFromString("") + Sdk.SDKError.Reason.TPAT_ERROR_VALUE), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 4).intern());
            }
            sQLiteDatabase.execSQL(m7097((-35304682) - Drawable.resolveOpacity(0, 0), (short) (ViewConfiguration.getJumpTapTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 1858036360, (byte) ((-74) - MotionEvent.axisFromString("")), 51 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern());
            int i11 = f2557 + 87;
            f2558 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 1 / 0;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            int i12 = f2558 + 59;
            f2557 = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 32 / 0;
            }
        }
    }

    static {
        m7091();
        f2554 = new String[]{m7090("⨌⩧ꖔ\udbb4에ᮏ\uf81a", 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m7090("婃娵ว覑湧䦿뵢", 1 - View.combineMeasuredStates(0, 0)).intern()};
        int i10 = f2553 + 75;
        f2551 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    public ik(Context context, String str) {
        e eVar = new e(context, str);
        this.f2556 = eVar;
        this.f2555 = eVar.getWritableDatabase();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static void m7091() {
        f2552 = -6745452639549628383L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        if (r2.moveToFirst() != false) goto L15;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int m7092(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            r0 = 42
            r1 = 37
            r2 = 0
            java.lang.String r12 = r12.replace(r0, r1)     // Catch: java.lang.Throwable -> L64
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L64
            android.database.sqlite.SQLiteDatabase r3 = r11.f2555     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = "\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳"
            r0 = 0
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)     // Catch: java.lang.Throwable -> L64
            int r1 = r1 + 1
            java.lang.String r12 = m7090(r12, r1)     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = r12.intern()     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = "\u1bf6᮵䓵䅨\ueb8e⒛鬦쐖쇏欥᪒䖛腿쮣"
            java.lang.String r1 = ""
            int r1 = android.view.MotionEvent.axisFromString(r1)     // Catch: java.lang.Throwable -> L64
            int r1 = -r1
            java.lang.String r12 = m7090(r12, r1)     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = r12.intern()     // Catch: java.lang.Throwable -> L64
            java.lang.String[] r5 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L64
            java.lang.String r12 = "\ud808\ud863跣\ue7f7笧\ueda7壀ോ杁\ufbc6\ud920貱⟌孤"
            int r1 = android.view.View.MeasureSpec.getSize(r0)     // Catch: java.lang.Throwable -> L64
            int r1 = r1 + 1
            java.lang.String r12 = m7090(r12, r1)     // Catch: java.lang.Throwable -> L64
            java.lang.String r6 = r12.intern()     // Catch: java.lang.Throwable -> L64
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L64
            if (r2 == 0) goto L77
            int r12 = com.ironsource.adqualitysdk.sdk.i.ik.f2551     // Catch: java.lang.Throwable -> L75
            int r12 = r12 + 59
            int r1 = r12 % 128
            com.ironsource.adqualitysdk.sdk.i.ik.f2553 = r1     // Catch: java.lang.Throwable -> L75
            int r12 = r12 % 2
            if (r12 == 0) goto L66
            boolean r12 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L64
            r1 = 2
            int r1 = r1 / r0
            if (r12 == 0) goto L77
            goto L6c
        L64:
            r12 = move-exception
            goto L86
        L66:
            boolean r12 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L64
            if (r12 == 0) goto L77
        L6c:
            int r12 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L64
            r2.close()     // Catch: java.lang.Throwable -> L75
            monitor-exit(r11)
            return r12
        L75:
            r12 = move-exception
            goto L8c
        L77:
            if (r2 == 0) goto L84
            r2.close()     // Catch: java.lang.Throwable -> L75
            int r12 = com.ironsource.adqualitysdk.sdk.i.ik.f2553     // Catch: java.lang.Throwable -> L75
            int r12 = r12 + 123
            int r12 = r12 % 128
            com.ironsource.adqualitysdk.sdk.i.ik.f2551 = r12     // Catch: java.lang.Throwable -> L75
        L84:
            monitor-exit(r11)
            return r0
        L86:
            if (r2 == 0) goto L8b
            r2.close()     // Catch: java.lang.Throwable -> L75
        L8b:
            throw r12     // Catch: java.lang.Throwable -> L75
        L8c:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L75
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ik.m7092(java.lang.String):int");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m7094(String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(m7090("婃娵ว覑湧䦿뵢", 1 - TextUtils.getTrimmedLength("")).intern(), str2);
            if (this.f2555.update(m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", 1 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), contentValues, m7090("䷆䶭ᦢ뻨춵秦쵿饣㸪结\uedf6", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new String[]{str}) == 0) {
                contentValues.put(m7090("⨌⩧ꖔ\udbb4에ᮏ\uf81a", (Process.myTid() >> 22) + 1).intern(), str);
                this.f2555.replace(m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", 1 - (Process.myTid() >> 22)).intern(), null, contentValues);
                f2553 = (f2551 + 51) % 128;
            }
            int i10 = f2553 + 79;
            f2551 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m7095(String str) {
        try {
            int i10 = f2551 + 25;
            f2553 = i10 % 128;
            if (i10 % 2 != 0) {
                SQLiteDatabase sQLiteDatabase = this.f2555;
                String strIntern = m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", 1 % TextUtils.getOffsetAfter("", 1)).intern();
                View.MeasureSpec.getSize(0);
                sQLiteDatabase.delete(strIntern, m7090("\ue808\ue863叀ꄘ鵺㎄梳愣봤", 0).intern(), new String[]{str});
            } else {
                this.f2555.delete(m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", 1 - TextUtils.getOffsetAfter("", 0)).intern(), m7090("\ue808\ue863叀ꄘ鵺㎄梳愣봤", 1 - View.MeasureSpec.getSize(0)).intern(), new String[]{str});
            }
            f2553 = (f2551 + 103) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized HashMap<String, String> m7096(String str, int i10) {
        HashMap<String, String> map;
        f2553 = (f2551 + 111) % 128;
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f2555.query(m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", -TextUtils.lastIndexOf("", '0')).intern(), f2554, m7090("\ud808\ud863跣\ue7f7笧\ueda7壀ോ杁\ufbc6\ud920貱⟌孤", 1 - Color.alpha(0)).intern(), new String[]{str.replace('*', '%')}, null, null, null, i10 <= 0 ? null : Integer.toString(i10));
            map = new HashMap<>();
            while (cursorQuery != null) {
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                f2551 = (f2553 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                try {
                    map.put(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m7090("⨌⩧ꖔ\udbb4에ᮏ\uf81a", 1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m7090("婃娵ว覑湧䦿뵢", 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern())));
                } catch (IllegalArgumentException unused) {
                }
            }
            if (cursorQuery != null) {
                f2551 = (f2553 + 43) % 128;
                cursorQuery.close();
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
                f2553 = (f2551 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            }
            throw th;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    protected final synchronized String m7093(String str) {
        Throwable th;
        Cursor cursorQuery;
        f2551 = (f2553 + 3) % 128;
        try {
            cursorQuery = this.f2555.query(m7090("\ue658\ue633븻泲ຣ\ude6c暨㺦\uec5b踱곯⺳", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), f2554, m7090("䷆䶭ᦢ뻨춵秦쵿饣㸪结\uedf6", (ViewConfiguration.getTouchSlop() >> 8) + 1).intern(), new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                int i10 = f2551 + 57;
                f2553 = i10 % 128;
                try {
                    if (i10 % 2 != 0) {
                        cursorQuery.moveToNext();
                        throw null;
                    }
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(m7090("婃娵ว覑湧䦿뵢", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern()));
                        cursorQuery.close();
                        int i11 = f2551 + 41;
                        f2553 = i11 % 128;
                        if (i11 % 2 == 0) {
                            return string;
                        }
                        throw null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7090(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2552, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2552));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
