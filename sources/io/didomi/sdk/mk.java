package io.didomi.sdk;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.f9;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class mk {

    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f66645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f66646b;

        public a(TextView textView, boolean z10) {
            this.f66645a = textView;
            this.f66646b = z10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            f9 f9VarA = mk.a(this.f66645a, this.f66646b);
            if (f9VarA == null) {
                return;
            }
            this.f66645a.setText(f9VarA.c());
            TextView textView = this.f66645a;
            textView.post(new b(textView, f9VarA));
        }
    }

    static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f66647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f9 f66648b;

        b(TextView textView, f9 f9Var) {
            this.f66647a = textView;
            this.f66648b = f9Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mk.a(this.f66647a, this.f66648b);
            TextView textView = this.f66647a;
            textView.setLineSpacing(textView.getLineSpacingExtra(), this.f66647a.getLineSpacingMultiplier() - 0.06f);
        }
    }

    public static final void a(@NotNull TextView textView, @NotNull f9 parameters) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(parameters.b());
        int iA = parameters.d() ? a(textView) - 3 : a(textView);
        for (f9.a aVar : parameters.a()) {
            int iMax = Math.max(1, (int) Math.floor((iA - (textView.getLayout().getLineWidth(aVar.b()) + aVar.a())) / (aVar.c().size() - 1)));
            int i10 = 0;
            ColorDrawable colorDrawable = new ColorDrawable(0);
            colorDrawable.setBounds(0, 0, iMax, 1);
            for (Object obj : aVar.c()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (i10 == kotlin.collections.b0.getLastIndex(aVar.c())) {
                    spannableStringBuilder = spannableStringBuilder.replace(iIntValue, iIntValue + 1, (CharSequence) "\n");
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilder, "replace(...)");
                } else {
                    spannableStringBuilder.setSpan(Build.VERSION.SDK_INT >= 29 ? new ImageSpan(colorDrawable, 2) : new ImageSpan(colorDrawable), iIntValue, iIntValue + 1, 18);
                }
                i10 = i11;
            }
        }
        textView.setText(spannableStringBuilder);
    }

    public static final void b(@NotNull TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.addOnLayoutChangeListener(new a(textView, z10));
    }

    @Nullable
    public static final f9 a(@NotNull TextView textView, boolean z10) {
        String str;
        int spanEnd;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence text = textView.getText();
        Object obj = null;
        if (text == null || kotlin.text.j.isBlank(text) || textView.getLineCount() == 1) {
            return null;
        }
        CharSequence text2 = textView.getText();
        Spanned spanned = text2 instanceof Spanned ? (Spanned) text2 : null;
        if (spanned == null) {
            return null;
        }
        int iA = a(textView);
        ArrayList arrayList = new ArrayList();
        int lineCount = textView.getLineCount();
        boolean z11 = false;
        String str2 = "";
        int i10 = 0;
        while (i10 < lineCount) {
            float lineWidth = textView.getLayout().getLineWidth(i10);
            int lineStart = textView.getLayout().getLineStart(i10);
            CharSequence charSequenceSubSequence = spanned.subSequence(lineStart, textView.getLayout().getLineEnd(i10));
            if (i10 < textView.getLineCount() - 1 && !kotlin.text.j.endsWith$default(charSequenceSubSequence, "\n", z11, 2, obj) && !a(charSequenceSubSequence) && lineWidth < iA) {
                ArrayList arrayList2 = new ArrayList();
                for (int iIndexOf$default = kotlin.text.j.indexOf$default(charSequenceSubSequence, " ", 0, false, 6, (Object) null); iIndexOf$default >= 0; iIndexOf$default = kotlin.text.j.indexOf$default(charSequenceSubSequence, " ", iIndexOf$default + 1, false, 4, (Object) null)) {
                    arrayList2.add(Integer.valueOf(lineStart + iIndexOf$default));
                }
                if (charSequenceSubSequence instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequenceSubSequence;
                    Object[] spans = spannable.getSpans(z11 ? 1 : 0, charSequenceSubSequence.length(), StyleSpan.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    ArrayList arrayList3 = new ArrayList();
                    int length = spans.length;
                    for (int i11 = z11 ? 1 : 0; i11 < length; i11++) {
                        Object obj2 = spans[i11];
                        if (((StyleSpan) obj2).getStyle() == 1) {
                            arrayList3.add(obj2);
                        }
                    }
                    int size = arrayList3.size();
                    int i12 = 0;
                    spanEnd = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList3.get(i12);
                        i12++;
                        StyleSpan styleSpan = (StyleSpan) obj3;
                        spanEnd += spannable.getSpanEnd(styleSpan) - spannable.getSpanStart(styleSpan);
                    }
                } else {
                    spanEnd = 0;
                }
                arrayList.add(new f9.a(i10, arrayList2, spanEnd));
                z11 = false;
                str = str2 + kotlin.collections.b0.joinToString$default(new Regex("\\s+").split(kotlin.text.j.trim(charSequenceSubSequence), 0), "", null, "\n", 0, null, null, 58, null);
            } else {
                str = str2 + ((Object) kotlin.text.j.trim(charSequenceSubSequence)) + "\n";
            }
            str2 = str;
            i10++;
            obj = null;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new f9(arrayList, spanned, str2, z10);
    }

    public static final int a(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return (textView.getMeasuredWidth() - textView.getPaddingEnd()) - textView.getPaddingStart();
    }

    public static final boolean a(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new Regex("^(•|\\d+\\.)\\s.+").matches(charSequence);
    }
}
