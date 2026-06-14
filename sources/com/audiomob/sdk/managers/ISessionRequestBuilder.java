package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.requests.AudiomobSessionRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ISessionRequestBuilder {
    @Nullable
    Object createSessionRequest(@NotNull Context context, @NotNull jc.c<? super AudiomobSessionRequest> cVar);
}
