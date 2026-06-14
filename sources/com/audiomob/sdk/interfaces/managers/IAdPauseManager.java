package com.audiomob.sdk.interfaces.managers;

import com.audiomob.sdk.data.enums.PauseAdEnum;
import java.util.List;
import oc.a;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IAdPauseManager {
    void addPauseReason(@NotNull PauseAdEnum pauseAdEnum);

    boolean getHasPauseReasons();

    @NotNull
    List<a> getOnAllPauseReasonsRemoved();

    @NotNull
    List<l> getOnFirstPauseReasonAdded();

    @NotNull
    List<l> getOnPauseReasonAdded();

    @NotNull
    List<l> getOnPauseReasonRemoved();

    boolean hasPauseReason(@NotNull PauseAdEnum pauseAdEnum);

    int pauseReasonSize();

    void removeAllPauseReasons();

    void removePauseReason(@NotNull PauseAdEnum pauseAdEnum);

    void setOnAllPauseReasonsRemoved(@NotNull List<a> list);

    void setOnFirstPauseReasonAdded(@NotNull List<l> list);

    void setOnPauseReasonAdded(@NotNull List<l> list);

    void setOnPauseReasonRemoved(@NotNull List<l> list);
}
