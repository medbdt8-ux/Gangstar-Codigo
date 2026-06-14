package kotlin.collections;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class GroupingKt__GroupingKt extends GroupingKt__GroupingJVMKt {
    @NotNull
    public static final <T, K, R> Map<K, R> aggregate(@NotNull h0 h0Var, @NotNull oc.r operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            linkedHashMap.put(objKeyOf, operation.invoke(objKeyOf, obj, next, Boolean.valueOf(obj == null && !linkedHashMap.containsKey(objKeyOf))));
        }
        return linkedHashMap;
    }

    @NotNull
    public static final <T, K, R, M extends Map<? super K, R>> M aggregateTo(@NotNull h0 h0Var, @NotNull M destination, @NotNull oc.r operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = destination.get(objKeyOf);
            destination.put(objKeyOf, operation.invoke(objKeyOf, obj, next, Boolean.valueOf(obj == null && !destination.containsKey(objKeyOf))));
        }
        return destination;
    }

    @NotNull
    public static final <T, K, M extends Map<? super K, Integer>> M eachCountTo(@NotNull h0 h0Var, @NotNull M destination) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object objKeyOf = h0Var.keyOf(itSourceIterator.next());
            Object obj = destination.get(objKeyOf);
            if (obj == null && !destination.containsKey(objKeyOf)) {
                obj = 0;
            }
            destination.put(objKeyOf, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return destination;
    }

    @NotNull
    public static final <T, K, R> Map<K, R> fold(@NotNull h0 h0Var, @NotNull oc.p initialValueSelector, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(initialValueSelector, "initialValueSelector");
        Intrinsics.checkNotNullParameter(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object objInvoke = linkedHashMap.get(objKeyOf);
            if (objInvoke == null && !linkedHashMap.containsKey(objKeyOf)) {
                objInvoke = initialValueSelector.invoke(objKeyOf, next);
            }
            linkedHashMap.put(objKeyOf, operation.invoke(objKeyOf, objInvoke, next));
        }
        return linkedHashMap;
    }

    @NotNull
    public static final <T, K, R, M extends Map<? super K, R>> M foldTo(@NotNull h0 h0Var, @NotNull M destination, @NotNull oc.p initialValueSelector, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(initialValueSelector, "initialValueSelector");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object objInvoke = destination.get(objKeyOf);
            if (objInvoke == null && !destination.containsKey(objKeyOf)) {
                objInvoke = initialValueSelector.invoke(objKeyOf, next);
            }
            destination.put(objKeyOf, operation.invoke(objKeyOf, objInvoke, next));
        }
        return destination;
    }

    @NotNull
    public static final <S, T extends S, K> Map<K, S> reduce(@NotNull h0 h0Var, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            if (!(obj == null && !linkedHashMap.containsKey(objKeyOf))) {
                next = operation.invoke(objKeyOf, obj, next);
            }
            linkedHashMap.put(objKeyOf, next);
        }
        return linkedHashMap;
    }

    @NotNull
    public static final <S, T extends S, K, M extends Map<? super K, S>> M reduceTo(@NotNull h0 h0Var, @NotNull M destination, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = destination.get(objKeyOf);
            if (!(obj == null && !destination.containsKey(objKeyOf))) {
                next = operation.invoke(objKeyOf, obj, next);
            }
            destination.put(objKeyOf, next);
        }
        return destination;
    }

    @NotNull
    public static final <T, K, R, M extends Map<? super K, R>> M foldTo(@NotNull h0 h0Var, @NotNull M destination, R r10, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = destination.get(objKeyOf);
            if (obj == null && !destination.containsKey(objKeyOf)) {
                obj = r10;
            }
            destination.put(objKeyOf, operation.invoke(obj, next));
        }
        return destination;
    }

    @NotNull
    public static final <T, K, R> Map<K, R> fold(@NotNull h0 h0Var, R r10, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> itSourceIterator = h0Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            Object next = itSourceIterator.next();
            Object objKeyOf = h0Var.keyOf(next);
            Object obj = linkedHashMap.get(objKeyOf);
            if (obj == null && !linkedHashMap.containsKey(objKeyOf)) {
                obj = r10;
            }
            linkedHashMap.put(objKeyOf, operation.invoke(obj, next));
        }
        return linkedHashMap;
    }
}
