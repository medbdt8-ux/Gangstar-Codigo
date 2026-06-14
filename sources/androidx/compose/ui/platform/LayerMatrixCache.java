package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class LayerMatrixCache<T> {

    @Nullable
    private Matrix androidMatrixCache;

    @NotNull
    private final oc.p getMatrix;

    @Nullable
    private float[] inverseMatrixCache;
    private boolean isDirty;
    private boolean isInverseDirty;
    private boolean isInverseValid;

    @Nullable
    private float[] matrixCache;

    @Nullable
    private Matrix previousAndroidMatrix;

    public LayerMatrixCache(@NotNull oc.p getMatrix) {
        Intrinsics.checkNotNullParameter(getMatrix, "getMatrix");
        this.getMatrix = getMatrix;
        this.isDirty = true;
        this.isInverseDirty = true;
        this.isInverseValid = true;
    }

    @Nullable
    /* JADX INFO: renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public final float[] m3560calculateInverseMatrixbWbORWo(T t10) {
        float[] fArrM2025constructorimpl$default = this.inverseMatrixCache;
        if (fArrM2025constructorimpl$default == null) {
            fArrM2025constructorimpl$default = androidx.compose.ui.graphics.Matrix.m2025constructorimpl$default(null, 1, null);
            this.inverseMatrixCache = fArrM2025constructorimpl$default;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = InvertMatrixKt.m3558invertToJiSxe2E(m3561calculateMatrixGrdbGEg(t10), fArrM2025constructorimpl$default);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArrM2025constructorimpl$default;
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public final float[] m3561calculateMatrixGrdbGEg(T t10) {
        float[] fArrM2025constructorimpl$default = this.matrixCache;
        if (fArrM2025constructorimpl$default == null) {
            fArrM2025constructorimpl$default = androidx.compose.ui.graphics.Matrix.m2025constructorimpl$default(null, 1, null);
            this.matrixCache = fArrM2025constructorimpl$default;
        }
        if (!this.isDirty) {
            return fArrM2025constructorimpl$default;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(t10, matrix);
        Matrix matrix2 = this.previousAndroidMatrix;
        if (matrix2 == null || !Intrinsics.areEqual(matrix, matrix2)) {
            AndroidMatrixConversions_androidKt.m1707setFromtUYjHk(fArrM2025constructorimpl$default, matrix);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArrM2025constructorimpl$default;
    }

    public final void invalidate() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }
}
