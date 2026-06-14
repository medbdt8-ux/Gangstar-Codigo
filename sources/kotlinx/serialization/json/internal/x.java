package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Json f79639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull a0 writer, @NotNull Json json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f79639c = json;
    }

    @Override // kotlinx.serialization.json.internal.o
    public void indent() {
        a(true);
        this.f79640d++;
    }

    @Override // kotlinx.serialization.json.internal.o
    public void nextItem() {
        a(false);
        print("\n");
        int i10 = this.f79640d;
        for (int i11 = 0; i11 < i10; i11++) {
            print(this.f79639c.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // kotlinx.serialization.json.internal.o
    public void nextItemIfNotFirst() {
        if (getWritingFirst()) {
            a(false);
        } else {
            nextItem();
        }
    }

    @Override // kotlinx.serialization.json.internal.o
    public void space() {
        print(' ');
    }

    @Override // kotlinx.serialization.json.internal.o
    public void unIndent() {
        this.f79640d--;
    }
}
