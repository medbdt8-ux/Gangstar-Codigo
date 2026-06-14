package com.audiomob.sdk.services;

import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdStorageService implements IAdStorageService {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "AdStorageService";

    @Nullable
    private volatile ConcurrentHashMap<String, List<InternalAudioAd>> _cachedAdSequences;

    @NotNull
    private final IAMDebug amDebug;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public AdStorageService(@NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.amDebug = amDebug;
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    public boolean cachedAdSequenceExists(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = this._cachedAdSequences;
        return concurrentHashMap != null && concurrentHashMap.containsKey(adUnitId);
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    public boolean exists(@NotNull String adUnitId) {
        List<InternalAudioAd> list;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = this._cachedAdSequences;
        return (concurrentHashMap == null || (list = concurrentHashMap.get(adUnitId)) == null || !(list.isEmpty() ^ true)) ? false : true;
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    @Nullable
    public List<InternalAudioAd> getCachedAdSequence(@NotNull String adUnitId) {
        List<InternalAudioAd> list;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = this._cachedAdSequences;
        if (concurrentHashMap == null || (list = concurrentHashMap.get(adUnitId)) == null) {
            return null;
        }
        return b0.toList(list);
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    @NotNull
    public Map<String, List<InternalAudioAd>> getCachedAdSequences() {
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = this._cachedAdSequences;
        return concurrentHashMap != null ? concurrentHashMap : o0.emptyMap();
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    public void setCachedAdUnits(@NotNull List<String> cachedAdUnits) {
        Intrinsics.checkNotNullParameter(cachedAdUnits, "cachedAdUnits");
        if (cachedAdUnits.isEmpty()) {
            this.amDebug.log("AdStorageService: Failure to set cached ad units: No cached ad units provided.");
            return;
        }
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = new ConcurrentHashMap<>();
        Iterator<T> it = cachedAdUnits.iterator();
        while (it.hasNext()) {
            concurrentHashMap.put((String) it.next(), new ArrayList());
        }
        this._cachedAdSequences = concurrentHashMap;
    }

    @Override // com.audiomob.sdk.services.IAdStorageService
    public void updateCachedAdUnit(@NotNull String adUnitId, @NotNull List<InternalAudioAd> adSequence) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adSequence, "adSequence");
        ConcurrentHashMap<String, List<InternalAudioAd>> concurrentHashMap = this._cachedAdSequences;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(adUnitId, adSequence);
        }
    }
}
