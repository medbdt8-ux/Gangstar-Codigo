package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugMetadataKt {
    private static final void a(int i10, int i11) {
        if (i11 <= i10) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i10 + ", got " + i11 + ". Please update the Kotlin standard library.").toString());
    }

    private static final c b(BaseContinuationImpl baseContinuationImpl) {
        return (c) baseContinuationImpl.getClass().getAnnotation(c.class);
    }

    private static final int c(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @Nullable
    public static final String[] getSpilledVariableFieldMapping(@NotNull BaseContinuationImpl baseContinuationImpl) {
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "<this>");
        c cVarB = b(baseContinuationImpl);
        if (cVarB == null) {
            return null;
        }
        a(1, cVarB.v());
        ArrayList arrayList = new ArrayList();
        int iC = c(baseContinuationImpl);
        int[] iArrI = cVarB.i();
        int length = iArrI.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (iArrI[i10] == iC) {
                arrayList.add(cVarB.s()[i10]);
                arrayList.add(cVarB.n()[i10]);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Nullable
    public static final StackTraceElement getStackTraceElement(@NotNull BaseContinuationImpl baseContinuationImpl) {
        String strC;
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "<this>");
        c cVarB = b(baseContinuationImpl);
        if (cVarB == null) {
            return null;
        }
        a(1, cVarB.v());
        int iC = c(baseContinuationImpl);
        int i10 = iC < 0 ? -1 : cVarB.l()[iC];
        String moduleName = d.f77724a.getModuleName(baseContinuationImpl);
        if (moduleName == null) {
            strC = cVarB.c();
        } else {
            strC = moduleName + '/' + cVarB.c();
        }
        return new StackTraceElement(strC, cVarB.m(), cVarB.f(), i10);
    }
}
