package io.odeeo.sdk;

import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.sdk.AdUnitBase;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes10.dex */
public final class p {
    public static final p A;
    public static final p B;
    public static final p C;
    public static final p D;
    public static final p E;
    public static final p F;
    public static final p G;
    public static final p H;
    public static final p I;
    public static final /* synthetic */ p[] J;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f76806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f76807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f76808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f76809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f76810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p f76811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p f76812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p f76813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f76814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f76815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p f76816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f76817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p f76818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p f76819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p f76820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p f76821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f76822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f76823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p f76824u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p f76825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p f76826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p f76827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p f76828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p f76829z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AdUnitBase.EventType f76830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76831b;

    static {
        AdUnitBase.EventType eventType = AdUnitBase.EventType.INTERNAL_PAUSE;
        f76806c = new p("EVENT_APPLICATION_BACKGROUND", 0, eventType, 200);
        AdUnitBase.EventType eventType2 = AdUnitBase.EventType.INTERNAL_RESUME;
        f76807d = new p("EVENT_APPLICATION_FOREGROUND", 1, eventType2, 201);
        f76808e = new p("EVENT_REWARDED_POPUP_APPEAR", 2, eventType, 202);
        f76809f = new p("EVENT_REWARDED_POPUP_DISAPPEAR", 3, eventType2, 203);
        f76810g = new p("EVENT_AUDIOSESSION_INTERUPTION_BEGAN", 4, eventType, 204);
        f76811h = new p("EVENT_AUDIOSESSION_INTERUPTION_ENDED", 5, eventType2, 205);
        f76812i = new p("EVENT_AUDIOSESSION_PAUSED_BY_CLICK", 6, eventType, 206);
        f76813j = new p("EVENT_AUDIOSESSION_RESUMED_AFTER_CLICK", 7, eventType2, 209);
        AdUnitBase.EventType eventType3 = AdUnitBase.EventType.INTERNAL_VOLUME_CHANGE;
        f76814k = new p("EVENT_USER_CHANGE_VOLUME_BY_BUTTON", 8, eventType3, 210);
        f76815l = new p("EVENT_CHANGE_VOLUME_BY_SDK", 9, eventType3, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
        AdUnitBase.EventType eventType4 = AdUnitBase.EventType.INTERNAL_ELIMINATE_AD;
        f76816m = new p("EVENT_DEVELOPER_CLOSED_AD_BY_METHOD", 10, eventType4, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
        f76817n = new p("EVENT_DEVELOPER_CLOSED_AD_BY_BUTTON", 11, eventType4, 212);
        f76818o = new p("EVENT_AD_EXPIRED", 12, eventType4, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE);
        f76819p = new p("EVENT_REWARDED_OFFER", 13, AdUnitBase.EventType.REWARDED_OFFER, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
        AdUnitBase.EventType eventType5 = AdUnitBase.EventType.AD_NOT_SERVED;
        f76820q = new p("EVENT_AD_NOT_SERVED_DUE_TO_RECT", 14, eventType5, 215);
        f76821r = new p("EVENT_INTERNAL_REWARD_GRANTED", 15, AdUnitBase.EventType.INTERNAL_REWARD_GRANTED, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE);
        f76822s = new p("EVENT_INTERNAL_REWARD_REJECTED", 16, AdUnitBase.EventType.INTERNAL_REWARD_REJECTED, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE);
        f76823t = new p("INTERNAL_AUDIBLE_IMPRESSION", 17, AdUnitBase.EventType.INTERNAL_AUDIBLE_IMPRESSION, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE);
        f76824u = new p("EVENT_INTERNAL_CURRENT_VOLUME_LEVEL", 18, AdUnitBase.EventType.INTERNAL_CURRENT_VOLUME_LEVEL, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
        f76825v = new p("EVENT_REWARDED_AD_BEGAN", 19, eventType, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE);
        f76826w = new p("EVENT_REWARDED_AD_ENDED", 20, eventType2, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
        f76827x = new p("EVENT_AD_COVERAGE_BEGAN", 21, eventType, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
        f76828y = new p("EVENT_AD_COVERAGE_ENDED", 22, eventType2, 224);
        f76829z = new p("EVENT_AD_POSITION_CHANGE", 23, AdUnitBase.EventType.INTERNAL_AD_POSITION_CHANGE, 230);
        A = new p("EVENT_AD_SUSPENDED", 24, eventType, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
        B = new p("EVENT_AD_RESUMED", 25, eventType2, 227);
        C = new p("EVENT_REWARDED_POPUP_TIMEOUT", 26, eventType4, 228);
        D = new p("EVENT_AD_NOT_SERVED_DUE_TO_AUDIO_SESSION", 27, eventType5, 229);
        AdUnitBase.EventType eventType6 = AdUnitBase.EventType.INTERNAL_HEADPHONES_DISCONNECTED;
        E = new p("EVENT_WIRED_HEADPHONES_DISCONNECTED", 28, eventType6, 2071);
        F = new p("EVENT_WIRELESS_HEADPHONES_DISCONNECTED", 29, eventType6, 2072);
        AdUnitBase.EventType eventType7 = AdUnitBase.EventType.INTERNAL_HEADPHONES_CONNECTED;
        G = new p("EVENT_WIRED_HEADPHONES_CONNECTED", 30, eventType7, 2081);
        H = new p("EVENT_WIRELESS_HEADPHONES_CONNECTED", 31, eventType7, 2082);
        I = new p("EVENT_INTERNAL_AD_RENDERED", 32, AdUnitBase.EventType.INTERNAL_AD_RENDERED, 231);
        J = a();
    }

    public p(String str, int i10, AdUnitBase.EventType eventType, int i11) {
        this.f76830a = eventType;
        this.f76831b = i11;
    }

    public static final /* synthetic */ p[] a() {
        return new p[]{f76806c, f76807d, f76808e, f76809f, f76810g, f76811h, f76812i, f76813j, f76814k, f76815l, f76816m, f76817n, f76818o, f76819p, f76820q, f76821r, f76822s, f76823t, f76824u, f76825v, f76826w, f76827x, f76828y, f76829z, A, B, C, D, E, F, G, H, I};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) J.clone();
    }

    @NotNull
    public final String eventId() {
        return this.f76830a.getValue();
    }

    public final int getCode() {
        return this.f76831b;
    }

    @NotNull
    public final AdUnitBase.EventType getEventType() {
        return this.f76830a;
    }

    public final void sendCustomEvent$odeeoSdk_release(@NotNull AdUnitBase<?> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f76830a.sendCustomEvent(block, this.f76831b);
    }
}
