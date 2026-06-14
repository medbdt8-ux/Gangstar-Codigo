package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class MutableScatterMultiMap<K, V> {

    @NotNull
    private final MutableScatterMap<K, Object> map;

    private /* synthetic */ MutableScatterMultiMap(MutableScatterMap mutableScatterMap) {
        this.map = mutableScatterMap;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ MutableScatterMultiMap m1354boximpl(MutableScatterMap mutableScatterMap) {
        return new MutableScatterMultiMap(mutableScatterMap);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> MutableScatterMap<K, Object> m1355constructorimpl(@NotNull MutableScatterMap<K, Object> mutableScatterMap) {
        return mutableScatterMap;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1356equalsimpl(MutableScatterMap<K, Object> mutableScatterMap, Object obj) {
        return (obj instanceof MutableScatterMultiMap) && Intrinsics.areEqual(mutableScatterMap, ((MutableScatterMultiMap) obj).m1362unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1357equalsimpl0(MutableScatterMap<K, Object> mutableScatterMap, MutableScatterMap<K, Object> mutableScatterMap2) {
        return Intrinsics.areEqual(mutableScatterMap, mutableScatterMap2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1358hashCodeimpl(MutableScatterMap<K, Object> mutableScatterMap) {
        return mutableScatterMap.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: pop-impl, reason: not valid java name */
    public static final V m1359popimpl(MutableScatterMap<K, Object> mutableScatterMap, K k10) {
        V v10 = (V) mutableScatterMap.get(k10);
        if (v10 == null) {
            return null;
        }
        if (TypeIntrinsics.isMutableList(v10)) {
            List listAsMutableList = TypeIntrinsics.asMutableList(v10);
            Object objRemove = listAsMutableList.remove(0);
            if (listAsMutableList.isEmpty()) {
                mutableScatterMap.remove(k10);
            }
            v10 = (V) objRemove;
        } else {
            mutableScatterMap.remove(k10);
        }
        Intrinsics.checkNotNull(v10, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
        return v10;
    }

    /* JADX INFO: renamed from: put-impl, reason: not valid java name */
    public static final void m1360putimpl(MutableScatterMap<K, Object> mutableScatterMap, K k10, @NotNull V v10) {
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(k10);
        boolean z10 = iFindInsertIndex < 0;
        Object obj = z10 ? null : mutableScatterMap.values[iFindInsertIndex];
        if (obj != null) {
            if (TypeIntrinsics.isMutableList(obj)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableList<V of androidx.compose.runtime.MutableScatterMultiMap.put_impl$lambda$0>");
                List listAsMutableList = TypeIntrinsics.asMutableList(obj);
                listAsMutableList.add(v10);
                v10 = (V) listAsMutableList;
            } else {
                v10 = (V) b0.mutableListOf(obj, v10);
            }
        }
        if (!z10) {
            mutableScatterMap.values[iFindInsertIndex] = v10;
            return;
        }
        int i10 = ~iFindInsertIndex;
        mutableScatterMap.keys[i10] = k10;
        mutableScatterMap.values[i10] = v10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1361toStringimpl(MutableScatterMap<K, Object> mutableScatterMap) {
        return "MutableScatterMultiMap(map=" + mutableScatterMap + ')';
    }

    public boolean equals(Object obj) {
        return m1356equalsimpl(this.map, obj);
    }

    @NotNull
    public final MutableScatterMap<K, Object> getMap() {
        return this.map;
    }

    public int hashCode() {
        return m1358hashCodeimpl(this.map);
    }

    public String toString() {
        return m1361toStringimpl(this.map);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MutableScatterMap m1362unboximpl() {
        return this.map;
    }
}
