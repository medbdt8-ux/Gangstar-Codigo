package io.odeeo.sdk;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.extractor.ts.TsExtractor;
import com.iab.omid.library.odeeoio.Omid;
import com.iab.omid.library.odeeoio.adsession.media.Position;
import com.iab.omid.library.odeeoio.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.odeeo.internal.l2.j;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.callbackData.ImpressionData;
import io.odeeo.sdk.v;
import io.odeeo.sdk.w;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdUnitBase<T extends w<T>> implements v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.f f76576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f76577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l2.c<T> f76578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final n f76579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final View f76580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f76581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f76582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.c f76583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c2.e f76584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.h f76585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final a f76586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.b2.b f76587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f76588m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public PopupWindow f76589n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.b2.a f76590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f76591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f76592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final String f76593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.c2.a f76594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.l2.i f76595t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public kotlinx.coroutines.s f76596u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.l2.j f76597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final Observer<Integer> f76598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final Observer<io.odeeo.internal.f1.g> f76599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final Observer<Boolean> f76600y;

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnitBase$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnitBase$1", f = "AdUnitBase.kt", i = {}, l = {TsExtractor.TS_PACKET_SIZE}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AdUnitBase<T> f76602b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdUnitBase<T> adUnitBase, jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.f76602b = adUnitBase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new AnonymousClass1(this.f76602b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76601a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.e lifecycleState = this.f76602b.f76576a.getLifecycleState();
                final AdUnitBase<T> adUnitBase = this.f76602b;
                kotlinx.coroutines.flow.f fVar = new kotlinx.coroutines.flow.f() { // from class: io.odeeo.sdk.AdUnitBase.1.1
                    @Override // kotlinx.coroutines.flow.f
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jc.c cVar) {
                        return emit((io.odeeo.internal.c1.a) obj2, (jc.c<? super kotlin.m>) cVar);
                    }

                    @Nullable
                    public final Object emit(@NotNull io.odeeo.internal.c1.a aVar, @NotNull jc.c<? super kotlin.m> cVar) {
                        adUnitBase.handleLifecycleState$odeeoSdk_release(aVar);
                        return kotlin.m.f77947a;
                    }
                };
                this.f76601a = 1;
                if (lifecycleState.collect(fVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76608a;
        public static final EventType INTERNAL_AD_POSITION_CHANGE = new EventType("INTERNAL_AD_POSITION_CHANGE", 0, "internalAdPositionChange");
        public static final EventType INTERNAL_PAUSE = new EventType("INTERNAL_PAUSE", 1, "internalPause");
        public static final EventType INTERNAL_RESUME = new EventType("INTERNAL_RESUME", 2, "internalResume");
        public static final EventType INTERNAL_VOLUME_CHANGE = new EventType("INTERNAL_VOLUME_CHANGE", 3, "internalVolumeChange");
        public static final EventType INTERNAL_CURRENT_VOLUME_LEVEL = new EventType("INTERNAL_CURRENT_VOLUME_LEVEL", 4, "internalCurrentVolumeLevel");
        public static final EventType INTERNAL_ELIMINATE_AD = new EventType("INTERNAL_ELIMINATE_AD", 5, "internalCloseAd");
        public static final EventType REWARDED_OFFER = new EventType("REWARDED_OFFER", 6, "internalRewardedOffer");
        public static final EventType INTERNAL_REWARD_GRANTED = new INTERNAL_REWARD_GRANTED("INTERNAL_REWARD_GRANTED", 7);
        public static final EventType INTERNAL_REWARD_REJECTED = new INTERNAL_REWARD_REJECTED("INTERNAL_REWARD_REJECTED", 8);
        public static final EventType AD_NOT_SERVED = new EventType("AD_NOT_SERVED", 9, "internalAdNotServed");
        public static final EventType INTERNAL_SHOW_AD = new EventType("INTERNAL_SHOW_AD", 10, "internalShowAd");
        public static final EventType INTERNAL_AUDIBLE_IMPRESSION = new EventType("INTERNAL_AUDIBLE_IMPRESSION", 11, "internalAudibleImpression");
        public static final EventType INTERNAL_HEADPHONES_DISCONNECTED = new INTERNAL_HEADPHONES_DISCONNECTED("INTERNAL_HEADPHONES_DISCONNECTED", 12);
        public static final EventType INTERNAL_HEADPHONES_CONNECTED = new INTERNAL_HEADPHONES_CONNECTED("INTERNAL_HEADPHONES_CONNECTED", 13);
        public static final EventType INTERNAL_AD_RENDERED = new EventType("INTERNAL_AD_RENDERED", 14, "internalAdRendered");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ EventType[] f76607b = a();

        public static final class INTERNAL_HEADPHONES_CONNECTED extends EventType {
            public INTERNAL_HEADPHONES_CONNECTED(String str, int i10) {
                super(str, i10, "internalHeadphonesConnected", null);
            }

            @Override // io.odeeo.sdk.AdUnitBase.EventType
            public void sendCustomEvent(@NotNull final AdUnitBase<?> block, final int i10) {
                Intrinsics.checkNotNullParameter(block, "block");
                block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$EventType$INTERNAL_HEADPHONES_CONNECTED$sendCustomEvent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((io.odeeo.internal.c2.c) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                        Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                        sendInternalEvent.setEventId(this.f76609a.getValue());
                        sendInternalEvent.setEventCode(Integer.valueOf(i10));
                        sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                        sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                    }
                });
            }
        }

        public static final class INTERNAL_HEADPHONES_DISCONNECTED extends EventType {
            public INTERNAL_HEADPHONES_DISCONNECTED(String str, int i10) {
                super(str, i10, "internalHeadphonesDisconnected", null);
            }

            @Override // io.odeeo.sdk.AdUnitBase.EventType
            public void sendCustomEvent(@NotNull final AdUnitBase<?> block, final int i10) {
                Intrinsics.checkNotNullParameter(block, "block");
                block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$EventType$INTERNAL_HEADPHONES_DISCONNECTED$sendCustomEvent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((io.odeeo.internal.c2.c) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                        Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                        sendInternalEvent.setEventId(this.f76612a.getValue());
                        sendInternalEvent.setEventCode(Integer.valueOf(i10));
                        sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                        sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                    }
                });
            }
        }

        public static final class INTERNAL_REWARD_GRANTED extends EventType {
            public INTERNAL_REWARD_GRANTED(String str, int i10) {
                super(str, i10, "internalRewardGranted", null);
            }

            @Override // io.odeeo.sdk.AdUnitBase.EventType
            public void sendCustomEvent(@NotNull final AdUnitBase<?> block, final int i10) {
                Intrinsics.checkNotNullParameter(block, "block");
                block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$EventType$INTERNAL_REWARD_GRANTED$sendCustomEvent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((io.odeeo.internal.c2.c) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                        Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                        sendInternalEvent.setEventId(this.f76615a.getValue());
                        sendInternalEvent.setEventCode(Integer.valueOf(i10));
                        sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                        sendInternalEvent.setCallbackUrl(block.f76576a.getAdInfo().getRewardGrantedCallbackUrl());
                        sendInternalEvent.setRewardAmount(Float.valueOf(block.getAdView$odeeoSdk_release().getRewardedData().getAmount()));
                        sendInternalEvent.setRewardType(block.getAdView$odeeoSdk_release().getRewardedData().getType().getValue());
                        sendInternalEvent.setTimeToReward(Integer.valueOf(block.f76576a.getTimeToRewardInSeconds(block.g())));
                        sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                        sendInternalEvent.setAudibilityEnforced(io.odeeo.internal.c2.d.f70787a.map(i10, block.f76577b.isAudibilityCurrentlyEnforced$odeeoSdk_release(), block.f76591p));
                    }
                });
            }
        }

        public static final class INTERNAL_REWARD_REJECTED extends EventType {
            public INTERNAL_REWARD_REJECTED(String str, int i10) {
                super(str, i10, "internalRewardRejected", null);
            }

            @Override // io.odeeo.sdk.AdUnitBase.EventType
            public void sendCustomEvent(@NotNull final AdUnitBase<?> block, final int i10) {
                Intrinsics.checkNotNullParameter(block, "block");
                block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$EventType$INTERNAL_REWARD_REJECTED$sendCustomEvent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((io.odeeo.internal.c2.c) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                        Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                        sendInternalEvent.setEventId(this.f76618a.getValue());
                        sendInternalEvent.setEventCode(Integer.valueOf(i10));
                        sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                        sendInternalEvent.setCallbackUrl(block.f76576a.getAdInfo().getRewardRejectedCallbackUrl());
                        sendInternalEvent.setRewardAmount(Float.valueOf(block.getAdView$odeeoSdk_release().getRewardedData().getAmount()));
                        sendInternalEvent.setRewardType(block.getAdView$odeeoSdk_release().getRewardedData().getType().getValue());
                        sendInternalEvent.setTimeToReward(Integer.valueOf(block.f76576a.getTimeToRewardInSeconds(block.g())));
                        sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                        sendInternalEvent.setAudibilityEnforced(io.odeeo.internal.c2.d.f70787a.map(i10, block.f76577b.isAudibilityCurrentlyEnforced$odeeoSdk_release(), block.i()));
                    }
                });
            }
        }

        public /* synthetic */ EventType(String str, int i10, String str2, kotlin.jvm.internal.l lVar) {
            this(str, i10, str2);
        }

        public static final /* synthetic */ EventType[] a() {
            return new EventType[]{INTERNAL_AD_POSITION_CHANGE, INTERNAL_PAUSE, INTERNAL_RESUME, INTERNAL_VOLUME_CHANGE, INTERNAL_CURRENT_VOLUME_LEVEL, INTERNAL_ELIMINATE_AD, REWARDED_OFFER, INTERNAL_REWARD_GRANTED, INTERNAL_REWARD_REJECTED, AD_NOT_SERVED, INTERNAL_SHOW_AD, INTERNAL_AUDIBLE_IMPRESSION, INTERNAL_HEADPHONES_DISCONNECTED, INTERNAL_HEADPHONES_CONNECTED, INTERNAL_AD_RENDERED};
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public static EventType[] values() {
            return (EventType[]) f76607b.clone();
        }

        @NotNull
        public final String getValue() {
            return this.f76608a;
        }

        public void sendCustomEvent(@NotNull final AdUnitBase<?> block, final int i10) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$EventType$sendCustomEvent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((io.odeeo.internal.c2.c) obj);
                    return kotlin.m.f77947a;
                }

                public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                    Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                    sendInternalEvent.setEventId(this.f76621a.getValue());
                    sendInternalEvent.setEventCode(Integer.valueOf(i10));
                    sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                    sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                    sendInternalEvent.setAudibilityEnforced(io.odeeo.internal.c2.d.f70787a.map(i10, block.f76577b.isAudibilityCurrentlyEnforced$odeeoSdk_release(), block.i()));
                }
            });
        }

        public EventType(String str, int i10, String str2) {
            this.f76608a = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TrackEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f76625a;
        public static final TrackEvent Mute = new TrackEvent("Mute", 0, CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        public static final TrackEvent UnMute = new TrackEvent("UnMute", 1, CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        public static final TrackEvent Pause = new TrackEvent("Pause", 2, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        public static final TrackEvent Resume = new TrackEvent("Resume", 3, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        public static final TrackEvent Skip = new TrackEvent("Skip", 4, "skip");
        public static final TrackEvent Start = new TrackEvent("Start", 5, "start");
        public static final TrackEvent FirstQuartile = new TrackEvent("FirstQuartile", 6, "firstQuartile");
        public static final TrackEvent MidPoint = new TrackEvent("MidPoint", 7, CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
        public static final TrackEvent ThirdQuartile = new TrackEvent("ThirdQuartile", 8, "thirdQuartile");
        public static final TrackEvent Complete = new TrackEvent("Complete", 9, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
        public static final TrackEvent Close = new TrackEvent("Close", 10, "close");
        public static final TrackEvent CreativeView = new TrackEvent("CreativeView", 11, "creativeView");
        public static final TrackEvent Click = new TrackEvent("Click", 12, "click");
        public static final TrackEvent Impression = new Impression("Impression", 13);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ TrackEvent[] f76624b = a();

        public static final class Impression extends TrackEvent {
            public Impression(String str, int i10) {
                super(str, i10, "impression", null);
            }

            @Override // io.odeeo.sdk.AdUnitBase.TrackEvent
            public void sendInternalEvent(@NotNull final AdUnitBase<?> block) {
                final String string;
                Intrinsics.checkNotNullParameter(block, "block");
                if (block.d() == 0) {
                    string = "320X50";
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(block.d());
                    sb2.append('X');
                    sb2.append(block.d());
                    string = sb2.toString();
                }
                block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$TrackEvent$Impression$sendInternalEvent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((io.odeeo.internal.c2.c) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                        Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                        sendInternalEvent.setEventId(this.f76626a.getValue());
                        sendInternalEvent.setAdUnitSize(string);
                        sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                        sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                        sendInternalEvent.setHeadphonesStatus(Integer.valueOf(block.f76577b.getOdeeoAudioManager$odeeoSdk_release().getHeadphoneStatus$odeeoSdk_release().getIntValue()));
                        sendInternalEvent.setActionButtonPosition(block.c());
                    }
                });
            }
        }

        public /* synthetic */ TrackEvent(String str, int i10, String str2, kotlin.jvm.internal.l lVar) {
            this(str, i10, str2);
        }

        public static final /* synthetic */ TrackEvent[] a() {
            return new TrackEvent[]{Mute, UnMute, Pause, Resume, Skip, Start, FirstQuartile, MidPoint, ThirdQuartile, Complete, Close, CreativeView, Click, Impression};
        }

        public static TrackEvent valueOf(String str) {
            return (TrackEvent) Enum.valueOf(TrackEvent.class, str);
        }

        public static TrackEvent[] values() {
            return (TrackEvent[]) f76624b.clone();
        }

        @NotNull
        public final String getValue() {
            return this.f76625a;
        }

        public void sendInternalEvent(@NotNull final AdUnitBase<?> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.a(new oc.l() { // from class: io.odeeo.sdk.AdUnitBase$TrackEvent$sendInternalEvent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((io.odeeo.internal.c2.c) obj);
                    return kotlin.m.f77947a;
                }

                public final void invoke(@NotNull io.odeeo.internal.c2.c sendInternalEvent) {
                    Intrinsics.checkNotNullParameter(sendInternalEvent, "$this$sendInternalEvent");
                    sendInternalEvent.setEventId(this.f76630a.getValue());
                    sendInternalEvent.setDeviceVolume(Float.valueOf(block.f76577b.getDeviceVolumePercent()));
                    sendInternalEvent.setPayload(block.f76576a.getAdInfo().getTrackingEventPayload$odeeoSdk_release());
                }
            });
        }

        public TrackEvent(String str, int i10, String str2) {
            this.f76625a = str2;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[io.odeeo.internal.f1.f.values().length];
            iArr[io.odeeo.internal.f1.f.Ended.ordinal()] = 1;
            iArr[io.odeeo.internal.f1.f.FinishFailure.ordinal()] = 2;
            iArr[io.odeeo.internal.f1.f.BufferingFinished.ordinal()] = 3;
            iArr[io.odeeo.internal.f1.f.BufferingStarted.ordinal()] = 4;
            iArr[io.odeeo.internal.f1.f.Ready.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[io.odeeo.internal.c1.a.values().length];
            iArr2[io.odeeo.internal.c1.a.OnResumed.ordinal()] = 1;
            iArr2[io.odeeo.internal.c1.a.OnPaused.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.AdUnitBase$onViewClicked$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AdUnitBase$onViewClicked$1", f = "AdUnitBase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C40881 extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AdUnitBase<T> f76635b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C40881(AdUnitBase<T> adUnitBase, jc.c<? super C40881> cVar) {
            super(2, cVar);
            this.f76635b = adUnitBase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new C40881(this.f76635b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76634a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                n nVar = this.f76635b.f76579d;
                if (nVar != null) {
                    nVar.onClick();
                }
            } catch (Exception e10) {
                io.odeeo.internal.w1.b.f76269a.w(e10, "Error in client onClick callback");
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C40881) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public /* synthetic */ AdUnitBase(io.odeeo.internal.c1.f fVar, e eVar, io.odeeo.internal.l2.c cVar, n nVar, View view, String str, String str2, io.odeeo.internal.e1.c cVar2, io.odeeo.internal.c2.e eVar2, io.odeeo.internal.h1.h hVar, a aVar, kotlin.jvm.internal.l lVar) {
        this(fVar, eVar, cVar, nVar, view, str, str2, cVar2, eVar2, hVar, aVar);
    }

    public static final void a(AdUnitBase this$0, Integer it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        Context context = this$0.f76580e.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "rootView.context");
        if (!rVar.isNetworkConnected(context)) {
            this$0.finishWithError(new io.odeeo.internal.f1.e(8054, null));
        } else {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            this$0.timerTick$odeeoSdk_release(it.intValue());
        }
    }

    public static /* synthetic */ void updateBannerPosition$default(AdUnitBase adUnitBase, AdPosition.BannerPosition bannerPosition, AdPosition.BannerPosition bannerPosition2, int i10, int i11, WindowInsetsCompat windowInsetsCompat, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateBannerPosition");
        }
        if ((i12 & 16) != 0) {
            windowInsetsCompat = ViewCompat.getRootWindowInsets(adUnitBase.f76580e);
        }
        adUnitBase.updateBannerPosition(bannerPosition, bannerPosition2, i10, i11, windowInsetsCompat);
    }

    public static /* synthetic */ void updateIconPosition$default(AdUnitBase adUnitBase, AdPosition.IconPosition iconPosition, AdPosition.IconPosition iconPosition2, int i10, int i11, int i12, int i13, WindowInsetsCompat windowInsetsCompat, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateIconPosition");
        }
        adUnitBase.updateIconPosition(iconPosition, iconPosition2, i10, i11, i12, i13, (i14 & 64) != 0 ? ViewCompat.getRootWindowInsets(adUnitBase.f76580e) : windowInsetsCompat);
    }

    public final void b() {
        BuildersKt__Builders_commonKt.launch$default(this.f76596u, null, null, new AdUnitBase$finishWithRewardedPopupTimeout$1(this, null), 3, null);
    }

    public final String c() {
        w placementData$odeeoSdk_release = this.f76578c.getPlacementData$odeeoSdk_release();
        return placementData$odeeoSdk_release instanceof q ? ((q) placementData$odeeoSdk_release).getActionButtonPosition().getValue() : "null";
    }

    public final void checkIsVolumeReachedMinimum() {
        e.checkIsVolumeReachedMinimum$odeeoSdk_release$default(this.f76577b, 0.0f, 1, null);
    }

    public final void checkMuteButtonState$odeeoSdk_release(boolean z10) {
        if (this.f76587l.isMuteShowed() || !z10 || !this.f76577b.isPlaying()) {
            this.f76587l = io.odeeo.internal.b2.b.copy$default(this.f76587l, false, false, 2, null);
        } else {
            this.f76587l = io.odeeo.internal.b2.b.copy$default(this.f76587l, true, false, 2, null);
            this.f76578c.setMuteButtonEnabled(this.f76577b.isMuteEnabled());
        }
    }

    public final void checkSkipButtonState$odeeoSdk_release(boolean z10) {
        if (this.f76587l.isSkipShowed() || !z10) {
            return;
        }
        this.f76587l = io.odeeo.internal.b2.b.copy$default(this.f76587l, false, true, 1, null);
        this.f76578c.turnOnSkipButton();
    }

    public int d() {
        return 0;
    }

    @NotNull
    public final io.odeeo.internal.h1.h e() {
        return this.f76585j;
    }

    @NotNull
    public final String f() {
        return this.f76581f;
    }

    public void finishWithError(@NotNull io.odeeo.internal.f1.e error) {
        Intrinsics.checkNotNullParameter(error, "error");
        h();
        this.f76583h.skippedMediaEvent();
        this.f76583h.finish();
        n nVar = this.f76579d;
        if (nVar != null) {
            nVar.onClose(io.odeeo.internal.k2.h.f72878a.map(error));
        }
        if (i() && !this.f76591p) {
            p.f76822s.sendCustomEvent$odeeoSdk_release(this);
        }
        switch (error.getErrorCode()) {
            case AdUnit.ERROR_STOPPED_MANUALLY /* 8010 */:
                p.f76816m.sendCustomEvent$odeeoSdk_release(this);
                break;
            case AdUnit.ERROR_PAUSE_EXPIRED /* 8011 */:
                p.f76818o.sendCustomEvent$odeeoSdk_release(this);
                break;
            case AdUnit.ERROR_STOPPED_CLOSEBTN /* 8012 */:
                p.f76817n.sendCustomEvent$odeeoSdk_release(this);
                break;
        }
        io.odeeo.internal.c2.e eVar = this.f76584i;
        io.odeeo.internal.c1.f fVar = this.f76576a;
        TrackEvent trackEvent = TrackEvent.Skip;
        eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
        trackEvent.sendInternalEvent(this);
        io.odeeo.internal.c2.e eVar2 = this.f76584i;
        io.odeeo.internal.c1.f fVar2 = this.f76576a;
        TrackEvent trackEvent2 = TrackEvent.Close;
        eVar2.sendExternalTrackingEvents(fVar2.getExternalEventUrl(trackEvent2));
        trackEvent2.sendInternalEvent(this);
        a();
        if (error.getErrorCode() != 8011) {
            this.f76577b.restoreVolumeLevelIfNeeded$odeeoSdk_release();
        }
        this.f76595t.dismiss(AdUnit.CloseReason.Other);
        this.f76595t.release();
    }

    public void finishWithSuccess() {
        h();
        this.f76590o = io.odeeo.internal.b2.a.COMPLETED;
        this.f76583h.completeMediaEvent();
        this.f76583h.finish();
        n nVar = this.f76579d;
        if (nVar != null) {
            nVar.onClose(AdUnit.CloseReason.AdCompleted);
        }
        io.odeeo.internal.c2.e eVar = this.f76584i;
        io.odeeo.internal.c1.f fVar = this.f76576a;
        TrackEvent trackEvent = TrackEvent.Complete;
        eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
        trackEvent.sendInternalEvent(this);
        p.f76824u.sendCustomEvent$odeeoSdk_release(this);
        a();
        this.f76577b.restoreVolumeLevelIfNeeded$odeeoSdk_release();
        this.f76595t.dismiss(AdUnit.CloseReason.Other);
        this.f76595t.release();
    }

    @NotNull
    public AdUnit.RewardType g() {
        return AdUnit.RewardType.Undefined;
    }

    @NotNull
    public final io.odeeo.internal.b2.a getAdPlaybackProgressState$odeeoSdk_release() {
        return this.f76590o;
    }

    @NotNull
    public abstract io.odeeo.internal.v1.b getAdUnitType();

    @NotNull
    public final io.odeeo.internal.l2.c<T> getAdView$odeeoSdk_release() {
        return this.f76578c;
    }

    public final boolean getAudibilityEnforced() {
        return this.f76577b.isAudibilityCurrentlyEnforced$odeeoSdk_release();
    }

    @NotNull
    public final kotlinx.coroutines.s getCoroutineScope$odeeoSdk_release() {
        return this.f76596u;
    }

    @NotNull
    public final j.a getCurrentCoverageStatus$odeeoSdk_release() {
        io.odeeo.internal.l2.j jVar = this.f76597v;
        kotlin.jvm.internal.l lVar = null;
        kotlinx.coroutines.flow.e coverageStatusStateFlow = jVar == null ? null : jVar.getCoverageStatusStateFlow();
        kotlinx.coroutines.flow.u uVar = coverageStatusStateFlow instanceof kotlinx.coroutines.flow.u ? (kotlinx.coroutines.flow.u) coverageStatusStateFlow : null;
        j.a aVar = uVar == null ? null : (j.a) uVar.getValue();
        return aVar == null ? new j.a.c(false, 1, lVar) : aVar;
    }

    public final boolean getIsSuspended() {
        return ((Boolean) this.f76577b.isSuspended().invoke()).booleanValue();
    }

    @NotNull
    public final io.odeeo.internal.l2.i getLowVolumePopup$odeeoSdk_release() {
        return this.f76595t;
    }

    @Nullable
    public final PopupWindow getPopupWindow$odeeoSdk_release() {
        return this.f76589n;
    }

    @NotNull
    public final View getRootView$odeeoSdk_release() {
        return this.f76580e;
    }

    @Nullable
    public final io.odeeo.internal.l2.j getRootViewChecker$odeeoSdk_release() {
        return this.f76597v;
    }

    @NotNull
    public final io.odeeo.internal.c1.f getViewModel$odeeoSdk_release() {
        return this.f76576a;
    }

    public final void h() {
        this.f76577b.stopAndRelease();
        this.f76578c.getWebView$odeeoSdk_release().clearAd();
        PopupWindow popupWindow = this.f76589n;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void handleLifecycleState$odeeoSdk_release(@Nullable io.odeeo.internal.c1.a aVar) {
        int i10 = aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$1[aVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            pauseInternal$odeeoSdk_release(AdUnit.StateChangeReason.ApplicationInBackground);
            return;
        }
        if (!isCurrentlyCovered$odeeoSdk_release() && !getIsSuspended()) {
            resumeInternal$odeeoSdk_release(AdUnit.StateChangeReason.ApplicationInForeground);
        }
        io.odeeo.internal.l2.j jVar = this.f76597v;
        if (jVar == null) {
            return;
        }
        jVar.forceCoverageCheck();
    }

    public final boolean i() {
        return getAdUnitType() == io.odeeo.internal.v1.b.RewardedAudioBannerAd || getAdUnitType() == io.odeeo.internal.v1.b.RewardedAudioIconAd;
    }

    public final void initializeVerifications$odeeoSdk_release() {
        List<io.odeeo.internal.z1.a> verifications$odeeoSdk_release = this.f76576a.getAdInfo().getVerifications$odeeoSdk_release();
        if (Omid.isActive()) {
            if (verifications$odeeoSdk_release == null || verifications$odeeoSdk_release.isEmpty()) {
                io.odeeo.internal.w1.b.f76269a.w("Ad verification is empty so OM SDK can not be initialized to measure the ad's visibility.");
                return;
            }
            try {
                this.f76583h.initialize(this.f76576a.getResources(), verifications$odeeoSdk_release);
                trackOmidSessionInitializationErrors$odeeoSdk_release();
            } catch (Exception e10) {
                io.odeeo.internal.w1.b.f76269a.w("EVENT_INIT_OMID_ERROR", e10);
            }
        }
    }

    public final boolean isCurrentlyCovered$odeeoSdk_release() {
        return getCurrentCoverageStatus$odeeoSdk_release() instanceof j.a.b;
    }

    public final boolean isPaused$odeeoSdk_release() {
        return this.f76588m;
    }

    public final boolean isPausedWhenReady$odeeoSdk_release() {
        return this.f76577b.isPauseWhenReady$odeeoSdk_release();
    }

    public final boolean isPlaying() {
        return this.f76577b.isPlaying();
    }

    public final boolean isStartedPlaying() {
        return this.f76577b.isStartedPlaying$odeeoSdk_release();
    }

    public final void j() {
        io.odeeo.internal.c2.a aVar = this.f76594s;
        if (aVar != null && aVar.isReadyToSendEvent(this.f76577b.getPlayer$odeeoSdk_release().getCurrentPosition())) {
            p.f76823t.sendCustomEvent$odeeoSdk_release(this);
            this.f76594s = null;
        }
    }

    public final void onApplicationDestroy() {
        PopupWindow popupWindow = this.f76589n;
        if (popupWindow != null && popupWindow.isShowing()) {
            PopupWindow popupWindow2 = this.f76589n;
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
            }
            io.odeeo.internal.w1.b.f76269a.w("Activity Destroyed which results in Ad being Closed");
        }
        n nVar = this.f76579d;
        if (nVar != null) {
            nVar.onClose(AdUnit.CloseReason.ActivityDestroyed);
        }
        this.f76578c.release$odeeoSdk_release();
        this.f76577b.abandonAudioFocus();
        this.f76577b.stopAndRelease();
    }

    @Override // io.odeeo.sdk.v.b
    public void onViewCleared(@NotNull v webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    @Override // io.odeeo.sdk.v.b
    public void onViewClicked(@NotNull v webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.f76583h.adUserInteractionClickEvent();
        this.f76592q = true;
        String onClickTroughEvent$odeeoSdk_release = this.f76576a.getAdInfo().getOnClickTroughEvent$odeeoSdk_release();
        if (onClickTroughEvent$odeeoSdk_release != null && onClickTroughEvent$odeeoSdk_release.length() > 0) {
            this.f76584i.sendExternalTrackingEvents(this.f76576a.getAdInfo().getOnClickTrackingEvents$odeeoSdk_release());
            TrackEvent.Click.sendInternalEvent(this);
        }
        BuildersKt__Builders_commonKt.launch$default(this.f76596u, OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release(), null, new C40881(this, null), 2, null);
    }

    @Override // io.odeeo.sdk.v.b
    public void onViewError(@NotNull v webView, int i10) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    @Override // io.odeeo.sdk.v.b
    public void onViewLoaded(@NotNull v webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
    }

    public void pause(@NotNull AdUnit.StateChangeReason pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        if (!this.f76588m) {
            this.f76578c.setButtonsVisible$odeeoSdk_release(false);
        }
        pauseInternal$odeeoSdk_release(pauseReason);
        this.f76577b.pausePlayer$odeeoSdk_release();
    }

    public final void pauseInternal$odeeoSdk_release(@NotNull AdUnit.StateChangeReason pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        if (this.f76588m) {
            return;
        }
        if (pauseReason == AdUnit.StateChangeReason.AdCovered) {
            this.f76578c.getWebView$odeeoSdk_release().blockAdClicks$odeeoSdk_release();
        }
        this.f76578c.pause$odeeoSdk_release();
        this.f76583h.pauseMediaEvent();
        io.odeeo.internal.c2.e eVar = this.f76584i;
        io.odeeo.internal.c1.f fVar = this.f76576a;
        TrackEvent trackEvent = TrackEvent.Pause;
        eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
        trackEvent.sendInternalEvent(this);
        io.odeeo.internal.c2.a aVar = this.f76594s;
        if (aVar != null) {
            aVar.pause(this.f76577b.getPlayer$odeeoSdk_release().getCurrentPosition());
        }
        if (this.f76592q) {
            p.f76812i.sendCustomEvent$odeeoSdk_release(this);
        } else if (pauseReason == AdUnit.StateChangeReason.ApplicationInBackground) {
            p.f76806c.sendCustomEvent$odeeoSdk_release(this);
        }
        n nVar = this.f76579d;
        if (nVar != null) {
            nVar.onPause(pauseReason);
        }
        this.f76586k.recordPauseTime();
        this.f76588m = true;
    }

    public final void pauseWhenReady$odeeoSdk_release(@NotNull AdUnit.StateChangeReason pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        this.f76577b.setPausedWhenReady$odeeoSdk_release(true);
        pause(pauseReason);
    }

    public void play() {
        try {
            VastProperties vProps = i() ? VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.MIDROLL) : VastProperties.createVastPropertiesForSkippableMedia(io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(f()).getActionDelayMs(), true, Position.MIDROLL);
            this.f76583h.start();
            io.odeeo.internal.e1.c cVar = this.f76583h;
            Intrinsics.checkNotNullExpressionValue(vProps, "vProps");
            cVar.loadedEvent(vProps);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.w(e10, Intrinsics.stringPlus("AdUnitBase -> play() ->EVENT_FAILED_WHILE_REGISTER_LOAD\n", e10.getMessage()));
        }
        this.f76577b.play();
    }

    public final void releaseAudioAd$odeeoSdk_release() {
        this.f76577b.destroy();
    }

    public void resume(@NotNull AdUnit.StateChangeReason resumeReason) {
        Intrinsics.checkNotNullParameter(resumeReason, "resumeReason");
        if (this.f76577b.isPauseWhenReady$odeeoSdk_release()) {
            if (this.f76577b.resumePlayer$odeeoSdk_release()) {
                this.f76578c.resume$odeeoSdk_release();
                this.f76577b.startTimer$odeeoSdk_release();
            }
            if (resumeReason == AdUnit.StateChangeReason.AdUncovered) {
                resumeInternal$odeeoSdk_release(resumeReason);
            }
        } else if (this.f76577b.resumePlayer$odeeoSdk_release()) {
            resumeInternal$odeeoSdk_release(resumeReason);
        }
        if (this.f76577b.isPlaying() || resumeReason == AdUnit.StateChangeReason.AdUncovered) {
            this.f76578c.setButtonsVisible$odeeoSdk_release(true);
        }
        if (!this.f76577b.isPlaying() && this.f76586k.isPauseIntervalExpired()) {
            this.f76577b.setAudibilityCurrentlyEnforced$odeeoSdk_release(false);
            finishWithError(new io.odeeo.internal.f1.e(AdUnit.ERROR_PAUSE_EXPIRED, null));
        }
        this.f76577b.setPauseWhenReady$odeeoSdk_release(false);
        this.f76578c.getWebView$odeeoSdk_release().unblockAdClicks$odeeoSdk_release();
    }

    public final void resumeInternal$odeeoSdk_release(@NotNull AdUnit.StateChangeReason resumeReason) {
        Intrinsics.checkNotNullParameter(resumeReason, "resumeReason");
        boolean zIsResumeAllowedFor = AdPlaybackStateManager.INSTANCE.isResumeAllowedFor(getAdUnitType());
        if (this.f76588m && zIsResumeAllowedFor && !Intrinsics.areEqual(this.f76595t.isShowing(), Boolean.TRUE)) {
            if (this.f76586k.isPauseIntervalExpired()) {
                this.f76577b.setAudibilityCurrentlyEnforced$odeeoSdk_release(false);
                finishWithError(new io.odeeo.internal.f1.e(AdUnit.ERROR_PAUSE_EXPIRED, null));
                return;
            }
            this.f76578c.resume$odeeoSdk_release();
            this.f76583h.resumeMediaEvent();
            io.odeeo.internal.c2.e eVar = this.f76584i;
            io.odeeo.internal.c1.f fVar = this.f76576a;
            TrackEvent trackEvent = TrackEvent.Resume;
            eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
            trackEvent.sendInternalEvent(this);
            if (this.f76592q) {
                p.f76813j.sendCustomEvent$odeeoSdk_release(this);
                this.f76592q = false;
            } else if (resumeReason == AdUnit.StateChangeReason.ApplicationInForeground) {
                p.f76807d.sendCustomEvent$odeeoSdk_release(this);
            }
            n nVar = this.f76579d;
            if (nVar != null) {
                nVar.onResume(resumeReason);
            }
            this.f76588m = false;
        }
    }

    public final void setAdPlaybackProgressState$odeeoSdk_release(@NotNull io.odeeo.internal.b2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f76590o = aVar;
    }

    public final void setCoroutineScope$odeeoSdk_release(@NotNull kotlinx.coroutines.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.f76596u = sVar;
    }

    public final void setIsAudioFocused$odeeoSdk_release(boolean z10) {
        this.f76577b.setAudioFocused$odeeoSdk_release(z10);
    }

    public final void setLowVolumePopup$odeeoSdk_release(@NotNull io.odeeo.internal.l2.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<set-?>");
        this.f76595t = iVar;
    }

    public final void setPaused$odeeoSdk_release(boolean z10) {
        this.f76588m = z10;
    }

    public final void setPopupWindow$odeeoSdk_release(@Nullable PopupWindow popupWindow) {
        this.f76589n = popupWindow;
    }

    public final void setRootViewChecker$odeeoSdk_release(@Nullable io.odeeo.internal.l2.j jVar) {
        this.f76597v = jVar;
    }

    public final void setVisualizationColor(int i10, int i11, int i12) {
        this.f76578c.setVisualizationColor(i10, i11, i12);
    }

    public final void showAdView() {
        io.odeeo.internal.w1.b.f76269a.d("showAdView");
        this.f76578c.setVisibility(this.f76577b.isStartedPlaying$odeeoSdk_release() ? 0 : 8);
        this.f76578c.getSkipBtn$odeeoSdk_release().setVisibility(this.f76587l.isSkipShowed() ? 0 : 8);
        this.f76595t.resumePopup();
    }

    public final void suspendAdView$odeeoSdk_release() {
        io.odeeo.internal.w1.b.f76269a.d("suspendAdView");
        this.f76578c.setVisibility(8);
        this.f76595t.suspendPopup();
    }

    public void timerTick$odeeoSdk_release(int i10) {
        if (this.f76577b.isStartedPlaying$odeeoSdk_release()) {
            this.f76578c.timerTick(i10, this.f76577b.getPlayer$odeeoSdk_release().getDuration());
            boolean z10 = ((float) this.f76577b.getPlayer$odeeoSdk_release().getCurrentPosition()) >= this.f76578c.getActionButtonDelayMillis$odeeoSdk_release();
            checkMuteButtonState$odeeoSdk_release(z10);
            checkSkipButtonState$odeeoSdk_release(z10);
            if (this.f76590o == io.odeeo.internal.b2.a.IDLE && i10 >= 0) {
                this.f76590o = io.odeeo.internal.b2.a.STARTED;
                this.f76594s = new io.odeeo.internal.c2.a();
                ImpressionData impressionData = new ImpressionData(io.odeeo.internal.k2.l.f72887a.map(getAdUnitType()), f(), this.f76585j.getSessionManager().getSessionID$odeeoSdk_release(), this.f76585j.getPersonalInfo().getCountry$odeeoSdk_release(), this.f76582g, this.f76576a.getAdInfo().getPricing$odeeoSdk_release() / 1000.0d, this.f76576a.getAdInfo().getPricing$odeeoSdk_release(), null, 128, null);
                n nVar = this.f76579d;
                if (nVar != null) {
                    nVar.onImpression(impressionData);
                }
                n nVar2 = this.f76579d;
                if (nVar2 != null) {
                    nVar2.onShow();
                }
                io.odeeo.internal.c2.e eVar = this.f76584i;
                io.odeeo.internal.c1.f fVar = this.f76576a;
                TrackEvent trackEvent = TrackEvent.CreativeView;
                eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
                io.odeeo.internal.c2.e eVar2 = this.f76584i;
                io.odeeo.internal.c1.f fVar2 = this.f76576a;
                TrackEvent trackEvent2 = TrackEvent.Start;
                eVar2.sendExternalTrackingEvents(fVar2.getExternalEventUrl(trackEvent2));
                trackEvent2.sendInternalEvent(this);
                trackEvent.sendInternalEvent(this);
                p.f76824u.sendCustomEvent$odeeoSdk_release(this);
                this.f76583h.startMediaEvent(this.f76577b.getPlayer$odeeoSdk_release().getDuration(), this.f76577b.getPlayer$odeeoSdk_release().isMuted() ? 0.0f : this.f76577b.getPlayer$odeeoSdk_release().getVolume());
                this.f76584i.sendExternalTrackingEvents(this.f76576a.getAdInfo().getImpressionTrackingUrls$odeeoSdk_release());
                TrackEvent.Impression.sendInternalEvent(this);
                this.f76583h.impressionOccurred();
            }
            if (this.f76590o == io.odeeo.internal.b2.a.STARTED && i10 >= 25) {
                this.f76590o = io.odeeo.internal.b2.a.FIRST_QUARTILE;
                io.odeeo.internal.c2.e eVar3 = this.f76584i;
                io.odeeo.internal.c1.f fVar3 = this.f76576a;
                TrackEvent trackEvent3 = TrackEvent.FirstQuartile;
                eVar3.sendExternalTrackingEvents(fVar3.getExternalEventUrl(trackEvent3));
                trackEvent3.sendInternalEvent(this);
                p.f76824u.sendCustomEvent$odeeoSdk_release(this);
                this.f76583h.firstQuartileMediaEvent();
            }
            if (this.f76590o == io.odeeo.internal.b2.a.FIRST_QUARTILE && i10 >= 50) {
                this.f76590o = io.odeeo.internal.b2.a.MIDPOINT;
                io.odeeo.internal.c2.e eVar4 = this.f76584i;
                io.odeeo.internal.c1.f fVar4 = this.f76576a;
                TrackEvent trackEvent4 = TrackEvent.MidPoint;
                eVar4.sendExternalTrackingEvents(fVar4.getExternalEventUrl(trackEvent4));
                trackEvent4.sendInternalEvent(this);
                p.f76824u.sendCustomEvent$odeeoSdk_release(this);
                this.f76583h.midpointMediaEvent();
            }
            if (this.f76590o == io.odeeo.internal.b2.a.MIDPOINT && i10 >= 75) {
                this.f76590o = io.odeeo.internal.b2.a.THIRD_QUARTILE;
                io.odeeo.internal.c2.e eVar5 = this.f76584i;
                io.odeeo.internal.c1.f fVar5 = this.f76576a;
                TrackEvent trackEvent5 = TrackEvent.ThirdQuartile;
                eVar5.sendExternalTrackingEvents(fVar5.getExternalEventUrl(trackEvent5));
                trackEvent5.sendInternalEvent(this);
                p.f76824u.sendCustomEvent$odeeoSdk_release(this);
                this.f76583h.thirdQuartileMediaEvent();
            }
            if (!this.f76591p && i() && a(this.f76578c.getRewardedData().getType())) {
                this.f76591p = true;
                n nVar3 = this.f76579d;
                if (nVar3 != null) {
                    nVar3.onReward(this.f76578c.getRewardedData().getAmount());
                }
                p.f76821r.sendCustomEvent$odeeoSdk_release(this);
            }
            j();
        }
    }

    public final void trackOmidSessionInitializationErrors$odeeoSdk_release() {
        if (!this.f76583h.isPartnerCreated()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_TO_INIT_OMID_ODEEO_IOPARTNER");
        }
        if (this.f76583h.isOmidJSEmpty()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_SCRIPT_IS_NULL");
        }
        if (!this.f76583h.isAdSessionContextInitialized()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_WHILE_CREATE_CONTEXT");
        }
        if (!this.f76583h.isAdSessionConfigurationInitialized()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_WHILE_CONFIGURE");
        }
        if (!this.f76583h.isAdSessionInitialized()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_WHILE_CREATE_SESSION");
        }
        if (!this.f76583h.isAdEventsInitialized()) {
            io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_WHILE_CREATE_ADEVENTS");
        }
        if (this.f76583h.isMediaEventsInitialized()) {
            return;
        }
        io.odeeo.internal.w1.b.f76269a.w("EVENT_FAILED_WHILE_CREATE_MEDIA_EVENTS");
    }

    public final void updateBannerPosition(@NotNull AdPosition.BannerPosition pos, @Nullable AdPosition.BannerPosition bannerPosition, int i10, int i11, @Nullable WindowInsetsCompat windowInsetsCompat) {
        PopupWindow popUp$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(pos, "pos");
        io.odeeo.internal.l2.c<T> cVar = this.f76578c;
        cVar.setPlacementData$odeeoSdk_release(cVar.getPlacementData$odeeoSdk_release().withUpdatedPosition(pos, 0, 0));
        PopupWindow popupWindow = this.f76589n;
        if (popupWindow != null) {
            io.odeeo.internal.k2.c0.reposition(popupWindow, i10, i11, pos, 0, 0, windowInsetsCompat, false);
        }
        if (bannerPosition != null && (popUp$odeeoSdk_release = this.f76595t.getPopUp$odeeoSdk_release()) != null) {
            io.odeeo.internal.k2.c0.reposition(popUp$odeeoSdk_release, i10, i11, bannerPosition, 0, 0, windowInsetsCompat, false);
        }
        this.f76578c.getWebView$odeeoSdk_release().setPositionChangeTimestamp();
        if (this.f76590o != io.odeeo.internal.b2.a.IDLE) {
            p.f76829z.sendCustomEvent$odeeoSdk_release(this);
        }
    }

    public final void updateIconPosition(@NotNull AdPosition.IconPosition pos, @Nullable AdPosition.IconPosition iconPosition, int i10, int i11, int i12, int i13, @Nullable WindowInsetsCompat windowInsetsCompat) {
        PopupWindow popUp$odeeoSdk_release;
        Intrinsics.checkNotNullParameter(pos, "pos");
        io.odeeo.internal.k2.r rVar = io.odeeo.internal.k2.r.f72921a;
        int iDensityPixelsToPixels = rVar.densityPixelsToPixels(this.f76578c.getDensityPixelsToPixelScale$odeeoSdk_release(), i10);
        int iDensityPixelsToPixels2 = rVar.densityPixelsToPixels(this.f76578c.getDensityPixelsToPixelScale$odeeoSdk_release(), i11);
        boolean allowUnsafeZone = this.f76585j.getConfigManager().getAppConfig().getAllowUnsafeZone();
        io.odeeo.internal.l2.c<T> cVar = this.f76578c;
        cVar.setPlacementData$odeeoSdk_release(cVar.getPlacementData$odeeoSdk_release().withUpdatedPosition(pos, i10, i11));
        PopupWindow popupWindow = this.f76589n;
        if (popupWindow != null) {
            io.odeeo.internal.k2.c0.reposition(popupWindow, i12, i13, pos, iDensityPixelsToPixels, iDensityPixelsToPixels2, windowInsetsCompat, allowUnsafeZone);
        }
        if (iconPosition != null && (popUp$odeeoSdk_release = this.f76595t.getPopUp$odeeoSdk_release()) != null) {
            io.odeeo.internal.k2.c0.reposition(popUp$odeeoSdk_release, i12, i13, iconPosition, iDensityPixelsToPixels, iDensityPixelsToPixels2, windowInsetsCompat, allowUnsafeZone);
        }
        this.f76578c.getWebView$odeeoSdk_release().setPositionChangeTimestamp();
        if (this.f76590o != io.odeeo.internal.b2.a.IDLE) {
            p.f76829z.sendCustomEvent$odeeoSdk_release(this);
        }
    }

    public AdUnitBase(io.odeeo.internal.c1.f fVar, e eVar, io.odeeo.internal.l2.c<T> cVar, n nVar, View view, String str, String str2, io.odeeo.internal.e1.c cVar2, io.odeeo.internal.c2.e eVar2, io.odeeo.internal.h1.h hVar, a aVar) {
        LifecycleOwner lifecycleOwner;
        this.f76576a = fVar;
        this.f76577b = eVar;
        this.f76578c = cVar;
        this.f76579d = nVar;
        this.f76580e = view;
        this.f76581f = str;
        this.f76582g = str2;
        this.f76583h = cVar2;
        this.f76584i = eVar2;
        this.f76585j = hVar;
        this.f76586k = aVar;
        if (!io.odeeo.internal.v1.c.m8207isPidValid00XPtyU(f())) {
            io.odeeo.internal.w1.b.f76269a.w("PlacementID is empty or incorrect");
        }
        this.f76587l = new io.odeeo.internal.b2.b(false, false, 3, null);
        this.f76590o = io.odeeo.internal.b2.a.IDLE;
        this.f76593r = fVar.getInternalEventUrl();
        OdeeoSDK odeeoSDK = OdeeoSDK.INSTANCE;
        this.f76595t = new io.odeeo.internal.l2.i(odeeoSDK.getOdeeoSDKCore$odeeoSdk_release().getAppComponent$odeeoSdk_release().getPopUpImageController(), hVar.getConfigManager());
        this.f76596u = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(odeeoSDK.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()));
        Observer<Integer> observer = new Observer() { // from class: io.odeeo.sdk.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AdUnitBase.a(this.f76759a, (Integer) obj);
            }
        };
        this.f76598w = observer;
        Observer<io.odeeo.internal.f1.g> observer2 = new Observer() { // from class: io.odeeo.sdk.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AdUnitBase.a(this.f76769a, (io.odeeo.internal.f1.g) obj);
            }
        };
        this.f76599x = observer2;
        Observer<Boolean> observer3 = new Observer() { // from class: io.odeeo.sdk.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AdUnitBase.a(this.f76777a, (Boolean) obj);
            }
        };
        this.f76600y = observer3;
        BuildersKt__Builders_commonKt.launch$default(this.f76596u, null, null, new AnonymousClass1(this, null), 3, null);
        LifecycleOwner lifecycleOwner2 = fVar.getLifecycleOwner().get();
        if (lifecycleOwner2 != null) {
            fVar.getTimerTick().observe(lifecycleOwner2, observer);
            io.odeeo.internal.k2.n.distinctUntilChanged(fVar.getPlayerState()).observe(lifecycleOwner2, observer2);
        }
        if (i() && (lifecycleOwner = fVar.getLifecycleOwner().get()) != null) {
            fVar.getVolumeCheckState().observe(lifecycleOwner, observer3);
        }
        cVar.setSetMuteEnabled$odeeoSdk_release(new oc.l(this) { // from class: io.odeeo.sdk.AdUnitBase.4

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AdUnitBase<T> f76604a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.f76604a = this;
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.m.f77947a;
            }

            public final void invoke(boolean z10) {
                n nVar2 = this.f76604a.f76579d;
                if (nVar2 != null) {
                    nVar2.onMute(z10);
                }
                this.f76604a.a(z10);
            }
        });
        cVar.setFinishWithError$odeeoSdk_release(new oc.l(this) { // from class: io.odeeo.sdk.AdUnitBase.5

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AdUnitBase<T> f76605a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.f76605a = this;
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((io.odeeo.internal.f1.e) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull io.odeeo.internal.f1.e it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.f76605a.finishWithError(it);
            }
        });
        this.f76595t.setDismissed$odeeoSdk_release(new oc.l(this) { // from class: io.odeeo.sdk.AdUnitBase.6

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AdUnitBase<T> f76606a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.f76606a = this;
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdUnit.CloseReason) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull AdUnit.CloseReason closeReason) {
                Intrinsics.checkNotNullParameter(closeReason, "closeReason");
                this.f76606a.f76577b.setPausedWhenReady$odeeoSdk_release(false);
                n nVar2 = this.f76606a.f76579d;
                if (nVar2 != null) {
                    nVar2.onRewardedPopupClosed(closeReason);
                }
                this.f76606a.f76577b.setPopupShown$odeeoSdk_release(false);
                if (closeReason == AdUnit.CloseReason.RewardedPopupTimeout) {
                    p.C.sendCustomEvent$odeeoSdk_release(this.f76606a);
                    this.f76606a.b();
                    return;
                }
                if (closeReason == AdUnit.CloseReason.Other || this.f76606a.getAdPlaybackProgressState$odeeoSdk_release() == io.odeeo.internal.b2.a.IDLE) {
                    return;
                }
                n nVar3 = this.f76606a.f76579d;
                if (nVar3 != null) {
                    nVar3.onResume(AdUnit.StateChangeReason.RewardedVolumeIncrease);
                }
                if (closeReason != AdUnit.CloseReason.UserCancel) {
                    io.odeeo.internal.c2.e eVar3 = this.f76606a.f76584i;
                    io.odeeo.internal.c1.f fVar2 = this.f76606a.f76576a;
                    TrackEvent trackEvent = TrackEvent.Resume;
                    eVar3.sendExternalTrackingEvents(fVar2.getExternalEventUrl(trackEvent));
                    trackEvent.sendInternalEvent(this.f76606a);
                    p.f76809f.sendCustomEvent$odeeoSdk_release(this.f76606a);
                }
            }
        });
        if (hVar.getConfigManager().getAppConfig().getMoatEnabled()) {
            initializeVerifications$odeeoSdk_release();
        }
    }

    public static final void a(AdUnitBase this$0, io.odeeo.internal.f1.g gVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i10 = WhenMappings.$EnumSwitchMapping$0[gVar.getState().ordinal()];
        if (i10 == 1) {
            this$0.finishWithSuccess();
            return;
        }
        if (i10 == 2) {
            Object stateData = gVar.getStateData();
            if (stateData != null) {
                this$0.finishWithError((io.odeeo.internal.f1.e) stateData);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type io.odeeo.sdk.audio.PlayerErrorData");
        }
        if (i10 == 3) {
            this$0.f76583h.bufferFinishMediaEvent();
        } else {
            if (i10 != 4) {
                return;
            }
            this$0.f76583h.bufferStartMediaEvent();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(AdUnitBase this$0, Boolean isLowVolume) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (((Boolean) this$0.f76577b.isSuspended().invoke()).booleanValue()) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(isLowVolume, "isLowVolume");
        if (isLowVolume.booleanValue()) {
            if (this$0.f76577b.setRewardedVolumeIfNeeded$odeeoSdk_release()) {
                return;
            }
            if (Intrinsics.areEqual(this$0.f76595t.isShowing(), Boolean.FALSE)) {
                n nVar = this$0.f76579d;
                if (nVar != null) {
                    nVar.onRewardedPopupAppear();
                }
                this$0.f76577b.pausePlayer$odeeoSdk_release();
                this$0.f76578c.pause$odeeoSdk_release();
                this$0.f76586k.recordPauseTime();
                this$0.f76577b.setPopupShown$odeeoSdk_release(true);
                io.odeeo.internal.l2.i iVar = this$0.f76595t;
                boolean z10 = this$0.f76591p;
                io.odeeo.internal.l2.c<T> cVar = this$0.f76578c;
                View view = this$0.f76580e;
                AdPosition rewardedPopupPosition = cVar.getRewardedData().getRewardedPopupPosition();
                if (rewardedPopupPosition == null) {
                    rewardedPopupPosition = this$0.f76578c.getAdPosition$odeeoSdk_release();
                }
                iVar.show(z10, cVar, view, rewardedPopupPosition);
                if (this$0.f76577b.isStartedPlaying$odeeoSdk_release()) {
                    n nVar2 = this$0.f76579d;
                    if (nVar2 != null) {
                        nVar2.onPause(AdUnit.StateChangeReason.RewardedVolumeMinimum);
                    }
                    p.f76808e.sendCustomEvent$odeeoSdk_release(this$0);
                    io.odeeo.internal.c2.e eVar = this$0.f76584i;
                    io.odeeo.internal.c1.f fVar = this$0.f76576a;
                    TrackEvent trackEvent = TrackEvent.Pause;
                    eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
                    trackEvent.sendInternalEvent(this$0);
                } else if (this$0.i()) {
                    this$0.f76577b.setPausedWhenReady$odeeoSdk_release(true);
                    this$0.f76577b.startTimer$odeeoSdk_release();
                }
                this$0.f76588m = true;
            }
            io.odeeo.internal.c2.a aVar = this$0.f76594s;
            if (aVar == null) {
                return;
            }
            aVar.pause(this$0.f76577b.getPlayer$odeeoSdk_release().getCurrentPosition());
            return;
        }
        if (isLowVolume.booleanValue()) {
            return;
        }
        if (Intrinsics.areEqual(this$0.f76595t.isShowing(), Boolean.TRUE)) {
            this$0.f76595t.getOnClose().invoke();
            if (!this$0.isCurrentlyCovered$odeeoSdk_release() && !this$0.getIsSuspended()) {
                this$0.f76578c.resume$odeeoSdk_release();
                this$0.f76577b.resumePlayer$odeeoSdk_release();
                this$0.f76588m = false;
            }
        }
        this$0.f76578c.setVisibility(0);
    }

    public /* synthetic */ AdUnitBase(io.odeeo.internal.c1.f fVar, e eVar, io.odeeo.internal.l2.c cVar, n nVar, View view, String str, String str2, io.odeeo.internal.e1.c cVar2, io.odeeo.internal.c2.e eVar2, io.odeeo.internal.h1.h hVar, a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this(fVar, eVar, cVar, nVar, view, str, str2, (i10 & 128) != 0 ? new io.odeeo.internal.e1.c() : cVar2, eVar2, hVar, (i10 & 1024) != 0 ? new a(hVar) : aVar, null);
    }

    public final void a() {
        io.odeeo.internal.c1.f fVar = this.f76576a;
        if (fVar.getLifecycleOwner().get() != null) {
            fVar.getPlayerState().removeObserver(this.f76599x);
        }
        fVar.getTimerTick().removeObserver(this.f76598w);
        this.f76577b.stopTimer$odeeoSdk_release();
        fVar.getVolumeCheckState().removeObserver(this.f76600y);
        io.odeeo.internal.l2.j jVar = this.f76597v;
        if (jVar == null) {
            return;
        }
        jVar.stopListeningForNewRootViews();
    }

    public final void a(oc.l lVar) {
        io.odeeo.internal.c2.e eVar = this.f76584i;
        String str = this.f76593r;
        io.odeeo.internal.c2.c cVar = new io.odeeo.internal.c2.c(null, null, null, null, null, null, null, null, null, 0L, null, null, null, 8191, null);
        lVar.invoke(cVar);
        kotlin.m mVar = kotlin.m.f77947a;
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(eVar, new io.odeeo.internal.c2.b(str, cVar), null, 2, null);
    }

    public final boolean a(AdUnit.RewardType rewardType) {
        return this.f76577b.isStartedPlaying$odeeoSdk_release() && this.f76577b.getPlayer$odeeoSdk_release().getCurrentPosition() >= ((long) this.f76585j.getConfigManager().getRewardLevelTimeMS(rewardType));
    }

    public final void a(boolean z10) {
        this.f76577b.muteEnabled(z10);
        this.f76578c.setMuteButtonEnabled(z10);
        if (z10) {
            this.f76583h.volumeChangeMediaEvent(1.0f);
            io.odeeo.internal.c2.e eVar = this.f76584i;
            io.odeeo.internal.c1.f fVar = this.f76576a;
            TrackEvent trackEvent = TrackEvent.Mute;
            eVar.sendExternalTrackingEvents(fVar.getExternalEventUrl(trackEvent));
            trackEvent.sendInternalEvent(this);
            return;
        }
        this.f76577b.setMinimumVolumeIfRestoreZero$odeeoSdk_release();
        this.f76583h.volumeChangeMediaEvent(0.0f);
        io.odeeo.internal.c2.e eVar2 = this.f76584i;
        io.odeeo.internal.c1.f fVar2 = this.f76576a;
        TrackEvent trackEvent2 = TrackEvent.UnMute;
        eVar2.sendExternalTrackingEvents(fVar2.getExternalEventUrl(trackEvent2));
        trackEvent2.sendInternalEvent(this);
    }
}
