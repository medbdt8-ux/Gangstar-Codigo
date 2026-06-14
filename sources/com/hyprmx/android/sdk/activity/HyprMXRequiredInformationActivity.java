package com.hyprmx.android.sdk.activity;

import android.app.DatePickerDialog;
import android.content.ActivityNotFoundException;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.method.DigitsKeyListener;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.footer.FooterContract;
import com.hyprmx.android.sdk.footer.FooterFragment;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.i1;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXRequiredInformationActivity extends AppCompatActivity implements FooterContract.URLPresenter, FooterContract.NavigationPresenter, com.hyprmx.android.sdk.core.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f31333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScrollView f31334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f31335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Button f31336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProgressBar f31337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0 f31338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Calendar f31339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FooterFragment f31340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.hyprmx.android.sdk.api.data.s f31341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k0 f31342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DatePickerDialog f31343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f31344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f31346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f31347o;

    public final void a(final List list) {
        Button button;
        ViewGroup viewGroup;
        boolean z10 = true;
        Iterator it = list.iterator();
        while (true) {
            ViewGroup viewGroup2 = null;
            ViewGroup viewGroup3 = null;
            if (!it.hasNext()) {
                break;
            }
            final com.hyprmx.android.sdk.api.data.p pVar = (com.hyprmx.android.sdk.api.data.p) it.next();
            TextView textView = new TextView(this);
            textView.setText(pVar.a());
            textView.setTextSize(18.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            float f10 = 10;
            float f11 = this.f31344l;
            int i10 = (int) (f10 * f11);
            float f12 = 5;
            int i11 = (int) (f11 * f12);
            layoutParams.setMargins(i10, i11, 0, i11);
            View viewFindViewById = findViewById(R.id.hyprmx_submit_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.hyprmx_submit_button)");
            this.f31336d = (Button) viewFindViewById;
            if (pVar instanceof com.hyprmx.android.sdk.api.data.f) {
                final EditText editText = new EditText(this);
                editText.setContentDescription(pVar.getName());
                editText.setTag(pVar);
                editText.setFocusable(false);
                editText.setFocusableInTouchMode(false);
                editText.setClickable(z10);
                editText.setOnClickListener(new View.OnClickListener() { // from class: v4.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HyprMXRequiredInformationActivity.a(this.f82851a, pVar, editText, view);
                    }
                });
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                float f13 = this.f31344l;
                int i12 = (int) (f10 * f13);
                int i13 = (int) (f12 * f13);
                layoutParams2.setMargins(i12, i13, i12, i13);
                ViewGroup viewGroup4 = this.f31333a;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formContainer");
                    viewGroup4 = null;
                }
                viewGroup4.addView(textView, layoutParams);
                ViewGroup viewGroup5 = this.f31333a;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formContainer");
                } else {
                    viewGroup2 = viewGroup5;
                }
                viewGroup2.addView(editText, layoutParams2);
            } else if (pVar instanceof com.hyprmx.android.sdk.api.data.q) {
                RadioGroup radioGroup = new RadioGroup(this);
                radioGroup.setTag(pVar);
                for (com.hyprmx.android.sdk.api.data.u uVar : ((com.hyprmx.android.sdk.api.data.q) pVar).f31526b) {
                    RadioButton radioButton = new RadioButton(this);
                    radioButton.setTag(uVar.f31533b);
                    radioButton.setText(uVar.f31532a);
                    radioButton.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    radioButton.setButtonTintList(ContextCompat.getColorStateList(this, R.color.hyprmx_prequal_radio_button));
                    radioGroup.addView(radioButton);
                }
                ViewGroup viewGroup6 = this.f31333a;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formContainer");
                    viewGroup6 = null;
                }
                viewGroup6.addView(textView, layoutParams);
                ViewGroup viewGroup7 = this.f31333a;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formContainer");
                } else {
                    viewGroup3 = viewGroup7;
                }
                viewGroup3.addView(radioGroup, layoutParams);
            } else if (pVar instanceof com.hyprmx.android.sdk.api.data.i) {
                View viewInflate = getLayoutInflater().inflate(R.layout.hyprmx_edit_text_with_error, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                linearLayout.setTag(pVar);
                EditText editText2 = (EditText) linearLayout.findViewById(R.id.hyprmx_editText);
                TextView textView2 = (TextView) linearLayout.findViewById(R.id.hyprmx_titleView);
                TextView textView3 = (TextView) linearLayout.findViewById(R.id.hyprmx_errorView);
                textView2.setText(pVar.a());
                editText2.setContentDescription(pVar.getName());
                editText2.setImeOptions(268435456);
                com.hyprmx.android.sdk.api.data.i iVar = (com.hyprmx.android.sdk.api.data.i) pVar;
                editText2.setHint(iVar.f31510b);
                editText2.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                InputFilter o0Var = new o0(iVar.f31512d);
                InputFilter lengthFilter = new InputFilter.LengthFilter(String.valueOf(iVar.f31512d).length());
                InputFilter[] inputFilterArr = new InputFilter[2];
                inputFilterArr[0] = o0Var;
                inputFilterArr[z10 ? 1 : 0] = lengthFilter;
                editText2.setFilters(inputFilterArr);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                float f14 = this.f31344l;
                int i14 = (int) (f10 * f14);
                layoutParams3.setMargins(i14, (int) (f14 * f12), i14, 0);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                float f15 = this.f31344l;
                layoutParams4.setMargins((int) (14 * f15), 0, (int) (f10 * f15), (int) (f12 * f15));
                textView2.setLayoutParams(layoutParams);
                editText2.setLayoutParams(layoutParams3);
                textView3.setLayoutParams(layoutParams4);
                ViewGroup viewGroup8 = this.f31333a;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("formContainer");
                    viewGroup = null;
                } else {
                    viewGroup = viewGroup8;
                }
                viewGroup.addView(linearLayout);
                z10 = true;
            }
        }
        Button button2 = this.f31336d;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            button2 = null;
        }
        button2.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.hyprmx_submit_red)));
        Button button3 = this.f31336d;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            button3 = null;
        }
        button3.setTextColor(-1);
        Button button4 = this.f31336d;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            button = null;
        } else {
            button = button4;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: v4.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyprMXRequiredInformationActivity.a(this.f82854a, list, view);
            }
        });
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapBack() {
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapForward() {
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.NavigationPresenter
    public final void didTapIcon(int i10) {
        com.hyprmx.android.sdk.footer.f fVar;
        com.hyprmx.android.sdk.api.data.s sVar = null;
        if (i10 == 0) {
            com.hyprmx.android.sdk.api.data.s sVar2 = this.f31341i;
            if (sVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponents");
            } else {
                sVar = sVar2;
            }
            fVar = sVar.f31528b.f31531c.f31784d;
            if (fVar == null) {
                return;
            }
        } else {
            if (i10 != 1) {
                return;
            }
            com.hyprmx.android.sdk.api.data.s sVar3 = this.f31341i;
            if (sVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponents");
            } else {
                sVar = sVar3;
            }
            fVar = sVar.f31528b.f31531c.f31785e;
            if (fVar == null) {
                return;
            }
        }
        didTapURL(fVar.f31801d);
    }

    @Override // com.hyprmx.android.sdk.footer.FooterContract.URLPresenter
    public final void didTapURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "builder.build()");
        try {
            customTabsIntentBuild.launchUrl(this, Uri.parse(url));
        } catch (ActivityNotFoundException unused) {
            HyprMXLog.d("Could not launch activity");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    editText.clearFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) ContextCompat.getSystemService(this, InputMethodManager.class);
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.hyprmx.android.sdk.core.p0
    public final void l() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FooterFragment footerFragment;
        k0 k0Var;
        super.onCreate(bundle);
        if (a.f31352b == null) {
            HyprMXLog.w("Cancelling ad. Cannot recreate HyprMXRequiredInformationActivity.");
            finish();
            return;
        }
        com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
        if (xVar != null) {
            Intrinsics.checkNotNullParameter(this, "listener");
            xVar.f31760h.add(new WeakReference(this));
        }
        d dVar = a.f31352b;
        Intrinsics.checkNotNull(dVar);
        dVar.getClass();
        Intrinsics.checkNotNullParameter(this, "activity");
        this.f31342j = new k0(dVar.f31369a, dVar.f31370b, dVar.f31371c, dVar.f31372d, dVar.f31373e);
        this.f31344l = getResources().getDisplayMetrics().density;
        if (bundle != null) {
            HyprMXLog.d("Cancelling ad because activity was destroyed.");
            k0 k0Var2 = this.f31342j;
            if (k0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
                k0Var = null;
            } else {
                k0Var = k0Var2;
            }
            k0Var.getClass();
            BuildersKt__Builders_commonKt.launch$default(k0Var, null, null, new i0(k0Var, null), 3, null);
            finish();
            return;
        }
        k0 k0Var3 = this.f31342j;
        if (k0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
            k0Var3 = null;
        }
        this.f31341i = k0Var3.f31408c;
        k0 k0Var4 = this.f31342j;
        if (k0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
            k0Var4 = null;
        }
        this.f31346n = k0Var4.f31409d;
        setContentView(R.layout.hyprmx_prequal_layout);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance()");
        this.f31339g = calendar;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar = null;
        }
        int i10 = calendar.get(1);
        Calendar calendar2 = this.f31339g;
        if (calendar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar2 = null;
        }
        int i11 = calendar2.get(2);
        Calendar calendar3 = this.f31339g;
        if (calendar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar3 = null;
        }
        this.f31338f = new l0(i10, i11, calendar3.get(5));
        View viewFindViewById = findViewById(R.id.hyprmx_scroller);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.hyprmx_scroller)");
        this.f31334b = (ScrollView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hyprmx_form_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.hyprmx_form_container)");
        this.f31333a = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.hyprmx_title_textview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.hyprmx_title_textview)");
        this.f31335c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.hyprmx_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.hyprmx_progress)");
        this.f31337e = (ProgressBar) viewFindViewById4;
        List list = this.f31346n;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requiredInformations");
            list = null;
        }
        a(list);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hyprmx_footer_fragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.hyprmx.android.sdk.footer.FooterFragment");
        this.f31340h = (FooterFragment) fragmentFindFragmentById;
        com.hyprmx.android.sdk.api.data.s sVar = this.f31341i;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiComponents");
            sVar = null;
        }
        com.hyprmx.android.sdk.footer.b bVar = sVar.f31528b.f31531c;
        FooterFragment footerFragment2 = this.f31340h;
        if (footerFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerFragment");
            footerFragment = null;
        } else {
            footerFragment = footerFragment2;
        }
        k0 k0Var5 = this.f31342j;
        if (k0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
            k0Var5 = null;
        }
        new com.hyprmx.android.sdk.footer.e(this, this, bVar, footerFragment, false, k0Var5.f31407b);
        com.hyprmx.android.sdk.api.data.s sVar2 = this.f31341i;
        if (sVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiComponents");
            sVar2 = null;
        }
        com.hyprmx.android.sdk.api.data.t tVar = sVar2.f31528b;
        TextView textView = this.f31335c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        textView.setText(tVar.f31529a);
        TextView textView2 = this.f31335c;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView2 = null;
        }
        textView2.setTextSize(tVar.f31530b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Button button = this.f31336d;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            button = null;
        }
        button.setLayoutParams(layoutParams);
        Button button2 = this.f31336d;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            button2 = null;
        }
        int i12 = (int) ((10 * this.f31344l) + 0.5f);
        button2.setPadding(i12, i12, i12, i12);
        ScrollView scrollView = this.f31334b;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        scrollView.setVisibility(0);
        ProgressBar progressBar = this.f31337e;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            progressBar = null;
        }
        progressBar.setVisibility(8);
        View viewFindViewById5 = findViewById(R.id.hyprmx_info_background);
        View rootView = viewFindViewById5 != null ? viewFindViewById5.getRootView() : null;
        if (rootView != null) {
            i1.a(rootView, WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.systemBars());
        }
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "onBackPressedDispatcher");
        OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, null, false, new p0(this), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        k0 k0Var;
        try {
            if (!this.f31347o && !this.f31345m) {
                k0 k0Var2 = this.f31342j;
                if (k0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
                    k0Var = null;
                } else {
                    k0Var = k0Var2;
                }
                k0Var.getClass();
                BuildersKt__Builders_commonKt.launch$default(k0Var, null, null, new h0(k0Var, false, null), 3, null);
            }
        } catch (Exception unused) {
            HyprMXLog.e("Error cleaning up required info activity.");
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        DatePickerDialog datePickerDialog = this.f31343k;
        if (datePickerDialog != null) {
            datePickerDialog.dismiss();
        }
        super.onStop();
    }

    public static final void a(final HyprMXRequiredInformationActivity this$0, com.hyprmx.android.sdk.api.data.p requirement, final EditText editText, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(requirement, "$requirement");
        Intrinsics.checkNotNullParameter(editText, "$editText");
        DatePickerDialog.OnDateSetListener delegate = new DatePickerDialog.OnDateSetListener() { // from class: v4.e
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
                HyprMXRequiredInformationActivity.a(this.f82849a, editText, datePicker, i10, i11, i12);
            }
        };
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        n0 n0Var = new n0(delegate);
        l0 l0Var = this$0.f31338f;
        l0 l0Var2 = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
            l0Var = null;
        }
        int i10 = l0Var.f31413a;
        l0 l0Var3 = this$0.f31338f;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
            l0Var3 = null;
        }
        int i11 = l0Var3.f31414b;
        l0 l0Var4 = this$0.f31338f;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
        } else {
            l0Var2 = l0Var4;
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(this$0, n0Var, i10, i11, l0Var2.f31415c);
        this$0.f31343k = datePickerDialog;
        Intrinsics.checkNotNull(datePickerDialog);
        datePickerDialog.setTitle(requirement.a());
        if (!this$0.isFinishing()) {
            DatePickerDialog datePickerDialog2 = this$0.f31343k;
            Intrinsics.checkNotNull(datePickerDialog2);
            datePickerDialog2.show();
        }
        DatePickerDialog datePickerDialog3 = this$0.f31343k;
        Intrinsics.checkNotNull(datePickerDialog3);
        n0Var.a(datePickerDialog3);
    }

    public static final void a(HyprMXRequiredInformationActivity this$0, EditText editText, DatePicker datePicker, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$editText");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        Calendar calendar = this$0.f31339g;
        l0 l0Var = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar = null;
        }
        calendar.clear();
        Calendar calendar2 = this$0.f31339g;
        if (calendar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar2 = null;
        }
        calendar2.set(i10, i11, i12);
        Calendar calendar3 = this$0.f31339g;
        if (calendar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendar");
            calendar3 = null;
        }
        editText.setText(simpleDateFormat.format(calendar3.getTime()));
        l0 l0Var2 = this$0.f31338f;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
            l0Var2 = null;
        }
        l0Var2.f31413a = i10;
        l0 l0Var3 = this$0.f31338f;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
            l0Var3 = null;
        }
        l0Var3.f31414b = i11;
        l0 l0Var4 = this$0.f31338f;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("datePickerDate");
        } else {
            l0Var = l0Var4;
        }
        l0Var.f31415c = i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0134, code lost:
    
        com.hyprmx.android.sdk.utility.HyprMXLog.v("RequiredInformation not entered: " + r1.getName());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity r12, java.util.List r13, android.view.View r14) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.a(com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity, java.util.List, android.view.View):void");
    }
}
