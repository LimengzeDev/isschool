package org.mockito.cglib.util;

import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.Local;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

class ParallelSorterEmitter extends ClassEmitter {
    private static final Signature CSTRUCT_OBJECT_ARRAY;
    private static final Signature NEW_INSTANCE;
    private static final Type PARALLEL_SORTER;
    private static final Signature SWAP;

    static {
        Type parseType = TypeUtils.parseType("org.mockito.cglib.util.ParallelSorter");
        PARALLEL_SORTER = parseType;
        CSTRUCT_OBJECT_ARRAY = TypeUtils.parseConstructor("Object[]");
        NEW_INSTANCE = new Signature("newInstance", parseType, new Type[]{Constants.TYPE_OBJECT_ARRAY});
        SWAP = TypeUtils.parseSignature("void swap(int, int)");
    }

    public ParallelSorterEmitter(ClassVisitor classVisitor, String str, Object[] objArr) {
        super(classVisitor);
        begin_class(46, 1, str, PARALLEL_SORTER, null, Constants.SOURCE_FILE);
        EmitUtils.null_constructor(this);
        EmitUtils.factory_method(this, NEW_INSTANCE);
        generateConstructor(objArr);
        generateSwap(objArr);
        end_class();
    }

    private String getFieldName(int i) {
        return "FIELD_" + i;
    }

    private void generateConstructor(Object[] objArr) {
        CodeEmitter begin_method = begin_method(1, CSTRUCT_OBJECT_ARRAY, null);
        begin_method.load_this();
        begin_method.super_invoke_constructor();
        begin_method.load_this();
        begin_method.load_arg(0);
        begin_method.super_putfield("a", Constants.TYPE_OBJECT_ARRAY);
        for (int i = 0; i < objArr.length; i++) {
            Type type = Type.getType(objArr[i].getClass());
            declare_field(2, getFieldName(i), type, null);
            begin_method.load_this();
            begin_method.load_arg(0);
            begin_method.push(i);
            begin_method.aaload();
            begin_method.checkcast(type);
            begin_method.putfield(getFieldName(i));
        }
        begin_method.return_value();
        begin_method.end_method();
    }

    private void generateSwap(Object[] objArr) {
        CodeEmitter begin_method = begin_method(1, SWAP, null);
        for (int i = 0; i < objArr.length; i++) {
            Type type = Type.getType(objArr[i].getClass());
            Type componentType = TypeUtils.getComponentType(type);
            Local make_local = begin_method.make_local(type);
            begin_method.load_this();
            begin_method.getfield(getFieldName(i));
            begin_method.store_local(make_local);
            begin_method.load_local(make_local);
            begin_method.load_arg(0);
            begin_method.load_local(make_local);
            begin_method.load_arg(1);
            begin_method.array_load(componentType);
            begin_method.load_local(make_local);
            begin_method.load_arg(1);
            begin_method.load_local(make_local);
            begin_method.load_arg(0);
            begin_method.array_load(componentType);
            begin_method.array_store(componentType);
            begin_method.array_store(componentType);
        }
        begin_method.return_value();
        begin_method.end_method();
    }
}