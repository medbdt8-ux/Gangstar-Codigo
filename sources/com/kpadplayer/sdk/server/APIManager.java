package com.kpadplayer.sdk.server;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.mediationsdk.d;
import com.kpadplayer.general.assets_handling.StyleParser;
import com.kpadplayer.general.structure.ContentData;
import com.kpadplayer.general.utils.EncoderUtils;
import com.kpadplayer.general.utils.KPAsyncTask;
import com.kpadplayer.general.utils.PropertiesObj;
import com.kpadplayer.general.utils.Utils;
import com.kpadplayer.sdk.extensions.ContentValuesExtensionsKt;
import com.kpadplayer.sdk.server.HttpClient;
import com.kpadplayer.sdk.utils.TestUtils;
import com.mbridge.msdk.foundation.download.Command;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.c;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class APIManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String GDPR_APPLIES_HEADER_KEY = "kdz-force-gdpr";

    @NotNull
    private final String METHOD_NAME_KEY;
    private final String TAG;

    @NotNull
    private final APIConfiguration apiConfiguration;

    @NotNull
    private final Context context;

    @NotNull
    private final String publisherId;

    @NotNull
    private final String token;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public final class WaterfallParamsTask extends KPAsyncTask<ContentValues> {

        @Nullable
        private final APIResultCallback<?> resultCallback;

        @Nullable
        private final String rewarded;

        @Nullable
        private final String styleId;

        @Nullable
        private final String widgetType;

        public WaterfallParamsTask(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable APIResultCallback<?> aPIResultCallback) {
            this.styleId = str;
            this.widgetType = str2;
            this.rewarded = str3;
            this.resultCallback = aPIResultCallback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.kpadplayer.general.utils.KPAsyncTask
        @NotNull
        public ContentValues doInBackground() {
            ContentValues waterfallParameters = APIManager.this.apiConfiguration.getWaterfallParameters(APIManager.this.context);
            waterfallParameters.put(APIManager.this.METHOD_NAME_KEY, d.f37856h);
            waterfallParameters.put(StyleParser.STYLE_ID, this.styleId);
            waterfallParameters.put("widget_type", this.widgetType);
            waterfallParameters.put("is_rewarded", this.rewarded);
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            waterfallParameters.put("ts", Long.valueOf(jCurrentTimeMillis));
            APIManager aPIManager = APIManager.this;
            waterfallParameters.put("hash", aPIManager.generateRequestHash(waterfallParameters, jCurrentTimeMillis, aPIManager.getToken()));
            waterfallParameters.put(Command.HTTP_HEADER_USER_AGENT, Utils.getDefaultUserAgent());
            return waterfallParameters;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.kpadplayer.general.utils.KPAsyncTask
        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void lambda$execute$0(@NotNull ContentValues contentValues) {
            Intrinsics.checkNotNullParameter(contentValues, "contentValues");
            APIManager aPIManager = APIManager.this;
            aPIManager.startServerConnection(aPIManager.context, APIManager.this.apiConfiguration.getWaterfallUrl(APIManager.this.context), HttpClient.RequestType.GET, APIRequestType.LOAD_WATERFALL, contentValues, 1, this.resultCallback, true);
        }
    }

    public APIManager(@NotNull Context context, @NotNull APIConfiguration apiConfiguration, @NotNull String publisherId, @NotNull String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiConfiguration, "apiConfiguration");
        Intrinsics.checkNotNullParameter(publisherId, "publisherId");
        Intrinsics.checkNotNullParameter(token, "token");
        this.context = context;
        this.apiConfiguration = apiConfiguration;
        this.publisherId = publisherId;
        this.token = token;
        this.TAG = APIManager.class.getSimpleName();
        this.METHOD_NAME_KEY = "method_name";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateRequestHash(ContentValues contentValues, long j10, String str) {
        Set<String> setKeySet = contentValues.keySet();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(setKeySet);
        b0.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(contentValues.getAsString((String) arrayList.get(i10)));
        }
        sb2.append(j10);
        sb2.append(str);
        String strSHA1 = EncoderUtils.SHA1(sb2.toString());
        Intrinsics.checkNotNullExpressionValue(strSHA1, "SHA1(stringBuilder.toString())");
        return strSHA1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startServerConnection(Context context, String str, HttpClient.RequestType requestType, APIRequestType aPIRequestType, ContentValues contentValues, int i10, APIResultCallback<?> aPIResultCallback, boolean z10) {
        if (!TestUtils.isMultiEnv() && j.startsWith$default(str, "http://", false, 2, (Object) null)) {
            return;
        }
        new RequestAsyncTask(context, str, requestType, aPIRequestType, contentValues, i10, aPIResultCallback, z10).execute();
    }

    @NotNull
    public final String getPublisherId() {
        return this.publisherId;
    }

    @NotNull
    public final String getSignalData(@NotNull String widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        ContentValues signalData = this.apiConfiguration.getSignalData(this.context);
        signalData.put("widget_type", widgetType);
        byte[] bytes = ContentValuesExtensionsKt.toJsonString(signalData, false).getBytes(c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(json.toBy…s.UTF_8), Base64.NO_WRAP)");
        return strEncodeToString;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getWebViewParameters(@NotNull String widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        ContentValues webViewParameters = this.apiConfiguration.getWebViewParameters(this.context);
        HashMap map = new HashMap();
        for (String key : webViewParameters.keySet()) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            map.put(key, webViewParameters.get(key));
        }
        map.put("cb", Utils.getCacheBuster());
        map.put("widget_type", widgetType);
        if (TestUtils.isTestApp()) {
            String overrideWaterfallUrl = TestUtils.INSTANCE.getOverrideWaterfallUrl(this.context, null);
            if (!TextUtils.isEmpty(overrideWaterfallUrl)) {
                Intrinsics.checkNotNull(overrideWaterfallUrl);
                map.put("waterfall_url", overrideWaterfallUrl);
            }
        }
        String string = new JSONObject(map).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(map as Map<*, *>?).toString()");
        return string;
    }

    public final void initSDK(@NotNull APIResultCallback<PropertiesObj> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        ContentValues basicParameters = this.apiConfiguration.getBasicParameters(this.context);
        basicParameters.put(this.METHOD_NAME_KEY, "initSDK");
        Context context = this.context;
        startServerConnection(context, this.apiConfiguration.getInitSDKUrl(context), HttpClient.RequestType.GET, APIRequestType.INIT_SDK, basicParameters, 1, resultCallback, true);
    }

    public final void loadWaterfall(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable APIResultCallback<ContentData> aPIResultCallback) {
        new WaterfallParamsTask(str, str2, str3, aPIResultCallback).execute();
    }
}
