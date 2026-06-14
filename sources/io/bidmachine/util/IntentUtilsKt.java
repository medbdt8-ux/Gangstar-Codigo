package io.bidmachine.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import io.bidmachine.util.network.NetworkUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class IntentUtilsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Context applicationContext, String str, f fVar) {
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        openUrlWithPostback(applicationContext, NetworkUtils.findEndpoint$default(str, 0, 2, null), fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f fVar, boolean z10) {
        if (fVar != null) {
            fVar.execute(Boolean.valueOf(z10));
        }
    }

    @NotNull
    public static final Set<String> extractBmCustomParams(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uri = UrlUtilsKt.parseUri(urlString);
        if (uri == null) {
            return s0.emptySet();
        }
        String queryParameter = uri.getQueryParameter("bmcp");
        if (queryParameter == null) {
            queryParameter = "";
        }
        List listSplit$default = kotlin.text.j.split$default((CharSequence) queryParameter, new String[]{"_"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!kotlin.text.j.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return b0.toSet(arrayList);
    }

    public static final boolean findAndSetIntentComponent(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ComponentName componentNameFindComponentName = findComponentName(context, intent);
        if (componentNameFindComponentName == null) {
            return false;
        }
        intent.setComponent(componentNameFindComponentName);
        return true;
    }

    @Nullable
    public static final ComponentName findComponentName(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        List<ResolveInfo> listFindResolveInfoList = findResolveInfoList(context, intent);
        if (listFindResolveInfoList.isEmpty()) {
            return null;
        }
        ComponentName componentNameFindStoreComponentName = IntentUtils.findStoreComponentName(listFindResolveInfoList);
        return componentNameFindStoreComponentName == null ? new ComponentName(listFindResolveInfoList.get(0).activityInfo.packageName, listFindResolveInfoList.get(0).activityInfo.name) : componentNameFindStoreComponentName;
    }

    public static final boolean findEndpointAndOpenUrl(@NotNull Context context, @Nullable String str, @Nullable final f fVar) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null || str.length() == 0) {
            if (fVar != null) {
                fVar.execute(Boolean.FALSE);
            }
            return false;
        }
        final Context applicationContext = context.getApplicationContext();
        final String validUrl = Utils.getValidUrl(str);
        if (validUrl == null || validUrl.length() == 0) {
            if (fVar != null) {
                fVar.execute(Boolean.FALSE);
            }
            return false;
        }
        Set<String> setExtractBmCustomParams = extractBmCustomParams(validUrl);
        if (setExtractBmCustomParams.contains("lraw")) {
            if (setExtractBmCustomParams.contains("rcp")) {
                str = removeBmCustomParams(str);
            }
            return openRawUrl(context, str, fVar);
        }
        if (Utils.isHttpUrl(validUrl)) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: io.bidmachine.util.h
                @Override // java.lang.Runnable
                public final void run() {
                    IntentUtilsKt.c(applicationContext, validUrl, fVar);
                }
            });
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return openUrlWithPostback(applicationContext, validUrl, fVar);
    }

    @NotNull
    public static final List<ResolveInfo> findResolveInfoList(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, 0)");
        return listQueryIntentActivities;
    }

    public static final boolean openRawUrl(@NotNull Context context, @NotNull String urlString, @Nullable f fVar) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uri = UrlUtilsKt.parseUri(urlString);
        if (uri == null) {
            if (fVar != null) {
                fVar.execute(Boolean.FALSE);
            }
            return false;
        }
        try {
            Result.a aVar = Result.f77513a;
            kotlin.m mVar = null;
            context.startActivity(toIntent$default(uri, false, 1, null));
            if (fVar != null) {
                fVar.execute(Boolean.TRUE);
                mVar = kotlin.m.f77947a;
            }
            objM8231constructorimpl = Result.m8231constructorimpl(mVar);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8234exceptionOrNullimpl(objM8231constructorimpl) != null && fVar != null) {
            fVar.execute(Boolean.FALSE);
        }
        return Result.m8237isSuccessimpl(objM8231constructorimpl);
    }

    public static final boolean openUrl(@NotNull Context context, @Nullable String str) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Intent intentUrlToIntent = IntentUtils.urlToIntent(str);
            if (!IntentUtils.findAndSetIntentComponent(context, intentUrlToIntent)) {
                String decodedUrl = URLDecoder.decode(str, kotlin.text.c.f78271b.name());
                Intrinsics.checkNotNullExpressionValue(decodedUrl, "decodedUrl");
                intentUrlToIntent = IntentUtils.urlToIntent(decodedUrl);
                IntentUtils.findAndSetIntentComponent(context, intentUrlToIntent);
            }
            context.startActivity(intentUrlToIntent);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public static final boolean openUrlWithPostback(@NotNull Context context, @Nullable String str, @Nullable final f fVar) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        final boolean zOpenUrl = openUrl(context, str);
        UiUtils.onUiThread(new Runnable() { // from class: io.bidmachine.util.i
            @Override // java.lang.Runnable
            public final void run() {
                IntentUtilsKt.d(fVar, zOpenUrl);
            }
        });
        return zOpenUrl;
    }

    @NotNull
    public static final String removeBmCustomParams(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uri = UrlUtilsKt.parseUri(urlString);
        if (uri == null) {
            return urlString;
        }
        String string = UrlUtilsKt.removeQueryParameters(uri, "bmcp").toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.removeQueryParameter…CUSTOM_PARAMS).toString()");
        return string;
    }

    @NotNull
    public static final Intent toIntent(@NotNull Uri uri, boolean z10) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (z10) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    public static /* synthetic */ Intent toIntent$default(Uri uri, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return toIntent(uri, z10);
    }
}
