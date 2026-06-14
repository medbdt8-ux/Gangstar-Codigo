package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.URLUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 implements c1, w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.network.f f32227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f32228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f32229c;

    public /* synthetic */ b1(Context context, com.hyprmx.android.sdk.network.f fVar) {
        this(context, new h(), fVar, new y0(context));
    }

    public static String a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strGuessFileName = URLUtil.guessFileName(url, null, null);
        Intrinsics.checkNotNullExpressionValue(strGuessFileName, "guessFileName(url, null, null)");
        try {
            return kotlin.text.j.substringBeforeLast$default(strGuessFileName, '.', (String) null, 2, (Object) null) + '-' + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + '.' + kotlin.text.j.substringAfterLast$default(strGuessFileName, '.', (String) null, 2, (Object) null);
        } catch (Exception unused) {
            return strGuessFileName;
        }
    }

    public b1(Context context, c1 toastHandlerHandler, com.hyprmx.android.sdk.network.f networkController, w0 saveImage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastHandlerHandler, "toastHandlerHandler");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(saveImage, "saveImage");
        this.f32227a = networkController;
        this.f32228b = saveImage;
        this.f32229c = toastHandlerHandler;
    }

    @Override // com.hyprmx.android.sdk.utility.w0
    public final Object a(Bitmap bitmap, String str, jc.c cVar) {
        return this.f32228b.a(bitmap, str, cVar);
    }

    @Override // com.hyprmx.android.sdk.utility.c1
    public final Object a(Context context, String str, jc.c cVar) {
        return this.f32229c.a(context, str, cVar);
    }
}
