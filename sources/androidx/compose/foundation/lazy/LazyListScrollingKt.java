package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.ui.unit.Dp;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListScrollingKt {
    private static final boolean DEBUG = false;
    private static final float TargetDistance = Dp.m4065constructorimpl(2500);
    private static final float BoundDistance = Dp.m4065constructorimpl(1500);

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3, reason: invalid class name */
    @c(c = "androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3", f = "LazyListScrolling.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 205}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", ToolBar.FORWARD}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "I$0"})
    static final class AnonymousClass3 extends SuspendLambda implements p {
        final /* synthetic */ int $index;
        final /* synthetic */ int $scrollOffset;
        final /* synthetic */ LazyListState $this_doSmoothScrollToItem;
        float F$0;
        float F$1;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(LazyListState lazyListState, int i10, int i11, jc.c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.$this_doSmoothScrollToItem = lazyListState;
            this.$index = i10;
            this.$scrollOffset = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$isOvershot(boolean z10, LazyListState lazyListState, int i10, int i11) {
            if (z10) {
                if (lazyListState.getFirstVisibleItemIndex() <= i10 && (lazyListState.getFirstVisibleItemIndex() != i10 || lazyListState.getFirstVisibleItemScrollOffset() <= i11)) {
                    return false;
                }
            } else if (lazyListState.getFirstVisibleItemIndex() >= i10 && (lazyListState.getFirstVisibleItemIndex() != i10 || lazyListState.getFirstVisibleItemScrollOffset() >= i11)) {
                return false;
            }
            return true;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_doSmoothScrollToItem, this.$index, this.$scrollOffset, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull ScrollScope scrollScope, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass3) create(scrollScope, cVar)).invokeSuspend(m.f77947a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:37:0x0112, B:36:0x010f], limit reached: 79 */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b7 A[Catch: ItemFoundInScroll -> 0x01be, TryCatch #0 {ItemFoundInScroll -> 0x01be, blocks: (B:23:0x00b3, B:25:0x00b7, B:27:0x00c3, B:34:0x00e9, B:40:0x0119, B:44:0x0157, B:48:0x0160), top: B:72:0x00b3 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00d6 A[Catch: ItemFoundInScroll -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {ItemFoundInScroll -> 0x00e5, blocks: (B:54:0x01b2, B:30:0x00d6), top: B:76:0x01b2 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01a7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0207  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0227 A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v24, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Type inference failed for: r4v5, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01a8 -> B:76:0x01b2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 564
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListScrollingKt.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Nullable
    public static final Object doSmoothScrollToItem(@NotNull LazyListState lazyListState, int i10, int i11, @NotNull jc.c<? super m> cVar) {
        if (i10 >= 0.0f) {
            Object objScroll$default = ScrollableState.scroll$default(lazyListState, null, new AnonymousClass3(lazyListState, i10, i11, null), cVar, 1, null);
            return objScroll$default == a.getCOROUTINE_SUSPENDED() ? objScroll$default : m.f77947a;
        }
        throw new IllegalArgumentException(("Index should be non-negative (" + i10 + ')').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyListItemInfo doSmoothScrollToItem$getTargetItem(LazyListState lazyListState, int i10) {
        LazyListItemInfo lazyListItemInfo;
        List<LazyListItemInfo> visibleItemsInfo = lazyListState.getLayoutInfo().getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                lazyListItemInfo = null;
                break;
            }
            lazyListItemInfo = visibleItemsInfo.get(i11);
            if (lazyListItemInfo.getIndex() == i10) {
                break;
            }
            i11++;
        }
        return lazyListItemInfo;
    }

    private static final void debugLog(oc.a aVar) {
    }
}
