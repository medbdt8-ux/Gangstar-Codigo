package io.didomi.sdk;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class nk {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66940a;

        static {
            int[] iArr = new int[u2.values().length];
            try {
                iArr[u2.f67942a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u2.f67943b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u2.f67944c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u2.f67945d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[u2.f67946e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[u2.f67947f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f66940a = iArr;
        }
    }

    public static final void a(@NotNull TextView textView, @NotNull u2 type, @NotNull ok themeProvider) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        switch (a.f66940a[type.ordinal()]) {
            case 1:
                a(textView, themeProvider.h().b(), themeProvider.h().c());
                textView.setTextColor(themeProvider.h().d());
                textView.setTextSize(themeProvider.h().e());
                textView.setTypeface(themeProvider.h().c());
                if (themeProvider.v()) {
                    textView.setLinkTextColor(themeProvider.f());
                }
                break;
            case 2:
                a(textView, themeProvider.h().j(), themeProvider.h().k());
                textView.setTextColor(themeProvider.h().l());
                textView.setTextSize(themeProvider.h().m());
                textView.setTypeface(themeProvider.h().k());
                break;
            case 3:
                a(textView, themeProvider.i().b(), themeProvider.i().g());
                textView.setTextColor(themeProvider.i().e());
                textView.setTextSize(themeProvider.i().f());
                textView.setTypeface(themeProvider.i().g());
                if (themeProvider.v()) {
                    textView.setLinkTextColor(themeProvider.f());
                }
                break;
            case 4:
                a(textView, themeProvider.i().l(), themeProvider.i().m());
                textView.setTextColor(themeProvider.i().p());
                textView.setTextSize(themeProvider.i().q());
                textView.setTypeface(themeProvider.i().m());
                break;
            case 5:
                textView.setTextColor(themeProvider.j());
                break;
            case 6:
                textView.setTextColor(themeProvider.r());
                break;
        }
    }

    public static final void a(@NotNull final TextView textView, @NotNull lk theme) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(theme, "theme");
        final GradientDrawable gradientDrawableA = theme.a();
        if (gradientDrawableA != null) {
            textView.post(new Runnable() { // from class: io.didomi.sdk.zp
                @Override // java.lang.Runnable
                public final void run() {
                    nk.a(textView, gradientDrawableA);
                }
            });
        }
        textView.setTextColor(theme.b());
        Typeface typefaceC = theme.c();
        if (typefaceC != null) {
            textView.setTypeface(typefaceC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TextView this_applyTheme, GradientDrawable it) {
        Intrinsics.checkNotNullParameter(this_applyTheme, "$this_applyTheme");
        Intrinsics.checkNotNullParameter(it, "$it");
        this_applyTheme.setBackground(it);
    }

    private static final void a(TextView textView, n.h.c.a aVar, Typeface typeface) {
        textView.setGravity(aVar.b());
        if (aVar == n.h.c.a.f66852g) {
            mk.b(textView, typeface != null);
        }
    }
}
