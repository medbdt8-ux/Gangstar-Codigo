package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.semantics.SemanticsEntity;
import androidx.compose.ui.semantics.SemanticsModifier;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class EntityList {
    private static final int TypeCount = 6;

    @NotNull
    private final LayoutNodeEntity<?, ?>[] entities;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int DrawEntityType = EntityType.m3442constructorimpl(0);
    private static final int PointerInputEntityType = EntityType.m3442constructorimpl(1);
    private static final int SemanticsEntityType = EntityType.m3442constructorimpl(2);
    private static final int ParentDataEntityType = EntityType.m3442constructorimpl(3);
    private static final int OnPlacedEntityType = EntityType.m3442constructorimpl(4);
    private static final int RemeasureEntityType = EntityType.m3442constructorimpl(5);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getOnPlacedEntityType-EEbPh1w$annotations, reason: not valid java name */
        public static /* synthetic */ void m3434getOnPlacedEntityTypeEEbPh1w$annotations() {
        }

        /* JADX INFO: renamed from: getDrawEntityType-EEbPh1w, reason: not valid java name */
        public final int m3435getDrawEntityTypeEEbPh1w() {
            return EntityList.DrawEntityType;
        }

        /* JADX INFO: renamed from: getOnPlacedEntityType-EEbPh1w, reason: not valid java name */
        public final int m3436getOnPlacedEntityTypeEEbPh1w() {
            return EntityList.OnPlacedEntityType;
        }

        /* JADX INFO: renamed from: getParentDataEntityType-EEbPh1w, reason: not valid java name */
        public final int m3437getParentDataEntityTypeEEbPh1w() {
            return EntityList.ParentDataEntityType;
        }

        /* JADX INFO: renamed from: getPointerInputEntityType-EEbPh1w, reason: not valid java name */
        public final int m3438getPointerInputEntityTypeEEbPh1w() {
            return EntityList.PointerInputEntityType;
        }

        /* JADX INFO: renamed from: getRemeasureEntityType-EEbPh1w, reason: not valid java name */
        public final int m3439getRemeasureEntityTypeEEbPh1w() {
            return EntityList.RemeasureEntityType;
        }

        /* JADX INFO: renamed from: getSemanticsEntityType-EEbPh1w, reason: not valid java name */
        public final int m3440getSemanticsEntityTypeEEbPh1w() {
            return EntityList.SemanticsEntityType;
        }

        private Companion() {
        }
    }

    public static final class EntityType<T extends LayoutNodeEntity<T, M>, M extends Modifier> {
        private final int index;

        private /* synthetic */ EntityType(int i10) {
            this.index = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ EntityType m3441boximpl(int i10) {
            return new EntityType(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static <T extends LayoutNodeEntity<T, M>, M extends Modifier> int m3442constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3443equalsimpl(int i10, Object obj) {
            return (obj instanceof EntityType) && i10 == ((EntityType) obj).m3447unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3444equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3445hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3446toStringimpl(int i10) {
            return "EntityType(index=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return m3443equalsimpl(this.index, obj);
        }

        public final int getIndex() {
            return this.index;
        }

        public int hashCode() {
            return m3445hashCodeimpl(this.index);
        }

        public String toString() {
            return m3446toStringimpl(this.index);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3447unboximpl() {
            return this.index;
        }
    }

    private /* synthetic */ EntityList(LayoutNodeEntity[] layoutNodeEntityArr) {
        this.entities = layoutNodeEntityArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: add-impl, reason: not valid java name */
    private static final <T extends LayoutNodeEntity<T, ?>> void m3417addimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, T t10, int i10) {
        t10.setNext(layoutNodeEntityArr[i10]);
        layoutNodeEntityArr[i10] = t10;
    }

    /* JADX INFO: renamed from: addAfterLayoutModifier-impl, reason: not valid java name */
    public static final void m3418addAfterLayoutModifierimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, @NotNull LayoutNodeWrapper layoutNodeWrapper, @NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(layoutNodeWrapper, "layoutNodeWrapper");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (modifier instanceof OnPlacedModifier) {
            m3417addimpl(layoutNodeEntityArr, new SimpleEntity(layoutNodeWrapper, modifier), OnPlacedEntityType);
        }
        if (modifier instanceof OnRemeasuredModifier) {
            m3417addimpl(layoutNodeEntityArr, new SimpleEntity(layoutNodeWrapper, modifier), RemeasureEntityType);
        }
    }

    /* JADX INFO: renamed from: addBeforeLayoutModifier-impl, reason: not valid java name */
    public static final void m3419addBeforeLayoutModifierimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, @NotNull LayoutNodeWrapper layoutNodeWrapper, @NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(layoutNodeWrapper, "layoutNodeWrapper");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (modifier instanceof DrawModifier) {
            m3417addimpl(layoutNodeEntityArr, new DrawEntity(layoutNodeWrapper, (DrawModifier) modifier), DrawEntityType);
        }
        if (modifier instanceof PointerInputModifier) {
            m3417addimpl(layoutNodeEntityArr, new PointerInputEntity(layoutNodeWrapper, (PointerInputModifier) modifier), PointerInputEntityType);
        }
        if (modifier instanceof SemanticsModifier) {
            m3417addimpl(layoutNodeEntityArr, new SemanticsEntity(layoutNodeWrapper, (SemanticsModifier) modifier), SemanticsEntityType);
        }
        if (modifier instanceof ParentDataModifier) {
            m3417addimpl(layoutNodeEntityArr, new SimpleEntity(layoutNodeWrapper, modifier), ParentDataEntityType);
        }
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ EntityList m3420boximpl(LayoutNodeEntity[] layoutNodeEntityArr) {
        return new EntityList(layoutNodeEntityArr);
    }

    /* JADX INFO: renamed from: clear-impl, reason: not valid java name */
    public static final void m3421clearimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr) {
        for (LayoutNodeEntity<?, ?> next : layoutNodeEntityArr) {
            for (; next != null; next = next.getNext()) {
                if (next.isAttached()) {
                    next.onDetach();
                }
            }
        }
        int length = layoutNodeEntityArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            layoutNodeEntityArr[i10] = null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static LayoutNodeEntity<?, ?>[] m3422constructorimpl(@NotNull LayoutNodeEntity<?, ?>[] entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        return entities;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ LayoutNodeEntity[] m3423constructorimpl$default(LayoutNodeEntity[] layoutNodeEntityArr, int i10, l lVar) {
        if ((i10 & 1) != 0) {
            layoutNodeEntityArr = new LayoutNodeEntity[6];
        }
        return m3422constructorimpl(layoutNodeEntityArr);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3424equalsimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, Object obj) {
        return (obj instanceof EntityList) && Intrinsics.areEqual(layoutNodeEntityArr, ((EntityList) obj).m3433unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3425equalsimpl0(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, LayoutNodeEntity<?, ?>[] layoutNodeEntityArr2) {
        return Intrinsics.areEqual(layoutNodeEntityArr, layoutNodeEntityArr2);
    }

    /* JADX INFO: renamed from: forEach-9r0pUL4, reason: not valid java name */
    public static final <T extends LayoutNodeEntity<T, M>, M extends Modifier> void m3426forEach9r0pUL4(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, int i10, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        for (LayoutNodeEntity<?, ?> next = layoutNodeEntityArr[i10]; next != null; next = next.getNext()) {
            block.invoke(next);
        }
    }

    /* JADX INFO: renamed from: forEach-impl, reason: not valid java name */
    private static final <T extends LayoutNodeEntity<T, M>, M extends Modifier> void m3427forEachimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, LayoutNodeEntity<?, ?> layoutNodeEntity, oc.l lVar) {
        while (layoutNodeEntity != null) {
            lVar.invoke(layoutNodeEntity);
            layoutNodeEntity = layoutNodeEntity.getNext();
        }
    }

    /* JADX INFO: renamed from: has-0OSVbXo, reason: not valid java name */
    public static final boolean m3429has0OSVbXo(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, int i10) {
        return layoutNodeEntityArr[i10] != null;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3430hashCodeimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr) {
        return Arrays.hashCode(layoutNodeEntityArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* JADX INFO: renamed from: head-0OSVbXo, reason: not valid java name */
    public static final <T extends LayoutNodeEntity<T, M>, M extends Modifier> T m3431head0OSVbXo(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, int i10) {
        return (T) layoutNodeEntityArr[i10];
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3432toStringimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr) {
        return "EntityList(entities=" + Arrays.toString(layoutNodeEntityArr) + ')';
    }

    public boolean equals(Object obj) {
        return m3424equalsimpl(this.entities, obj);
    }

    @NotNull
    public final LayoutNodeEntity<?, ?>[] getEntities() {
        return this.entities;
    }

    public int hashCode() {
        return m3430hashCodeimpl(this.entities);
    }

    public String toString() {
        return m3432toStringimpl(this.entities);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ LayoutNodeEntity[] m3433unboximpl() {
        return this.entities;
    }

    /* JADX INFO: renamed from: forEach-impl, reason: not valid java name */
    public static final void m3428forEachimpl(LayoutNodeEntity<?, ?>[] layoutNodeEntityArr, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        for (LayoutNodeEntity<?, ?> next : layoutNodeEntityArr) {
            for (; next != null; next = next.getNext()) {
                block.invoke(next);
            }
        }
    }
}
