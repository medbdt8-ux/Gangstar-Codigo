package com.hyprmx.android.sdk.jsAlertDialog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.jsAlertDialog.e;
import com.hyprmx.android.sdk.utility.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f31968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AlertDialog f31969b;

    public final void a(AppCompatActivity context, String str, String message, List buttonTexts) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonTexts, "buttonTexts");
        ArrayList arrayList = new ArrayList();
        AlertDialog.Builder message2 = new AlertDialog.Builder(context).setTitle(str).setMessage(message);
        int i10 = 0;
        this.f31969b = message2.setCancelable(false).create();
        for (Object obj : buttonTexts) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                b0.throwIndexOverflow();
            }
            final String str2 = (String) obj;
            if (i10 < 3) {
                k kVar = new k(new DialogInterface.OnClickListener() { // from class: z4.a
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i12) {
                        e.a(this.f83538a, str2, dialogInterface, i12);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(kVar, "wrap { dialog, _ ->\n    …sed(buttonName)\n        }");
                arrayList.add(kVar);
                AlertDialog alertDialog = this.f31969b;
                Intrinsics.checkNotNull(alertDialog);
                alertDialog.setButton((-i10) - 1, str2, kVar);
            }
            i10 = i11;
        }
        AlertDialog alertDialog2 = this.f31969b;
        Intrinsics.checkNotNull(alertDialog2);
        alertDialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: z4.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                e.a(this.f83540a, dialogInterface);
            }
        });
        AlertDialog alertDialog3 = this.f31969b;
        Intrinsics.checkNotNull(alertDialog3);
        alertDialog3.show();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((k) it.next()).a(this.f31969b);
        }
        d dVar = this.f31968a;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            dVar = null;
        }
        ((HyprMXBaseViewController) dVar.f31966c).f31323r.b();
    }

    @Override // com.hyprmx.android.sdk.mvp.a
    public final void setPresenter(Object obj) {
        d dVar = (d) obj;
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.f31968a = dVar;
    }

    public static final void a(e this$0, String name, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "$buttonName");
        dialogInterface.dismiss();
        d dVar = this$0.f31968a;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            dVar = null;
        }
        dVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        String str = (String) dVar.f31967d.get(name);
        if (str == null || str.length() <= 0) {
            return;
        }
        dVar.f31965b.c(str);
    }

    public static final void a(e this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        d dVar = null;
        this$0.f31969b = null;
        d dVar2 = this$0.f31968a;
        if (dVar2 != null) {
            dVar = dVar2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        }
        ((HyprMXBaseViewController) dVar.f31966c).f31323r.d();
    }
}
