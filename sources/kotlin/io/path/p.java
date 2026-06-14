package kotlin.io.path;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface p {
    void onPostVisitDirectory(@NotNull oc.p pVar);

    void onPreVisitDirectory(@NotNull oc.p pVar);

    void onVisitFile(@NotNull oc.p pVar);

    void onVisitFileFailed(@NotNull oc.p pVar);
}
