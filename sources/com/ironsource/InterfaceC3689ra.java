package com.ironsource;

import android.annotation.SuppressLint;
import android.os.Build;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3689ra {

    /* JADX INFO: renamed from: com.ironsource.ra$a */
    public static final class a implements InterfaceC3689ra {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private WebView f38856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38857b;

        public a() {
            this(0, 1, null);
        }

        @SuppressLint({"NewApi"})
        private final void b(String str) {
            WebView webView = this.f38856a;
            if (webView != null) {
                webView.evaluateJavascript(str, null);
            }
        }

        private final void c(String str) {
            WebView webView = this.f38856a;
            if (webView != null) {
                webView.loadUrl("javascript:" + str);
            }
        }

        @Override // com.ironsource.InterfaceC3689ra
        public boolean a() {
            return this.f38856a != null;
        }

        public a(int i10) {
            this.f38857b = i10 >= 19;
        }

        @Override // com.ironsource.InterfaceC3689ra
        public void a(@NotNull String script) {
            Intrinsics.checkNotNullParameter(script, "script");
            try {
                if (this.f38857b) {
                    b(script);
                } else {
                    c(script);
                }
            } catch (Throwable th) {
                C3633o4.d().a(th);
                this.f38857b = false;
                c(script);
            }
        }

        public /* synthetic */ a(int i10, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? Build.VERSION.SDK_INT : i10);
        }

        @Override // com.ironsource.InterfaceC3689ra
        public void a(@NotNull WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            this.f38856a = webView;
        }
    }

    void a(@NotNull WebView webView);

    void a(@NotNull String str);

    boolean a();
}
