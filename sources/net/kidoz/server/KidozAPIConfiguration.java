package net.kidoz.server;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.kpadplayer.sdk.SDKContext;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.kpadplayer.sdk.server.APIConfiguration;
import com.kpadplayer.sdk.utils.TestUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class KidozAPIConfiguration extends APIConfiguration {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = KidozAPIConfiguration.class.getSimpleName();

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0180  */
    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.ContentValues getBasicParameters(@org.jetbrains.annotations.NotNull android.content.Context r11) {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: net.kidoz.server.KidozAPIConfiguration.getBasicParameters(android.content.Context):android.content.ContentValues");
    }

    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @NotNull
    public String getInitSDKUrl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TestUtils.isMultiEnv()) {
            return TestUtils.INSTANCE.getEnvApiUrl(context, SDKContext.SDKType.kidoz.getEnvUrl()) + "/api/initSDK";
        }
        return SDKContext.SDKType.kidoz.getEnvUrl() + "/api/initSDK";
    }

    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @NotNull
    public ContentValues getSignalData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getBasicParameters(context);
    }

    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @NotNull
    public ContentValues getWaterfallParameters(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContentValues basicParameters = getBasicParameters(context);
        if (!ConsentUtil.INSTANCE.gdprApplies(context)) {
            setSessionIfa(context, basicParameters);
        }
        return basicParameters;
    }

    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @NotNull
    public String getWaterfallUrl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TestUtils.isTestApp()) {
            return SDKContext.SDKType.kidoz.getWaterfallUrl();
        }
        TestUtils testUtils = TestUtils.INSTANCE;
        String overrideWaterfallUrl = testUtils.getOverrideWaterfallUrl(context, null);
        if (!TextUtils.isEmpty(overrideWaterfallUrl)) {
            Intrinsics.checkNotNull(overrideWaterfallUrl);
            return overrideWaterfallUrl;
        }
        String waterfallUrl = testUtils.getWaterfallUrl(context, "");
        Intrinsics.checkNotNull(waterfallUrl);
        return waterfallUrl;
    }

    @Override // com.kpadplayer.sdk.server.APIConfiguration
    @NotNull
    public ContentValues getWebViewParameters(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getWaterfallParameters(context);
    }
}
