package r1;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public interface c extends f {
    boolean canRefresh();

    @Override // r1.f
    /* synthetic */ void destroy();

    int getAdHeight();

    int getAdWidth();

    boolean isUsingFullWidth();

    @Override // r1.f
    /* synthetic */ void load();

    void showInView(ViewGroup viewGroup, d dVar);
}
