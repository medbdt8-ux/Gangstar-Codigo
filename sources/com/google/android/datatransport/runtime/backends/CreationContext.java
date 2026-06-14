package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class CreationContext {
    public static CreationContext create(Context context, h2.a aVar, h2.a aVar2) {
        return new c(context, aVar, aVar2, "cct");
    }

    public abstract Context getApplicationContext();

    @NonNull
    public abstract String getBackendName();

    public abstract h2.a getMonotonicClock();

    public abstract h2.a getWallClock();

    public static CreationContext create(Context context, h2.a aVar, h2.a aVar2, String str) {
        return new c(context, aVar, aVar2, str);
    }
}
