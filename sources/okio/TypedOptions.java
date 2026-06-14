package okio;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okio.Options;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TypedOptions<T> extends kotlin.collections.d implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f81134c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Options f81135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f81136b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @NotNull
        public final <T> TypedOptions<T> of(@NotNull Iterable<? extends T> values, @NotNull oc.l encode) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(encode, "encode");
            List list = b0.toList(values);
            Options.a aVar = Options.f81105c;
            int size = list.size();
            ByteString[] byteStringArr = new ByteString[size];
            for (int i10 = 0; i10 < size; i10++) {
                byteStringArr[i10] = encode.invoke(list.get(i10));
            }
            return new TypedOptions<>(list, aVar.of(byteStringArr));
        }

        private a() {
        }
    }

    public TypedOptions(@NotNull List<? extends T> list, @NotNull Options options) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f81135a = options;
        List list2 = b0.toList(list);
        this.f81136b = list2;
        if (list2.size() != options.size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @NotNull
    public static final <T> TypedOptions<T> of(@NotNull Iterable<? extends T> iterable, @NotNull oc.l lVar) {
        return f81134c.of(iterable, lVar);
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public T get(int i10) {
        return (T) this.f81136b.get(i10);
    }

    @NotNull
    public final List<T> getList$okio() {
        return this.f81136b;
    }

    @NotNull
    public final Options getOptions$okio() {
        return this.f81135a;
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f81136b.size();
    }
}
