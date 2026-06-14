package com.moloco.sdk.internal.publisher.nativead.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@SuppressLint({"ViewConstructor"})
public final class c extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48854a = new a(null);

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ c(Context context, Uri uri, h0 h0Var, oc.a aVar, l0 l0Var, i0 i0Var, int i10, l lVar) {
        this(context, uri, h0Var, aVar, (i10 & 16) != 0 ? a.h.f49611a.f() : l0Var, (i10 & 32) != 0 ? j.a() : i0Var);
    }

    public static final void a(oc.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static final m a(i0 i0Var, a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        i0Var.a(button);
        return m.f77947a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, @NotNull Uri imageUri, @NotNull h0 watermark, @Nullable final oc.a aVar, @NotNull l0 externalLinkHandler, @NotNull final i0 buttonTracker) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(buttonTracker, "buttonTracker");
        ImageView imageView = new ImageView(context);
        imageView.setImageURI(imageUri);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.moloco.sdk.internal.publisher.nativead.ui.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.a(aVar, view);
            }
        });
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(externalLinkHandler, context, null, 0, 12, null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(20);
        bVar.setPadding(16, 0, 0, 16);
        bVar.setOnButtonRenderedListener(new oc.l() { // from class: com.moloco.sdk.internal.publisher.nativead.ui.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return c.a(buttonTracker, (a.AbstractC0733a.c) obj);
            }
        });
        bVar.setLayoutParams(layoutParams);
        watermark.a(imageView);
        addView(imageView);
        addView(bVar);
    }
}
