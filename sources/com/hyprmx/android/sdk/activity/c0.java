package com.hyprmx.android.sdk.activity;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.activity.c0;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f31365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31366b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar, boolean z10) {
        super(2, cVar);
        this.f31365a = z10;
        this.f31366b = hyprMXBaseViewController;
    }

    public static final void a(HyprMXBaseViewController hyprMXBaseViewController, View view) {
        hyprMXBaseViewController.f31318m.p();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c0(this.f31366b, cVar, this.f31365a);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!this.f31365a) {
            View friendlyObstruction = this.f31366b.D().findViewById(R.id.hyprmx_custom_close);
            if (friendlyObstruction != null) {
                HyprMXBaseViewController hyprMXBaseViewController = this.f31366b;
                hyprMXBaseViewController.D().removeView(friendlyObstruction);
                com.hyprmx.android.sdk.om.a aVar = hyprMXBaseViewController.f31311f;
                if (aVar != null) {
                    Intrinsics.checkNotNullParameter(friendlyObstruction, "friendlyObstruction");
                    try {
                        com.hyprmx.android.sdk.om.c cVar = aVar.f32015c;
                        if (cVar != null) {
                            cVar.a(friendlyObstruction);
                        }
                    } catch (IllegalArgumentException e10) {
                        HyprMXLog.e("Error removing registered obstruction with error msg - " + e10.getLocalizedMessage());
                    }
                }
            }
        } else {
            if (this.f31366b.D().findViewById(R.id.hyprmx_custom_close) != null) {
                HyprMXLog.d("Custom close already enabled.");
                return kotlin.m.f77947a;
            }
            View friendlyObstruction2 = new View(this.f31366b.f31306a);
            friendlyObstruction2.setId(R.id.hyprmx_custom_close);
            final HyprMXBaseViewController hyprMXBaseViewController2 = this.f31366b;
            friendlyObstruction2.setOnClickListener(new View.OnClickListener() { // from class: v4.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c0.a(hyprMXBaseViewController2, view);
                }
            });
            Context baseContext = this.f31366b.f31306a.getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "activity.baseContext");
            int iA = com.hyprmx.android.sdk.utility.z.a(1, baseContext);
            Context baseContext2 = this.f31366b.f31306a.getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext2, "activity.baseContext");
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA, com.hyprmx.android.sdk.utility.z.a(1, baseContext2));
            layoutParams.addRule(10);
            layoutParams.addRule(11);
            layoutParams.setMargins(0, com.hyprmx.android.sdk.utility.z.a(15, this.f31366b.f31306a), com.hyprmx.android.sdk.utility.z.a(15, this.f31366b.f31306a), 0);
            this.f31366b.D().addView(friendlyObstruction2, layoutParams);
            com.hyprmx.android.sdk.om.a aVar2 = this.f31366b.f31311f;
            if (aVar2 != null) {
                com.iab.omid.library.jungroup.adsession.h purpose = com.iab.omid.library.jungroup.adsession.h.CLOSE_AD;
                Intrinsics.checkNotNullParameter(friendlyObstruction2, "friendlyObstruction");
                Intrinsics.checkNotNullParameter(purpose, "purpose");
                try {
                    com.hyprmx.android.sdk.om.c cVar2 = aVar2.f32015c;
                    if (cVar2 != null) {
                        Intrinsics.checkNotNullParameter(friendlyObstruction2, "friendlyObstruction");
                        Intrinsics.checkNotNullParameter(purpose, "purpose");
                        try {
                            com.iab.omid.library.jungroup.adsession.b bVar = cVar2.f32021c;
                            if (bVar != null) {
                                bVar.a(friendlyObstruction2);
                            }
                        } catch (IllegalArgumentException e11) {
                            HyprMXLog.e("Error registering obstruction with error msg - " + e11.getLocalizedMessage());
                        }
                    }
                } catch (IllegalArgumentException e12) {
                    HyprMXLog.e("Error registering obstruction with error msg - " + e12.getLocalizedMessage());
                }
            }
        }
        return kotlin.m.f77947a;
    }
}
