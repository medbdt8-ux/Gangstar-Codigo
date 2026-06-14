package com.hyprmx.android.sdk.header;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController;
import com.hyprmx.android.sdk.header.WebTrafficHeaderFragment;
import com.hyprmx.android.sdk.utility.g1;
import com.hyprmx.android.sdk.utility.z;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class WebTrafficHeaderFragment extends Fragment implements e {
    private ImageView closeButton;
    private TextView countDownText;
    private RelativeLayout finishButton;
    private ImageView finishButtonChevron;
    private TextView finishButtonText;
    public View header;
    private LinearLayout headerContainer;
    private RelativeLayout nextButton;
    private ImageView nextButtonChevron;
    private TextView nextButtonText;
    private LinearLayout pageCountIndicator;

    @NotNull
    private final ArrayList<View> pageCountLines = new ArrayList<>();
    public d presenter;
    private ProgressBar spinner;
    private TextView titleTextView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3$lambda$0(WebTrafficHeaderFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((HyprMXWebTrafficViewController) ((f) this$0.m4830getPresenter()).f31916c).f31318m.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3$lambda$1(WebTrafficHeaderFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((HyprMXWebTrafficViewController) ((f) this$0.m4830getPresenter()).f31916c).f31318m.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3$lambda$2(WebTrafficHeaderFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((HyprMXWebTrafficViewController) ((f) this$0.m4830getPresenter()).f31916c).f31318m.n();
    }

    public void disableCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            imageView = null;
        }
        imageView.setEnabled(false);
    }

    public void enableCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            imageView = null;
        }
        imageView.setEnabled(true);
    }

    @NotNull
    public final View getHeader() {
        View view = this.header;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("header");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getPresenter, reason: merged with bridge method [inline-methods] */
    public d m4830getPresenter() {
        d dVar = this.presenter;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hideCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            imageView = null;
        }
        imageView.setVisibility(8);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hideCountDown() {
        TextView textView = this.countDownText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownText");
            textView = null;
        }
        textView.setVisibility(8);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hideFinishButton() {
        RelativeLayout relativeLayout = this.finishButton;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hideNextButton() {
        RelativeLayout relativeLayout = this.nextButton;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hidePageCount() {
        LinearLayout linearLayout = this.pageCountIndicator;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCountIndicator");
            linearLayout = null;
        }
        linearLayout.setVisibility(4);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void hideProgressSpinner() {
        ProgressBar progressBar = this.spinner;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinner");
            progressBar = null;
        }
        progressBar.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.hyprmx_header, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…header, container, false)");
        setHeader(viewInflate);
        View header = getHeader();
        View viewFindViewById = header.findViewById(R.id.hyprmx_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.hyprmx_header)");
        this.headerContainer = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = header.findViewById(R.id.hyprmx_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.hyprmx_title)");
        this.titleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = header.findViewById(R.id.hyprmx_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.hyprmx_close_button)");
        this.closeButton = (ImageView) viewFindViewById3;
        View viewFindViewById4 = header.findViewById(R.id.hyprmx_next_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.hyprmx_next_container)");
        this.nextButton = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = header.findViewById(R.id.hyprmx_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.hyprmx_next)");
        this.nextButtonText = (TextView) viewFindViewById5;
        View viewFindViewById6 = header.findViewById(R.id.hyprmx_next_chevron);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(R.id.hyprmx_next_chevron)");
        this.nextButtonChevron = (ImageView) viewFindViewById6;
        View viewFindViewById7 = header.findViewById(R.id.hyprmx_finish);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(R.id.hyprmx_finish)");
        this.finishButtonText = (TextView) viewFindViewById7;
        View viewFindViewById8 = header.findViewById(R.id.hyprmx_finish_chevron);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(R.id.hyprmx_finish_chevron)");
        this.finishButtonChevron = (ImageView) viewFindViewById8;
        View viewFindViewById9 = header.findViewById(R.id.hyprmx_finish_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(R.id.hyprmx_finish_container)");
        this.finishButton = (RelativeLayout) viewFindViewById9;
        View viewFindViewById10 = header.findViewById(R.id.hyprmx_countdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(R.id.hyprmx_countdown)");
        this.countDownText = (TextView) viewFindViewById10;
        RelativeLayout relativeLayout = this.finishButton;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: y4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebTrafficHeaderFragment.onCreateView$lambda$3$lambda$0(this.f83350a, view);
            }
        });
        ImageView imageView = this.closeButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: y4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebTrafficHeaderFragment.onCreateView$lambda$3$lambda$1(this.f83351a, view);
            }
        });
        RelativeLayout relativeLayout3 = this.nextButton;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: y4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebTrafficHeaderFragment.onCreateView$lambda$3$lambda$2(this.f83352a, view);
            }
        });
        View viewFindViewById11 = header.findViewById(R.id.hyprmx_progress_spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(R.id.hyprmx_progress_spinner)");
        this.spinner = (ProgressBar) viewFindViewById11;
        View viewFindViewById12 = getHeader().findViewById(R.id.hyprmx_page_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "header.findViewById(R.id.hyprmx_page_count)");
        this.pageCountIndicator = (LinearLayout) viewFindViewById12;
        return getHeader();
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setBackgroundColor(int i10) {
        LinearLayout linearLayout = this.headerContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
            linearLayout = null;
        }
        linearLayout.setBackgroundColor(i10);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setCountDown(@NotNull String countDown) {
        Intrinsics.checkNotNullParameter(countDown, "countDown");
        TextView textView = this.countDownText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownText");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = this.countDownText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownText");
        } else {
            textView2 = textView3;
        }
        textView2.setText(g1.a(countDown));
    }

    public final void setHeader(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.header = view;
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setMinHeight(int i10) {
        LinearLayout linearLayout = this.headerContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerContainer");
            linearLayout = null;
        }
        linearLayout.setMinimumHeight(z.a(i10, getContext()));
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setPageCount(int i10, int i11) {
        LinearLayout linearLayout = this.pageCountIndicator;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCountIndicator");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        this.pageCountLines.clear();
        LinearLayout linearLayout2 = this.pageCountIndicator;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageCountIndicator");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(0);
        for (int i12 = 0; i12 < i10; i12++) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                LayoutInflater layoutInflater = activity.getLayoutInflater();
                int i13 = R.layout.hyprmx_page_count_indicator;
                LinearLayout linearLayout3 = this.pageCountIndicator;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageCountIndicator");
                    linearLayout3 = null;
                }
                View viewFindViewById = layoutInflater.inflate(i13, linearLayout3).findViewById(R.id.page_count_line);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.page_count_line)");
                viewFindViewById.setBackgroundColor(i11);
                viewFindViewById.setId(i12);
                this.pageCountLines.add(viewFindViewById);
            }
        }
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setPageCountState(int i10, int i11) {
        if (i10 < this.pageCountLines.size()) {
            this.pageCountLines.get(i10).setBackgroundColor(i11);
        }
    }

    @Override // com.hyprmx.android.sdk.mvp.a
    public void setPresenter(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.presenter = dVar;
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void setTitleText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.titleTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView = null;
        }
        textView.setText(g1.a(text));
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void showCloseButton(int i10) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImageView imageView = null;
            Drawable drawable = ResourcesCompat.getDrawable(activity.getResources(), R.drawable.hyprmx_close_button, null);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = this.closeButton;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
                imageView2 = null;
            }
            imageView2.setImageDrawable(drawable);
            ImageView imageView3 = this.closeButton;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.CLOSE_BUTTON);
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(0);
        }
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void showFinishButton(@NotNull String text, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(text, "text");
        RelativeLayout relativeLayout = this.finishButton;
        ImageView imageView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        TextView textView = this.finishButtonText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButtonText");
            textView = null;
        }
        textView.setText(g1.a(text));
        RelativeLayout relativeLayout2 = this.finishButton;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout2 = null;
        }
        Drawable drawableMutate = relativeLayout2.getBackground().mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableMutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        RelativeLayout relativeLayout3 = this.finishButton;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout3 = null;
        }
        relativeLayout3.setMinimumWidth(z.a(i13, getContext()));
        RelativeLayout relativeLayout4 = this.finishButton;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButton");
            relativeLayout4 = null;
        }
        relativeLayout4.setMinimumHeight(z.a(i12, getContext()));
        ImageView imageView2 = this.finishButtonChevron;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finishButtonChevron");
        } else {
            imageView = imageView2;
        }
        imageView.setColorFilter(i11, mode);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void showNextButton(@NotNull String text, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(text, "text");
        RelativeLayout relativeLayout = this.nextButton;
        ImageView imageView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        TextView textView = this.nextButtonText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButtonText");
            textView = null;
        }
        textView.setText(g1.a(text));
        RelativeLayout relativeLayout2 = this.nextButton;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            relativeLayout2 = null;
        }
        Drawable drawableMutate = relativeLayout2.getBackground().mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableMutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        RelativeLayout relativeLayout3 = this.nextButton;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            relativeLayout3 = null;
        }
        relativeLayout3.setMinimumHeight(z.a(i12, getContext()));
        RelativeLayout relativeLayout4 = this.nextButton;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButton");
            relativeLayout4 = null;
        }
        relativeLayout4.setMinimumWidth(z.a(i13, getContext()));
        ImageView imageView2 = this.nextButtonChevron;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextButtonChevron");
        } else {
            imageView = imageView2;
        }
        imageView.setColorFilter(i11, mode);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void showProgressSpinner() {
        ProgressBar progressBar = this.spinner;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinner");
            progressBar = null;
        }
        progressBar.setVisibility(0);
    }

    @Override // com.hyprmx.android.sdk.header.e
    public void showProgressSpinner(int i10) {
        ProgressBar progressBar = this.spinner;
        ProgressBar progressBar2 = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinner");
            progressBar = null;
        }
        progressBar.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        ProgressBar progressBar3 = this.spinner;
        if (progressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinner");
        } else {
            progressBar2 = progressBar3;
        }
        progressBar2.setVisibility(0);
    }
}
