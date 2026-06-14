package com.kpadplayer.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import com.ironsource.Dc;
import com.kpadplayer.general.MemoryManager;
import com.kpadplayer.general.assets_handling.AssetUtil;
import com.kpadplayer.general.database.ServerConfigStorage;
import com.kpadplayer.general.utils.ConstantDef;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.PropertiesObj;
import com.kpadplayer.general.utils.SdkCookieManager;
import com.kpadplayer.general.utils.StorageLife;
import com.kpadplayer.general.utils.Utils;
import com.kpadplayer.sdk.SDKContext;
import com.kpadplayer.sdk.server.APIManager;
import com.kpadplayer.sdk.server.APIResultCallback;
import com.kpadplayer.sdk.server.ResultData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SDKContext {
    private final String TAG;
    public APIManager apiManager;

    @NotNull
    private final CopyOnWriteArraySet<SDKInitializationListener> listeners;

    @NotNull
    private final MemoryManager memoryManager;

    @NotNull
    private SDKState state;

    private enum SDKState {
        initialized,
        initializing,
        notInitialized
    }

    public enum SDKType {
        kidoz("Kidoz", "https://sdk-api.kidoz.net", "https://v.kidoz.net/api/waterfall", "https://a.kidoz.net/api/vast/"),
        prado("Prado", "https://sdk-api.prado.co", "https://v.prado.co/api/waterfall", "https://a.prado.co/api/vast/");


        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private String analyticsUrl;

        @NotNull
        private String envUrl;

        @NotNull
        private String label;

        @NotNull
        private String waterfallUrl;

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            @NotNull
            public final SDKType fromString(@NotNull String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    return SDKType.valueOf(key);
                } catch (Exception unused) {
                    return SDKType.kidoz;
                }
            }

            @NotNull
            public final ArrayList<String> getSdkLabels() {
                ArrayList<String> arrayList = new ArrayList<>();
                for (SDKType sDKType : SDKType.values()) {
                    arrayList.add(sDKType.getLabel());
                }
                return arrayList;
            }

            private Companion() {
            }
        }

        SDKType(String str, String str2, String str3, String str4) {
            this.label = str;
            this.envUrl = str2;
            this.waterfallUrl = str3;
            this.analyticsUrl = str4;
        }

        @NotNull
        public final String getAnalyticsUrl() {
            return this.analyticsUrl;
        }

        @NotNull
        public final String getEnvUrl() {
            return this.envUrl;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final String getWaterfallUrl() {
            return this.waterfallUrl;
        }

        public final void setAnalyticsUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.analyticsUrl = str;
        }

        public final void setEnvUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.envUrl = str;
        }

        public final void setLabel(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.label = str;
        }

        public final void setWaterfallUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.waterfallUrl = str;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDKState.values().length];
            iArr[SDKState.notInitialized.ordinal()] = 1;
            iArr[SDKState.initializing.ordinal()] = 2;
            iArr[SDKState.initialized.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.kpadplayer.sdk.SDKContext$validateSDK$1, reason: invalid class name and case insensitive filesystem */
    public static final class C38311 implements APIResultCallback<PropertiesObj> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SDKContext this$0;

        C38311(Context context, SDKContext sDKContext) {
            this.$context = context;
            this.this$0 = sDKContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onServerResult$lambda-2, reason: not valid java name */
        public static final void m7735onServerResult$lambda2(SDKContext this$0, C38311 this$1, boolean z10) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (z10) {
                this$0.state = SDKState.initialized;
                this$0.initCookieManager();
                Iterator it = this$0.listeners.iterator();
                while (it.hasNext()) {
                    ((SDKInitializationListener) it.next()).onInitSuccess();
                }
                return;
            }
            this$0.state = SDKState.notInitialized;
            for (SDKInitializationListener sDKInitializationListener : this$0.listeners) {
                this$1.onFailed(1001);
            }
        }

        @Override // com.kpadplayer.sdk.server.APIResultCallback
        public void onFailed(int i10) {
            this.this$0.state = SDKState.notInitialized;
            CopyOnWriteArraySet<SDKInitializationListener> copyOnWriteArraySet = this.this$0.listeners;
            SDKContext sDKContext = this.this$0;
            for (SDKInitializationListener sDKInitializationListener : copyOnWriteArraySet) {
                sDKContext.listeners.remove(sDKInitializationListener);
                sDKInitializationListener.onInitError("Server response:" + i10);
            }
        }

        @Override // com.kpadplayer.sdk.server.APIResultCallback
        public void onServerResult(@NotNull ResultData<?> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getResponseStatus() == null || !result.getResponseStatus().getIsSuccessful() || result.getData() == null || !(result.getData() instanceof PropertiesObj)) {
                onFailed(result.getResponseCode());
                return;
            }
            Object data = result.getData();
            if (data == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.kpadplayer.general.utils.PropertiesObj");
            }
            PropertiesObj propertiesObj = (PropertiesObj) data;
            ConstantDef.setDGM(propertiesObj.getShouldEnableChromeDebug());
            ServerConfigStorage.getInstance().insertAppProperties(propertiesObj);
            Context context = this.$context;
            final SDKContext sDKContext = this.this$0;
            AssetUtil.parseStyleAsync(context, new AssetUtil.ParserAsyncTask.IOnStyleParseListener() { // from class: com.kpadplayer.sdk.b
                @Override // com.kpadplayer.general.assets_handling.AssetUtil.ParserAsyncTask.IOnStyleParseListener
                public final void onParseFinished(boolean z10) {
                    SDKContext.C38311.m7735onServerResult$lambda2(sDKContext, this, z10);
                }
            });
        }
    }

    public SDKContext(@NotNull MemoryManager memoryManager) {
        Intrinsics.checkNotNullParameter(memoryManager, "memoryManager");
        this.memoryManager = memoryManager;
        this.TAG = SDKContext.class.getSimpleName();
        this.state = SDKState.notInitialized;
        this.listeners = new CopyOnWriteArraySet<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCookieManager() {
        CookieManager cookieManager = new CookieManager();
        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
        CookieHandler.setDefault(cookieManager);
    }

    private final void notifyUserUsingDemoPublisherID(final Context context, String str) {
        KPLogger.d(this.TAG, "notifyUserUsingDemoPublisherID");
        int iHashCode = str.hashCode();
        if (iHashCode != 53) {
            if (iHashCode != 46853239) {
                if (iHashCode != 55) {
                    if (iHashCode != 56 || !str.equals("8")) {
                        return;
                    }
                } else if (!str.equals(Dc.f34619e)) {
                    return;
                }
            } else if (!str.equals("14428")) {
                return;
            }
        } else if (!str.equals(CampaignEx.CLICKMODE_ON)) {
            return;
        }
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.kpadplayer.sdk.a
                @Override // java.lang.Runnable
                public final void run() {
                    SDKContext.m7734notifyUserUsingDemoPublisherID$lambda0(context);
                }
            });
            return;
        }
        KPLogger.e("Notice ! You are using Demo PUBLISHER ID ! , Package Name :" + context.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyUserUsingDemoPublisherID$lambda-0, reason: not valid java name */
    public static final void m7734notifyUserUsingDemoPublisherID$lambda0(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Toast.makeText(context, "Notice ! You are using Demo PUBLISHER ID ! " + context.getPackageName(), 1).show();
    }

    private final void registerActivityLifecycleCallbacks(Application application) {
        Intrinsics.checkNotNull(application);
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.kpadplayer.sdk.SDKContext.registerActivityLifecycleCallbacks.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                SDKContext.this.memoryManager.onActivityDestroyed(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        });
    }

    private final void validateParameters(Context context, String str, String str2) {
        KPLogger.d(this.TAG, "validateParameters");
        if (context == null) {
            throw new RuntimeException("Context can't be null!");
        }
        if (str2 == null || str2.length() > 48) {
            throw new RuntimeException("Invalid Security Token! Please recheck you security token..");
        }
        if (str == null) {
            throw new RuntimeException("Invalid publisher id! Please check you publisher id..");
        }
        try {
            Long.parseLong(str);
        } catch (NumberFormatException unused) {
            throw new RuntimeException("Invalid publisher id! Please check you publisher id..");
        }
    }

    private final void validateSDK(Context context) {
        KPLogger.d(this.TAG, "validateSDK");
        try {
            getApiManager().initSDK(new C38311(context, this));
        } catch (Exception e10) {
            KPLogger.e(this.TAG, "Error when trying to validateSDK: " + e10.getMessage());
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((SDKInitializationListener) it.next()).onInitError("SDK init failed: Validation exception.");
            }
        }
    }

    @NotNull
    public final APIManager getApiManager() {
        APIManager aPIManager = this.apiManager;
        if (aPIManager != null) {
            return aPIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        return null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final synchronized void initialize(@NotNull Context context, @NotNull APIManager apiManager, @NotNull SDKInitializationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setApiManager(apiManager);
        this.listeners.add(listener);
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i10 == 1) {
            this.state = SDKState.initializing;
        } else {
            if (i10 == 2) {
                return;
            }
            if (i10 == 3) {
                listener.onInitSuccess();
                return;
            }
        }
        String publisherId = apiManager.getPublisherId();
        validateParameters(context, publisherId, apiManager.getToken());
        notifyUserUsingDemoPublisherID(context, publisherId);
        try {
            Utils.preInitiate(context);
            SdkCookieManager.resetStorage(context, null, StorageLife.SESSION);
            this.memoryManager.resetSession();
            registerActivityLifecycleCallbacks((Application) context.getApplicationContext());
            validateSDK(context);
        } catch (Exception e10) {
            KPLogger.e(this.TAG, "Error when trying to init SDK: " + e10.getMessage());
        }
    }

    public final synchronized boolean isInitialized() {
        return SDKState.initialized == this.state;
    }

    public final void setApiManager(@NotNull APIManager aPIManager) {
        Intrinsics.checkNotNullParameter(aPIManager, "<set-?>");
        this.apiManager = aPIManager;
    }
}
