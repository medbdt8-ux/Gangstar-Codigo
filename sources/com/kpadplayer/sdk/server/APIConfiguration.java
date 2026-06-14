package com.kpadplayer.sdk.server;

import android.content.ContentValues;
import android.content.Context;
import com.kpadplayer.general.utils.Utils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class APIConfiguration {

    @Nullable
    private String mSessionId;

    @NotNull
    public abstract ContentValues getBasicParameters(@NotNull Context context);

    @NotNull
    public abstract String getInitSDKUrl(@NotNull Context context);

    @Nullable
    public final String getMSessionId() {
        return this.mSessionId;
    }

    @NotNull
    protected final String getSessionId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.mSessionId == null) {
            this.mSessionId = Utils.getSessionId(context);
        }
        String str = this.mSessionId;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @NotNull
    public abstract ContentValues getSignalData(@NotNull Context context);

    @NotNull
    public abstract ContentValues getWaterfallParameters(@NotNull Context context);

    @NotNull
    public abstract String getWaterfallUrl(@NotNull Context context);

    @NotNull
    public abstract ContentValues getWebViewParameters(@NotNull Context context);

    public final void setMSessionId(@Nullable String str) {
        this.mSessionId = str;
    }

    protected final void setSessionIfa(@NotNull Context context, @NotNull ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        contentValues.put("ifa", getSessionId(context));
        contentValues.put("ifa_type", "sessionid");
    }
}
