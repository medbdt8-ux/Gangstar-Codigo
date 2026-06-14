package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public final class nm implements c9 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f66951f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f66952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private WebView f66953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Gson f66954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Object f66955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f66956e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("error")
        @NotNull
        private final String f66957a;

        @NotNull
        public final String a() {
            return this.f66957a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f66957a, ((b) obj).f66957a);
        }

        public int hashCode() {
            return this.f66957a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.f66957a + ")";
        }
    }

    static final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f66959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ jc.c<e0<String>> f66960c;

        public static final class a extends WebChromeClient {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ nm f66961a;

            a(nm nmVar) {
                this.f66961a = nmVar;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                if (consoleMessage.messageLevel().compareTo(ConsoleMessage.MessageLevel.ERROR) >= 0) {
                    Object obj = this.f66961a.f66955d;
                    nm nmVar = this.f66961a;
                    synchronized (obj) {
                        nmVar.f66956e = consoleMessage.message();
                        kotlin.m mVar = kotlin.m.f77947a;
                    }
                }
                return super.onConsoleMessage(consoleMessage);
            }
        }

        static final class b<T> implements ValueCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ nm f66962a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ jc.c<e0<String>> f66963b;

            /* JADX WARN: Multi-variable type inference failed */
            b(nm nmVar, jc.c<? super e0<String>> cVar) {
                this.f66962a = nmVar;
                this.f66963b = cVar;
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(String str) {
                nm nmVar = this.f66962a;
                Intrinsics.checkNotNull(str);
                String strB = nmVar.b(str);
                String strA = this.f66962a.f66956e;
                if (strA == null) {
                    strA = this.f66962a.a((Object) strB);
                }
                if (strA != null) {
                    jc.c<e0<String>> cVar = this.f66963b;
                    Result.a aVar = Result.f77513a;
                    cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(strA)));
                } else if (Intrinsics.areEqual(strB, "null")) {
                    jc.c<e0<String>> cVar2 = this.f66963b;
                    Result.a aVar2 = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Result is null")));
                } else {
                    jc.c<e0<String>> cVar3 = this.f66963b;
                    Result.a aVar3 = Result.f77513a;
                    cVar3.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(strB)));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, jc.c<? super e0<String>> cVar) {
            this.f66959b = str;
            this.f66960c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj = nm.this.f66955d;
            nm nmVar = nm.this;
            synchronized (obj) {
                nmVar.f66956e = null;
                kotlin.m mVar = kotlin.m.f77947a;
            }
            nm nmVar2 = nm.this;
            WebView webView = nmVar2.f66953b;
            if (webView == null) {
                webView = new WebView(nm.this.a());
                nm nmVar3 = nm.this;
                webView.getSettings().setJavaScriptEnabled(true);
                webView.setWebChromeClient(new a(nmVar3));
            }
            nmVar2.f66953b = webView;
            try {
                WebView webView2 = nm.this.f66953b;
                if (webView2 != null) {
                    webView2.evaluateJavascript(nm.this.a(this.f66959b), new b(nm.this, this.f66960c));
                }
            } catch (Exception e10) {
                jc.c<e0<String>> cVar = this.f66960c;
                Result.a aVar = Result.f77513a;
                cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Error during script evaluation: " + e10.getMessage())));
            }
        }
    }

    public nm(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f66952a = context;
        this.f66954c = new Gson();
        this.f66955d = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(nm this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WebView webView = this$0.f66953b;
        if (webView != null) {
            webView.destroy();
        }
        this$0.f66953b = null;
    }

    @Override // io.didomi.sdk.c9
    public void close() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.didomi.sdk.aq
            @Override // java.lang.Runnable
            public final void run() {
                nm.d(this.f65286a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(String str) {
        return kotlin.text.j.replace$default(kotlin.text.j.replace$default(kotlin.text.j.replace$default(kotlin.text.j.replace$default(kotlin.text.j.replace$default(new Regex("^\"(.+)\"$").replace(str, "$1"), "\\\"", "\"", false, 4, (Object) null), "\\n", "\n", false, 4, (Object) null), "\\r", "\r", false, 4, (Object) null), "\\t", "\t", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null);
    }

    @NotNull
    public final Context a() {
        return this.f66952a;
    }

    @Override // io.didomi.sdk.c9
    @Nullable
    public Object a(@NotNull String str, @NotNull jc.c<? super e0<String>> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        if (kotlin.text.j.isBlank(str)) {
            Result.a aVar = Result.f77513a;
            eVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Script is invalid for evaluation")));
        } else {
            new Handler(Looper.getMainLooper()).post(new c(str, eVar));
        }
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        return "var window = {};var error;var console = { log: function(message) {}, error: function(message) { error = message} };" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(Object obj) {
        String string = obj != null ? obj.toString() : null;
        if (string != null && !kotlin.text.j.isBlank(string)) {
            if (!kotlin.text.j.contains$default((CharSequence) string, (CharSequence) "\"error\":", false, 2, (Object) null)) {
                return null;
            }
            try {
                return ((b) this.f66954c.fromJson(string, b.class)).a();
            } catch (Exception unused) {
                return null;
            }
        }
        return "Result is `" + obj + "`";
    }
}
