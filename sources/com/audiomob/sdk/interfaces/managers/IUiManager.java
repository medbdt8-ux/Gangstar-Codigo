package com.audiomob.sdk.interfaces.managers;

import android.content.Context;
import com.audiomob.sdk.data.models.AdConfiguration;
import java.util.List;
import oc.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IUiManager {
    @NotNull
    List<b> getOnBannerDisplayed();

    void initializeUiElements(@NotNull Context context, @Nullable AdConfiguration adConfiguration);

    void setOnBannerDisplayed(@NotNull List<b> list);
}
