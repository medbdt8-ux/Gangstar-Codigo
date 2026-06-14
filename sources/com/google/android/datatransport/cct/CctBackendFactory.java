package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import com.google.android.datatransport.runtime.backends.CreationContext;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CctBackendFactory implements z1.a {
    @Override // z1.a
    public z1.c create(CreationContext creationContext) {
        return new c(creationContext.getApplicationContext(), creationContext.getWallClock(), creationContext.getMonotonicClock());
    }
}
