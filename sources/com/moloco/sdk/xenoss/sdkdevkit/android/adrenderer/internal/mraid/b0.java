package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.l0;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f50253b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50254a;

    public static final class a extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f50255c = new a();

        public a() {
            super("close", null);
        }
    }

    public static final class b {

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final boolean f50256a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f50257b;

            public a(boolean z10, @NotNull String description) {
                Intrinsics.checkNotNullParameter(description, "description");
                this.f50256a = z10;
                this.f50257b = description;
            }

            @NotNull
            public final String a() {
                return this.f50257b;
            }

            public final boolean b() {
                return this.f50256a;
            }
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final e a() {
            return null;
        }

        public final d b(Map<String, String> map) {
            Object objM8231constructorimpl;
            String str = map.get("url");
            if (str == null) {
                return null;
            }
            try {
                Result.a aVar = Result.f77513a;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                objM8231constructorimpl = Result.m8231constructorimpl(new d(uri));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            return (d) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
        }

        public final f c(Map<String, String> map) {
            Boolean booleanStrictOrNull;
            String str = map.get("allowOrientationChange");
            if (str == null || (booleanStrictOrNull = kotlin.text.j.toBooleanStrictOrNull(str)) == null) {
                return null;
            }
            boolean zBooleanValue = booleanStrictOrNull.booleanValue();
            p pVarA = p.f50348a.a(map.get("forceOrientation"));
            if (pVarA == null) {
                return null;
            }
            return new f(zBooleanValue, pVarA);
        }

        public b() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final l0 a(@Nullable String str) {
            Object objM8231constructorimpl;
            try {
                Result.a aVar = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(Uri.parse(str));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            Object objA = null;
            if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
                objM8231constructorimpl = null;
            }
            Uri uri = (Uri) objM8231constructorimpl;
            if (uri == null) {
                return new l0.a(new a(false, "Invalid url: " + str));
            }
            if (!Intrinsics.areEqual(uri.getScheme(), CampaignEx.JSON_KEY_MRAID)) {
                return new l0.a(new a(false, "Non-mraid url scheme: " + str));
            }
            Map<String, String> mapA = a(uri);
            String host = uri.getHost();
            if (host != null) {
                switch (host.hashCode()) {
                    case -1289167206:
                        if (host.equals("expand")) {
                            objA = a(mapA);
                        }
                        break;
                    case -934437708:
                        if (host.equals("resize")) {
                            objA = a();
                        }
                        break;
                    case 3417674:
                        if (host.equals("open")) {
                            objA = b(mapA);
                        }
                        break;
                    case 94756344:
                        if (host.equals("close")) {
                            objA = a.f50255c;
                        }
                        break;
                    case 133423073:
                        if (host.equals(MRAIDPresenter.SET_ORIENTATION_PROPERTIES)) {
                            objA = c(mapA);
                        }
                        break;
                }
            }
            if (objA != null) {
                return new l0.b(objA);
            }
            return new l0.a(new a(true, "Unknown/unsupported mraid command " + uri.getHost()));
        }

        public final c a(Map<String, String> map) {
            Object objM8231constructorimpl;
            String str = map.get("url");
            Uri uri = null;
            if (str != null) {
                try {
                    Result.a aVar = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(Uri.parse(str));
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
                uri = (Uri) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
            }
            return new c(uri);
        }

        public final Map<String, String> a(Uri uri) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : uri.getQueryParameterNames()) {
                linkedHashMap.put(str, TextUtils.join(",", uri.getQueryParameters(str)));
            }
            return linkedHashMap;
        }
    }

    public static final class c extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f50258c;

        public c(@Nullable Uri uri) {
            super("expand", null);
            this.f50258c = uri;
        }

        @Nullable
        public final Uri b() {
            return this.f50258c;
        }
    }

    public static final class d extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f50259c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Uri uri) {
            super("open", null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f50259c = uri;
        }

        @NotNull
        public final Uri b() {
            return this.f50259c;
        }
    }

    public static final class e extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f50260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f50261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f50262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f50263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f50264g;

        public e(int i10, int i11, int i12, int i13, boolean z10) {
            super("resize", null);
            this.f50260c = i10;
            this.f50261d = i11;
            this.f50262e = i12;
            this.f50263f = i13;
            this.f50264g = z10;
        }

        public final boolean b() {
            return this.f50264g;
        }

        public final int c() {
            return this.f50261d;
        }

        public final int d() {
            return this.f50262e;
        }

        public final int e() {
            return this.f50263f;
        }

        public final int f() {
            return this.f50260c;
        }
    }

    public static final class f extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f50265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p f50266d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, @NotNull p forceOrientation) {
            super(MRAIDPresenter.SET_ORIENTATION_PROPERTIES, null);
            Intrinsics.checkNotNullParameter(forceOrientation, "forceOrientation");
            this.f50265c = z10;
            this.f50266d = forceOrientation;
        }

        public final boolean b() {
            return this.f50265c;
        }

        @NotNull
        public final p c() {
            return this.f50266d;
        }
    }

    public /* synthetic */ b0(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @NotNull
    public final String a() {
        return this.f50254a;
    }

    public b0(String str) {
        this.f50254a = str;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b a(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.b(q.a(fVar.c()), fVar.b());
    }
}
