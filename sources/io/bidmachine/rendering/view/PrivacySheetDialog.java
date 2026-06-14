package io.bidmachine.rendering.view;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import io.bidmachine.rendering.R$style;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.IntentUtilsKt;
import io.bidmachine.util.UtilsKt;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PrivacySheetDialog extends Dialog {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f64715c = new d(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static WeakReference f64716e = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrivacySheetParams f64717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f64718b;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        public final void a() {
            PrivacySheetDialog.this.dismiss();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return m.f77947a;
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f64720a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.f64720a = context;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.view.privacy.b invoke() {
            return new io.bidmachine.rendering.internal.view.privacy.b(this.f64720a);
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PrivacySheetParams.Action f64722b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PrivacySheetParams.Action action) {
            super(0);
            this.f64722b = action;
        }

        public final void a() {
            PrivacySheetDialog.this.d(this.f64722b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return m.f77947a;
        }
    }

    public static final class d {
        public /* synthetic */ d(l lVar) {
            this();
        }

        @NotNull
        public final PrivacySheetDialog show(@NotNull Context context, @NotNull PrivacySheetParams privacySheetParams) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(privacySheetParams, "privacySheetParams");
            PrivacySheetDialog privacySheetDialog = (PrivacySheetDialog) PrivacySheetDialog.f64716e.get();
            if (privacySheetDialog != null && privacySheetDialog.isShowing()) {
                if (Intrinsics.areEqual(privacySheetDialog.f64717a, privacySheetParams)) {
                    return privacySheetDialog;
                }
                privacySheetDialog.dismiss();
            }
            PrivacySheetDialog privacySheetDialog2 = new PrivacySheetDialog(context, privacySheetParams, null);
            PrivacySheetDialog.f64716e = new WeakReference(privacySheetDialog2);
            try {
                privacySheetDialog2.show();
            } catch (Throwable th) {
                n.b(th);
            }
            return privacySheetDialog2;
        }

        private d() {
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PrivacySheetParams.ActionType.values().length];
            try {
                iArr[PrivacySheetParams.ActionType.REDIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacySheetParams.ActionType.COPY_TO_CLIPBOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ PrivacySheetDialog(Context context, PrivacySheetParams privacySheetParams, l lVar) {
        this(context, privacySheetParams);
    }

    private final io.bidmachine.rendering.internal.view.privacy.b a() {
        return (io.bidmachine.rendering.internal.view.privacy.b) this.f64718b.getValue();
    }

    private final Object b(String str) {
        try {
            Result.a aVar = Result.f77513a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ClipboardManager clipboardManager = UtilsKt.getClipboardManager(context);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", str));
            }
            return Result.m8231constructorimpl(m.f77947a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void c(Window window) {
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(PrivacySheetParams.Action action) {
        String data = action.getData();
        int i10 = e.$EnumSwitchMapping$0[action.getType().ordinal()];
        if (i10 == 1) {
            f(data);
        } else {
            if (i10 != 2) {
                return;
            }
            b(data);
        }
    }

    private final void e(PrivacySheetParams privacySheetParams) {
        io.bidmachine.rendering.internal.view.privacy.b bVarA = a();
        bVarA.a();
        bVarA.setTitle(privacySheetParams.getTitle());
        bVarA.setSubtitle(privacySheetParams.getSubtitle());
        for (PrivacySheetParams.Action action : privacySheetParams.getActions()) {
            Bitmap icon = action.getIcon();
            bVarA.a(action.getTitle(), icon != null ? new BitmapDrawable(bVarA.getResources(), icon) : null, new c(action));
        }
    }

    private final Object f(String str) {
        try {
            Result.a aVar = Result.f77513a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return Result.m8231constructorimpl(Boolean.valueOf(IntentUtilsKt.openUrl(context, str)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    @NotNull
    public static final PrivacySheetDialog show(@NotNull Context context, @NotNull PrivacySheetParams privacySheetParams) {
        return f64715c.show(context, privacySheetParams);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        io.bidmachine.rendering.internal.view.privacy.b bVarA = a();
        bVarA.setOnCloseClickListener(new a());
        setContentView(bVarA);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            c(window);
        }
        e(this.f64717a);
    }

    private PrivacySheetDialog(Context context, PrivacySheetParams privacySheetParams) {
        super(context, R$style.f63545a);
        this.f64717a = privacySheetParams;
        this.f64718b = g.lazy(new b(context));
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
    }
}
