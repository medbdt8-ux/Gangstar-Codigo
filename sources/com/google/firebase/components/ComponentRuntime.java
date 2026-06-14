package com.google.firebase.components;

import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentRuntime implements ComponentContainer, ComponentLoader {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Provider f28549i = new Provider() { // from class: com.google.firebase.components.i
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f28550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f28551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f28552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f28553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set f28554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EventBus f28555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f28556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ComponentRegistrarProcessor f28557h;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f28558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f28559b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f28560c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ComponentRegistrarProcessor f28561d = ComponentRegistrarProcessor.f28548a;

        Builder(Executor executor) {
            this.f28558a = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar b(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public Builder addComponent(Component<?> component) {
            this.f28560c.add(component);
            return this;
        }

        public Builder addComponentRegistrar(final ComponentRegistrar componentRegistrar) {
            this.f28559b.add(new Provider() { // from class: com.google.firebase.components.m
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return ComponentRuntime.Builder.b(componentRegistrar);
                }
            });
            return this;
        }

        public Builder addLazyComponentRegistrars(Collection<Provider<ComponentRegistrar>> collection) {
            this.f28559b.addAll(collection);
            return this;
        }

        public ComponentRuntime build() {
            return new ComponentRuntime(this.f28558a, this.f28559b, this.f28560c, this.f28561d);
        }

        public Builder setProcessor(ComponentRegistrarProcessor componentRegistrarProcessor) {
            this.f28561d = componentRegistrarProcessor;
            return this;
        }
    }

    public static Builder builder(Executor executor) {
        return new Builder(executor);
    }

    private void e(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f28553d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Provider) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f28557h.processRegistrar(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = ((Component) it2.next()).getProvidedInterfaces().toArray();
                int length = array.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        Object obj = array[i10];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f28554e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f28554e.add(obj.toString());
                        }
                        i10++;
                    }
                }
            }
            if (this.f28550a.isEmpty()) {
                CycleDetector.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f28550a.keySet());
                arrayList2.addAll(list);
                CycleDetector.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final Component component = (Component) it3.next();
                this.f28550a.put(component, new Lazy(new Provider() { // from class: com.google.firebase.components.j
                    @Override // com.google.firebase.inject.Provider
                    public final Object get() {
                        return this.f28600a.h(component);
                    }
                }));
            }
            arrayList.addAll(n(list));
            arrayList.addAll(o());
            m();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        l();
    }

    private void f(Map map, boolean z10) {
        for (Map.Entry entry : map.entrySet()) {
            Component component = (Component) entry.getKey();
            Provider provider = (Provider) entry.getValue();
            if (component.isAlwaysEager() || (component.isEagerInDefaultApp() && z10)) {
                provider.get();
            }
        }
        this.f28555f.b();
    }

    private static List g(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h(Component component) {
        return component.getFactory().create(new RestrictedComponentContainer(component, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ComponentRegistrar k(ComponentRegistrar componentRegistrar) {
        return componentRegistrar;
    }

    private void l() {
        Boolean bool = (Boolean) this.f28556g.get();
        if (bool != null) {
            f(this.f28550a, bool.booleanValue());
        }
    }

    private void m() {
        for (Component component : this.f28550a.keySet()) {
            for (Dependency dependency : component.getDependencies()) {
                if (dependency.isSet() && !this.f28552c.containsKey(dependency.getInterface())) {
                    this.f28552c.put(dependency.getInterface(), LazySet.b(Collections.emptySet()));
                } else if (this.f28551b.containsKey(dependency.getInterface())) {
                    continue;
                } else {
                    if (dependency.isRequired()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", component, dependency.getInterface()));
                    }
                    if (!dependency.isSet()) {
                        this.f28551b.put(dependency.getInterface(), OptionalProvider.d());
                    }
                }
            }
        }
    }

    private List n(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Component component = (Component) it.next();
            if (component.isValue()) {
                final Provider provider = (Provider) this.f28550a.get(component);
                for (Qualified qualified : component.getProvidedInterfaces()) {
                    if (this.f28551b.containsKey(qualified)) {
                        final OptionalProvider optionalProvider = (OptionalProvider) ((Provider) this.f28551b.get(qualified));
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.k
                            @Override // java.lang.Runnable
                            public final void run() {
                                optionalProvider.i(provider);
                            }
                        });
                    } else {
                        this.f28551b.put(qualified, provider);
                    }
                }
            }
        }
        return arrayList;
    }

    private List o() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f28550a.entrySet()) {
            Component component = (Component) entry.getKey();
            if (!component.isValue()) {
                Provider provider = (Provider) entry.getValue();
                for (Qualified qualified : component.getProvidedInterfaces()) {
                    if (!map.containsKey(qualified)) {
                        map.put(qualified, new HashSet());
                    }
                    ((Set) map.get(qualified)).add(provider);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f28552c.containsKey(entry2.getKey())) {
                final LazySet lazySet = (LazySet) this.f28552c.get(entry2.getKey());
                for (final Provider provider2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            lazySet.a(provider2);
                        }
                    });
                }
            } else {
                this.f28552c.put((Qualified) entry2.getKey(), LazySet.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    private static Iterable p(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            final ComponentRegistrar componentRegistrar = (ComponentRegistrar) it.next();
            arrayList.add(new Provider() { // from class: com.google.firebase.components.h
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return ComponentRuntime.k(componentRegistrar);
                }
            });
        }
        return arrayList;
    }

    @Override // com.google.firebase.dynamicloading.ComponentLoader
    public void discoverComponents() {
        synchronized (this) {
            try {
                if (this.f28553d.isEmpty()) {
                    return;
                }
                e(new ArrayList());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Object get(Qualified qualified) {
        return super.get(qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Deferred getDeferred(Class cls) {
        return super.getDeferred(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Provider getProvider(Class cls) {
        return super.getProvider(cls);
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    @VisibleForTesting
    public void initializeAllComponentsForTests() {
        Iterator it = this.f28550a.values().iterator();
        while (it.hasNext()) {
            ((Provider) it.next()).get();
        }
    }

    public void initializeEagerComponents(boolean z10) {
        HashMap map;
        if (androidx.compose.animation.core.a.a(this.f28556g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f28550a);
            }
            f(map, z10);
        }
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Set setOf(Qualified qualified) {
        return super.setOf(qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Provider setOfProvider(Class cls) {
        return super.setOfProvider(cls);
    }

    @Deprecated
    public ComponentRuntime(Executor executor, Iterable<ComponentRegistrar> iterable, Component<?>... componentArr) {
        this(executor, p(iterable), Arrays.asList(componentArr), ComponentRegistrarProcessor.f28548a);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Object get(Class cls) {
        return super.get(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public <T> Deferred<T> getDeferred(Qualified<T> qualified) {
        Provider<T> provider = getProvider(qualified);
        return provider == null ? OptionalProvider.d() : provider instanceof OptionalProvider ? (OptionalProvider) provider : OptionalProvider.h(provider);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> Provider<T> getProvider(Qualified<T> qualified) {
        Preconditions.checkNotNull(qualified, "Null interface requested.");
        return (Provider) this.f28551b.get(qualified);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public /* bridge */ /* synthetic */ Set setOf(Class cls) {
        return super.setOf(cls);
    }

    @Override // com.google.firebase.components.ComponentContainer
    public synchronized <T> Provider<Set<T>> setOfProvider(Qualified<T> qualified) {
        LazySet lazySet = (LazySet) this.f28552c.get(qualified);
        if (lazySet != null) {
            return lazySet;
        }
        return f28549i;
    }

    private ComponentRuntime(Executor executor, Iterable iterable, Collection collection, ComponentRegistrarProcessor componentRegistrarProcessor) {
        this.f28550a = new HashMap();
        this.f28551b = new HashMap();
        this.f28552c = new HashMap();
        this.f28554e = new HashSet();
        this.f28556g = new AtomicReference();
        EventBus eventBus = new EventBus(executor);
        this.f28555f = eventBus;
        this.f28557h = componentRegistrarProcessor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Component.of(eventBus, (Class<EventBus>) EventBus.class, (Class<? super EventBus>[]) new Class[]{Subscriber.class, Publisher.class}));
        arrayList.add(Component.of(this, (Class<ComponentRuntime>) ComponentLoader.class, (Class<? super ComponentRuntime>[]) new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Component component = (Component) it.next();
            if (component != null) {
                arrayList.add(component);
            }
        }
        this.f28553d = g(iterable);
        e(arrayList);
    }
}
