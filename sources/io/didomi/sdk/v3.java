package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class v3 implements ViewBinding {

    @NonNull
    public final DidomiToggle A;

    @NonNull
    public final TextView B;

    @NonNull
    public final View C;

    @NonNull
    public final AppCompatButton D;

    @NonNull
    public final TextView E;

    @NonNull
    public final NestedScrollView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final w6 H;

    @NonNull
    public final View I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f68157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f68158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f68159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f68160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f68161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Group f68162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f68163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final DidomiToggle f68164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f68165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final View f68166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f68167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextView f68168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final LinearLayout f68169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final View f68170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f68171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final HeaderView f68172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f68173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final RecyclerView f68174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ProgressBar f68175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final LinearLayout f68176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public final View f68177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f68178v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final AppCompatButton f68179w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final AppCompatButton f68180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final Group f68181y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final LinearLayout f68182z;

    private v3(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull LinearLayout linearLayout, @NonNull View view, @NonNull TextView textView, @NonNull Group group, @NonNull LinearLayout linearLayout2, @NonNull DidomiToggle didomiToggle, @NonNull TextView textView2, @NonNull View view2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull LinearLayout linearLayout3, @NonNull View view3, @NonNull TextView textView5, @NonNull HeaderView headerView, @NonNull TextView textView6, @NonNull RecyclerView recyclerView, @NonNull ProgressBar progressBar, @NonNull LinearLayout linearLayout4, @NonNull View view4, @NonNull TextView textView7, @NonNull AppCompatButton appCompatButton, @NonNull AppCompatButton appCompatButton2, @NonNull Group group2, @NonNull LinearLayout linearLayout5, @NonNull DidomiToggle didomiToggle2, @NonNull TextView textView8, @NonNull View view5, @NonNull AppCompatButton appCompatButton3, @NonNull TextView textView9, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView10, @NonNull w6 w6Var, @NonNull View view6) {
        this.f68157a = constraintLayout;
        this.f68158b = appCompatImageButton;
        this.f68159c = linearLayout;
        this.f68160d = view;
        this.f68161e = textView;
        this.f68162f = group;
        this.f68163g = linearLayout2;
        this.f68164h = didomiToggle;
        this.f68165i = textView2;
        this.f68166j = view2;
        this.f68167k = textView3;
        this.f68168l = textView4;
        this.f68169m = linearLayout3;
        this.f68170n = view3;
        this.f68171o = textView5;
        this.f68172p = headerView;
        this.f68173q = textView6;
        this.f68174r = recyclerView;
        this.f68175s = progressBar;
        this.f68176t = linearLayout4;
        this.f68177u = view4;
        this.f68178v = textView7;
        this.f68179w = appCompatButton;
        this.f68180x = appCompatButton2;
        this.f68181y = group2;
        this.f68182z = linearLayout5;
        this.A = didomiToggle2;
        this.B = textView8;
        this.C = view5;
        this.D = appCompatButton3;
        this.E = textView9;
        this.F = nestedScrollView;
        this.G = textView10;
        this.H = w6Var;
        this.I = view6;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68157a;
    }

    @NonNull
    public static v3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_vendor_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static v3 a(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        int i10 = R.id.button_vendor_detail_header_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null) {
            i10 = R.id.vendor_additional_dataprocessing_list;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i10);
            if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.vendor_additional_dataprocessing_separator))) != null) {
                i10 = R.id.vendor_additional_dataprocessing_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R.id.vendor_consent_dataprocessing_header;
                    Group group = (Group) ViewBindings.findChildViewById(view, i10);
                    if (group != null) {
                        i10 = R.id.vendor_consent_dataprocessing_list;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i10);
                        if (linearLayout2 != null) {
                            i10 = R.id.vendor_consent_dataprocessing_switch;
                            DidomiToggle didomiToggle = (DidomiToggle) ViewBindings.findChildViewById(view, i10);
                            if (didomiToggle != null) {
                                i10 = R.id.vendor_consent_dataprocessing_title;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i10);
                                if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i10 = R.id.vendor_consent_separator))) != null) {
                                    i10 = R.id.vendor_cookies_section_disclaimer;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i10);
                                    if (textView3 != null) {
                                        i10 = R.id.vendor_cookies_section_title;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i10);
                                        if (textView4 != null) {
                                            i10 = R.id.vendor_data_categories_list;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i10);
                                            if (linearLayout3 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i10 = R.id.vendor_data_categories_separator))) != null) {
                                                i10 = R.id.vendor_data_categories_title;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                if (textView5 != null) {
                                                    i10 = R.id.vendor_detail_header;
                                                    HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
                                                    if (headerView != null) {
                                                        i10 = R.id.vendor_device_storage_disclosures_link;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                        if (textView6 != null) {
                                                            i10 = R.id.vendor_device_storage_disclosures_list;
                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i10);
                                                            if (recyclerView != null) {
                                                                i10 = R.id.vendor_device_storage_disclosures_loader;
                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i10);
                                                                if (progressBar != null) {
                                                                    i10 = R.id.vendor_essential_purposes_list;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i10);
                                                                    if (linearLayout4 != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i10 = R.id.vendor_essential_purposes_separator))) != null) {
                                                                        i10 = R.id.vendor_essential_purposes_title;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = R.id.vendor_iab_tcf_link;
                                                                            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i10);
                                                                            if (appCompatButton != null) {
                                                                                i10 = R.id.vendor_leg_int_claim_link;
                                                                                AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(view, i10);
                                                                                if (appCompatButton2 != null) {
                                                                                    i10 = R.id.vendor_li_dataprocessing_header;
                                                                                    Group group2 = (Group) ViewBindings.findChildViewById(view, i10);
                                                                                    if (group2 != null) {
                                                                                        i10 = R.id.vendor_li_dataprocessing_list;
                                                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i10);
                                                                                        if (linearLayout5 != null) {
                                                                                            i10 = R.id.vendor_li_dataprocessing_switch;
                                                                                            DidomiToggle didomiToggle2 = (DidomiToggle) ViewBindings.findChildViewById(view, i10);
                                                                                            if (didomiToggle2 != null) {
                                                                                                i10 = R.id.vendor_li_dataprocessing_title;
                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                                                                if (textView8 != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(view, (i10 = R.id.vendor_li_separator))) != null) {
                                                                                                    i10 = R.id.vendor_privacy_link;
                                                                                                    AppCompatButton appCompatButton3 = (AppCompatButton) ViewBindings.findChildViewById(view, i10);
                                                                                                    if (appCompatButton3 != null) {
                                                                                                        i10 = R.id.vendor_privacy_policy_disclaimer;
                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                                                                        if (textView9 != null) {
                                                                                                            i10 = R.id.vendor_scroll_view;
                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i10);
                                                                                                            if (nestedScrollView != null) {
                                                                                                                i10 = R.id.vendor_title;
                                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i10);
                                                                                                                if (textView10 != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(view, (i10 = R.id.vendors_footer))) != null) {
                                                                                                                    w6 w6VarA = w6.a(viewFindChildViewById6);
                                                                                                                    i10 = R.id.view_vendors_bottom_divider;
                                                                                                                    View viewFindChildViewById7 = ViewBindings.findChildViewById(view, i10);
                                                                                                                    if (viewFindChildViewById7 != null) {
                                                                                                                        return new v3((ConstraintLayout) view, appCompatImageButton, linearLayout, viewFindChildViewById, textView, group, linearLayout2, didomiToggle, textView2, viewFindChildViewById2, textView3, textView4, linearLayout3, viewFindChildViewById3, textView5, headerView, textView6, recyclerView, progressBar, linearLayout4, viewFindChildViewById4, textView7, appCompatButton, appCompatButton2, group2, linearLayout5, didomiToggle2, textView8, viewFindChildViewById5, appCompatButton3, textView9, nestedScrollView, textView10, w6VarA, viewFindChildViewById7);
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
