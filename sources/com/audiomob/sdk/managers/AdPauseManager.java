package com.audiomob.sdk.managers;

import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AdPauseManager implements IAdPauseManager {

    @NotNull
    private List<oc.l> onFirstPauseReasonAdded = new ArrayList();

    @NotNull
    private List<oc.a> onAllPauseReasonsRemoved = new ArrayList();

    @NotNull
    private List<oc.l> onPauseReasonAdded = new ArrayList();

    @NotNull
    private List<oc.l> onPauseReasonRemoved = new ArrayList();

    @NotNull
    private List<PauseAdEnum> pauseReasonList = new ArrayList();

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void addPauseReason(@NotNull PauseAdEnum pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        if (hasPauseReason(pauseReason)) {
            return;
        }
        this.pauseReasonList.add(pauseReason);
        if (pauseReasonSize() == 1) {
            Iterator<T> it = getOnFirstPauseReasonAdded().iterator();
            while (it.hasNext()) {
                ((oc.l) it.next()).invoke(pauseReason);
            }
        }
        Iterator<T> it2 = getOnPauseReasonAdded().iterator();
        while (it2.hasNext()) {
            ((oc.l) it2.next()).invoke(pauseReason);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public boolean getHasPauseReasons() {
        return !this.pauseReasonList.isEmpty();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    @NotNull
    public List<oc.a> getOnAllPauseReasonsRemoved() {
        return this.onAllPauseReasonsRemoved;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    @NotNull
    public List<oc.l> getOnFirstPauseReasonAdded() {
        return this.onFirstPauseReasonAdded;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    @NotNull
    public List<oc.l> getOnPauseReasonAdded() {
        return this.onPauseReasonAdded;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    @NotNull
    public List<oc.l> getOnPauseReasonRemoved() {
        return this.onPauseReasonRemoved;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public boolean hasPauseReason(@NotNull PauseAdEnum pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        return this.pauseReasonList.contains(pauseReason);
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public int pauseReasonSize() {
        return this.pauseReasonList.size();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void removeAllPauseReasons() {
        this.pauseReasonList.clear();
        Iterator<T> it = getOnAllPauseReasonsRemoved().iterator();
        while (it.hasNext()) {
            ((oc.a) it.next()).invoke();
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void removePauseReason(@NotNull PauseAdEnum pauseReason) {
        Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
        if (hasPauseReason(pauseReason)) {
            this.pauseReasonList.remove(pauseReason);
            if (pauseReasonSize() == 0) {
                removeAllPauseReasons();
            }
            Iterator<T> it = getOnPauseReasonRemoved().iterator();
            while (it.hasNext()) {
                ((oc.l) it.next()).invoke(pauseReason);
            }
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void setOnAllPauseReasonsRemoved(@NotNull List<oc.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAllPauseReasonsRemoved = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void setOnFirstPauseReasonAdded(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onFirstPauseReasonAdded = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void setOnPauseReasonAdded(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onPauseReasonAdded = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IAdPauseManager
    public void setOnPauseReasonRemoved(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onPauseReasonRemoved = list;
    }
}
