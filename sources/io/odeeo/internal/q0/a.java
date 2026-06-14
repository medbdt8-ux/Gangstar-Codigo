package io.odeeo.internal.q0;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import io.odeeo.internal.w0.h1;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface a {
    default List<Object> getAdOverlayInfos() {
        return h1.of();
    }

    @Nullable
    ViewGroup getAdViewGroup();
}
