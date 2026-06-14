package com.kpadplayer.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.kpadplayer.general.utils.ConstantDef;
import com.kpadplayer.sdk.SDKContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TestUtils {

    @NotNull
    private static final String API_URL_KEY = "API_URL_KEY";

    @NotNull
    public static final TestUtils INSTANCE = new TestUtils();

    @NotNull
    private static final String MULTI_ENV_PREFS = "MULTI_ENV_SHARED_PREFS_NAME";

    @NotNull
    private static final String OFFER_IDS_PLACEHOLDER = "{offer_id_placeholder}";

    @NotNull
    private static final String OVERRIDE_WATERFALL_URL_KEY = "OVERRIDE_WATERFALL_URL_KEY";

    @NotNull
    private static final String RTB_TEST_MODE_KEY = "RTB_TEST_MODE_KEY";

    @NotNull
    private static final String SDK_TYPE_KEY = "SDK_TYPE_KEY";

    @NotNull
    private static final String TEST_WATERFALL_URL_KEY = "TEST_WATERFALL_URL_KEY";

    @NotNull
    private static final String WATERFALL_URL_KEY = "WATERFALL_URL_KEY";

    public static final class EnvironmentUrls {

        @NotNull
        private String apiUrl;

        @NotNull
        private String testWaterfallUrl;

        @NotNull
        private String waterfallUrl;

        public EnvironmentUrls(@NotNull String apiUrl, @NotNull String waterfallUrl, @NotNull String testWaterfallUrl) {
            Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
            Intrinsics.checkNotNullParameter(waterfallUrl, "waterfallUrl");
            Intrinsics.checkNotNullParameter(testWaterfallUrl, "testWaterfallUrl");
            this.apiUrl = apiUrl;
            this.waterfallUrl = waterfallUrl;
            this.testWaterfallUrl = testWaterfallUrl;
        }

        @NotNull
        public final String getApiUrl() {
            return this.apiUrl;
        }

        @NotNull
        public final String getTestWaterfallUrl() {
            return this.testWaterfallUrl;
        }

        @NotNull
        public final String getWaterfallUrl() {
            return this.waterfallUrl;
        }

        public final void setApiUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.apiUrl = str;
        }

        public final void setTestWaterfallUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.testWaterfallUrl = str;
        }

        public final void setWaterfallUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.waterfallUrl = str;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'production' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Environments {
        private static final /* synthetic */ Environments[] $VALUES;

        @NotNull
        public static final Companion Companion;
        public static final Environments dev;
        public static final Environments ext_qa;
        public static final Environments production;

        /* JADX INFO: renamed from: qa, reason: collision with root package name */
        public static final Environments f40074qa;

        @NotNull
        private EnvironmentUrls kidozUrls;

        @NotNull
        private String label;

        @NotNull
        private EnvironmentUrls pradoUrls;

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            @NotNull
            public final Environments fromString(@Nullable String str) {
                try {
                    Intrinsics.checkNotNull(str);
                    return Environments.valueOf(str);
                } catch (Exception unused) {
                    return Environments.production;
                }
            }

            @NotNull
            public final ArrayList<String> getEnvLabels() {
                ArrayList<String> arrayList = new ArrayList<>();
                for (Environments environments : Environments.values()) {
                    arrayList.add(environments.getLabel());
                }
                return arrayList;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Environments[] $values() {
            return new Environments[]{production, f40074qa, ext_qa, dev};
        }

        static {
            SDKContext.SDKType sDKType = SDKContext.SDKType.kidoz;
            EnvironmentUrls environmentUrls = new EnvironmentUrls(sDKType.getEnvUrl(), sDKType.getWaterfallUrl(), "https://v.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&");
            SDKContext.SDKType sDKType2 = SDKContext.SDKType.prado;
            production = new Environments("production", 0, "Prod", environmentUrls, new EnvironmentUrls(sDKType2.getEnvUrl(), sDKType2.getWaterfallUrl(), "https://v.prado.co/api/test-waterfall?offer_id={offer_id_placeholder}&"));
            f40074qa = new Environments("qa", 1, "QA", new EnvironmentUrls("https://sdk-api-test.kidoz.net", "https://vast-test.kidoz.net/api/waterfall", "https://prebid-adapter-test.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"), new EnvironmentUrls("https://sdk-api-test.kidoz.net", "https://vast-test.prado.co/api/waterfall", "https://prebid-adapter-test.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"));
            ext_qa = new Environments("ext_qa", 2, "Ext. QA", new EnvironmentUrls("https://sdk-api-utest.kidoz.net", "https://vast-utest.kidoz.net/api/waterfall", "https://prebid-adapter-utest.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"), new EnvironmentUrls("https://sdk-api-utest.kidoz.net", "https://vast-utest.kidoz.net/api/waterfall", "https://prebid-adapter-utest.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"));
            dev = new Environments("dev", 3, "Dev", new EnvironmentUrls("https://sdk-api.devenv.kidoz.net", "https://devenv.kidoz.net/api/waterfall", "https://prebid-adapter.devenv.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"), new EnvironmentUrls("https://sdk-api.devenv.kidoz.net", "https://devenv.kidoz.net/api/waterfall", "https://prebid-adapter.devenv.kidoz.net/api/test-waterfall?offer_id={offer_id_placeholder}&"));
            $VALUES = $values();
            Companion = new Companion(null);
        }

        private Environments(String str, int i10, String str2, EnvironmentUrls environmentUrls, EnvironmentUrls environmentUrls2) {
            this.label = str2;
            this.kidozUrls = environmentUrls;
            this.pradoUrls = environmentUrls2;
        }

        public static Environments valueOf(String str) {
            return (Environments) Enum.valueOf(Environments.class, str);
        }

        public static Environments[] values() {
            return (Environments[]) $VALUES.clone();
        }

        @NotNull
        public final EnvironmentUrls getKidozUrls() {
            return this.kidozUrls;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final EnvironmentUrls getPradoUrls() {
            return this.pradoUrls;
        }

        public final void setKidozUrls(@NotNull EnvironmentUrls environmentUrls) {
            Intrinsics.checkNotNullParameter(environmentUrls, "<set-?>");
            this.kidozUrls = environmentUrls;
        }

        public final void setLabel(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.label = str;
        }

        public final void setPradoUrls(@NotNull EnvironmentUrls environmentUrls) {
            Intrinsics.checkNotNullParameter(environmentUrls, "<set-?>");
            this.pradoUrls = environmentUrls;
        }
    }

    private TestUtils() {
    }

    @NotNull
    public static final String getBundleVersion(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            return "" + activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    private final SharedPreferences getSharedPreference(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MULTI_ENV_PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…FS, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    private final String getTestWaterfallUrl(Context context, String str) {
        return getSharedPreference(context).getString(TEST_WATERFALL_URL_KEY, str);
    }

    public static final boolean isMultiEnv() {
        return ConstantDef.isMultiEnv();
    }

    public static /* synthetic */ void isMultiEnv$annotations() {
    }

    public static final boolean isTestApp() {
        return isMultiEnv() || ConstantDef.isTestApp();
    }

    public static /* synthetic */ void isTestApp$annotations() {
    }

    public static final void setCampaignIds(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(str)) {
            INSTANCE.setOverrideWaterfallUrl(context, null);
            return;
        }
        TestUtils testUtils = INSTANCE;
        String testWaterfallUrl = testUtils.getTestWaterfallUrl(context, Environments.production.getKidozUrls().getTestWaterfallUrl());
        Intrinsics.checkNotNull(testWaterfallUrl);
        Intrinsics.checkNotNull(str);
        testUtils.setOverrideWaterfallUrl(context, j.replace$default(testWaterfallUrl, OFFER_IDS_PLACEHOLDER, str, false, 4, (Object) null));
    }

    public static final void setEnvironment(@NotNull Context context, @NotNull String sdkType, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        INSTANCE.setEnvironment(context, SDKContext.SDKType.Companion.fromString(sdkType), Environments.Companion.fromString(str));
    }

    private final void setWaterfallUrl(Context context, String str) {
        getSharedPreference(context).edit().putString(WATERFALL_URL_KEY, str).commit();
    }

    @NotNull
    public final SDKContext.SDKType getCurrentSDKType(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SDKContext.SDKType.Companion companion = SDKContext.SDKType.Companion;
        String string = getSharedPreference(context).getString(SDK_TYPE_KEY, SDKContext.SDKType.kidoz.name());
        Intrinsics.checkNotNull(string);
        return companion.fromString(string);
    }

    @Nullable
    public final String getEnvApiUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSharedPreference(context).getString(API_URL_KEY, str);
    }

    @NotNull
    public final String getEnvUrlBySdkType(@NotNull SDKContext.SDKType sdkType, @NotNull Environments environment) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(environment, "environment");
        return sdkType == SDKContext.SDKType.kidoz ? environment.getKidozUrls().getApiUrl() : environment.getPradoUrls().getApiUrl();
    }

    @Nullable
    public final String getOverrideWaterfallUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSharedPreference(context).getString(OVERRIDE_WATERFALL_URL_KEY, str);
    }

    @Nullable
    public final String getWaterfallUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSharedPreference(context).getString(WATERFALL_URL_KEY, str);
    }

    public final boolean isRTBTestMode(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getSharedPreference(context).getBoolean(RTB_TEST_MODE_KEY, false);
    }

    public final void setCurrentSDKType(@NotNull Context context, @NotNull SDKContext.SDKType sdkType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        getSharedPreference(context).edit().putString(SDK_TYPE_KEY, sdkType.name()).commit();
    }

    public final void setEnvApiUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        getSharedPreference(context).edit().putString(API_URL_KEY, str).commit();
    }

    public final void setOverrideWaterfallUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        getSharedPreference(context).edit().putString(OVERRIDE_WATERFALL_URL_KEY, str).commit();
    }

    public final void setRTBTestMode(@NotNull Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        getSharedPreference(context).edit().putBoolean(RTB_TEST_MODE_KEY, z10).commit();
    }

    public final void setTestWaterfallUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        getSharedPreference(context).edit().putString(TEST_WATERFALL_URL_KEY, str).commit();
    }

    public final void setEnvironment(@NotNull Context context, @NotNull SDKContext.SDKType sdkType, @NotNull Environments environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(environment, "environment");
        setCurrentSDKType(context, sdkType);
        EnvironmentUrls kidozUrls = sdkType == SDKContext.SDKType.kidoz ? environment.getKidozUrls() : environment.getPradoUrls();
        setEnvApiUrl(context, kidozUrls.getApiUrl());
        setWaterfallUrl(context, kidozUrls.getWaterfallUrl());
        setTestWaterfallUrl(context, kidozUrls.getTestWaterfallUrl());
    }
}
