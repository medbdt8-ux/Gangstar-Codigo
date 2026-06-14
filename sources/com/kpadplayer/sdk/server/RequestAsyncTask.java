package com.kpadplayer.sdk.server;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import com.kpadplayer.general.structure.ContentData;
import com.kpadplayer.general.utils.KPAsyncTask;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.general.utils.PropertiesObj;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.kpadplayer.sdk.server.HttpClient;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class RequestAsyncTask extends KPAsyncTask<ResultData<?>> {

    @NotNull
    private final String TAG;

    @NotNull
    private final ContentValues mContentValues;

    @Nullable
    private final Context mContext;

    @Nullable
    private final APIResultCallback<?> mResultCallback;

    @NotNull
    private final String mServerUrl;
    private int numOfReconnectionsOnFail;
    private boolean readGDPRHeaders;

    @NotNull
    private final HttpClient.RequestType restRequestType;

    @Nullable
    private final APIRequestType sdkRequestType;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[APIRequestType.values().length];
            iArr[APIRequestType.LOAD_WATERFALL.ordinal()] = 1;
            iArr[APIRequestType.INIT_SDK.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RequestAsyncTask(@Nullable Context context, @NotNull String mServerUrl, @NotNull HttpClient.RequestType restRequestType, @Nullable APIRequestType aPIRequestType, @NotNull ContentValues mContentValues, int i10, @Nullable APIResultCallback<?> aPIResultCallback, boolean z10) {
        Intrinsics.checkNotNullParameter(mServerUrl, "mServerUrl");
        Intrinsics.checkNotNullParameter(restRequestType, "restRequestType");
        Intrinsics.checkNotNullParameter(mContentValues, "mContentValues");
        this.mContext = context;
        this.mServerUrl = mServerUrl;
        this.restRequestType = restRequestType;
        this.sdkRequestType = aPIRequestType;
        this.mContentValues = mContentValues;
        this.numOfReconnectionsOnFail = i10;
        this.mResultCallback = aPIResultCallback;
        this.readGDPRHeaders = z10;
        this.TAG = "RequestAsyncTask";
    }

    private final ResultData<?> parseWebServiceResponse(Context context, APIRequestType aPIRequestType, ResponseData responseData) {
        if (aPIRequestType != null && context != null) {
            int responseCode = responseData.getResponseCode();
            Integer forceGdprApplies = responseData.getForceGdprApplies();
            if (forceGdprApplies != null && 200 <= responseCode && responseCode < 300) {
                ConsentUtil.setForceGdprApplies(context, forceGdprApplies.intValue());
            }
            String data = responseData.getData();
            int i10 = WhenMappings.$EnumSwitchMapping$0[aPIRequestType.ordinal()];
            if (i10 == 1) {
                ContentData contentData = new ContentData();
                if (responseCode != 204 && 200 <= responseCode && responseCode < 300) {
                    contentData.decodeResponse(data);
                }
                ResultData<?> resultData = new ResultData<>();
                resultData.setResponseCode(responseCode);
                resultData.setData(contentData);
                return resultData;
            }
            if (i10 == 2) {
                try {
                    ResponseStatus responseStatus = new ResponseStatus(data);
                    ResultData<?> resultData2 = new ResultData<>();
                    resultData2.setResponseCode(responseCode);
                    resultData2.setResponseStatus(responseStatus);
                    if (!responseStatus.getIsSuccessful()) {
                        return resultData2;
                    }
                    resultData2.setData(new PropertiesObj(new JSONObject(data).optJSONObject("data")));
                    return resultData2;
                } catch (Exception e10) {
                    KPLogger.e(this.TAG, "Error when trying to parse validate SDK: " + e10.getMessage());
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.kpadplayer.general.utils.KPAsyncTask
    @Nullable
    public ResultData<?> doInBackground() {
        ResponseData responseDataMakeGetConnection;
        Context context;
        if (isCancelled()) {
            responseDataMakeGetConnection = null;
        } else {
            int i10 = 0;
            responseDataMakeGetConnection = null;
            while (i10 <= this.numOfReconnectionsOnFail) {
                Context context2 = this.mContext;
                if (context2 == null || !(context2 instanceof Activity) || (!((Activity) context2).isDestroyed() && !((Activity) this.mContext).isFinishing())) {
                    i10++;
                    if (isCancelled()) {
                        break;
                    }
                    try {
                        HttpClient companion = HttpClient.Companion.getInstance();
                        HttpClient.RequestType requestType = this.restRequestType;
                        if (requestType == HttpClient.RequestType.POST) {
                            responseDataMakeGetConnection = companion.makePostConnection(this.mServerUrl, this.mContentValues);
                        } else if (requestType == HttpClient.RequestType.GET) {
                            responseDataMakeGetConnection = companion.makeGetConnection(this.mServerUrl, this.mContentValues, this.readGDPRHeaders);
                        }
                    } catch (Exception e10) {
                        if (this.sdkRequestType != null) {
                            KPLogger.e(" \n                                IO Exception On [" + this.sdkRequestType.name() + "] request! \n                                " + e10.getMessage());
                        }
                    }
                    if (isCancelled() || responseDataMakeGetConnection != null) {
                        break;
                    }
                    try {
                        if (isCancelled()) {
                            break;
                        }
                        Thread.sleep(i10 * 600);
                    } catch (Exception unused) {
                    }
                } else {
                    return null;
                }
            }
        }
        if (isCancelled() || responseDataMakeGetConnection == null || isCancelled() || (context = this.mContext) == null) {
            return null;
        }
        try {
            return parseWebServiceResponse(context, this.sdkRequestType, responseDataMakeGetConnection);
        } catch (Exception e11) {
            KPLogger.e(this.TAG, "Error when trying to parse service response: " + e11.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kpadplayer.general.utils.KPAsyncTask
    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void lambda$execute$0(@Nullable ResultData<?> resultData) {
        Context context = this.mContext;
        if ((context != null && (context instanceof Activity) && (((Activity) context).isDestroyed() || ((Activity) this.mContext).isFinishing())) || isCancelled()) {
            return;
        }
        if (resultData == null || resultData.getResponseCode() < 200 || resultData.getResponseCode() >= 300) {
            if (this.mResultCallback != null) {
                this.mResultCallback.onFailed(resultData != null ? resultData.getResponseCode() : 0);
            }
        } else {
            APIResultCallback<?> aPIResultCallback = this.mResultCallback;
            if (aPIResultCallback != null) {
                aPIResultCallback.onServerResult(resultData);
            }
        }
    }
}
