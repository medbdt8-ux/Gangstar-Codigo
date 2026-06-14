package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class f1 implements AbstractMessage.BuilderParent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractMessage.BuilderParent f14695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f14696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f14698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f14700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f14701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f14702h;

    private static class a extends AbstractList implements List {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f1 f14703a;

        a(f1 f1Var) {
            this.f14703a = f1Var;
        }

        void c() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14703a.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public AbstractMessage.Builder get(int i10) {
            return this.f14703a.getBuilder(i10);
        }
    }

    private static class b extends AbstractList implements List {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f1 f14704a;

        b(f1 f1Var) {
            this.f14704a = f1Var;
        }

        void c() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14704a.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public AbstractMessage get(int i10) {
            return this.f14704a.getMessage(i10);
        }
    }

    private static class c extends AbstractList implements List {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        f1 f14705a;

        c(f1 f1Var) {
            this.f14705a = f1Var;
        }

        void c() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14705a.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public MessageOrBuilder get(int i10) {
            return this.f14705a.getMessageOrBuilder(i10);
        }
    }

    public f1(List<AbstractMessage> list, boolean z10, AbstractMessage.BuilderParent builderParent, boolean z11) {
        this.f14696b = list;
        this.f14697c = z10;
        this.f14695a = builderParent;
        this.f14699e = z11;
    }

    private void a() {
        if (this.f14698d == null) {
            this.f14698d = new ArrayList(this.f14696b.size());
            for (int i10 = 0; i10 < this.f14696b.size(); i10++) {
                this.f14698d.add(null);
            }
        }
    }

    private void b() {
        if (this.f14697c) {
            return;
        }
        this.f14696b = new ArrayList(this.f14696b);
        this.f14697c = true;
    }

    private AbstractMessage c(int i10, boolean z10) {
        List list = this.f14698d;
        if (list == null) {
            return (AbstractMessage) this.f14696b.get(i10);
        }
        j1 j1Var = (j1) list.get(i10);
        return j1Var == null ? (AbstractMessage) this.f14696b.get(i10) : z10 ? j1Var.build() : j1Var.getMessage();
    }

    private void d() {
        b bVar = this.f14700f;
        if (bVar != null) {
            bVar.c();
        }
        a aVar = this.f14701g;
        if (aVar != null) {
            aVar.c();
        }
        c cVar = this.f14702h;
        if (cVar != null) {
            cVar.c();
        }
    }

    private void e() {
        AbstractMessage.BuilderParent builderParent;
        if (!this.f14699e || (builderParent = this.f14695a) == null) {
            return;
        }
        builderParent.markDirty();
        this.f14699e = false;
    }

    public f1 addAllMessages(Iterable<AbstractMessage> iterable) {
        int size;
        Iterator<AbstractMessage> it = iterable.iterator();
        while (it.hasNext()) {
            Internal.a(it.next());
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty()) {
                return this;
            }
            size = collection.size();
        } else {
            size = -1;
        }
        b();
        if (size >= 0) {
            List list = this.f14696b;
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        Iterator<AbstractMessage> it2 = iterable.iterator();
        while (it2.hasNext()) {
            addMessage(it2.next());
        }
        e();
        d();
        return this;
    }

    public AbstractMessage.Builder addBuilder(AbstractMessage abstractMessage) {
        b();
        a();
        j1 j1Var = new j1(abstractMessage, this, this.f14699e);
        this.f14696b.add(null);
        this.f14698d.add(j1Var);
        e();
        d();
        return j1Var.getBuilder();
    }

    public f1 addMessage(AbstractMessage abstractMessage) {
        Internal.a(abstractMessage);
        b();
        this.f14696b.add(abstractMessage);
        List list = this.f14698d;
        if (list != null) {
            list.add(null);
        }
        e();
        d();
        return this;
    }

    public List<AbstractMessage> build() {
        this.f14699e = true;
        boolean z10 = this.f14697c;
        if (!z10 && this.f14698d == null) {
            return this.f14696b;
        }
        if (!z10) {
            for (int i10 = 0; i10 < this.f14696b.size(); i10++) {
                Message message = (Message) this.f14696b.get(i10);
                j1 j1Var = (j1) this.f14698d.get(i10);
                if (j1Var == null || j1Var.build() == message) {
                }
            }
            return this.f14696b;
        }
        b();
        for (int i11 = 0; i11 < this.f14696b.size(); i11++) {
            this.f14696b.set(i11, c(i11, true));
        }
        List<AbstractMessage> listUnmodifiableList = Collections.unmodifiableList(this.f14696b);
        this.f14696b = listUnmodifiableList;
        this.f14697c = false;
        return listUnmodifiableList;
    }

    public void clear() {
        this.f14696b = Collections.emptyList();
        this.f14697c = false;
        List<j1> list = this.f14698d;
        if (list != null) {
            for (j1 j1Var : list) {
                if (j1Var != null) {
                    j1Var.dispose();
                }
            }
            this.f14698d = null;
        }
        e();
        d();
    }

    public void dispose() {
        this.f14695a = null;
    }

    public AbstractMessage.Builder getBuilder(int i10) {
        a();
        j1 j1Var = (j1) this.f14698d.get(i10);
        if (j1Var == null) {
            j1 j1Var2 = new j1((AbstractMessage) this.f14696b.get(i10), this, this.f14699e);
            this.f14698d.set(i10, j1Var2);
            j1Var = j1Var2;
        }
        return j1Var.getBuilder();
    }

    public List<AbstractMessage.Builder> getBuilderList() {
        if (this.f14701g == null) {
            this.f14701g = new a(this);
        }
        return this.f14701g;
    }

    public int getCount() {
        return this.f14696b.size();
    }

    public AbstractMessage getMessage(int i10) {
        return c(i10, false);
    }

    public List<AbstractMessage> getMessageList() {
        if (this.f14700f == null) {
            this.f14700f = new b(this);
        }
        return this.f14700f;
    }

    public MessageOrBuilder getMessageOrBuilder(int i10) {
        List list = this.f14698d;
        if (list == null) {
            return (MessageOrBuilder) this.f14696b.get(i10);
        }
        j1 j1Var = (j1) list.get(i10);
        return j1Var == null ? (MessageOrBuilder) this.f14696b.get(i10) : j1Var.getMessageOrBuilder();
    }

    public List<MessageOrBuilder> getMessageOrBuilderList() {
        if (this.f14702h == null) {
            this.f14702h = new c(this);
        }
        return this.f14702h;
    }

    public boolean isEmpty() {
        return this.f14696b.isEmpty();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public void markDirty() {
        e();
    }

    public void remove(int i10) {
        j1 j1Var;
        b();
        this.f14696b.remove(i10);
        List list = this.f14698d;
        if (list != null && (j1Var = (j1) list.remove(i10)) != null) {
            j1Var.dispose();
        }
        e();
        d();
    }

    public f1 setMessage(int i10, AbstractMessage abstractMessage) {
        j1 j1Var;
        Internal.a(abstractMessage);
        b();
        this.f14696b.set(i10, abstractMessage);
        List list = this.f14698d;
        if (list != null && (j1Var = (j1) list.set(i10, null)) != null) {
            j1Var.dispose();
        }
        e();
        d();
        return this;
    }

    public f1 addMessage(int i10, AbstractMessage abstractMessage) {
        Internal.a(abstractMessage);
        b();
        this.f14696b.add(i10, abstractMessage);
        List list = this.f14698d;
        if (list != null) {
            list.add(i10, null);
        }
        e();
        d();
        return this;
    }

    public AbstractMessage.Builder addBuilder(int i10, AbstractMessage abstractMessage) {
        b();
        a();
        j1 j1Var = new j1(abstractMessage, this, this.f14699e);
        this.f14696b.add(i10, null);
        this.f14698d.add(i10, j1Var);
        e();
        d();
        return j1Var.getBuilder();
    }
}
