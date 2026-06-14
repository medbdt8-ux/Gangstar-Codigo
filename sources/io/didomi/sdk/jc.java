package io.didomi.sdk;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class jc extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f66251d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final f4 f66252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ok f66253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66254c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return jc.this.f66252a.getRoot().getContext().getResources().getString(R.string.didomi_iab_tag);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(@NotNull f4 binding, @NotNull ok themeProvider) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f66252a = binding;
        this.f66253b = themeProvider;
        this.f66254c = kotlin.g.lazy(new b());
    }

    private final String a() {
        return (String) this.f66254c.getValue();
    }

    public final void a(@NotNull fc vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        TextView textView = this.f66252a.f65683c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, this.f66253b.i().c());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vendor.b());
        if (vendor.c()) {
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) (" " + a()));
            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        }
        textView.setText(SpannedString.valueOf(spannableStringBuilder));
        ImageView imageView = this.f66252a.f65682b;
        Intrinsics.checkNotNull(imageView);
        l8.a(imageView, this.f66253b.i().n().b());
        imageView.setPadding(0, this.f66252a.f65683c.getLineHeight() / 2, 0, 0);
    }
}
