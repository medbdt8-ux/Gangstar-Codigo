package kotlinx.serialization.json.internal;

import com.ironsource.C3411b4;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f79568a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f79569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79570c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79571a = new a();

        private a() {
        }
    }

    public h0() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f79569b = iArr;
        this.f79570c = -1;
    }

    private final void a() {
        int i10 = this.f79570c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f79568a, i10);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.f79568a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f79569b, i10);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.f79569b = iArrCopyOf;
    }

    @NotNull
    public final String getPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.f79570c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f79568a[i11];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!Intrinsics.areEqual(serialDescriptor.getKind(), b.C1073b.f79242a)) {
                    int i12 = this.f79569b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(serialDescriptor.getElementName(i12));
                    }
                } else if (this.f79569b[i11] != -1) {
                    sb2.append(C3411b4.j.f36700d);
                    sb2.append(this.f79569b[i11]);
                    sb2.append(C3411b4.j.f36702e);
                }
            } else if (obj != a.f79571a) {
                sb2.append(C3411b4.j.f36700d);
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append(C3411b4.j.f36702e);
            }
        }
        return sb2.toString();
    }

    public final void popDescriptor() {
        int i10 = this.f79570c;
        int[] iArr = this.f79569b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f79570c = i10 - 1;
        }
        int i11 = this.f79570c;
        if (i11 != -1) {
            this.f79570c = i11 - 1;
        }
    }

    public final void pushDescriptor(@NotNull SerialDescriptor sd2) {
        Intrinsics.checkNotNullParameter(sd2, "sd");
        int i10 = this.f79570c + 1;
        this.f79570c = i10;
        if (i10 == this.f79568a.length) {
            a();
        }
        this.f79568a[i10] = sd2;
    }

    public final void resetCurrentMapKey() {
        int[] iArr = this.f79569b;
        int i10 = this.f79570c;
        if (iArr[i10] == -2) {
            this.f79568a[i10] = a.f79571a;
        }
    }

    @NotNull
    public String toString() {
        return getPath();
    }

    public final void updateCurrentMapKey(@Nullable Object obj) {
        int[] iArr = this.f79569b;
        int i10 = this.f79570c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f79570c = i11;
            if (i11 == this.f79568a.length) {
                a();
            }
        }
        Object[] objArr = this.f79568a;
        int i12 = this.f79570c;
        objArr[i12] = obj;
        this.f79569b[i12] = -2;
    }

    public final void updateDescriptorIndex(int i10) {
        this.f79569b[this.f79570c] = i10;
    }
}
