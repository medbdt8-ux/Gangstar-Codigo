package com.unity3d.ads.core.data.manager;

import a6.d;
import android.content.Context;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import gatewayprotocol.v1.AdFormatOuterClass;
import java.util.List;
import jc.c;
import kotlin.m;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface ScarManager {
    @Nullable
    Object getSignals(@Nullable List<? extends AdFormatOuterClass.AdFormat> list, @NotNull c<? super BiddingSignals> cVar);

    @Nullable
    Object getVersion(@NotNull c<? super String> cVar);

    @Nullable
    Object loadAd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i10, @NotNull c<? super m> cVar);

    @NotNull
    e loadBannerAd(@NotNull Context context, @NotNull BannerView bannerView, @NotNull d dVar, @NotNull UnityBannerSize unityBannerSize, @NotNull String str);

    @NotNull
    e show(@NotNull String str, @NotNull String str2);
}
