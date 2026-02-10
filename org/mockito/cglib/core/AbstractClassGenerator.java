package org.mockito.cglib.core;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.mockito.asm.ClassReader;

public abstract class AbstractClassGenerator implements ClassGenerator {
    private boolean attemptLoad;
    private ClassLoader classLoader;
    private String className;
    private Object key;
    private String namePrefix;
    private Source source;
    private static final Object NAME_KEY = new Object();
    private static final ThreadLocal CURRENT = new ThreadLocal();
    private GeneratorStrategy strategy = DefaultGeneratorStrategy.INSTANCE;
    private NamingPolicy namingPolicy = DefaultNamingPolicy.INSTANCE;
    private boolean useCache = true;

    protected abstract Object firstInstance(Class cls) throws Exception;

    protected abstract ClassLoader getDefaultClassLoader();

    protected abstract Object nextInstance(Object obj) throws Exception;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Source {
        Map cache = new WeakHashMap();
        String name;

        public Source(String str) {
            this.name = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractClassGenerator(Source source) {
        this.source = source;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNamePrefix(String str) {
        this.namePrefix = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String getClassName() {
        if (this.className == null) {
            this.className = getClassName(getClassLoader());
        }
        return this.className;
    }

    private String getClassName(ClassLoader classLoader) {
        final Set classNameCache = getClassNameCache(classLoader);
        return this.namingPolicy.getClassName(this.namePrefix, this.source.name, this.key, new Predicate() { // from class: org.mockito.cglib.core.AbstractClassGenerator.1
            @Override // org.mockito.cglib.core.Predicate
            public boolean evaluate(Object obj) {
                return classNameCache.contains(obj);
            }
        });
    }

    private Set getClassNameCache(ClassLoader classLoader) {
        return (Set) ((Map) this.source.cache.get(classLoader)).get(NAME_KEY);
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    public void setNamingPolicy(NamingPolicy namingPolicy) {
        if (namingPolicy == null) {
            namingPolicy = DefaultNamingPolicy.INSTANCE;
        }
        this.namingPolicy = namingPolicy;
    }

    public NamingPolicy getNamingPolicy() {
        return this.namingPolicy;
    }

    public void setUseCache(boolean z) {
        this.useCache = z;
    }

    public boolean getUseCache() {
        return this.useCache;
    }

    public void setAttemptLoad(boolean z) {
        this.attemptLoad = z;
    }

    public boolean getAttemptLoad() {
        return this.attemptLoad;
    }

    public void setStrategy(GeneratorStrategy generatorStrategy) {
        if (generatorStrategy == null) {
            generatorStrategy = DefaultGeneratorStrategy.INSTANCE;
        }
        this.strategy = generatorStrategy;
    }

    public GeneratorStrategy getStrategy() {
        return this.strategy;
    }

    public static AbstractClassGenerator getCurrent() {
        return (AbstractClassGenerator) CURRENT.get();
    }

    public ClassLoader getClassLoader() {
        ClassLoader classLoader = this.classLoader;
        if (classLoader == null) {
            classLoader = getDefaultClassLoader();
        }
        if (classLoader == null) {
            classLoader = getClass().getClassLoader();
        }
        if (classLoader == null) {
            classLoader = Thread.currentThread().getContextClassLoader();
        }
        if (classLoader != null) {
            return classLoader;
        }
        throw new IllegalStateException("Cannot determine classloader");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object create(Object obj) {
        try {
            synchronized (this.source) {
                ClassLoader classLoader = getClassLoader();
                Map map = (Map) this.source.cache.get(classLoader);
                Class<?> cls = null;
                cls = null;
                Object obj2 = null;
                if (map == null) {
                    map = new HashMap();
                    map.put(NAME_KEY, new HashSet());
                    this.source.cache.put(classLoader, map);
                } else if (this.useCache) {
                    Reference reference = (Reference) map.get(obj);
                    if (reference != null) {
                        obj2 = reference.get();
                    }
                    cls = (Class) obj2;
                }
                if (cls == null) {
                    ThreadLocal threadLocal = CURRENT;
                    Object obj3 = threadLocal.get();
                    threadLocal.set(this);
                    this.key = obj;
                    if (this.attemptLoad) {
                        try {
                            cls = classLoader.loadClass(getClassName());
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                    if (cls == null) {
                        byte[] generate = this.strategy.generate(this);
                        String className = ClassNameReader.getClassName(new ClassReader(generate));
                        getClassNameCache(classLoader).add(className);
                        cls = ReflectUtils.defineClass(className, generate, classLoader);
                    }
                    if (this.useCache) {
                        map.put(obj, new WeakReference(cls));
                    }
                    Object firstInstance = firstInstance(cls);
                    CURRENT.set(obj3);
                    return firstInstance;
                }
                return firstInstance(cls);
            }
        } catch (Error e) {
            throw e;
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new CodeGenerationException(e3);
        }
    }
}