package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.model.h f10423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0.a f10424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0.e f10425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.f f10426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f10427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0.f f10428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f0.b f10429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0.d f10430h = new f0.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f0.c f10431i = new f0.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Pools.Pool f10432j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m10, @NonNull List<com.bumptech.glide.load.model.g> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        Pools.Pool poolThreadSafeList = FactoryPools.threadSafeList();
        this.f10432j = poolThreadSafeList;
        this.f10423a = new com.bumptech.glide.load.model.h((Pools.Pool<List<Throwable>>) poolThreadSafeList);
        this.f10424b = new f0.a();
        this.f10425c = new f0.e();
        this.f10426d = new f0.f();
        this.f10427e = new com.bumptech.glide.load.data.f();
        this.f10428f = new d0.f();
        this.f10429g = new f0.b();
        setResourceDecoderBucketPriorityList(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private List a(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f10425c.getResourceClasses(cls, cls2)) {
            for (Class cls5 : this.f10428f.getTranscodeClasses(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.g(cls, cls4, cls5, this.f10425c.getDecoders(cls, cls4), this.f10428f.get(cls4, cls5), this.f10432j));
            }
        }
        return arrayList;
    }

    @NonNull
    public <Data> Registry append(@NonNull Class<Data> cls, @NonNull s.a aVar) {
        this.f10424b.append(cls, aVar);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> getImageHeaderParsers() {
        List<ImageHeaderParser> parsers = this.f10429g.getParsers();
        if (parsers.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return parsers;
    }

    @Nullable
    public <Data, TResource, Transcode> q getLoadPath(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        q qVar = this.f10431i.get(cls, cls2, cls3);
        if (this.f10431i.isEmptyLoadPath(qVar)) {
            return null;
        }
        if (qVar == null) {
            List listA = a(cls, cls2, cls3);
            qVar = listA.isEmpty() ? null : new q(cls, cls2, cls3, listA, this.f10432j);
            this.f10431i.put(cls, cls2, cls3, qVar);
        }
        return qVar;
    }

    @NonNull
    public <Model> List<com.bumptech.glide.load.model.g> getModelLoaders(@NonNull Model model) {
        return this.f10423a.getModelLoaders(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> getRegisteredResourceClasses(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> arrayList = this.f10430h.get(cls, cls2, cls3);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            Iterator<Class<?>> it = this.f10423a.getDataClasses(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f10425c.getResourceClasses(it.next(), cls2)) {
                    if (!this.f10428f.getTranscodeClasses(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            this.f10430h.put(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
        }
        return arrayList;
    }

    @NonNull
    public <X> s.f getResultEncoder(@NonNull s sVar) throws NoResultEncoderAvailableException {
        s.f fVar = this.f10426d.get(sVar.getResourceClass());
        if (fVar != null) {
            return fVar;
        }
        throw new NoResultEncoderAvailableException(sVar.getResourceClass());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.e getRewinder(@NonNull X x10) {
        return this.f10427e.build(x10);
    }

    @NonNull
    public <X> s.a getSourceEncoder(@NonNull X x10) throws NoSourceEncoderAvailableException {
        s.a encoder = this.f10424b.getEncoder(x10.getClass());
        if (encoder != null) {
            return encoder;
        }
        throw new NoSourceEncoderAvailableException(x10.getClass());
    }

    public boolean isResourceEncoderAvailable(@NonNull s sVar) {
        return this.f10426d.get(sVar.getResourceClass()) != null;
    }

    @NonNull
    public <Data> Registry prepend(@NonNull Class<Data> cls, @NonNull s.a aVar) {
        this.f10424b.prepend(cls, aVar);
        return this;
    }

    @NonNull
    @Deprecated
    public <Data> Registry register(@NonNull Class<Data> cls, @NonNull s.a aVar) {
        return append(cls, aVar);
    }

    @NonNull
    public <Model, Data> Registry replace(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        this.f10423a.replace(cls, cls2, gVar);
        return this;
    }

    @NonNull
    public final Registry setResourceDecoderBucketPriorityList(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f10425c.setBucketPriorityList(arrayList);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry append(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull s.e eVar) {
        append("legacy_append", cls, cls2, eVar);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry prepend(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull s.e eVar) {
        prepend("legacy_prepend_all", cls, cls2, eVar);
        return this;
    }

    @NonNull
    @Deprecated
    public <TResource> Registry register(@NonNull Class<TResource> cls, @NonNull s.f fVar) {
        return append((Class) cls, fVar);
    }

    @NonNull
    public <Data, TResource> Registry append(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull s.e eVar) {
        this.f10425c.append(str, eVar, cls, cls2);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry prepend(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull s.e eVar) {
        this.f10425c.prepend(str, eVar, cls, cls2);
        return this;
    }

    @NonNull
    public Registry register(@NonNull e.a aVar) {
        this.f10427e.register(aVar);
        return this;
    }

    @NonNull
    public <TResource> Registry append(@NonNull Class<TResource> cls, @NonNull s.f fVar) {
        this.f10426d.append(cls, fVar);
        return this;
    }

    @NonNull
    public <TResource> Registry prepend(@NonNull Class<TResource> cls, @NonNull s.f fVar) {
        this.f10426d.prepend(cls, fVar);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry register(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull d0.e eVar) {
        this.f10428f.register(cls, cls2, eVar);
        return this;
    }

    @NonNull
    public <Model, Data> Registry append(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        this.f10423a.append(cls, cls2, gVar);
        return this;
    }

    @NonNull
    public <Model, Data> Registry prepend(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull w.g gVar) {
        this.f10423a.prepend(cls, cls2, gVar);
        return this;
    }

    @NonNull
    public Registry register(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f10429g.add(imageHeaderParser);
        return this;
    }
}
