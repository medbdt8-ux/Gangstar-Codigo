package com.audiomob.sdk.interfaces.utility;

import com.audiomob.sdk.data.requests.AudiomobAdRequest;
import com.audiomob.sdk.data.requests.AudiomobSessionRequest;
import com.audiomob.sdk.data.requests.ErrorRequestModel;
import com.audiomob.sdk.data.responses.AudioMobSession;
import com.audiomob.sdk.data.responses.AudiomobAds;
import com.audiomob.sdk.data.responses.ErrorReportSuccessResponse;
import com.audiomob.sdk.data.responses.PlayBackEventResponse;
import java.util.Map;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
public interface IAudiomobApi {
    @POST("")
    @Nullable
    Object getAd(@Url @NotNull String str, @Body @NotNull AudiomobAdRequest audiomobAdRequest, @Header("x-api-key") @NotNull String str2, @HeaderMap @NotNull Map<String, String> map, @NotNull c<? super Response<AudiomobAds>> cVar);

    @POST("v2/sessions")
    @Nullable
    Object getSession(@Body @NotNull AudiomobSessionRequest audiomobSessionRequest, @Header("x-api-key") @NotNull String str, @NotNull c<? super Response<AudioMobSession>> cVar);

    @POST("")
    @Nullable
    Object sendErrorEvent(@Url @NotNull String str, @Body @NotNull ErrorRequestModel errorRequestModel, @Header("x-api-key") @NotNull String str2, @NotNull c<? super Response<ErrorReportSuccessResponse>> cVar);

    @GET("")
    @Nullable
    Object sendPlaybackIntervalEvents(@Url @NotNull String str, @NotNull c<? super Response<PlayBackEventResponse>> cVar);
}
