package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Feature {

    @NotNull
    private final List<Cubic> cubics;

    public static final class Corner extends Feature {
        private final boolean convex;
        private final long roundedCenter;
        private final long vertex;

        public /* synthetic */ Corner(List list, long j10, long j11, boolean z10, l lVar) {
            this(list, j10, j11, z10);
        }

        public final boolean getConvex() {
            return this.convex;
        }

        /* JADX INFO: renamed from: getRoundedCenter-1ufDz9w, reason: not valid java name */
        public final long m4334getRoundedCenter1ufDz9w() {
            return this.roundedCenter;
        }

        /* JADX INFO: renamed from: getVertex-1ufDz9w, reason: not valid java name */
        public final long m4335getVertex1ufDz9w() {
            return this.vertex;
        }

        @NotNull
        public String toString() {
            return "Corner: vertex=" + ((Object) FloatFloatPair.m21toStringimpl(this.vertex)) + ", center=" + ((Object) FloatFloatPair.m21toStringimpl(this.roundedCenter)) + ", convex=" + this.convex;
        }

        @Override // androidx.graphics.shapes.Feature
        @NotNull
        public Feature transformed$graphics_shapes_release(@NotNull PointTransformer f10) {
            Intrinsics.checkNotNullParameter(f10, "f");
            List listCreateListBuilder = b0.createListBuilder();
            int size = getCubics().size();
            for (int i10 = 0; i10 < size; i10++) {
                listCreateListBuilder.add(getCubics().get(i10).transformed(f10));
            }
            return new Corner(b0.build(listCreateListBuilder), PointKt.m4352transformedso9K2fw(this.vertex, f10), PointKt.m4352transformedso9K2fw(this.roundedCenter, f10), this.convex, null);
        }

        public /* synthetic */ Corner(List list, long j10, long j11, boolean z10, int i10, l lVar) {
            this(list, j10, j11, (i10 & 8) != 0 ? true : z10, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Corner(List<? extends Cubic> cubics, long j10, long j11, boolean z10) {
            super(cubics);
            Intrinsics.checkNotNullParameter(cubics, "cubics");
            this.vertex = j10;
            this.roundedCenter = j11;
            this.convex = z10;
        }
    }

    public static final class Edge extends Feature {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Edge(@NotNull List<? extends Cubic> cubics) {
            super(cubics);
            Intrinsics.checkNotNullParameter(cubics, "cubics");
        }

        @NotNull
        public String toString() {
            return "Edge";
        }

        @Override // androidx.graphics.shapes.Feature
        @NotNull
        public Edge transformed$graphics_shapes_release(@NotNull PointTransformer f10) {
            Intrinsics.checkNotNullParameter(f10, "f");
            List listCreateListBuilder = b0.createListBuilder();
            int size = getCubics().size();
            for (int i10 = 0; i10 < size; i10++) {
                listCreateListBuilder.add(getCubics().get(i10).transformed(f10));
            }
            return new Edge(b0.build(listCreateListBuilder));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Feature(@NotNull List<? extends Cubic> cubics) {
        Intrinsics.checkNotNullParameter(cubics, "cubics");
        this.cubics = cubics;
    }

    @NotNull
    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    @NotNull
    public abstract Feature transformed$graphics_shapes_release(@NotNull PointTransformer pointTransformer);
}
