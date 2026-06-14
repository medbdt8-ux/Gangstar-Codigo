package com.tapjoy;

import com.tapjoy.internal.e2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface TJOfferwallDiscoverRequestListener {
    void onContentRequestFailure(@NotNull TJError tJError);

    void onContentRequestSuccess(@NotNull e2 e2Var);
}
