package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface Y7<T> {
    T a(@NotNull String str);

    void a(T t10);

    void a(@NotNull String str, T t10);

    public static final class a implements Y7<ISDemandOnlyInterstitialListener> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private X7 f36158a = new X7();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final Map<String, X7> f36159b = new HashMap();

        @Override // com.ironsource.Y7
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyInterstitialListener a(@NotNull String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            X7 x72 = this.f36159b.get(instanceId);
            return x72 != null ? x72 : this.f36158a;
        }

        @Override // com.ironsource.Y7
        public void a(@NotNull ISDemandOnlyInterstitialListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f36158a.a(listener);
            Iterator<String> it = this.f36159b.keySet().iterator();
            while (it.hasNext()) {
                X7 x72 = this.f36159b.get(it.next());
                if (x72 != null) {
                    x72.a(listener);
                }
            }
        }

        @Override // com.ironsource.Y7
        public void a(@NotNull String instanceId, @NotNull ISDemandOnlyInterstitialListener listener) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (this.f36159b.containsKey(instanceId)) {
                X7 x72 = this.f36159b.get(instanceId);
                if (x72 != null) {
                    x72.a(listener);
                    return;
                }
                return;
            }
            this.f36159b.put(instanceId, new X7(listener));
        }
    }

    public static final class b implements Y7<ISDemandOnlyRewardedVideoListener> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private C3397a8 f36160a = new C3397a8();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final Map<String, C3397a8> f36161b = new HashMap();

        @Override // com.ironsource.Y7
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyRewardedVideoListener a(@NotNull String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            C3397a8 c3397a8 = this.f36161b.get(instanceId);
            return c3397a8 != null ? c3397a8 : this.f36160a;
        }

        @Override // com.ironsource.Y7
        public void a(@NotNull ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f36160a.a(listener);
            Iterator<String> it = this.f36161b.keySet().iterator();
            while (it.hasNext()) {
                C3397a8 c3397a8 = this.f36161b.get(it.next());
                if (c3397a8 != null) {
                    c3397a8.a(listener);
                }
            }
        }

        @Override // com.ironsource.Y7
        public void a(@NotNull String instanceId, @NotNull ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (this.f36161b.containsKey(instanceId)) {
                C3397a8 c3397a8 = this.f36161b.get(instanceId);
                if (c3397a8 != null) {
                    c3397a8.a(listener);
                    return;
                }
                return;
            }
            this.f36161b.put(instanceId, new C3397a8(listener));
        }
    }
}
