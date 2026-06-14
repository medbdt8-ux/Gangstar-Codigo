package androidx.compose.foundation.lazy;

import androidx.compose.foundation.ExperimentalFoundationApi;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.q;
import oc.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@LazyScopeMarker
public interface LazyListScope {

    public static final class DefaultImpls {
        @Deprecated
        public static void item(@NotNull LazyListScope lazyListScope, @Nullable Object obj, @Nullable Object obj2, @NotNull q content) {
            Intrinsics.checkNotNullParameter(content, "content");
            LazyListScope.super.item(obj, obj2, content);
        }

        @Deprecated
        public static void items(@NotNull LazyListScope lazyListScope, int i10, @Nullable l lVar, @NotNull l contentType, @NotNull r itemContent) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(itemContent, "itemContent");
            LazyListScope.super.items(i10, lVar, contentType, itemContent);
        }

        @Deprecated
        public static /* synthetic */ void item(LazyListScope lazyListScope, Object obj, q content) {
            Intrinsics.checkNotNullParameter(content, "content");
            LazyListScope.super.item(obj, content);
        }

        @Deprecated
        public static /* synthetic */ void items(LazyListScope lazyListScope, int i10, l lVar, r itemContent) {
            Intrinsics.checkNotNullParameter(itemContent, "itemContent");
            LazyListScope.super.items(i10, lVar, itemContent);
        }
    }

    static /* synthetic */ void item$default(LazyListScope lazyListScope, Object obj, Object obj2, q qVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lazyListScope.item(obj, obj2, qVar);
    }

    static /* synthetic */ void items$default(LazyListScope lazyListScope, int i10, l lVar, l lVar2, r rVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        if ((i11 & 4) != 0) {
            lVar2 = new l() { // from class: androidx.compose.foundation.lazy.LazyListScope.items.1
                @Nullable
                public final Void invoke(int i12) {
                    return null;
                }

                @Override // oc.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }
            };
        }
        lazyListScope.items(i10, lVar, lVar2, rVar);
    }

    static /* synthetic */ void stickyHeader$default(LazyListScope lazyListScope, Object obj, Object obj2, q qVar, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lazyListScope.stickyHeader(obj, obj2, qVar);
    }

    default void item(@Nullable Object obj, @Nullable Object obj2, @NotNull q content) {
        Intrinsics.checkNotNullParameter(content, "content");
        throw new IllegalStateException("The method is not implemented");
    }

    default void items(int i10, @Nullable l lVar, @NotNull l contentType, @NotNull r itemContent) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        throw new IllegalStateException("The method is not implemented");
    }

    @ExperimentalFoundationApi
    void stickyHeader(@Nullable Object obj, @Nullable Object obj2, @NotNull q qVar);

    static /* synthetic */ void item$default(LazyListScope lazyListScope, Object obj, q qVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        lazyListScope.item(obj, qVar);
    }

    /* synthetic */ default void item(Object obj, q content) {
        Intrinsics.checkNotNullParameter(content, "content");
        item(obj, null, content);
    }

    /* synthetic */ default void items(int i10, l lVar, r itemContent) {
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        items(i10, lVar, new l() { // from class: androidx.compose.foundation.lazy.LazyListScope.items.2
            @Nullable
            public final Object invoke(int i11) {
                return null;
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, itemContent);
    }

    static /* synthetic */ void items$default(LazyListScope lazyListScope, int i10, l lVar, r rVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        lazyListScope.items(i10, lVar, rVar);
    }
}
