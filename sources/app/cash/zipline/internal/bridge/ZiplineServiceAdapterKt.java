package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ZiplineServiceAdapterKt {
    private static final String b(SerialDescriptor serialDescriptor) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(serialDescriptor.getSerialName());
        if (serialDescriptor.getElementsCount() > 0) {
            sb2.append('<');
            IntRange intRangeUntil = kotlin.ranges.m.until(0, serialDescriptor.getElementsCount());
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                while (true) {
                    sb2.append(b(serialDescriptor.getElementDescriptor(first)));
                    if (first < intRangeUntil.getLast()) {
                        sb2.append(',');
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
            sb2.append('>');
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(KSerializer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return b(it.getDescriptor());
    }

    @NotNull
    public static final String serialName(@NotNull String typeName, @NotNull List<? extends KSerializer> serializers) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(typeName);
        kotlin.collections.b0.joinTo(serializers, sb2, (124 & 2) != 0 ? ", " : ",", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new oc.l() { // from class: app.cash.zipline.internal.bridge.g0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ZiplineServiceAdapterKt.c((KSerializer) obj);
            }
        });
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final <T extends ZiplineService> f0 ziplineServiceAdapter(@NotNull f0 ziplineServiceAdapter) {
        Intrinsics.checkNotNullParameter(ziplineServiceAdapter, "ziplineServiceAdapter");
        return ziplineServiceAdapter;
    }

    @NotNull
    public static final <T extends ZiplineService> f0 ziplineServiceAdapter() {
        throw new IllegalStateException("unexpected call to ziplineServiceAdapter(): is the Zipline plugin configured?");
    }
}
