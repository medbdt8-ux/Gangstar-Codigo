package com.ironsource;

import android.util.Log;
import com.ironsource.InterfaceC3546j4;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.Result;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3580l4 implements InterfaceC3737u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3530i4 f37578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final oc.l f37579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3822z7 f37580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f37581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f37582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private C3823z8 f37583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f37584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Zc f37585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private String f37586i;

    /* JADX INFO: renamed from: com.ironsource.l4$a */
    /* synthetic */ class a extends FunctionReferenceImpl implements oc.l {
        a(Object obj) {
            super(1, obj, C3580l4.class, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(@NotNull Object obj) {
            ((C3580l4) this.receiver).b(obj);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Result) obj).m8239unboximpl());
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l4$b */
    /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
        b(Object obj) {
            super(1, obj, C3580l4.class, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(@NotNull Object obj) throws JSONException {
            ((C3580l4) this.receiver).a(obj);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            a(((Result) obj).m8239unboximpl());
            return kotlin.m.f77947a;
        }
    }

    public C3580l4(@NotNull C3530i4 config, @NotNull oc.l onFinish, @NotNull InterfaceC3822z7 downloadManager, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f37578a = config;
        this.f37579b = onFinish;
        this.f37580c = downloadManager;
        this.f37581d = currentTimeProvider;
        this.f37582e = C3580l4.class.getSimpleName();
        this.f37583f = new C3823z8(config.d(), "mobileController_0.html");
        this.f37584g = currentTimeProvider.a();
        this.f37585h = new Zc(config.a());
        this.f37586i = "";
    }

    @Override // com.ironsource.InterfaceC3737u7
    @NotNull
    public C3823z8 c() {
        return this.f37583f;
    }

    @NotNull
    public final oc.l d() {
        return this.f37579b;
    }

    @NotNull
    public final InterfaceC3667q4 a() {
        return this.f37581d;
    }

    @Override // com.ironsource.InterfaceC3737u7
    public void b() {
        this.f37584g = this.f37581d.a();
        new C3423c(new C3440d(this.f37585h), this.f37578a.d() + "/temp", this.f37580c, new b(this)).m();
    }

    @Override // com.ironsource.InterfaceC3737u7
    public boolean a(@NotNull C3823z8 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        return new Regex("mobileController(_\\d+)?\\.html").matches(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Object obj) throws JSONException {
        if (Result.m8236isFailureimpl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null && !Intrinsics.areEqual(jSONObject.optString("htmlBuildNumber"), "")) {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            Intrinsics.checkNotNullExpressionValue(string, "abTestMapAsJson.getString(\"htmlBuildNumber\")");
            this.f37586i = string;
            C3563k4 c3563k4A = a(string);
            if (c3563k4A.j()) {
                C3823z8 c3823z8K = c3563k4A.k();
                this.f37583f = c3823z8K;
                this.f37579b.invoke(c3823z8K);
                return;
            }
            c3563k4A.m();
            return;
        }
        a("0").m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Object obj) {
        if (Result.m8237isSuccessimpl(obj)) {
            C3823z8 c3823z8 = (C3823z8) (Result.m8236isFailureimpl(obj) ? null : obj);
            if (!Intrinsics.areEqual(c3823z8 != null ? c3823z8.getAbsolutePath() : null, this.f37583f.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.f37583f);
                    Intrinsics.checkNotNull(c3823z8);
                    kotlin.io.b.copyTo$default(c3823z8, this.f37583f, true, 0, 4, null);
                } catch (Exception e10) {
                    C3633o4.d().a(e10);
                    Log.e(this.f37582e, "Unable to copy downloaded mobileController.html to cache folder: " + e10.getMessage());
                }
                Intrinsics.checkNotNull(c3823z8);
                this.f37583f = c3823z8;
            }
            new InterfaceC3546j4.b(this.f37578a.b(), this.f37584g, this.f37581d).a();
        } else {
            new InterfaceC3546j4.a(this.f37578a.b()).a();
        }
        oc.l lVar = this.f37579b;
        if (Result.m8236isFailureimpl(obj)) {
            obj = null;
        }
        lVar.invoke(obj);
    }

    private final C3563k4 a(String str) {
        return new C3563k4(new cg(this.f37585h, str), this.f37578a.d() + "/mobileController_" + str + ".html", this.f37580c, new a(this));
    }
}
