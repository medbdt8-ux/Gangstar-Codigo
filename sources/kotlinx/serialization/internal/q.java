package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class q implements ParametrizedSerializerCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.p f79378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f79379b;

    public static final class a implements oc.a {
        @Override // oc.a
        public final Object invoke() {
            return new ParametrizedCacheEntry();
        }
    }

    public q(@NotNull oc.p compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f79378a = compute;
        this.f79379b = new r();
    }

    @Override // kotlinx.serialization.internal.ParametrizedSerializerCache
    @NotNull
    /* JADX INFO: renamed from: get-gIAlu-s */
    public Object mo8888getgIAlus(@NotNull KClass<Object> key, @NotNull List<? extends KType> types) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(types, "types");
        Object obj = this.f79379b.get(JvmClassMappingKt.getJavaClass((KClass) key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        c1 c1Var = (c1) obj;
        Object orSetWithLock = c1Var.reference.get();
        if (orSetWithLock == null) {
            orSetWithLock = c1Var.getOrSetWithLock(new a());
        }
        ParametrizedCacheEntry parametrizedCacheEntry = (ParametrizedCacheEntry) orSetWithLock;
        List<? extends KType> list = types;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new p0((KType) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = parametrizedCacheEntry.f79261a;
        Object obj2 = concurrentHashMap.get(arrayList);
        if (obj2 == null) {
            try {
                Result.a aVar = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl((KSerializer) this.f79378a.invoke(key, types));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            Result resultM8230boximpl = Result.m8230boximpl(objM8231constructorimpl);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList, resultM8230boximpl);
            obj2 = objPutIfAbsent == null ? resultM8230boximpl : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrPut(...)");
        return ((Result) obj2).m8239unboximpl();
    }
}
