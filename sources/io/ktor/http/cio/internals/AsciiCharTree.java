package io.ktor.http.cio.internals;

import io.ktor.http.cio.internals.AsciiCharTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AsciiCharTree<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69554b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f69555a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private final void c(List list, List list2, int i10, int i11, oc.l lVar, p pVar) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t10 : list2) {
                Character ch = (Character) pVar.invoke(t10, Integer.valueOf(i11));
                ch.charValue();
                Object arrayList = linkedHashMap.get(ch);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(ch, arrayList);
                }
                ((List) arrayList).add(t10);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                char cCharValue = ((Character) entry.getKey()).charValue();
                List list3 = (List) entry.getValue();
                int i12 = i11 + 1;
                ArrayList arrayList2 = new ArrayList();
                a aVar = AsciiCharTree.f69554b;
                List list4 = list3;
                ArrayList arrayList3 = new ArrayList();
                for (T t11 : list4) {
                    if (((Number) lVar.invoke(t11)).intValue() > i12) {
                        arrayList3.add(t11);
                    }
                }
                aVar.c(arrayList2, arrayList3, i10, i12, lVar, pVar);
                arrayList2.trimToSize();
                ArrayList arrayList4 = new ArrayList();
                for (T t12 : list4) {
                    if (((Number) lVar.invoke(t12)).intValue() == i12) {
                        arrayList4.add(t12);
                    }
                }
                list.add(new b(cCharValue, arrayList4, arrayList2));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(CharSequence it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.length();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final char e(CharSequence s10, int i10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            return s10.charAt(i10);
        }

        @NotNull
        public final <T extends CharSequence> AsciiCharTree<T> build(@NotNull List<? extends T> from) {
            Intrinsics.checkNotNullParameter(from, "from");
            return build(from, new oc.l() { // from class: io.ktor.http.cio.internals.a
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AsciiCharTree.a.d((CharSequence) obj));
                }
            }, new p() { // from class: io.ktor.http.cio.internals.b
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return Character.valueOf(AsciiCharTree.a.e((CharSequence) obj, ((Integer) obj2).intValue()));
                }
            });
        }

        private a() {
        }

        @NotNull
        public final <T> AsciiCharTree<T> build(@NotNull List<? extends T> from, @NotNull oc.l length, @NotNull p charAt) {
            T t10;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(length, "length");
            Intrinsics.checkNotNullParameter(charAt, "charAt");
            List<? extends T> list = from;
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                T next = it.next();
                if (it.hasNext()) {
                    Comparable comparable = (Comparable) length.invoke(next);
                    do {
                        T next2 = it.next();
                        Comparable comparable2 = (Comparable) length.invoke(next2);
                        if (comparable.compareTo(comparable2) < 0) {
                            next = next2;
                            comparable = comparable2;
                        }
                    } while (it.hasNext());
                }
                t10 = next;
            } else {
                t10 = null;
            }
            if (t10 == null) {
                throw new NoSuchElementException("Unable to build char tree from an empty list");
            }
            int iIntValue = ((Number) length.invoke(t10)).intValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((Number) length.invoke(it2.next())).intValue() == 0) {
                        throw new IllegalArgumentException("There should be no empty entries");
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            c(arrayList, from, iIntValue, 0, length, charAt);
            arrayList.trimToSize();
            return new AsciiCharTree<>(new b((char) 0, b0.emptyList(), arrayList));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f69556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f69557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f69558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b[] f69559d;

        public b(char c10, @NotNull List<Object> exact, @NotNull List<b> children) {
            Intrinsics.checkNotNullParameter(exact, "exact");
            Intrinsics.checkNotNullParameter(children, "children");
            this.f69556a = c10;
            this.f69557b = exact;
            this.f69558c = children;
            b[] bVarArr = new b[256];
            for (int i10 = 0; i10 < 256; i10++) {
                Iterator<T> it = this.f69558c.iterator();
                b bVar = null;
                boolean z10 = false;
                b bVar2 = null;
                while (true) {
                    if (it.hasNext()) {
                        T next = it.next();
                        if (((b) next).f69556a == i10) {
                            if (z10) {
                                break;
                            }
                            z10 = true;
                            bVar2 = next;
                        }
                    } else if (z10) {
                        bVar = bVar2;
                    }
                }
                bVarArr[i10] = bVar;
            }
            this.f69559d = bVarArr;
        }

        @NotNull
        public final b[] getArray() {
            return this.f69559d;
        }

        public final char getCh() {
            return this.f69556a;
        }

        @NotNull
        public final List<b> getChildren() {
            return this.f69558c;
        }

        @NotNull
        public final List<Object> getExact() {
            return this.f69557b;
        }
    }

    public AsciiCharTree(@NotNull b root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.f69555a = root;
    }

    public static /* synthetic */ List search$default(AsciiCharTree asciiCharTree, CharSequence charSequence, int i10, int i11, boolean z10, p pVar, int i12, Object obj) {
        int i13 = (i12 & 2) != 0 ? 0 : i10;
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        return asciiCharTree.search(charSequence, i13, i11, (i12 & 8) != 0 ? false : z10, pVar);
    }

    @NotNull
    public final b getRoot() {
        return this.f69555a;
    }

    @NotNull
    public final List<T> search(@NotNull CharSequence sequence, int i10, int i11, boolean z10, @NotNull p stopPredicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(stopPredicate, "stopPredicate");
        if (sequence.length() == 0) {
            throw new IllegalArgumentException("Couldn't search in char tree for empty string");
        }
        b bVar = this.f69555a;
        while (i10 < i11) {
            char cCharAt = sequence.charAt(i10);
            if (((Boolean) stopPredicate.invoke(Character.valueOf(cCharAt), Integer.valueOf(cCharAt))).booleanValue()) {
                break;
            }
            b bVar2 = bVar.getArray()[cCharAt];
            if (bVar2 == null) {
                bVar = z10 ? bVar.getArray()[Character.toLowerCase(cCharAt)] : null;
                if (bVar == null) {
                    return b0.emptyList();
                }
            } else {
                bVar = bVar2;
            }
            i10++;
        }
        return (List<T>) bVar.getExact();
    }
}
