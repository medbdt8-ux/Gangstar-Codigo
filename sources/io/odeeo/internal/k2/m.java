package io.odeeo.internal.k2;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import io.odeeo.internal.k2.m;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f72889a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final WeakHashMap<LiveData<?>, LiveData<?>> f72890b = new WeakHashMap<>();

    @MainThread
    public final <X> LiveData<X> a(LiveData<X> liveData) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Observer() { // from class: lb.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                m.a(mediatorLiveData, obj);
            }
        });
        return mediatorLiveData;
    }

    @MainThread
    @NotNull
    public final <X> LiveData<X> getOrCreate(@NotNull LiveData<X> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WeakHashMap<LiveData<?>, LiveData<?>> weakHashMap = f72890b;
        Object objA = weakHashMap.get(source);
        if (objA == null) {
            objA = f72889a.a(source);
            weakHashMap.put((LiveData<?>) source, (LiveData<?>) objA);
        }
        if (objA != null) {
            return (LiveData) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.lifecycle.LiveData<X of io.odeeo.sdk.util.LiveDataCache.getOrCreate>");
    }

    public static final void a(MediatorLiveData outputLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(outputLiveData, "$outputLiveData");
        if (Intrinsics.areEqual(outputLiveData.getValue(), obj)) {
            return;
        }
        outputLiveData.setValue(obj);
    }
}
