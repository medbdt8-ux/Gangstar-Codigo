package io.didomi.sdk;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bk extends oh {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f65381d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ik f65382c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    @Override // io.didomi.sdk.oh
    public boolean b() {
        return this.f65382c != null;
    }

    @Override // io.didomi.sdk.oh
    public void c() {
        ImageView imageView;
        m3 m3VarA = a();
        if (m3VarA == null || (imageView = m3VarA.f66545b) == null) {
            return;
        }
        imageView.setImageBitmap(f().c(imageView.getResources().getDimensionPixelSize(R.dimen.didomi_tv_preferences_qr_code_size)));
    }

    @Override // io.didomi.sdk.oh
    public void d() {
        m3 m3VarA = a();
        TextView textView = m3VarA != null ? m3VarA.f66547d : null;
        if (textView == null) {
            return;
        }
        textView.setText(f().M0());
    }

    @Override // io.didomi.sdk.oh
    public void e() {
        m3 m3VarA = a();
        TextView textView = m3VarA != null ? m3VarA.f66548e : null;
        if (textView == null) {
            return;
        }
        textView.setText(f().N0());
    }

    @NotNull
    public final ik f() {
        ik ikVar = this.f65382c;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
        super.onAttach(context);
    }
}
