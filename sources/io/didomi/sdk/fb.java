package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import io.didomi.sdk.eb;
import io.didomi.sdk.pb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class fb extends mc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65729e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final y3 f65730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final eb.a f65731d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(@NotNull y3 binding, @NotNull eb.a callback, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65730c = binding;
        this.f65731d = callback;
    }

    public final void a(@NotNull pb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        TextView textView = this.f65730c.f68509c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, b().i().c());
        textView.setText(data.f());
        if (this.f65730c.getRoot().getChildCount() > 1) {
            return;
        }
        for (final pb.a aVar : data.e()) {
            h6 h6VarA = h6.a(LayoutInflater.from(this.itemView.getContext()), this.f65730c.getRoot(), true);
            Intrinsics.checkNotNullExpressionValue(h6VarA, "inflate(...)");
            final AppCompatButton root = h6VarA.getRoot();
            Intrinsics.checkNotNull(root);
            nk.a(root, b().i().i());
            root.setText(aVar.b());
            root.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ao
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fb.a(root, this, aVar, view);
                }
            });
            km.a(root, null, data.d(), null, false, null, 0, null, null, 253, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AppCompatButton this_apply, fb this$0, pb.a item, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this_apply.setImportantForAccessibility(1);
        this$0.f65731d.a(item.a());
    }
}
