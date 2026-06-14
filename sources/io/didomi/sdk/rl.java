package io.didomi.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.f2;
import io.didomi.sdk.j2;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.view.mobile.HeaderView;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class rl extends r2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f67552k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final b f67553b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final g7 f67554c = new g7();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l2 f67555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public im f67556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ok f67557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public uk f67558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private v3 f67559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private w6 f67560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private Observer<Boolean> f67561j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("VendorDetailFragment") == null) {
                new rl().show(fragmentManager, "VendorDetailFragment");
            } else {
                Log.w$default("Fragment with tag 'VendorDetailFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    public static final class b implements j2.a {
        b() {
        }

        @Override // io.didomi.sdk.j2.a
        public void a(int i10) {
            rl.this.c().b(i10);
            f2.a aVar = f2.f65669g;
            FragmentManager childFragmentManager = rl.this.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            aVar.a(childFragmentManager);
        }
    }

    public static final class c implements DidomiToggle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DidomiToggle f67564b;

        c(DidomiToggle didomiToggle) {
            this.f67564b = didomiToggle;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            rl.this.d().b(state);
            rl.this.d().d0();
            DidomiToggle this_apply = this.f67564b;
            Intrinsics.checkNotNullExpressionValue(this_apply, "$this_apply");
            km.b(this_apply, rl.this.d().K());
        }
    }

    public static final class d implements DidomiToggle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DidomiToggle f67566b;

        d(DidomiToggle didomiToggle) {
            this.f67566b = didomiToggle;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            rl.this.d().c(state);
            rl.this.d().d0();
            DidomiToggle this_apply = this.f67566b;
            Intrinsics.checkNotNullExpressionValue(this_apply, "$this_apply");
            km.b(this_apply, rl.this.d().N());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, AppCompatButton this_apply, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    private final void h() {
        View view;
        v3 v3Var = this.f67559h;
        if (v3Var != null && (view = v3Var.I) != null) {
            lm.a(view, a());
        }
        w6 w6Var = this.f67560i;
        if (w6Var != null) {
            if (d().Q()) {
                LinearLayout root = w6Var.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                root.setVisibility(8);
                return;
            }
            TextView vendorsSubtext = w6Var.f68308d;
            Intrinsics.checkNotNullExpressionValue(vendorsSubtext, "vendorsSubtext");
            vendorsSubtext.setVisibility(8);
            Button buttonSave = w6Var.f68306b;
            Intrinsics.checkNotNullExpressionValue(buttonSave, "buttonSave");
            buttonSave.setVisibility(8);
            AppCompatImageView appCompatImageView = w6Var.f68307c;
            Intrinsics.checkNotNull(appCompatImageView);
            appCompatImageView.setVisibility(0);
            l8.a(appCompatImageView, a().g());
        }
    }

    private final void i(InternalVendor internalVendor) {
        final AppCompatButton appCompatButton;
        final AppCompatButton appCompatButton2;
        final AppCompatButton appCompatButton3;
        TextView textView;
        final String strQ = d().q(internalVendor);
        v3 v3Var = this.f67559h;
        if (v3Var != null && (textView = v3Var.E) != null) {
            if (strQ == null) {
                textView.setVisibility(8);
            } else {
                textView.setText(d().o(internalVendor));
                nk.a(textView, a().i().d());
            }
        }
        v3 v3Var2 = this.f67559h;
        if (v3Var2 != null && (appCompatButton3 = v3Var2.f68179w) != null) {
            if (d().y(internalVendor)) {
                nk.a(appCompatButton3, a().i().h());
                SpannableString spannableStringS = d().S();
                ColorStateList textColors = appCompatButton3.getTextColors();
                Intrinsics.checkNotNullExpressionValue(textColors, "getTextColors(...)");
                appCompatButton3.setText(de.a(spannableStringS, appCompatButton3, textColors));
                km.a(appCompatButton3, null, d().z(), null, false, null, 0, null, null, 253, null);
                appCompatButton3.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.sq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        rl.a(this.f67708a, appCompatButton3, view);
                    }
                });
            } else {
                appCompatButton3.setVisibility(8);
            }
        }
        v3 v3Var3 = this.f67559h;
        if (v3Var3 != null && (appCompatButton2 = v3Var3.D) != null) {
            if (strQ == null) {
                appCompatButton2.setVisibility(8);
            } else {
                nk.a(appCompatButton2, a().i().h());
                SpannableString spannableStringR = d().r(internalVendor);
                ColorStateList textColors2 = appCompatButton2.getTextColors();
                Intrinsics.checkNotNullExpressionValue(textColors2, "getTextColors(...)");
                appCompatButton2.setText(de.a(spannableStringR, appCompatButton2, textColors2));
                km.a(appCompatButton2, null, d().Z(), null, false, null, 0, null, null, 253, null);
                appCompatButton2.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.tq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        rl.a(strQ, appCompatButton2, view);
                    }
                });
            }
        }
        v3 v3Var4 = this.f67559h;
        if (v3Var4 == null || (appCompatButton = v3Var4.f68180x) == null) {
            return;
        }
        final String strL = d().l(internalVendor);
        if (strL == null) {
            appCompatButton.setVisibility(8);
            return;
        }
        nk.a(appCompatButton, a().i().h());
        km.a(appCompatButton, null, d().Z(), null, false, null, 0, null, null, 253, null);
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.uq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rl.b(strL, appCompatButton, view);
            }
        });
        SpannableString spannableStringT = d().T();
        ColorStateList textColors3 = appCompatButton.getTextColors();
        Intrinsics.checkNotNullExpressionValue(textColors3, "getTextColors(...)");
        appCompatButton.setText(de.a(spannableStringT, appCompatButton, textColors3));
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f67557f;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 s2VarA = o2.a(this);
        if (s2VarA != null) {
            s2VarA.a(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        v3 v3VarA = v3.a(inflater, viewGroup, false);
        this.f67559h = v3VarA;
        this.f67560i = w6.a(v3VarA.H.getRoot());
        ConstraintLayout constraintLayoutA = v3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutA, "getRoot(...)");
        return constraintLayoutA;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f67554c.a();
        f();
        p9 p9VarE = d().E();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarE.a(viewLifecycleOwner);
        v3 v3Var = this.f67559h;
        if (v3Var != null && (recyclerView = v3Var.f68174r) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f67559h = null;
        this.f67560i = null;
        d().a(true);
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InternalVendor value = d().J().getValue();
        if (value == null) {
            Log.e$default("Vendor not initialized, abort", null, 2, null);
            dismiss();
            return;
        }
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            HeaderView vendorDetailHeader = v3Var.f68172p;
            Intrinsics.checkNotNullExpressionValue(vendorDetailHeader, "vendorDetailHeader");
            p9 p9VarE = d().E();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            HeaderView.a(vendorDetailHeader, p9VarE, viewLifecycleOwner, d().m(), null, 8, null);
            AppCompatImageButton appCompatImageButton = v3Var.f68158b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, d().q());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.vq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    rl.a(this.f68285a, view2);
                }
            });
            TextView textView = v3Var.G;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(d().v(value));
            DidomiToggle didomiToggle = v3Var.f68164h;
            Intrinsics.checkNotNull(didomiToggle);
            km.a(didomiToggle, d().K());
            DidomiToggle.State value2 = d().L().getValue();
            if (value2 == null) {
                value2 = DidomiToggle.State.UNKNOWN;
            } else {
                Intrinsics.checkNotNull(value2);
            }
            didomiToggle.setState(value2);
            didomiToggle.setCallback(new c(didomiToggle));
            DidomiToggle didomiToggle2 = v3Var.A;
            Intrinsics.checkNotNull(didomiToggle2);
            km.a(didomiToggle2, d().N());
            DidomiToggle.State value3 = d().O().getValue();
            if (value3 != null) {
                didomiToggle2.setState(value3);
            }
            didomiToggle2.setCallback(new d(didomiToggle2));
            c(value);
            h(value);
            a(value);
            g(value);
            e(value);
            i(value);
            d(value);
            f(value);
            h();
        }
        this.f67554c.b(this, e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(rl this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    private final void f(final InternalVendor internalVendor) {
        ProgressBar progressBar;
        if (d().a0()) {
            b(internalVendor);
            return;
        }
        v3 v3Var = this.f67559h;
        if (v3Var != null && (progressBar = v3Var.f68175s) != null) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(a().r()));
            progressBar.setVisibility(0);
        }
        Observer<Boolean> observer = new Observer() { // from class: io.didomi.sdk.wq
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                rl.a(this.f68400a, internalVendor, (Boolean) obj);
            }
        };
        d().M().observe(this, observer);
        this.f67561j = observer;
        d().B(internalVendor);
    }

    private final void g(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            Pair<String, List<z1>> pairK = d().k(internalVendor);
            if (pairK == null) {
                TextView vendorEssentialPurposesTitle = v3Var.f68178v;
                Intrinsics.checkNotNullExpressionValue(vendorEssentialPurposesTitle, "vendorEssentialPurposesTitle");
                vendorEssentialPurposesTitle.setVisibility(8);
                LinearLayout vendorEssentialPurposesList = v3Var.f68176t;
                Intrinsics.checkNotNullExpressionValue(vendorEssentialPurposesList, "vendorEssentialPurposesList");
                vendorEssentialPurposesList.setVisibility(8);
                View vendorEssentialPurposesSeparator = v3Var.f68177u;
                Intrinsics.checkNotNullExpressionValue(vendorEssentialPurposesSeparator, "vendorEssentialPurposesSeparator");
                vendorEssentialPurposesSeparator.setVisibility(8);
                return;
            }
            TextView textView = v3Var.f68178v;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(pairK.getFirst());
            LinearLayout linearLayout = v3Var.f68176t;
            linearLayout.removeAllViews();
            int i10 = 0;
            for (Object obj : pairK.getSecond()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                b2 b2Var = new b2(context, null, 0, 6, null);
                b2Var.a(i10, (z1) obj);
                linearLayout.addView(b2Var);
                i10 = i11;
            }
            Intrinsics.checkNotNull(linearLayout);
            k9.a(linearLayout);
            View vendorEssentialPurposesSeparator2 = v3Var.f68177u;
            Intrinsics.checkNotNullExpressionValue(vendorEssentialPurposesSeparator2, "vendorEssentialPurposesSeparator");
            lm.a(vendorEssentialPurposesSeparator2, a(), false, 2, (Object) null);
        }
    }

    @NotNull
    public final l2 c() {
        l2 l2Var = this.f67555d;
        if (l2Var != null) {
            return l2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disclosuresModel");
        return null;
    }

    @NotNull
    public final im d() {
        im imVar = this.f67556e;
        if (imVar != null) {
            return imVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final uk e() {
        uk ukVar = this.f67558g;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    private final void a(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            Pair<String, List<z1>> pairE = d().e(internalVendor);
            if (pairE == null) {
                TextView vendorAdditionalDataprocessingTitle = v3Var.f68161e;
                Intrinsics.checkNotNullExpressionValue(vendorAdditionalDataprocessingTitle, "vendorAdditionalDataprocessingTitle");
                vendorAdditionalDataprocessingTitle.setVisibility(8);
                LinearLayout vendorAdditionalDataprocessingList = v3Var.f68159c;
                Intrinsics.checkNotNullExpressionValue(vendorAdditionalDataprocessingList, "vendorAdditionalDataprocessingList");
                vendorAdditionalDataprocessingList.setVisibility(8);
                View vendorAdditionalDataprocessingSeparator = v3Var.f68160d;
                Intrinsics.checkNotNullExpressionValue(vendorAdditionalDataprocessingSeparator, "vendorAdditionalDataprocessingSeparator");
                vendorAdditionalDataprocessingSeparator.setVisibility(8);
                return;
            }
            TextView textView = v3Var.f68161e;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(pairE.getFirst());
            LinearLayout linearLayout = v3Var.f68159c;
            linearLayout.removeAllViews();
            int i10 = 0;
            for (Object obj : pairE.getSecond()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                b2 b2Var = new b2(context, null, 0, 6, null);
                b2Var.a(i10, (z1) obj);
                linearLayout.addView(b2Var);
                i10 = i11;
            }
            Intrinsics.checkNotNull(linearLayout);
            k9.a(linearLayout);
            View vendorAdditionalDataprocessingSeparator2 = v3Var.f68160d;
            Intrinsics.checkNotNullExpressionValue(vendorAdditionalDataprocessingSeparator2, "vendorAdditionalDataprocessingSeparator");
            lm.a(vendorAdditionalDataprocessingSeparator2, a(), false, 2, (Object) null);
        }
    }

    private final void c(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            Pair<String, List<z1>> pairF = d().f(internalVendor);
            if (pairF == null) {
                Group vendorConsentDataprocessingHeader = v3Var.f68162f;
                Intrinsics.checkNotNullExpressionValue(vendorConsentDataprocessingHeader, "vendorConsentDataprocessingHeader");
                vendorConsentDataprocessingHeader.setVisibility(8);
                LinearLayout vendorConsentDataprocessingList = v3Var.f68163g;
                Intrinsics.checkNotNullExpressionValue(vendorConsentDataprocessingList, "vendorConsentDataprocessingList");
                vendorConsentDataprocessingList.setVisibility(8);
                View vendorConsentSeparator = v3Var.f68166j;
                Intrinsics.checkNotNullExpressionValue(vendorConsentSeparator, "vendorConsentSeparator");
                vendorConsentSeparator.setVisibility(8);
                return;
            }
            TextView textView = v3Var.f68165i;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(pairF.getFirst());
            LinearLayout linearLayout = v3Var.f68163g;
            linearLayout.removeAllViews();
            int i10 = 0;
            for (Object obj : pairF.getSecond()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                b2 b2Var = new b2(context, null, 0, 6, null);
                b2Var.a(i10, (z1) obj);
                linearLayout.addView(b2Var);
                i10 = i11;
            }
            Intrinsics.checkNotNull(linearLayout);
            k9.a(linearLayout);
            View vendorConsentSeparator2 = v3Var.f68166j;
            Intrinsics.checkNotNullExpressionValue(vendorConsentSeparator2, "vendorConsentSeparator");
            lm.a(vendorConsentSeparator2, a(), false, 2, (Object) null);
        }
    }

    private final void d(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            if (y8.j(internalVendor)) {
                TextView textView = v3Var.f68168l;
                Intrinsics.checkNotNull(textView);
                nk.a(textView, a().i().n());
                textView.setText(d().s());
                TextView textView2 = v3Var.f68167k;
                if (y8.i(internalVendor)) {
                    Intrinsics.checkNotNull(textView2);
                    nk.a(textView2, a().i().c());
                    textView2.setText(d().h(internalVendor));
                    return;
                } else {
                    Intrinsics.checkNotNull(textView2);
                    textView2.setVisibility(8);
                    return;
                }
            }
            TextView vendorCookiesSectionTitle = v3Var.f68168l;
            Intrinsics.checkNotNullExpressionValue(vendorCookiesSectionTitle, "vendorCookiesSectionTitle");
            vendorCookiesSectionTitle.setVisibility(8);
            TextView vendorCookiesSectionDisclaimer = v3Var.f68167k;
            Intrinsics.checkNotNullExpressionValue(vendorCookiesSectionDisclaimer, "vendorCookiesSectionDisclaimer");
            vendorCookiesSectionDisclaimer.setVisibility(8);
        }
    }

    private final void e(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            Pair<String, List<u1>> pairI = d().i(internalVendor);
            if (pairI == null) {
                TextView vendorDataCategoriesTitle = v3Var.f68171o;
                Intrinsics.checkNotNullExpressionValue(vendorDataCategoriesTitle, "vendorDataCategoriesTitle");
                vendorDataCategoriesTitle.setVisibility(8);
                LinearLayout vendorDataCategoriesList = v3Var.f68169m;
                Intrinsics.checkNotNullExpressionValue(vendorDataCategoriesList, "vendorDataCategoriesList");
                vendorDataCategoriesList.setVisibility(8);
                View vendorDataCategoriesSeparator = v3Var.f68170n;
                Intrinsics.checkNotNullExpressionValue(vendorDataCategoriesSeparator, "vendorDataCategoriesSeparator");
                vendorDataCategoriesSeparator.setVisibility(8);
                return;
            }
            TextView textView = v3Var.f68171o;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(pairI.getFirst());
            LinearLayout linearLayout = v3Var.f68169m;
            linearLayout.removeAllViews();
            for (u1 u1Var : pairI.getSecond()) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                v1 v1Var = new v1(context, null, 0, 6, null);
                v1Var.a(u1Var, a().i().c());
                linearLayout.addView(v1Var);
            }
            View vendorDataCategoriesSeparator2 = v3Var.f68170n;
            Intrinsics.checkNotNullExpressionValue(vendorDataCategoriesSeparator2, "vendorDataCategoriesSeparator");
            lm.a(vendorDataCategoriesSeparator2, a(), false, 2, (Object) null);
        }
    }

    private final void b(InternalVendor internalVendor) {
        int i10;
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            ProgressBar vendorDeviceStorageDisclosuresLoader = v3Var.f68175s;
            Intrinsics.checkNotNullExpressionValue(vendorDeviceStorageDisclosuresLoader, "vendorDeviceStorageDisclosuresLoader");
            vendorDeviceStorageDisclosuresLoader.setVisibility(8);
            if (!d().E(internalVendor)) {
                RecyclerView vendorDeviceStorageDisclosuresList = v3Var.f68174r;
                Intrinsics.checkNotNullExpressionValue(vendorDeviceStorageDisclosuresList, "vendorDeviceStorageDisclosuresList");
                vendorDeviceStorageDisclosuresList.setVisibility(8);
                if (d().D(internalVendor)) {
                    TextView textView = v3Var.f68173q;
                    textView.setTextColor(a().j());
                    textView.setText(d().j(internalVendor));
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    if (a().v()) {
                        textView.setLinkTextColor(a().f());
                        return;
                    }
                    return;
                }
                TextView vendorDeviceStorageDisclosuresLink = v3Var.f68173q;
                Intrinsics.checkNotNullExpressionValue(vendorDeviceStorageDisclosuresLink, "vendorDeviceStorageDisclosuresLink");
                vendorDeviceStorageDisclosuresLink.setVisibility(8);
                g();
                return;
            }
            TextView vendorDeviceStorageDisclosuresLink2 = v3Var.f68173q;
            Intrinsics.checkNotNullExpressionValue(vendorDeviceStorageDisclosuresLink2, "vendorDeviceStorageDisclosuresLink");
            vendorDeviceStorageDisclosuresLink2.setVisibility(8);
            l2 l2VarC = c();
            String name = internalVendor.getName();
            DeviceStorageDisclosures deviceStorageDisclosures = internalVendor.getDeviceStorageDisclosures();
            Intrinsics.checkNotNull(deviceStorageDisclosures, "null cannot be cast to non-null type io.didomi.sdk.models.DeviceStorageDisclosures");
            l2VarC.a(name, deviceStorageDisclosures);
            RecyclerView recyclerView = v3Var.f68174r;
            recyclerView.setAdapter(new j2(this.f67553b, c().c(), a()));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            Context context = recyclerView.getContext();
            if (a().t()) {
                i10 = R.color.didomi_dark_divider;
            } else {
                i10 = R.color.didomi_light_divider;
            }
            recyclerView.addItemDecoration(new i2(new ColorDrawable(ContextCompat.getColor(context, i10))));
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setVisibility(0);
        }
    }

    private final void f() {
        Observer<Boolean> observer = this.f67561j;
        if (observer != null) {
            d().M().removeObserver(observer);
            this.f67561j = null;
        }
    }

    private final void h(InternalVendor internalVendor) {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            Pair<String, List<z1>> pairN = d().n(internalVendor);
            if (pairN == null) {
                Group vendorLiDataprocessingHeader = v3Var.f68181y;
                Intrinsics.checkNotNullExpressionValue(vendorLiDataprocessingHeader, "vendorLiDataprocessingHeader");
                vendorLiDataprocessingHeader.setVisibility(8);
                LinearLayout vendorLiDataprocessingList = v3Var.f68182z;
                Intrinsics.checkNotNullExpressionValue(vendorLiDataprocessingList, "vendorLiDataprocessingList");
                vendorLiDataprocessingList.setVisibility(8);
                View vendorLiSeparator = v3Var.C;
                Intrinsics.checkNotNullExpressionValue(vendorLiSeparator, "vendorLiSeparator");
                vendorLiSeparator.setVisibility(8);
                return;
            }
            TextView textView = v3Var.B;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(pairN.getFirst());
            LinearLayout linearLayout = v3Var.f68182z;
            linearLayout.removeAllViews();
            int i10 = 0;
            for (Object obj : pairN.getSecond()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                b2 b2Var = new b2(context, null, 0, 6, null);
                b2Var.a(i10, (z1) obj);
                linearLayout.addView(b2Var);
                i10 = i11;
            }
            Intrinsics.checkNotNull(linearLayout);
            k9.a(linearLayout);
            View vendorLiSeparator2 = v3Var.C;
            Intrinsics.checkNotNullExpressionValue(vendorLiSeparator2, "vendorLiSeparator");
            lm.a(vendorLiSeparator2, a(), false, 2, (Object) null);
        }
    }

    private final void g() {
        v3 v3Var = this.f67559h;
        if (v3Var != null) {
            v3Var.f68168l.setVisibility(v3Var.f68167k.getVisibility());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(rl this$0, AppCompatButton this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this$0.d().B())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(String str, AppCompatButton this_apply, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(rl this$0, InternalVendor vendor, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendor, "$vendor");
        if (bool != null && bool.booleanValue()) {
            this$0.f();
            this$0.b(vendor);
        } else {
            this$0.g();
        }
    }
}
