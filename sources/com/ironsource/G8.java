package com.ironsource;

import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ironsource.C3411b4;
import com.ironsource.C8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class G8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private C8 f34968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private View f34969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private View f34970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private View f34971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private View f34972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private View f34973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private View f34974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private View f34975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private a f34976i;

    public interface a {
        void a(@NotNull b bVar);

        void a(@NotNull gg ggVar);
    }

    public enum b {
        Title("title"),
        Advertiser(C3411b4.i.F0),
        Body("body"),
        Cta("cta"),
        Icon("icon"),
        Container(TtmlNode.RUBY_CONTAINER),
        PrivacyIcon(C3411b4.i.J0);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f34985a;

        b(String str) {
            this.f34985a = str;
        }

        @NotNull
        public final String b() {
            return this.f34985a;
        }
    }

    public static final class c implements C8.a {
        c() {
        }

        @Override // com.ironsource.C8.a
        public void a(@NotNull gg viewVisibilityParams) {
            Intrinsics.checkNotNullParameter(viewVisibilityParams, "viewVisibilityParams");
            a aVarN = G8.this.n();
            if (aVarN != null) {
                aVarN.a(viewVisibilityParams);
            }
        }
    }

    public G8(@NotNull C8 containerView, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @NotNull View privacyIconView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(privacyIconView, "privacyIconView");
        this.f34968a = containerView;
        this.f34969b = view;
        this.f34970c = view2;
        this.f34971d = view3;
        this.f34972e = view4;
        this.f34973f = view5;
        this.f34974g = view6;
        this.f34975h = privacyIconView;
        r();
        s();
    }

    private final void r() {
        a(this, this.f34969b, b.Title);
        a(this, this.f34970c, b.Advertiser);
        a(this, this.f34972e, b.Body);
        a(this, this.f34974g, b.Cta);
        a(this, this.f34971d, b.Icon);
        a(this, this.f34968a, b.Container);
        a(this, this.f34975h, b.PrivacyIcon);
    }

    private final void s() {
        this.f34968a.setListener$mediationsdk_release(new c());
    }

    @NotNull
    public final C8 a() {
        return this.f34968a;
    }

    @Nullable
    public final View c() {
        return this.f34970c;
    }

    @Nullable
    public final View d() {
        return this.f34971d;
    }

    @Nullable
    public final View e() {
        return this.f34972e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G8)) {
            return false;
        }
        G8 g82 = (G8) obj;
        return Intrinsics.areEqual(this.f34968a, g82.f34968a) && Intrinsics.areEqual(this.f34969b, g82.f34969b) && Intrinsics.areEqual(this.f34970c, g82.f34970c) && Intrinsics.areEqual(this.f34971d, g82.f34971d) && Intrinsics.areEqual(this.f34972e, g82.f34972e) && Intrinsics.areEqual(this.f34973f, g82.f34973f) && Intrinsics.areEqual(this.f34974g, g82.f34974g) && Intrinsics.areEqual(this.f34975h, g82.f34975h);
    }

    @Nullable
    public final View f() {
        return this.f34973f;
    }

    @Nullable
    public final View g() {
        return this.f34974g;
    }

    @NotNull
    public final View h() {
        return this.f34975h;
    }

    public int hashCode() {
        int iHashCode = this.f34968a.hashCode() * 31;
        View view = this.f34969b;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.f34970c;
        int iHashCode3 = (iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.f34971d;
        int iHashCode4 = (iHashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.f34972e;
        int iHashCode5 = (iHashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.f34973f;
        int iHashCode6 = (iHashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.f34974g;
        return ((iHashCode6 + (view6 != null ? view6.hashCode() : 0)) * 31) + this.f34975h.hashCode();
    }

    @Nullable
    public final View i() {
        return this.f34970c;
    }

    @Nullable
    public final View j() {
        return this.f34972e;
    }

    @NotNull
    public final C8 k() {
        return this.f34968a;
    }

    @Nullable
    public final View l() {
        return this.f34974g;
    }

    @Nullable
    public final View m() {
        return this.f34971d;
    }

    @Nullable
    public final a n() {
        return this.f34976i;
    }

    @Nullable
    public final View o() {
        return this.f34973f;
    }

    @NotNull
    public final View p() {
        return this.f34975h;
    }

    @Nullable
    public final View q() {
        return this.f34969b;
    }

    @NotNull
    public final JSONObject t() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("title", this.f34969b != null).put(C3411b4.i.F0, this.f34970c != null).put("body", this.f34972e != null).put("cta", this.f34974g != null).put("media", this.f34973f != null).put("icon", this.f34971d != null);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n        .pu…\"icon\", iconView != null)");
        return jSONObjectPut;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.f34968a + ", titleView=" + this.f34969b + ", advertiserView=" + this.f34970c + ", iconView=" + this.f34971d + ", bodyView=" + this.f34972e + ", mediaView=" + this.f34973f + ", ctaView=" + this.f34974g + ", privacyIconView=" + this.f34975h + ")";
    }

    @NotNull
    public final G8 a(@NotNull C8 containerView, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @NotNull View privacyIconView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(privacyIconView, "privacyIconView");
        return new G8(containerView, view, view2, view3, view4, view5, view6, privacyIconView);
    }

    @Nullable
    public final View b() {
        return this.f34969b;
    }

    public final void c(@Nullable View view) {
        this.f34974g = view;
    }

    public final void d(@Nullable View view) {
        this.f34971d = view;
    }

    public final void e(@Nullable View view) {
        this.f34973f = view;
    }

    public final void f(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f34975h = view;
    }

    public final void g(@Nullable View view) {
        this.f34969b = view;
    }

    public final void b(@Nullable View view) {
        this.f34972e = view;
    }

    public final void a(@NotNull C8 c82) {
        Intrinsics.checkNotNullParameter(c82, "<set-?>");
        this.f34968a = c82;
    }

    public final void a(@Nullable View view) {
        this.f34970c = view;
    }

    public final void a(@Nullable a aVar) {
        this.f34976i = aVar;
    }

    private static final void a(final G8 g82, View view, final b bVar) {
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.ironsource.vh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    G8.a(this.f39696a, bVar, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(G8 this$0, b viewName, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewName, "$viewName");
        a aVar = this$0.f34976i;
        if (aVar != null) {
            aVar.a(viewName);
        }
    }

    public /* synthetic */ G8(C8 c82, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i10, kotlin.jvm.internal.l lVar) {
        this(c82, (i10 & 2) != 0 ? null : view, (i10 & 4) != 0 ? null : view2, (i10 & 8) != 0 ? null : view3, (i10 & 16) != 0 ? null : view4, (i10 & 32) != 0 ? null : view5, (i10 & 64) != 0 ? null : view6, view7);
    }
}
