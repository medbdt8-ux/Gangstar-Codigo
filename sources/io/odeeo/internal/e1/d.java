package io.odeeo.internal.e1;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.c2.h;
import io.odeeo.internal.h1.f;
import io.odeeo.internal.k2.j;
import io.odeeo.sdk.C4089r;
import io.odeeo.sdk.OdeeoSDK;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f71605l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f71606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f71607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AudioManager f71608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C4089r f71609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c2.e f71610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f71613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f71614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f71615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f71616k;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.advertisement.session.SessionManager", f = "SessionManager.kt", i = {0}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "sessionStart$suspendImpl", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f71617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f71618b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71620d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f71618b = obj;
            this.f71620d |= Integer.MIN_VALUE;
            return d.b(d.this, this);
        }
    }

    public d(@NotNull io.odeeo.internal.j2.a infoManager, @NotNull io.odeeo.internal.h1.a configManager, @NotNull AudioManager audioManager, @NotNull C4089r odeeoAudioManager, @NotNull io.odeeo.internal.c2.e eventPresenter, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(infoManager, "infoManager");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(odeeoAudioManager, "odeeoAudioManager");
        Intrinsics.checkNotNullParameter(eventPresenter, "eventPresenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f71606a = infoManager;
        this.f71607b = configManager;
        this.f71608c = audioManager;
        this.f71609d = odeeoAudioManager;
        this.f71610e = eventPresenter;
        this.f71613h = "";
        SharedPreferences sharedPreferences = context.getSharedPreferences("io.odeeo.sdk.session.key", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        this.f71614i = sharedPreferences;
        this.f71615j = SystemClock.elapsedRealtime();
        this.f71616k = System.currentTimeMillis();
    }

    public static /* synthetic */ void sendSessionEvent$odeeoSdk_release$default(d dVar, String str, Double d10, C4089r.c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendSessionEvent");
        }
        if ((i10 & 2) != 0) {
            d10 = null;
        }
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        dVar.sendSessionEvent$odeeoSdk_release(str, d10, cVar);
    }

    public final long a() {
        return this.f71614i.getLong("sessionInactiveStartTime", 0L);
    }

    public final long b() {
        return this.f71614i.getLong("sessionInactiveStartUnixEpochTime", 0L);
    }

    @RequiresApi(26)
    public final LocalDateTime c(long j10) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(j10), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(\n        Insta…eId.systemDefault()\n    )");
        return localDateTimeOfInstant;
    }

    @RequiresApi(26)
    public final String d(long j10) {
        if (j10 == 0) {
            return "-";
        }
        String str = c(j10).format(DateTimeFormatter.ofPattern("MMMM dd HH:mm", Locale.ENGLISH));
        Intrinsics.checkNotNullExpressionValue(str, "time.format(formatter)");
        return str;
    }

    @NotNull
    public String generateSessionId$odeeoSdk_release() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }

    @NotNull
    public final io.odeeo.internal.h1.a getConfigManager$odeeoSdk_release() {
        return this.f71607b;
    }

    public long getCurrentTime$odeeoSdk_release() {
        return SystemClock.elapsedRealtime();
    }

    @NotNull
    public final io.odeeo.internal.j2.a getInfoManager$odeeoSdk_release() {
        return this.f71606a;
    }

    public final long getSessionActiveStartTime$odeeoSdk_release() {
        return this.f71615j;
    }

    public final long getSessionActiveStartUnixEpochTime$odeeoSdk_release() {
        return this.f71616k;
    }

    @NotNull
    public final String getSessionID$odeeoSdk_release() {
        String string;
        SharedPreferences sharedPreferences = this.f71614i;
        return (sharedPreferences == null || (string = sharedPreferences.getString(SDKConstants.PARAM_SESSION_ID, "")) == null) ? "" : string;
    }

    public final long getSessionLengthMillis$odeeoSdk_release() {
        return this.f71614i.getLong("sessionLengthMillis", 0L);
    }

    public final boolean getWasHeadphonesConnectedInCurrentSession() {
        return this.f71612g;
    }

    public final boolean getWasMinimumVolumeLevelSetByUserInCurrentSession() {
        return this.f71611f;
    }

    public void pause() {
        a(getCurrentTime$odeeoSdk_release());
        b(System.currentTimeMillis());
        if (a() == 0) {
            a(this.f71615j);
            b(this.f71616k);
        }
        setSessionLengthMillis$odeeoSdk_release(getSessionLengthMillis$odeeoSdk_release() + (a() - this.f71615j));
        io.odeeo.internal.w1.b.f76269a.d("SessionManager pause " + this + '}');
    }

    @Nullable
    public Object resume(@NotNull jc.c<? super m> cVar) {
        return a(this, cVar);
    }

    public void sendSessionEvent$odeeoSdk_release(@NotNull String eventId, @Nullable Double d10, @Nullable C4089r.c cVar) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        io.odeeo.internal.c2.e eVar = this.f71610e;
        String str = this.f71613h;
        String sessionID$odeeoSdk_release = getSessionID$odeeoSdk_release();
        String odeeoSDKIdentifier$odeeoSdk_release = this.f71606a.getOdeeoSDKIdentifier$odeeoSdk_release();
        String applicationID$odeeoSdk_release = this.f71606a.getApplicationID$odeeoSdk_release();
        String engineName = f.f72415a.getEngineName();
        Long lValueOf = Long.valueOf(io.odeeo.internal.k2.e.f72877a.getDeviceTime());
        if (d10 == null) {
            numValueOf = null;
        } else {
            double dDoubleValue = d10.doubleValue();
            Number numberValueOf = Double.valueOf(dDoubleValue);
            if (dDoubleValue <= 0.0d) {
                numberValueOf = null;
            }
            if (numberValueOf == null) {
                numberValueOf = 1;
            }
            numValueOf = Integer.valueOf(numberValueOf.intValue());
        }
        io.odeeo.internal.c2.e.sendSessionEvent$default(eVar, str, new h(eventId, sessionID$odeeoSdk_release, odeeoSDKIdentifier$odeeoSdk_release, applicationID$odeeoSdk_release, OdeeoSDK.SDK_VERSION, engineName, "android", lValueOf, numValueOf, Float.valueOf(j.roundTwo(io.odeeo.internal.k2.b.getDeviceVolumePercent$default(this.f71608c, 0, 1, null))), cVar == null ? null : Integer.valueOf(cVar.getIntValue())), null, 4, null);
    }

    public void sessionEnd$odeeoSdk_release() {
        sendSessionEvent$odeeoSdk_release$default(this, "internalSessionEnd", Double.valueOf(Math.ceil(getSessionLengthMillis$odeeoSdk_release() / 1000.0d)), null, 4, null);
        a(0L);
        b(0L);
        setSessionID$odeeoSdk_release("");
        this.f71611f = false;
        this.f71612g = false;
        io.odeeo.internal.w1.b.f76269a.d("SessionManager sessionEnd " + this + '}');
    }

    @Nullable
    public Object sessionStart(@NotNull jc.c<? super m> cVar) {
        return b(this, cVar);
    }

    public final void setSessionActiveStartTime$odeeoSdk_release(long j10) {
        this.f71615j = j10;
    }

    public final void setSessionActiveStartUnixEpochTime$odeeoSdk_release(long j10) {
        this.f71616k = j10;
    }

    public final void setSessionID$odeeoSdk_release(@NotNull String value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferences = this.f71614i;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(SDKConstants.PARAM_SESSION_ID, value)) == null) {
            return;
        }
        editorPutString.apply();
        m mVar = m.f77947a;
    }

    public final void setSessionLengthMillis$odeeoSdk_release(long j10) {
        this.f71614i.edit().putLong("sessionLengthMillis", j10).apply();
    }

    public final void setTrackingEventURL(@Nullable String str) {
        this.f71613h = str;
    }

    public final void setWasHeadphonesConnectedInCurrentSession(boolean z10) {
        this.f71612g = z10;
    }

    public final void setWasMinimumVolumeLevelSetByUserInCurrentSession(boolean z10) {
        this.f71611f = z10;
    }

    @NotNull
    public String toString() {
        if (Build.VERSION.SDK_INT < 26) {
            return "==============\nSessionManager\nTODO(\"VERSION.SDK_INT < O (26)\")";
        }
        return kotlin.text.j.trimMargin$default("\n             |==============\n             | SessionManager\n             | trackingEventURL         ::: " + ((Object) this.f71613h) + "\n             | sessionID                ::: " + getSessionID$odeeoSdk_release() + "\n             | sessionInactiveStartTime ::: " + d(b()) + "\n             | sessionInactiveStartTime ::: " + b() + "\n             | sessionLengthMillis      ::: " + getSessionLengthMillis$odeeoSdk_release() + "\n             | sessionActiveStartTime   ::: " + d(this.f71616k) + "\n             | sessionActiveStartTime   ::: " + this.f71616k + "\n             |\n        ", null, 1, null);
    }

    public final void a(long j10) {
        this.f71614i.edit().putLong("sessionInactiveStartTime", j10).apply();
    }

    public final void b(long j10) {
        this.f71614i.edit().putLong("sessionInactiveStartUnixEpochTime", j10).apply();
    }

    public static /* synthetic */ Object a(d dVar, jc.c cVar) {
        long currentTime$odeeoSdk_release = dVar.getCurrentTime$odeeoSdk_release();
        dVar.setSessionActiveStartTime$odeeoSdk_release(currentTime$odeeoSdk_release);
        dVar.setSessionActiveStartUnixEpochTime$odeeoSdk_release(System.currentTimeMillis());
        if ((currentTime$odeeoSdk_release - dVar.a()) / ((long) 1000) >= dVar.getConfigManager$odeeoSdk_release().getGlobalConfig().getSessionTimeout()) {
            dVar.sessionEnd$odeeoSdk_release();
            Object objSessionStart = dVar.sessionStart(cVar);
            return objSessionStart == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSessionStart : m.f77947a;
        }
        io.odeeo.internal.w1.b.f76269a.d("SessionManager resume " + dVar + '}');
        return m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object b(io.odeeo.internal.e1.d r10, jc.c r11) {
        /*
            boolean r0 = r11 instanceof io.odeeo.internal.e1.d.b
            if (r0 == 0) goto L13
            r0 = r11
            io.odeeo.internal.e1.d$b r0 = (io.odeeo.internal.e1.d.b) r0
            int r1 = r0.f71620d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f71620d = r1
            goto L18
        L13:
            io.odeeo.internal.e1.d$b r0 = new io.odeeo.internal.e1.d$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f71618b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f71620d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.f71617a
            io.odeeo.internal.e1.d r10 = (io.odeeo.internal.e1.d) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8a
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.throwOnFailure(r11)
            io.odeeo.internal.w1.b r11 = io.odeeo.internal.w1.b.f76269a
            java.lang.String r2 = "SessionManager sessionStart"
            r11.d(r2)
            java.lang.String r11 = r10.getSessionID$odeeoSdk_release()
            boolean r11 = kotlin.text.j.isBlank(r11)
            if (r11 != 0) goto L4c
            r10.sessionEnd$odeeoSdk_release()
        L4c:
            r4 = 0
            r10.setSessionLengthMillis$odeeoSdk_release(r4)
            long r4 = r10.getCurrentTime$odeeoSdk_release()
            r10.setSessionActiveStartTime$odeeoSdk_release(r4)
            java.lang.String r11 = r10.generateSessionId$odeeoSdk_release()
            r10.setSessionID$odeeoSdk_release(r11)
            r11 = 0
            r10.setWasMinimumVolumeLevelSetByUserInCurrentSession(r11)
            r10.setWasHeadphonesConnectedInCurrentSession(r11)
            io.odeeo.sdk.OdeeoSDK r11 = io.odeeo.sdk.OdeeoSDK.INSTANCE
            r11.resetAllAdUnitsRequestTypeToStandard$odeeoSdk_release()
            io.odeeo.sdk.r r11 = r10.f71609d
            io.odeeo.sdk.r$c r7 = r11.getHeadphoneStatus$odeeoSdk_release()
            r8 = 2
            r9 = 0
            java.lang.String r5 = "internalSessionStart"
            r6 = 0
            r4 = r10
            sendSessionEvent$odeeoSdk_release$default(r4, r5, r6, r7, r8, r9)
            io.odeeo.internal.h1.a r11 = r10.getConfigManager$odeeoSdk_release()
            r0.f71617a = r10
            r0.f71620d = r3
            r2 = 0
            java.lang.Object r11 = io.odeeo.internal.h1.a.fetchAppConfig$default(r11, r2, r0, r3, r2)
            if (r11 != r1) goto L8a
            return r1
        L8a:
            io.odeeo.sdk.r r11 = r10.f71609d
            r11.initializeAndReportConnectedDevices()
            io.odeeo.internal.w1.b r11 = io.odeeo.internal.w1.b.f76269a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "SessionManager sessionStart "
            r0.append(r1)
            r0.append(r10)
            r10 = 125(0x7d, float:1.75E-43)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.d(r10)
            kotlin.m r10 = kotlin.m.f77947a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.e1.d.b(io.odeeo.internal.e1.d, jc.c):java.lang.Object");
    }
}
