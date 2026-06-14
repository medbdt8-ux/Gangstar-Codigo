package io.didomi.sdk;

import android.view.View;
import android.widget.Button;
import io.didomi.sdk.ch;
import io.didomi.sdk.of;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ih extends jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final l4 f66108a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih(@NotNull l4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66108a = binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ch.a callback, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (z10) {
            callback.a(i10);
        }
    }

    public final void a(@NotNull final ch.a callback, final int i10, @NotNull final of.f vendorsCount) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(vendorsCount, "vendorsCount");
        this.f66108a.f66466c.setText(vendorsCount.e());
        Button button = this.f66108a.f66465b;
        Intrinsics.checkNotNull(button);
        km.a(button, vendorsCount.c());
        button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.ro
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ih.a(callback, i10, view, z10);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.so
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ih.a(callback, vendorsCount, view);
            }
        });
        button.setText(vendorsCount.d());
        this.f66108a.getRoot().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.to
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ih.b(callback, i10, view, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ch.a callback, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        if (z10) {
            callback.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ch.a callback, of.f vendorsCount, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(vendorsCount, "$vendorsCount");
        callback.a(vendorsCount.f());
    }
}
