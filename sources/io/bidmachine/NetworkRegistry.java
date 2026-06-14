package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingConfig;
import io.bidmachine.ads.networks.mraid.MraidConfig;
import io.bidmachine.ads.networks.nast.NastConfig;
import io.bidmachine.ads.networks.vast.VastConfig;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.AdNetwork;
import io.bidmachine.utils.BMError;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public class NetworkRegistry {

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkAdapter> NETWORK_ADAPTER_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkConfig> CORE_NETWORK_CONFIG_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkConfig> FROM_INIT_NETWORK_CONFIG_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkConfig> PENDING_NETWORK_CONFIG_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkConfig> INITIALIZING_NETWORK_CONFIG_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<String, NetworkConfig> INITIALIZED_NETWORK_CONFIG_MAP = new ConcurrentHashMap();

    @NonNull
    @VisibleForTesting
    static final Map<AdsType, Map<String, NetworkConfig>> INITIALIZED_CORE_NETWORK_CONFIG_TYPED_MAP = new ConcurrentHashMap(AdsType.values().length);

    @NonNull
    @VisibleForTesting
    static final Map<AdsType, Map<String, NetworkConfig>> INITIALIZED_NETWORK_CONFIG_TYPED_MAP = new ConcurrentHashMap(AdsType.values().length);

    @NonNull
    private static final AtomicBoolean IS_NETWORKS_INITIALIZING_EXECUTED = new AtomicBoolean(false);

    @NonNull
    private static final AtomicBoolean IS_CORE_NETWORKS_INITIALIZING = new AtomicBoolean(false);

    @NonNull
    private static final AtomicBoolean IS_CORE_NETWORKS_INITIALIZED = new AtomicBoolean(false);

    @NonNull
    private static final Object CORE_INITIALIZING_LOCK = new Object();

    @NonNull
    private static final Object INITIALIZING_LOCK = new Object();

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f55430b;

        a(Context context, c cVar) {
            this.f55429a = context;
            this.f55430b = cVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            NetworkRegistry.initializeNetworksAwait(this.f55429a);
            c cVar = this.f55430b;
            if (cVar != null) {
                cVar.onExecuted();
            }
        }
    }

    static final class b implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Executor f55431h = Executors.newFixedThreadPool(Math.max(8, Runtime.getRuntime().availableProcessors() * 4));

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Object f55432i = new Object();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final List f55433j = new CopyOnWriteArrayList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContextProvider f55434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InitializationParams f55435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NetworkConfig f55436c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final c f55437e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f55438f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final z9.k f55439g;

        private static class a implements InternalNetworkInitializationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f55440a;

            public a(@NonNull b bVar) {
                this.f55440a = new WeakReference(bVar);
            }

            @Override // io.bidmachine.InternalNetworkInitializationCallback
            public void onFail(@NonNull NetworkAdapter networkAdapter, @NonNull String str) {
                b bVar = (b) this.f55440a.get();
                if (bVar != null) {
                    bVar.g(str);
                }
            }

            @Override // io.bidmachine.InternalNetworkInitializationCallback
            public void onSuccess(@NonNull NetworkAdapter networkAdapter) {
                b bVar = (b) this.f55440a.get();
                if (bVar != null) {
                    bVar.h(networkAdapter);
                }
            }
        }

        /* synthetic */ b(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfig networkConfig, c cVar, a aVar) {
            this(contextProvider, initializationParams, networkConfig, cVar);
        }

        private void c(Map map, AdsType adsType, String str, NetworkConfig networkConfig) {
            Map concurrentHashMap = (Map) map.get(adsType);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                map.put(adsType, concurrentHashMap);
            }
            concurrentHashMap.put(str, networkConfig);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String e(String str) {
            return String.format("Initialization error: %s", str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String f(NetworkAdapter networkAdapter) {
            return String.format("Initialization completed: %s, %s", networkAdapter.obtainNetworkSdkVersion(), networkAdapter.getAdapterVersion());
        }

        void d() {
            f55433j.add(this);
            try {
                f55431h.execute(this);
            } catch (Throwable th) {
                Logger.w(th);
                g("Exception creating network initialization task");
            }
        }

        void g(final String str) {
            Logger.e(this.f55438f, new ga.b() { // from class: io.bidmachine.v4
                @Override // ga.b
                public final Object get() {
                    return NetworkRegistry.b.e(str);
                }
            });
            this.f55439g.eventFinish(TrackEventType.HeaderBiddingNetworkInitialize, null, new z9.a().setNetworkName(this.f55438f), BMError.adapterInitialization(str));
            f55433j.remove(this);
        }

        void h(final NetworkAdapter networkAdapter) {
            Logger.d(this.f55438f, new ga.b() { // from class: io.bidmachine.w4
                @Override // ga.b
                public final Object get() {
                    return NetworkRegistry.b.f(networkAdapter);
                }
            });
            if (networkAdapter instanceof HeaderBiddingAdapter) {
                this.f55439g.eventFinish(TrackEventType.HeaderBiddingNetworkInitialize, null, new z9.a().setNetworkName(this.f55438f), null);
            } else {
                this.f55439g.clearEvent(TrackEventType.HeaderBiddingNetworkInitialize);
            }
            f55433j.remove(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.d(this.f55438f, "Initialization started");
            try {
                this.f55439g.eventStart(TrackEventType.HeaderBiddingNetworkInitialize, new z9.j().withParameter("HB_NETWORK", this.f55438f));
                NetworkAdapter networkAdapterObtainAdapter = NetworkRegistry.obtainAdapter(this.f55436c);
                networkAdapterObtainAdapter.setLogging(Logger.isLoggingEnabled());
                networkAdapterObtainAdapter.initialize(this.f55434a, this.f55435b, this.f55436c.getNetworkConfigParams(), new a(this));
                Map<String, NetworkConfig> map = NetworkRegistry.INITIALIZED_NETWORK_CONFIG_MAP;
                if (!map.containsKey(this.f55438f)) {
                    map.put(this.f55438f, this.f55436c);
                }
                for (AdsType adsType : this.f55436c.getSupportedAdsTypes(networkAdapterObtainAdapter)) {
                    synchronized (f55432i) {
                        try {
                            if (NetworkRegistry.CORE_NETWORK_CONFIG_MAP.containsKey(this.f55438f)) {
                                c(NetworkRegistry.INITIALIZED_CORE_NETWORK_CONFIG_TYPED_MAP, adsType, this.f55438f, this.f55436c);
                            }
                            c(NetworkRegistry.INITIALIZED_NETWORK_CONFIG_TYPED_MAP, adsType, this.f55438f, this.f55436c);
                        } finally {
                        }
                    }
                }
                NetworkRegistry.PENDING_NETWORK_CONFIG_MAP.remove(this.f55438f);
            } catch (Throwable th) {
                Logger.w(th);
                g("Network initialization exception");
            }
            c cVar = this.f55437e;
            if (cVar != null) {
                cVar.onExecuted();
            }
        }

        private b(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfig networkConfig, c cVar) {
            this.f55434a = contextProvider;
            this.f55435b = initializationParams;
            this.f55436c = networkConfig;
            this.f55437e = cVar;
            String networkKey = networkConfig.getNetworkKey();
            this.f55438f = networkKey;
            this.f55439g = new BidMachineTrackingObject(networkKey + "_initialize");
        }
    }

    interface c {
        void onExecuted();
    }

    @Nullable
    static String checkAndPutNetwork(@NonNull Context context, @NonNull AdsType adsType, @NonNull NetworkConfig networkConfig, @NonNull Map<String, NetworkConfig> map) {
        NetworkAdapter adapter = getAdapter(networkConfig.getNetworkKey());
        if (adapter == null) {
            return "Network not registered";
        }
        if (!adapter.isAdsTypeSupported(adsType)) {
            return "Network does not support this ad type";
        }
        if (!adapter.isInitialized(context)) {
            return "Network not initialized";
        }
        map.put(networkConfig.getNetworkKey(), networkConfig);
        return null;
    }

    @Nullable
    static Map<String, NetworkConfig> copyOrNullInitializedCoreNetworkConfigs(@NonNull AdsType adsType) {
        Map<String, NetworkConfig> map = INITIALIZED_CORE_NETWORK_CONFIG_TYPED_MAP.get(adsType);
        if (map == null) {
            return null;
        }
        return new HashMap(map);
    }

    @Nullable
    static Map<String, NetworkConfig> copyOrNullInitializedNetworkConfigs(@NonNull AdsType adsType) {
        Map<String, NetworkConfig> map = INITIALIZED_NETWORK_CONFIG_TYPED_MAP.get(adsType);
        if (map == null) {
            return null;
        }
        return new HashMap(map);
    }

    @NonNull
    static Map<String, NetworkConfig> createInitNetworkConfigMap() {
        return new HashMap(FROM_INIT_NETWORK_CONFIG_MAP);
    }

    @Nullable
    public static NetworkAdapter getAdapter(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return NETWORK_ADAPTER_MAP.get(str);
    }

    @Nullable
    static NetworkConfig getConfig(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return INITIALIZED_NETWORK_CONFIG_MAP.get(str);
    }

    static Collection<NetworkConfig> getCoreNetworkConfigList() {
        return CORE_NETWORK_CONFIG_MAP.values();
    }

    static Collection<NetworkConfig> getPendingNetworkConfigList() {
        return PENDING_NETWORK_CONFIG_MAP.values();
    }

    private static void initializeNetwork(@NonNull ContextProvider contextProvider, @NonNull InitializationParams initializationParams, @NonNull NetworkConfig networkConfig, @Nullable c cVar) {
        synchronized (INITIALIZING_LOCK) {
            try {
                String networkKey = networkConfig.getNetworkKey();
                Map<String, NetworkConfig> map = INITIALIZING_NETWORK_CONFIG_MAP;
                if (!map.containsKey(networkKey)) {
                    map.put(networkKey, networkConfig);
                    new b(contextProvider, initializationParams, networkConfig, cVar, null).d();
                } else {
                    PENDING_NETWORK_CONFIG_MAP.remove(networkKey);
                    if (cVar != null) {
                        cVar.onExecuted();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void initializeNetworksAsync(@NonNull Context context, @Nullable c cVar) {
        if (IS_NETWORKS_INITIALIZING_EXECUTED.compareAndSet(false, true)) {
            new a(context.getApplicationContext(), cVar).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initializeNetworksAwait(@NonNull Context context) {
        initializeNetworksAwait(context, getPendingNetworkConfigList());
    }

    static void initializeNetworksSync(@NonNull Context context) {
        if (IS_NETWORKS_INITIALIZING_EXECUTED.compareAndSet(false, true)) {
            initializeNetworksAwait(context.getApplicationContext());
        }
    }

    static boolean isNetworkRegistered(@NonNull String str) {
        return getAdapter(str) != null;
    }

    static boolean isNetworksInitializingExecuted() {
        return IS_NETWORKS_INITIALIZING_EXECUTED.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerNetworks$0(NetworkRegistryCallback networkRegistryCallback) {
        if (networkRegistryCallback != null) {
            networkRegistryCallback.onRegistered();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerNetworks$1(Context context, String str, final NetworkRegistryCallback networkRegistryCallback) throws Throwable {
        registerNetworks(context, str);
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.u4
            @Override // java.lang.Runnable
            public final void run() {
                NetworkRegistry.lambda$registerNetworks$0(networkRegistryCallback);
            }
        });
    }

    @NonNull
    static NetworkAdapter obtainAdapter(@NonNull NetworkConfig networkConfig) {
        synchronized (NetworkRegistry.class) {
            try {
                String networkKey = networkConfig.getNetworkKey();
                NetworkAdapter adapter = getAdapter(networkKey);
                if (adapter != null) {
                    return adapter;
                }
                NetworkAdapter networkAdapterCreateNetworkAdapter = networkConfig.createNetworkAdapter();
                NETWORK_ADAPTER_MAP.put(networkKey, networkAdapterCreateNetworkAdapter);
                return networkAdapterCreateNetworkAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void registerAndInitializeCoreNetworks(@NonNull Context context) {
        AtomicBoolean atomicBoolean = IS_CORE_NETWORKS_INITIALIZED;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (CORE_INITIALIZING_LOCK) {
            try {
                if (IS_CORE_NETWORKS_INITIALIZING.compareAndSet(false, true)) {
                    registerCoreNetworks();
                    initializeNetworksAwait(context, getCoreNetworkConfigList());
                    atomicBoolean.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void registerCoreNetwork(@NonNull NetworkConfig networkConfig) {
        String networkKey = networkConfig.getNetworkKey();
        Map<String, NetworkConfig> map = CORE_NETWORK_CONFIG_MAP;
        if (map.containsKey(networkKey)) {
            return;
        }
        map.put(networkKey, networkConfig);
        registerNetwork(networkConfig);
    }

    static void registerCoreNetworks() {
        MraidConfig mraidConfig = new MraidConfig();
        AdsFormat adsFormat = AdsFormat.Banner;
        registerCoreNetwork(mraidConfig.withMediationConfig(adsFormat, new HashMap()).withMediationConfig(AdsFormat.InterstitialStatic, new HashMap()).withMediationConfig(AdsFormat.RewardedStatic, new HashMap()));
        registerCoreNetwork(new VastConfig().withMediationConfig(AdsFormat.InterstitialVideo, new HashMap()).withMediationConfig(AdsFormat.RewardedVideo, new HashMap()));
        registerCoreNetwork(new NastConfig().withMediationConfig(AdsFormat.Native, new HashMap()));
        registerCoreNetwork(new AdaptiveRenderingConfig().withMediationConfig(adsFormat, new HashMap()).withMediationConfig(AdsFormat.Interstitial, new HashMap()).withMediationConfig(AdsFormat.Rewarded, new HashMap()));
    }

    static void registerInitNetwork(@NonNull Context context, @NonNull AdNetwork adNetwork) {
        NetworkConfig networkConfigF;
        if (isNetworkRegistered(adNetwork.getName()) || (networkConfigF = r4.f(context, adNetwork)) == null) {
            return;
        }
        FROM_INIT_NETWORK_CONFIG_MAP.put(networkConfigF.getNetworkKey(), networkConfigF);
        registerNetwork(networkConfigF);
    }

    static void registerNetwork(@Nullable NetworkConfig networkConfig) {
        g2 g2VarE;
        Context contextG;
        if (networkConfig == null || isNetworkRegistered(networkConfig.getNetworkKey())) {
            return;
        }
        obtainAdapter(networkConfig);
        PENDING_NETWORK_CONFIG_MAP.put(networkConfig.getNetworkKey(), networkConfig);
        if (!isNetworksInitializingExecuted() || (contextG = (g2VarE = g2.e()).g()) == null) {
            return;
        }
        initializeNetwork(new SimpleContextProvider(contextG), new e4(g2VarE.t(), g2VarE.v()), networkConfig, null);
    }

    static void registerNetworks(@Nullable NetworkConfig... networkConfigArr) {
        if (networkConfigArr == null) {
            return;
        }
        for (NetworkConfig networkConfig : networkConfigArr) {
            registerNetwork(networkConfig);
        }
    }

    @VisibleForTesting
    static void reset() {
        NETWORK_ADAPTER_MAP.clear();
        CORE_NETWORK_CONFIG_MAP.clear();
        FROM_INIT_NETWORK_CONFIG_MAP.clear();
        PENDING_NETWORK_CONFIG_MAP.clear();
        INITIALIZING_NETWORK_CONFIG_MAP.clear();
        INITIALIZED_NETWORK_CONFIG_MAP.clear();
        INITIALIZED_CORE_NETWORK_CONFIG_TYPED_MAP.clear();
        INITIALIZED_NETWORK_CONFIG_TYPED_MAP.clear();
        IS_NETWORKS_INITIALIZING_EXECUTED.set(false);
        IS_CORE_NETWORKS_INITIALIZING.set(false);
        IS_CORE_NETWORKS_INITIALIZED.set(false);
        b.f55433j.clear();
    }

    static void setLoggingEnabled(boolean z10) {
        Iterator<Map.Entry<String, NetworkAdapter>> it = NETWORK_ADAPTER_MAP.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().setLogging(z10);
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    private static void initializeNetworksAwait(@NonNull Context context, @NonNull Collection<NetworkConfig> collection) {
        g2 g2VarE = g2.e();
        initializeNetworksAwait(new SimpleContextProvider(context), new e4(g2VarE.t(), g2VarE.v()), collection);
    }

    static void registerNetworks(@NonNull Context context, @Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                NetworkConfig networkConfigH = r4.h(context, jSONArray.getJSONObject(i10));
                if (networkConfigH != null) {
                    registerNetwork(networkConfigH);
                }
            }
        } catch (JSONException e10) {
            Logger.w(e10);
        }
    }

    private static void initializeNetworksAwait(@NonNull ContextProvider contextProvider, @NonNull InitializationParams initializationParams, @NonNull Collection<NetworkConfig> collection) {
        if (collection.isEmpty()) {
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(collection.size());
        Iterator<NetworkConfig> it = collection.iterator();
        while (it.hasNext()) {
            initializeNetwork(contextProvider, initializationParams, it.next(), new c() { // from class: io.bidmachine.t4
                @Override // io.bidmachine.NetworkRegistry.c
                public final void onExecuted() {
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            Logger.w(e10);
        }
    }

    static void registerNetworks(@NonNull final Context context, @Nullable final String str, @Nullable final NetworkRegistryCallback networkRegistryCallback) {
        CommonBackgroundTaskManager.get().execute(new j7.a() { // from class: io.bidmachine.s4
            @Override // j7.a, ea.a
            public final void onRun() throws Throwable {
                NetworkRegistry.lambda$registerNetworks$1(context, str, networkRegistryCallback);
            }
        });
    }
}
