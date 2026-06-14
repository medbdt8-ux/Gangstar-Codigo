package com.google.android.gms.analytics;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ExceptionParser {
    @RecentlyNonNull
    String getDescription(@Nullable String str, @RecentlyNonNull Throwable th);
}
