package io.bidmachine.nativead;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public interface h {
    @Nullable
    View getProviderView(@NonNull Context context);

    boolean isViewRegistered();

    void registerView(@NonNull ViewGroup viewGroup, @Nullable View view, @Nullable io.bidmachine.nativead.view.p pVar, @Nullable Set<View> set);

    void unregisterView();
}
