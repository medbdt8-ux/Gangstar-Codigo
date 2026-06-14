package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class CustomProgressDialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static CustomProgressDialog f19413b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f19414a;

    class a implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f19415a;

        a(boolean z10) {
            this.f19415a = z10;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            return !this.f19415a;
        }
    }

    class b implements DialogInterface.OnKeyListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            return true;
        }
    }

    static class c extends Dialog {

        class a implements View.OnApplyWindowInsetsListener {
            a() {
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return windowInsets.consumeSystemWindowInsets();
            }
        }

        public c(@NonNull Context context) {
            super(context, R.style.f19711b);
            getWindow().getDecorView().setBackgroundResource(R.color.f19554a);
            getWindow().getDecorView().setOnApplyWindowInsetsListener(new a());
        }
    }

    private Pair a(Context context) {
        int iHeight;
        int iWidth;
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = ((Activity) context).getWindowManager().getCurrentWindowMetrics().getBounds();
            iHeight = bounds.height();
            iWidth = bounds.width();
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i10 = displayMetrics.heightPixels;
            int i11 = displayMetrics.widthPixels;
            iHeight = i10;
            iWidth = i11;
        }
        return new Pair(Integer.valueOf(iHeight), Integer.valueOf(iWidth));
    }

    private void b(Context context, ConstraintLayout constraintLayout, int i10) {
        Pair pairA = a(context);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        if (i10 == R.id.f19567g) {
            if (context.getResources().getConfiguration().orientation == 1) {
                constraintSet.constrainHeight(R.id.f19567g, ((Integer) pairA.first).intValue() / 4);
                constraintSet.constrainWidth(R.id.f19567g, ((Integer) pairA.first).intValue() / 4);
            } else {
                constraintSet.constrainHeight(R.id.f19567g, ((Integer) pairA.second).intValue() / 4);
                constraintSet.constrainWidth(R.id.f19567g, ((Integer) pairA.second).intValue() / 4);
            }
        } else if (i10 == R.id.f19569i) {
            if (context.getResources().getConfiguration().orientation == 1) {
                constraintSet.constrainHeight(R.id.f19569i, ((Integer) pairA.first).intValue() / 12);
            } else {
                constraintSet.constrainHeight(R.id.f19569i, ((Integer) pairA.second).intValue() / 12);
            }
        }
        constraintSet.applyTo(constraintLayout);
    }

    public static CustomProgressDialog getInstance() {
        if (f19413b == null) {
            f19413b = new CustomProgressDialog();
        }
        return f19413b;
    }

    public void hideProgress() {
        c cVar = this.f19414a;
        if (cVar != null) {
            cVar.dismiss();
            this.f19414a = null;
        }
    }

    public void showProgress(Context context, String str, String str2, boolean z10) {
        View viewInflate = ((Activity) context).getLayoutInflater().inflate(R.layout.f19598l, (ViewGroup) null);
        b(context, (ConstraintLayout) viewInflate.findViewById(R.id.f19571k), R.id.f19569i);
        b(context, (ConstraintLayout) viewInflate.findViewById(R.id.f19566f), R.id.f19567g);
        ((CardView) viewInflate.findViewById(R.id.f19567g)).setCardBackgroundColor(Color.parseColor("#70000000"));
        ((ProgressBar) viewInflate.findViewById(R.id.f19569i)).getIndeterminateDrawable().setColorFilter(ContextCompat.getColor(context, R.color.f19555b), PorterDuff.Mode.SRC_ATOP);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f19570j);
        textView.setText(str);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.f19568h);
        textView2.setText(str2);
        Pair pairA = a(context);
        if (context.getResources().getConfiguration().orientation == 1) {
            textView.setTextSize(0, ((Integer) pairA.first).intValue() / 50.0f);
            textView2.setTextSize(0, ((Integer) pairA.first).intValue() / 50.0f);
        } else {
            textView.setTextSize(0, ((Integer) pairA.second).intValue() / 50.0f);
            textView2.setTextSize(0, ((Integer) pairA.second).intValue() / 50.0f);
        }
        c cVar = new c(context);
        this.f19414a = cVar;
        cVar.setContentView(viewInflate);
        this.f19414a.setCancelable(z10);
        this.f19414a.setOnKeyListener(new a(z10));
        this.f19414a.show();
    }

    public void showProgress(Context context, String str) {
        View viewInflate = ((Activity) context).getLayoutInflater().inflate(R.layout.f19598l, (ViewGroup) null);
        b(context, (ConstraintLayout) viewInflate.findViewById(R.id.f19571k), R.id.f19569i);
        b(context, (ConstraintLayout) viewInflate.findViewById(R.id.f19566f), R.id.f19567g);
        ((CardView) viewInflate.findViewById(R.id.f19567g)).setCardBackgroundColor(Color.parseColor("#70000000"));
        ((ProgressBar) viewInflate.findViewById(R.id.f19569i)).getIndeterminateDrawable().setColorFilter(ContextCompat.getColor(context, R.color.f19555b), PorterDuff.Mode.SRC_ATOP);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f19570j);
        textView.setText(str);
        Pair pairA = a(context);
        if (context.getResources().getConfiguration().orientation == 1) {
            textView.setTextSize(0, ((Integer) pairA.first).intValue() / 50.0f);
        } else {
            textView.setTextSize(0, ((Integer) pairA.second).intValue() / 50.0f);
        }
        c cVar = new c(context);
        this.f19414a = cVar;
        cVar.setContentView(viewInflate);
        this.f19414a.setCancelable(false);
        this.f19414a.setOnKeyListener(new b());
        this.f19414a.show();
    }
}
