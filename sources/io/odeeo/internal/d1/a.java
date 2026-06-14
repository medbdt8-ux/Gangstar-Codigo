package io.odeeo.internal.d1;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.odeeoio.adsession.AdEvents;
import com.iab.omid.library.odeeoio.adsession.AdSession;
import com.iab.omid.library.odeeoio.adsession.AdSessionConfiguration;
import com.iab.omid.library.odeeoio.adsession.AdSessionContext;
import com.iab.omid.library.odeeoio.adsession.CreativeType;
import com.iab.omid.library.odeeoio.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.odeeoio.adsession.ImpressionType;
import com.iab.omid.library.odeeoio.adsession.Owner;
import com.iab.omid.library.odeeoio.adsession.Partner;
import com.iab.omid.library.odeeoio.adsession.VerificationScriptResource;
import io.odeeo.internal.d1.a;
import io.odeeo.sdk.OdeeoSDK;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    public static final class b {
        public static /* synthetic */ void addFriendlyObstruction$default(a aVar, View view, FriendlyObstructionPurpose friendlyObstructionPurpose, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFriendlyObstruction");
            }
            if ((i10 & 2) != 0) {
                friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            }
            aVar.addFriendlyObstruction(view, friendlyObstructionPurpose);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void createAdSession$default(a aVar, List list, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAdSession");
            }
            if ((i10 & 1) != 0) {
                list = b0.emptyList();
            }
            aVar.createAdSession(list);
        }
    }

    void addFriendlyObstruction(@NotNull View view, @NotNull FriendlyObstructionPurpose friendlyObstructionPurpose);

    void createAdSession(@NotNull List<io.odeeo.internal.z1.a> list);

    void impressionOccurredEvent();

    void loadedEvent();

    void registerAdView(@NotNull View view);

    void start();

    void stopSession();

    /* JADX INFO: renamed from: io.odeeo.internal.d1.a$a, reason: collision with other inner class name */
    public static final class C0951a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.w1.a f71525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final g f71526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final e f71527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final i f71528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Partner f71529e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final AtomicReference<AdSession> f71530f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final AtomicReference<AdEvents> f71531g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NotNull
        public final AtomicReference<View> f71532h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.k2.g f71533i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NotNull
        public final s f71534j;

        public C0951a(@NotNull io.odeeo.internal.w1.a logger, @NotNull g resourceProvider, @NotNull e omidJsProvider, @NotNull i verificationResourceProvider, @NotNull Partner partner, @NotNull AtomicReference<AdSession> adSessionRef, @NotNull AtomicReference<AdEvents> adEventsRef, @NotNull AtomicReference<View> adViewRef, @NotNull io.odeeo.internal.k2.g dispatcherProvider, @NotNull s coroutineScope) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
            Intrinsics.checkNotNullParameter(omidJsProvider, "omidJsProvider");
            Intrinsics.checkNotNullParameter(verificationResourceProvider, "verificationResourceProvider");
            Intrinsics.checkNotNullParameter(partner, "partner");
            Intrinsics.checkNotNullParameter(adSessionRef, "adSessionRef");
            Intrinsics.checkNotNullParameter(adEventsRef, "adEventsRef");
            Intrinsics.checkNotNullParameter(adViewRef, "adViewRef");
            Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            this.f71525a = logger;
            this.f71526b = resourceProvider;
            this.f71527c = omidJsProvider;
            this.f71528d = verificationResourceProvider;
            this.f71529e = partner;
            this.f71530f = adSessionRef;
            this.f71531g = adEventsRef;
            this.f71532h = adViewRef;
            this.f71533i = dispatcherProvider;
            this.f71534j = coroutineScope;
        }

        public final synchronized void a(String str, List<VerificationScriptResource> list) {
            AdSession adSessionCreateAdSession;
            if (this.f71530f.get() != null) {
                return;
            }
            try {
                try {
                    AdEvents adEventsCreateAdEvents = null;
                    try {
                        adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createNativeAdSessionContext(this.f71529e, str, list, null, null));
                    } catch (Exception e10) {
                        this.f71525a.d(e10, "Unable to create AdSession");
                        adSessionCreateAdSession = null;
                    }
                    if (adSessionCreateAdSession == null) {
                        return;
                    }
                    try {
                        adEventsCreateAdEvents = AdEvents.createAdEvents(adSessionCreateAdSession);
                    } catch (Exception e11) {
                        this.f71525a.d(e11, "Unable to create AdEvents");
                    }
                    this.f71530f.set(adSessionCreateAdSession);
                    this.f71531g.set(adEventsCreateAdEvents);
                } catch (Exception e12) {
                    this.f71525a.d(e12, "Unable to create Native AdSessionContext");
                }
            } catch (Exception e13) {
                this.f71525a.d(e13, "Unable to create AdSessionConfiguration for Native Display");
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void addFriendlyObstruction(@NotNull View view, @NotNull FriendlyObstructionPurpose purpose) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(purpose, "purpose");
            AdSession adSession = this.f71530f.get();
            if (adSession != null) {
                try {
                    adSession.addFriendlyObstruction(view, purpose, null);
                } catch (Exception e10) {
                    this.f71525a.d(e10, "Unable to add friendly obstruction");
                }
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void createAdSession(@NotNull List<io.odeeo.internal.z1.a> verifications) {
            Intrinsics.checkNotNullParameter(verifications, "verifications");
            if (this.f71530f.get() != null) {
                return;
            }
            try {
                a(this.f71527c.getOmidJs(), this.f71528d.prepareVerificationResources(verifications));
            } catch (Exception e10) {
                this.f71525a.d(e10, "Failed to create ad session");
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void impressionOccurredEvent() {
            try {
                AdEvents adEvents = this.f71531g.get();
                if (adEvents != null) {
                    adEvents.impressionOccurred();
                }
            } catch (Exception e10) {
                this.f71525a.d(e10, "Unable to send OMID impression event");
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void loadedEvent() {
            try {
                AdEvents adEvents = this.f71531g.get();
                if (adEvents != null) {
                    adEvents.loaded();
                }
            } catch (Exception e10) {
                this.f71525a.d(e10, "Unable to send OMID loaded event");
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void registerAdView(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f71532h.set(view);
            AdSession adSession = this.f71530f.get();
            if (adSession != null) {
                try {
                    adSession.registerAdView(view);
                } catch (Exception e10) {
                    this.f71525a.d(e10, "Unable to re-register ad view");
                }
            }
        }

        @Override // io.odeeo.internal.d1.a
        public synchronized void start() {
            try {
                AdSession adSession = this.f71530f.get();
                if (adSession != null) {
                    adSession.start();
                }
            } catch (Exception e10) {
                this.f71525a.d(e10, "Unable to start OMID session");
            }
        }

        @Override // io.odeeo.internal.d1.a
        public void stopSession() {
            final View view = this.f71532h.get();
            a();
            if (view != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bb.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0951a.a(this.f4961a, view);
                    }
                }, 1000L);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ C0951a(io.odeeo.internal.w1.a aVar, g gVar, e eVar, i iVar, Partner partner, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, io.odeeo.internal.k2.g gVar2, s sVar, int i10, l lVar) {
            Partner partner2;
            if ((i10 & 16) != 0) {
                Partner partnerCreatePartner = Partner.createPartner("odeeoio", OdeeoSDK.SDK_VERSION);
                Intrinsics.checkNotNullExpressionValue(partnerCreatePartner, "createPartner(\"odeeoio\", OdeeoSDK.SDK_VERSION)");
                partner2 = partnerCreatePartner;
            } else {
                partner2 = partner;
            }
            this(aVar, gVar, eVar, iVar, partner2, (i10 & 32) != 0 ? new AtomicReference(null) : atomicReference, (i10 & 64) != 0 ? new AtomicReference(null) : atomicReference2, (i10 & 128) != 0 ? new AtomicReference(null) : atomicReference3, gVar2, (i10 & 512) != 0 ? CoroutineScopeKt.CoroutineScope(gVar2.getIo()) : sVar);
        }

        public static final void a(C0951a this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            androidx.compose.animation.core.a.a(this$0.f71532h, view, null);
        }

        public final synchronized void a() {
            try {
                try {
                    AdSession andSet = this.f71530f.getAndSet(null);
                    if (andSet != null) {
                        andSet.finish();
                    }
                    this.f71531g.set(null);
                } catch (Exception e10) {
                    this.f71525a.d(e10, "Unable to finish OMID session");
                }
            } finally {
                this.f71531g.set(null);
            }
        }
    }
}
