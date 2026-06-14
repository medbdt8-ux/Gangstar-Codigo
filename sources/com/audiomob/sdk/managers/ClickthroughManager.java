package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.interfaces.managers.IClickthroughManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.ISafeCall;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.utility.URLUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ClickthroughManager implements ISafeCall, IClickthroughManager {

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private List<oc.l> onClickthroughPerformed;

    public ClickthroughManager(@NotNull IAMDebug amDebug, @NotNull ErrorHandler errorHandler) {
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.amDebug = amDebug;
        this.errorHandler = errorHandler;
        this.onClickthroughPerformed = new ArrayList();
    }

    private final void openBannerUrl(Context context, String str, String str2) throws UnknownError {
        if (str == null || str.length() == 0) {
            throw new UnknownError(0, "Clickthrough URL is null or empty.", 1, null);
        }
        Iterator<T> it = getOnClickthroughPerformed().iterator();
        while (it.hasNext()) {
            ((oc.l) it.next()).invoke(str2);
        }
        URLUtils.INSTANCE.openURL(context, str);
    }

    public final void clickThrough$Audiomob_android_sdk_release(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            openBannerUrl(context, str, str2);
        } catch (Exception e10) {
            this.amDebug.log("Clickthrough request failed: " + e10.getMessage());
            ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(600, "Clickthrough request failed: " + e10.getMessage()), null, null, 6, null);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IClickthroughManager
    @NotNull
    public List<oc.l> getOnClickthroughPerformed() {
        return this.onClickthroughPerformed;
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISafeCall
    @Nullable
    public <T> Object safeApiCall(@NotNull oc.l lVar, @NotNull jc.c<? super Resource<? extends T>> cVar) {
        return ISafeCall.DefaultImpls.safeApiCall(this, lVar, cVar);
    }

    @Override // com.audiomob.sdk.interfaces.managers.IClickthroughManager
    public void setOnClickthroughPerformed(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onClickthroughPerformed = list;
    }
}
