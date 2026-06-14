package com.google.android.gms.internal.ads;

import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzfqk extends WebViewClient {
    final /* synthetic */ zzfqm zza;

    zzfqk(zzfqm zzfqmVar) {
        Objects.requireNonNull(zzfqmVar);
        this.zza = zzfqmVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String string = renderProcessGoneDetail.toString();
        String strValueOf = String.valueOf(webView);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 36 + strValueOf.length());
        sb2.append("WebView renderer gone: ");
        sb2.append(string);
        sb2.append("for WebView: ");
        sb2.append(strValueOf);
        Log.w("NativeBridge", sb2.toString());
        zzfqm zzfqmVar = this.zza;
        if (zzfqmVar.zzd() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            zzfqmVar.zzc(null);
        }
        webView.destroy();
        return true;
    }
}
