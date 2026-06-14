package io.didomi.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.eb;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bc extends mc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65353e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final d4 f65354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final eb.a f65355d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements DidomiToggle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vb f65357b;

        b(vb vbVar) {
            this.f65357b = vbVar;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            bc.this.f65355d.a(this.f65357b.a(), this.f65357b.i(), state);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(@NotNull d4 binding, @NotNull eb.a callbacks, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65354c = binding;
        this.f65355d = callbacks;
    }

    public final void a(@NotNull final vb data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        d4 d4Var = this.f65354c;
        if (data.k() > 0) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.itemView.getResources(), data.k());
            int dimensionPixelSize = this.itemView.getResources().getDimensionPixelSize(R.dimen.didomi_purpose_item_icon_size);
            TextView textView = d4Var.f65540e;
            SpannableString spannableString = new SpannableString("   " + data.b());
            Intrinsics.checkNotNull(textView);
            nk.a(textView, b().i().c());
            Context context = textView.getContext();
            Intrinsics.checkNotNull(bitmapDecodeResource);
            spannableString.setSpan(new ImageSpan(context, Bitmap.createScaledBitmap(bitmapDecodeResource, dimensionPixelSize, dimensionPixelSize, false), 0), 0, 1, 33);
            textView.setText(spannableString);
        } else {
            TextView textView2 = d4Var.f65540e;
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, b().i().c());
            textView2.setText(data.b());
        }
        d4Var.f65537b.setColorFilter(b().j());
        if (data.n()) {
            TextView textView3 = d4Var.f65539d;
            Intrinsics.checkNotNull(textView3);
            nk.a(textView3, b().i().d());
            textView3.setText(data.l());
            textView3.setVisibility(0);
            DidomiToggle didomiToggle = d4Var.f65538c;
            didomiToggle.setVisibility(8);
            didomiToggle.setCallback(null);
        } else {
            TextView textHolderPurposeItemEssentialTitle = d4Var.f65539d;
            Intrinsics.checkNotNullExpressionValue(textHolderPurposeItemEssentialTitle, "textHolderPurposeItemEssentialTitle");
            textHolderPurposeItemEssentialTitle.setVisibility(8);
            DidomiToggle switchHolderPurposeItem = d4Var.f65538c;
            Intrinsics.checkNotNullExpressionValue(switchHolderPurposeItem, "switchHolderPurposeItem");
            switchHolderPurposeItem.setVisibility(0);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView, data.f(), data.d(), null, false, null, 0, Integer.valueOf(i10), io.didomi.sdk.b.f65290b, 60, null);
        d4Var.f65538c.setHasMiddleState(!data.j());
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.zm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bc.a(this.f68628a, data, view);
            }
        });
        a(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bc this$0, vb data, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        this$0.f65355d.a(data.a(), data.i());
    }

    public final void a(@NotNull vb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.n()) {
            return;
        }
        String str = data.h().get(data.m().ordinal());
        final DidomiToggle didomiToggle = this.f65354c.f65538c;
        didomiToggle.setCallback(null);
        if (didomiToggle.getState() != data.m()) {
            didomiToggle.setAnimate(false);
            didomiToggle.setState(data.m());
            didomiToggle.post(new Runnable() { // from class: io.didomi.sdk.an
                @Override // java.lang.Runnable
                public final void run() {
                    bc.a(didomiToggle);
                }
            });
        }
        Intrinsics.checkNotNull(didomiToggle);
        km.a(didomiToggle, data.b(), data.g().get(data.m().ordinal()), str, data.e(), null, 0, null, null, 240, null);
        if (data.e()) {
            data.a(false);
        }
        didomiToggle.setCallback(new b(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(DidomiToggle this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.setAnimate(true);
    }
}
