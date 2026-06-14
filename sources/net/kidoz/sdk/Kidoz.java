package net.kidoz.sdk;

import android.content.Context;
import com.ironsource.adapters.custom.kidoz.KidozCustomAdapter;
import com.kpadplayer.sdk.SDKContext;
import com.kpadplayer.sdk.SDKInitializationListener;
import com.kpadplayer.sdk.server.APIManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import net.kidoz.server.KidozAPIConfiguration;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Kidoz {
    private static APIManager apiManager;
    private static String publisherId;
    private static String token;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = Kidoz.class.getSimpleName();

    @NotNull
    private static final SDKContext sdkContext = new SDKContext(new KidozMemoryManager());

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public static /* synthetic */ void isInitialized$annotations() {
        }

        @NotNull
        public final APIManager getApiManager() {
            APIManager aPIManager = Kidoz.apiManager;
            if (aPIManager != null) {
                return aPIManager;
            }
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            return null;
        }

        @NotNull
        public final String getPublisherId() {
            String str = Kidoz.publisherId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException(KidozCustomAdapter.PUBLISHER_ID_KEY);
            return null;
        }

        @NotNull
        public final String getSDKVersion() {
            return "10.1.2";
        }

        @NotNull
        public final String getToken() {
            String str = Kidoz.token;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("token");
            return null;
        }

        public final synchronized void initialize(@NotNull Context context, @NotNull String publisherId, @NotNull String token, @NotNull final KidozInitializationListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(publisherId, "publisherId");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Kidoz.publisherId = publisherId;
            Kidoz.token = token;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            Kidoz.apiManager = new APIManager(applicationContext, new KidozAPIConfiguration(), publisherId, token);
            Kidoz.sdkContext.initialize(context, getApiManager(), new SDKInitializationListener() { // from class: net.kidoz.sdk.Kidoz$Companion$initialize$1
                @Override // com.kpadplayer.sdk.SDKInitializationListener
                public void onInitError(@NotNull String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    listener.onInitError(new KidozError(1000, error));
                }

                @Override // com.kpadplayer.sdk.SDKInitializationListener
                public void onInitSuccess() {
                    listener.onInitSuccess();
                }
            });
        }

        public final synchronized boolean isInitialized() {
            return Kidoz.sdkContext.isInitialized();
        }

        public final void setExtension(@NotNull String extensionType, @NotNull String extensionVersion) {
            Intrinsics.checkNotNullParameter(extensionType, "extensionType");
            Intrinsics.checkNotNullParameter(extensionVersion, "extensionVersion");
            KidozConstantDef kidozConstantDef = KidozConstantDef.INSTANCE;
            if (!Intrinsics.areEqual("unity", extensionType)) {
                extensionType = "android_" + extensionType;
            }
            kidozConstantDef.setEXTENSION_TYPE(extensionType);
            kidozConstantDef.setEXTENSION_VERSION(extensionVersion);
        }

        private Companion() {
        }
    }

    @NotNull
    public static final String getSDKVersion() {
        return Companion.getSDKVersion();
    }

    public static final synchronized void initialize(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull KidozInitializationListener kidozInitializationListener) {
        Companion.initialize(context, str, str2, kidozInitializationListener);
    }

    public static final synchronized boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final void setExtension(@NotNull String str, @NotNull String str2) {
        Companion.setExtension(str, str2);
    }
}
