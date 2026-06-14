package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollConnection {

    public static final class DefaultImpls {
        @Deprecated
        @Nullable
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public static Object m3085onPostFlingRZ2iAVY(@NotNull NestedScrollConnection nestedScrollConnection, long j10, long j11, @NotNull c<? super Velocity> cVar) {
            return NestedScrollConnection.super.mo358onPostFlingRZ2iAVY(j10, j11, cVar);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public static long m3086onPostScrollDzOQY0M(@NotNull NestedScrollConnection nestedScrollConnection, long j10, long j11, int i10) {
            return NestedScrollConnection.super.mo359onPostScrollDzOQY0M(j10, j11, i10);
        }

        @Deprecated
        @Nullable
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public static Object m3087onPreFlingQWom1Mo(@NotNull NestedScrollConnection nestedScrollConnection, long j10, @NotNull c<? super Velocity> cVar) {
            return NestedScrollConnection.super.mo520onPreFlingQWom1Mo(j10, cVar);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public static long m3088onPreScrollOzD1aCk(@NotNull NestedScrollConnection nestedScrollConnection, long j10, int i10) {
            return NestedScrollConnection.super.mo521onPreScrollOzD1aCk(j10, i10);
        }
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m3083onPostFlingRZ2iAVY$suspendImpl(NestedScrollConnection nestedScrollConnection, long j10, long j11, c cVar) {
        return Velocity.m4281boximpl(Velocity.Companion.m4301getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m3084onPreFlingQWom1Mo$suspendImpl(NestedScrollConnection nestedScrollConnection, long j10, c cVar) {
        return Velocity.m4281boximpl(Velocity.Companion.m4301getZero9UxMQ8M());
    }

    @Nullable
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo358onPostFlingRZ2iAVY(long j10, long j11, @NotNull c<? super Velocity> cVar) {
        return m3083onPostFlingRZ2iAVY$suspendImpl(this, j10, j11, cVar);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo359onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return Offset.Companion.m1611getZeroF1C5BW0();
    }

    @Nullable
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default Object mo520onPreFlingQWom1Mo(long j10, @NotNull c<? super Velocity> cVar) {
        return m3084onPreFlingQWom1Mo$suspendImpl(this, j10, cVar);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo521onPreScrollOzD1aCk(long j10, int i10) {
        return Offset.Companion.m1611getZeroF1C5BW0();
    }
}
