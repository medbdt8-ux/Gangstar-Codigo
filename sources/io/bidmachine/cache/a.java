package io.bidmachine.cache;

import android.util.Pair;
import io.bidmachine.AdRequestParameters;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    @NotNull
    List<Pair<Double, String>> getCacheParams(@NotNull AdRequestParameters adRequestParameters);
}
