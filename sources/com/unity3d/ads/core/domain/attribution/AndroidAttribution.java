package com.unity3d.ads.core.domain.attribution;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import android.view.InputEvent;
import androidx.core.os.b;
import androidx.media3.common.PlaybackException;
import androidx.privacysandbox.ads.adservices.measurement.h;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import jc.c;
import jc.e;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi", "MissingPermission"})
public final class AndroidAttribution {

    @NotNull
    private final ISDKDispatchers dispatchers;

    @NotNull
    private final f measurementManager$delegate;

    @NotNull
    private final SessionRepository sessionRepository;

    public AndroidAttribution(@NotNull final Context context, @NotNull ISDKDispatchers dispatchers, @NotNull SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        this.dispatchers = dispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager$delegate = g.lazy(new oc.a() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$measurementManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            @Nullable
            public final MeasurementManager invoke() {
                return this.this$0.getMeasurementManager(context);
            }
        });
    }

    private final MeasurementManager getMeasurementManager() {
        return h.a(this.measurementManager$delegate.getValue());
    }

    private final Uri getUri(String str, AdObject adObject) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "baseUrl.toUri()\n        …4())\n            .build()");
        return uriBuild;
    }

    @Nullable
    public final Object isAvailable(@NotNull c<? super Boolean> cVar) {
        m mVar;
        if (Device.getApiLevel() < 33) {
            return Boxing.boxBoolean(false);
        }
        if (SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE) < 4) {
            return Boxing.boxBoolean(false);
        }
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return Boxing.boxBoolean(false);
        }
        final e eVar = new e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.getMeasurementApiStatus(ExecutorsKt.asExecutor(this.dispatchers.getDefault()), b.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    onResult(((Number) obj).intValue());
                }

                public void onError(@NotNull Exception error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
                }

                public void onResult(int i10) {
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.valueOf(i10 == 1)));
                }
            }));
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            Result.a aVar = Result.f77513a;
            eVar.resumeWith(Result.m8231constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Nullable
    public final Object registerClick(@NotNull String str, @NotNull AdObject adObject, @NotNull c<? super Boolean> cVar) {
        WebViewContainer webViewContainer;
        u lastInputEvent;
        InputEvent inputEvent;
        m mVar;
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null || (lastInputEvent = webViewContainer.getLastInputEvent()) == null || (inputEvent = (InputEvent) lastInputEvent.getValue()) == null) {
            return Boxing.boxBoolean(false);
        }
        final e eVar = new e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), inputEvent, ExecutorsKt.asExecutor(this.dispatchers.getDefault()), b.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                public void onResult(@NotNull Object p02) {
                    Intrinsics.checkNotNullParameter(p02, "p0");
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.TRUE));
                }

                public void onError(@NotNull Exception error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
                }
            }));
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            Result.a aVar = Result.f77513a;
            eVar.resumeWith(Result.m8231constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    @Nullable
    public final Object registerView(@NotNull String str, @NotNull AdObject adObject, @NotNull c<? super Boolean> cVar) {
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        final e eVar = new e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        m mVar = null;
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, ExecutorsKt.asExecutor(this.dispatchers.getDefault()), b.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                public void onResult(@NotNull Object p02) {
                    Intrinsics.checkNotNullParameter(p02, "p0");
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.TRUE));
                }

                public void onError(@NotNull Exception error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    c<Boolean> cVar2 = eVar;
                    Result.a aVar = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(Boolean.FALSE));
                }
            }));
            mVar = m.f77947a;
        }
        if (mVar == null) {
            Result.a aVar = Result.f77513a;
            eVar.resumeWith(Result.m8231constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() >= 33 && SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE) >= 4) {
            return h.a(context.getSystemService(androidx.privacysandbox.ads.adservices.measurement.g.a()));
        }
        return null;
    }
}
