package io.didomi.sdk;

import android.text.Editable;
import android.text.Html;
import java.util.List;
import java.util.Vector;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes10.dex */
public final class j9 implements Html.TagHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f66241c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Vector<String> f66242a = new Vector<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Vector<Integer> f66243b = new Vector<>();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private final void a(String str) {
        Vector<String> vector = this.f66242a;
        vector.add(vector.size(), str);
        Vector<Integer> vector2 = this.f66243b;
        vector2.add(vector2.size(), 0);
    }

    private final void b(Editable editable) {
        if (Intrinsics.areEqual(kotlin.collections.b0.lastOrNull((List) this.f66242a), "ul-tag")) {
            d(editable);
        } else if (Intrinsics.areEqual(kotlin.collections.b0.lastOrNull((List) this.f66242a), "ol-tag")) {
            c(editable);
        }
    }

    private final void c(Editable editable) {
        if (editable.length() > 0) {
            editable.append("\n");
        }
        int size = this.f66243b.size();
        for (int i10 = 1; i10 < size; i10++) {
            editable.append("\t");
        }
        int iIntValue = this.f66243b.lastElement().intValue() + 1;
        editable.append((CharSequence) (iIntValue + ". "));
        Vector<Integer> vector = this.f66243b;
        vector.removeElementAt(vector.size() - 1);
        Vector<Integer> vector2 = this.f66243b;
        vector2.add(vector2.size(), Integer.valueOf(iIntValue));
    }

    private final void d(Editable editable) {
        if (editable.length() > 0) {
            editable.append("\n");
        }
        int size = this.f66243b.size();
        for (int i10 = 1; i10 < size; i10++) {
            editable.append("\t");
        }
        editable.append("• ");
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z10, @NotNull String tag, @NotNull Editable output, @NotNull XMLReader xmlReader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(xmlReader, "xmlReader");
        if (Intrinsics.areEqual(tag, "ul-tag") || Intrinsics.areEqual(tag, "ol-tag")) {
            if (z10) {
                a(tag);
                return;
            } else {
                a(output);
                return;
            }
        }
        if (Intrinsics.areEqual(tag, "li-tag") && z10) {
            b(output);
        }
    }

    private final void a(Editable editable) {
        if (this.f66242a.size() == 1) {
            editable.append("\n");
        }
        Vector<String> vector = this.f66242a;
        vector.removeElementAt(vector.size() - 1);
        Vector<Integer> vector2 = this.f66243b;
        vector2.removeElementAt(vector2.size() - 1);
    }
}
