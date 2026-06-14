package com.audiomob.sdk.interfaces.managers;

import android.content.Context;
import com.audiomob.sdk.data.enums.AdRequestResult;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.models.Moment;
import java.util.List;
import jc.c;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IAdRequestManager {

    public static final class DefaultImpls {
        public static /* synthetic */ Object requestAd$default(IAdRequestManager iAdRequestManager, Context context, boolean z10, boolean z11, String str, Moment moment, c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAd");
            }
            if ((i10 & 16) != 0) {
                moment = null;
            }
            return iAdRequestManager.requestAd(context, z10, z11, str, moment, cVar);
        }
    }

    @Nullable
    Object requestAd(@NotNull Context context, boolean z10, boolean z11, @NotNull String str, @Nullable Moment moment, @NotNull c<? super Pair<? extends AdRequestResult, ? extends List<InternalAudioAd>>> cVar);
}
