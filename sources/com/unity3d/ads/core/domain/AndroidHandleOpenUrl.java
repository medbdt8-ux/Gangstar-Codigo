package com.unity3d.ads.core.domain;

import android.content.Context;
import android.content.Intent;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.flow.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AndroidHandleOpenUrl implements HandleOpenUrl {

    @NotNull
    private final Context context;

    @NotNull
    private final IntentCreation intentCreation;

    public AndroidHandleOpenUrl(@NotNull Context context, @NotNull IntentCreation intentCreation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentCreation, "intentCreation");
        this.context = context;
        this.intentCreation = intentCreation;
    }

    @Override // com.unity3d.ads.core.domain.HandleOpenUrl
    @Nullable
    public Object invoke(@NotNull AdObject adObject, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, ? extends Object> map, boolean z10, @NotNull c<? super m> cVar) {
        Intent intentInvoke = this.intentCreation.invoke(str, str2, str3, map);
        if (adObject.getAdType() == DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
            intentInvoke.setFlags(268435456);
            this.context.startActivity(intentInvoke);
            return m.f77947a;
        }
        l displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
        String string = ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString();
        Intrinsics.checkNotNullExpressionValue(string, "adObject.opportunityId.toUUID().toString()");
        Object objEmit = displayMessages.emit(new DisplayMessage.OpenUrl(string, intentInvoke, z10), cVar);
        return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : m.f77947a;
    }
}
