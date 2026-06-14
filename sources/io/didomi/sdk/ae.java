package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import io.didomi.sdk.models.DeviceStorageDisclosure;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ae extends Fragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f65210d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l2 f65211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ok f65212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private d3 f65213c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ae a(boolean z10) {
            ae aeVar = new ae();
            Bundle bundle = new Bundle();
            bundle.putBoolean("DISCLOSURE_CONTENT.WAS_SWIPED", z10);
            aeVar.setArguments(bundle);
            return aeVar;
        }

        private a() {
        }

        public static /* synthetic */ ae a(a aVar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(z10);
        }
    }

    @SuppressLint({"AccessibilityFocus"})
    private final void c() {
        final TextView textView;
        d3 d3Var = this.f65213c;
        if (d3Var == null || (textView = d3Var.f65533k) == null) {
            return;
        }
        nk.a(textView, b().i().n());
        textView.setText(a().d());
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("DISCLOSURE_CONTENT.WAS_SWIPED")) {
            return;
        }
        textView.post(new Runnable() { // from class: io.didomi.sdk.vm
            @Override // java.lang.Runnable
            public final void run() {
                ae.a(textView);
            }
        });
    }

    private final void d(DeviceStorageDisclosure deviceStorageDisclosure) {
        d3 d3Var = this.f65213c;
        if (d3Var != null) {
            String strD = a().d(deviceStorageDisclosure);
            if (strD == null) {
                TextView disclosureNameTitle = d3Var.f65530h;
                Intrinsics.checkNotNullExpressionValue(disclosureNameTitle, "disclosureNameTitle");
                disclosureNameTitle.setVisibility(8);
                TextView disclosureName = d3Var.f65529g;
                Intrinsics.checkNotNullExpressionValue(disclosureName, "disclosureName");
                disclosureName.setVisibility(8);
                return;
            }
            TextView textView = d3Var.f65530h;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, b().i().n());
            textView.setText(a().i());
            TextView textView2 = d3Var.f65529g;
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, b().i().c());
            textView2.setText(strD);
        }
    }

    private final void e(DeviceStorageDisclosure deviceStorageDisclosure) {
        d3 d3Var = this.f65213c;
        if (d3Var != null) {
            String strG = a().g(deviceStorageDisclosure);
            if (strG == null) {
                TextView disclosureTypeTitle = d3Var.f65535m;
                Intrinsics.checkNotNullExpressionValue(disclosureTypeTitle, "disclosureTypeTitle");
                disclosureTypeTitle.setVisibility(8);
                TextView disclosureType = d3Var.f65534l;
                Intrinsics.checkNotNullExpressionValue(disclosureType, "disclosureType");
                disclosureType.setVisibility(8);
                return;
            }
            TextView textView = d3Var.f65535m;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, b().i().n());
            textView.setText(a().r());
            TextView textView2 = d3Var.f65534l;
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, b().i().c());
            textView2.setText(strG);
        }
    }

    @NotNull
    public final l2 a() {
        l2 l2Var = this.f65211a;
        if (l2Var != null) {
            return l2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        d3 d3VarA = d3.a(inflater, viewGroup, false);
        this.f65213c = d3VarA;
        ScrollView root = d3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        DeviceStorageDisclosure deviceStorageDisclosureO;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f65211a == null || (deviceStorageDisclosureO = a().o()) == null) {
            return;
        }
        c();
        d(deviceStorageDisclosureO);
        e(deviceStorageDisclosureO);
        a(deviceStorageDisclosureO);
        b(deviceStorageDisclosureO);
        c(deviceStorageDisclosureO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TextView this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
        this_apply.performAccessibilityAction(64, null);
        this_apply.sendAccessibilityEvent(32768);
    }

    @NotNull
    public final ok b() {
        ok okVar = this.f65212b;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    private final void b(DeviceStorageDisclosure deviceStorageDisclosure) {
        d3 d3Var = this.f65213c;
        if (d3Var != null) {
            String strC = a().c(deviceStorageDisclosure);
            if (strC != null) {
                TextView textView = d3Var.f65528f;
                Intrinsics.checkNotNull(textView);
                nk.a(textView, b().i().n());
                textView.setText(a().g());
                TextView textView2 = d3Var.f65527e;
                Intrinsics.checkNotNull(textView2);
                nk.a(textView2, b().i().c());
                textView2.setText(strC);
                return;
            }
            TextView disclosureExpirationTitle = d3Var.f65528f;
            Intrinsics.checkNotNullExpressionValue(disclosureExpirationTitle, "disclosureExpirationTitle");
            disclosureExpirationTitle.setVisibility(8);
            TextView disclosureExpiration = d3Var.f65527e;
            Intrinsics.checkNotNullExpressionValue(disclosureExpiration, "disclosureExpiration");
            disclosureExpiration.setVisibility(8);
        }
    }

    private final void a(DeviceStorageDisclosure deviceStorageDisclosure) {
        d3 d3Var = this.f65213c;
        if (d3Var != null) {
            String strB = a().b(deviceStorageDisclosure);
            if (strB != null) {
                TextView textView = d3Var.f65526d;
                Intrinsics.checkNotNull(textView);
                nk.a(textView, b().i().n());
                textView.setText(a().f());
                TextView textView2 = d3Var.f65525c;
                Intrinsics.checkNotNull(textView2);
                nk.a(textView2, b().i().c());
                textView2.setText(strB);
                return;
            }
            TextView disclosureDomainTitle = d3Var.f65526d;
            Intrinsics.checkNotNullExpressionValue(disclosureDomainTitle, "disclosureDomainTitle");
            disclosureDomainTitle.setVisibility(8);
            TextView disclosureDomain = d3Var.f65525c;
            Intrinsics.checkNotNullExpressionValue(disclosureDomain, "disclosureDomain");
            disclosureDomain.setVisibility(8);
        }
    }

    private final void c(DeviceStorageDisclosure deviceStorageDisclosure) {
        d3 d3Var = this.f65213c;
        if (d3Var != null) {
            List<String> listF = a().f(deviceStorageDisclosure);
            if (!listF.isEmpty()) {
                TextView textView = d3Var.f65532j;
                Intrinsics.checkNotNull(textView);
                nk.a(textView, b().i().n());
                textView.setText(a().n());
                LinearLayout linearLayout = d3Var.f65531i;
                int i10 = 0;
                for (Object obj : listF) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        kotlin.collections.b0.throwIndexOverflow();
                    }
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    fe feVar = new fe(context, null, 0, 6, null);
                    feVar.a(i10, (String) obj);
                    linearLayout.addView(feVar);
                    i10 = i11;
                }
                Intrinsics.checkNotNull(linearLayout);
                k9.a(linearLayout);
                return;
            }
            TextView disclosurePurposesTitle = d3Var.f65532j;
            Intrinsics.checkNotNullExpressionValue(disclosurePurposesTitle, "disclosurePurposesTitle");
            disclosurePurposesTitle.setVisibility(8);
            LinearLayout disclosurePurposes = d3Var.f65531i;
            Intrinsics.checkNotNullExpressionValue(disclosurePurposes, "disclosurePurposes");
            disclosurePurposes.setVisibility(8);
        }
    }
}
