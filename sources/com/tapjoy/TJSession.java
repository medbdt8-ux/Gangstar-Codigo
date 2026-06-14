package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJSession {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f53090k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f53092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f53093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f53094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f53095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f53096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f53097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f53098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f53099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TJKeyValueStorage f53100j;

    public static final class Companion {
        public Companion(kotlin.jvm.internal.l lVar) {
        }
    }

    public TJSession(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f53091a = "";
        TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
        this.f53100j = tJKeyValueStorage;
        SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, kotlin.collections.o0.mapOf(TuplesKt.to("fql", "pref_daily_frequency_last"), TuplesKt.to("fq", "pref_daily_frequency"), TuplesKt.to("ss", "pref_session_total_count"), TuplesKt.to("std", "pref_session_total_duration"), TuplesKt.to("slt", "pref_session_last_time"), TuplesKt.to("sld", "pref_session_last_duration")), kotlin.collections.b0.emptyList()).migrateAllKeysIfExists();
        int i10 = tJKeyValueStorage.getInt("pref_daily_frequency", 0);
        this.f53092b = Integer.valueOf(Integer.bitCount(i10 & 127));
        this.f53093c = Integer.valueOf(Integer.bitCount(i10 & 1073741823));
        int i11 = tJKeyValueStorage.getInt("pref_session_total_count", 0);
        if (i11 > 0) {
            this.f53094d = Integer.valueOf(i11);
        }
        long j10 = tJKeyValueStorage.getLong("pref_session_total_duration", 0L);
        if (j10 > 0) {
            this.f53095e = Long.valueOf(j10);
        }
        long j11 = tJKeyValueStorage.getLong("pref_session_last_time", 0L);
        if (j11 > 0) {
            this.f53096f = Long.valueOf(j11);
        }
        long j12 = tJKeyValueStorage.getLong("pref_session_last_duration", 0L);
        if (j12 > 0) {
            this.f53098h = Long.valueOf(j12);
        }
    }

    public static /* synthetic */ void updateDailyFrequency$default(TJSession tJSession, Calendar calendar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        }
        tJSession.updateDailyFrequency(calendar);
    }

    public final String a() {
        String strSHA256;
        TapjoyLog.i("generating sessionID...");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            UUID uuidRandomUUID = UUID.randomUUID();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            sb2.append(uuidRandomUUID);
            strSHA256 = TapjoyUtil.SHA256(sb2.toString());
            Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
        } catch (Exception e10) {
            TapjoyLog.e("unable to generate session id: " + e10);
            strSHA256 = "";
        }
        this.f53091a = strSHA256;
        return strSHA256;
    }

    public final void endSession() {
        this.f53091a = "";
        if (f53090k) {
            f53090k = false;
            TapjoyLog.i("The session ended");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f53097g;
            TJKeyValueStorage tJKeyValueStorage = this.f53100j;
            long j10 = (tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_session_total_duration", 0L) : 0L) + jCurrentTimeMillis;
            TJKeyValueStorage tJKeyValueStorage2 = this.f53100j;
            if (tJKeyValueStorage2 != null) {
                tJKeyValueStorage2.setValue("pref_session_total_duration", Long.valueOf(j10));
            }
            this.f53095e = Long.valueOf(j10);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            TJKeyValueStorage tJKeyValueStorage3 = this.f53100j;
            if (tJKeyValueStorage3 != null) {
                tJKeyValueStorage3.setValue("pref_session_last_time", Long.valueOf(jCurrentTimeMillis2));
            }
            TJKeyValueStorage tJKeyValueStorage4 = this.f53100j;
            if (tJKeyValueStorage4 != null) {
                tJKeyValueStorage4.setValue("pref_session_last_duration", Long.valueOf(jCurrentTimeMillis));
            }
            this.f53096f = Long.valueOf(jCurrentTimeMillis2);
            this.f53098h = Long.valueOf(jCurrentTimeMillis);
            com.tapjoy.internal.p.f53395c.notifyObservers();
        }
    }

    @Nullable
    public final Long getDuration() {
        if (this.f53097g > 0) {
            return Long.valueOf(System.currentTimeMillis() - this.f53097g);
        }
        return null;
    }

    @NotNull
    public final String getSessionId() {
        String str = this.f53091a;
        return str.length() == 0 ? a() : str;
    }

    @Nullable
    public final Long getSessionLastDuration() {
        return this.f53098h;
    }

    @Nullable
    public final Long getSessionLastLength() {
        return this.f53098h;
    }

    @Nullable
    public final Long getSessionLastTime() {
        return this.f53096f;
    }

    public final int getSessionMonthlyFrequency() {
        Integer num = this.f53093c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getSessionTotalCount() {
        Integer num = this.f53094d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final Long getSessionTotalLength() {
        return this.f53095e;
    }

    public final int getSessionWeeklyFrequency() {
        Integer num = this.f53092b;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void initSession() {
        if (this.f53091a.length() == 0) {
            this.f53091a = a();
        }
        if (startSession()) {
            com.tapjoy.internal.e.a(null);
        }
    }

    public final boolean isSemiAutoSessionTrackingStarted() {
        return this.f53099i;
    }

    public final void onActivityStart(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStart: The given activity was null");
            return;
        }
        com.tapjoy.internal.h.a(activity.getApplication());
        com.tapjoy.internal.h.f53324b++;
        com.tapjoy.internal.h.f53325c.f53342a = new WeakReference(activity);
        if (startSession()) {
            com.tapjoy.internal.e.a(activity);
        }
    }

    public final void onActivityStop(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStop: The given activity was null");
            return;
        }
        int i10 = com.tapjoy.internal.h.f53324b - 1;
        com.tapjoy.internal.h.f53324b = i10;
        com.tapjoy.internal.h.f53325c.f53342a = null;
        if (i10 < 0) {
            com.tapjoy.internal.h.f53324b = 0;
        }
        if (com.tapjoy.internal.h.f53324b > 0) {
            return;
        }
        endSession();
    }

    public final void setAutomaticSessionTracking(@NotNull Context applicationContext, @Nullable Hashtable<String, ?> hashtable) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (hashtable == null || !kotlin.text.j.equals(String.valueOf(hashtable.get(TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING)), "true", true)) {
            com.tapjoy.internal.c.a(applicationContext);
        } else {
            TapjoyLog.i("Automatic session tracking is disabled.");
        }
    }

    public final void setSemiAutoSessionTrackingStarted(boolean z10) {
        this.f53099i = z10;
    }

    public final boolean startSession() {
        if (f53090k) {
            return false;
        }
        f53090k = true;
        TapjoyLog.i("New session started");
        updateDailyFrequency$default(this, null, 1, null);
        TJKeyValueStorage tJKeyValueStorage = this.f53100j;
        int i10 = (tJKeyValueStorage != null ? tJKeyValueStorage.getInt("pref_session_total_count", 0) : 0) + 1;
        TJKeyValueStorage tJKeyValueStorage2 = this.f53100j;
        if (tJKeyValueStorage2 != null) {
            tJKeyValueStorage2.setValue("pref_session_total_count", Integer.valueOf(i10));
        }
        this.f53094d = Integer.valueOf(i10);
        this.f53097g = System.currentTimeMillis();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDailyFrequency(@org.jetbrains.annotations.NotNull java.util.Calendar r18) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJSession.updateDailyFrequency(java.util.Calendar):void");
    }
}
