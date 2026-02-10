package org.mockito.asm.tree.analysis;

import java.util.List;
import org.mockito.asm.Type;

public class SimpleVerifier extends BasicVerifier {
    private final Type currentClass;
    private final List currentClassInterfaces;
    private final Type currentSuperClass;
    private final boolean isInterface;

    public SimpleVerifier() {
        this(null, null, false);
    }

    public SimpleVerifier(Type type, Type type2, boolean z) {
        this(type, type2, null, z);
    }

    public SimpleVerifier(Type type, Type type2, List list, boolean z) {
        this.currentClass = type;
        this.currentSuperClass = type2;
        this.currentClassInterfaces = list;
        this.isInterface = z;
    }

    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    public Value newValue(Type type) {
        int sort;
        if (type == null) {
            return BasicValue.UNINITIALIZED_VALUE;
        }
        boolean z = type.getSort() == 9;
        if (z && ((sort = type.getElementType().getSort()) == 1 || sort == 2 || sort == 3 || sort == 4)) {
            return new BasicValue(type);
        }
        Value newValue = super.newValue(type);
        if (newValue == BasicValue.REFERENCE_VALUE) {
            if (z) {
                String descriptor = ((BasicValue) newValue(type.getElementType())).getType().getDescriptor();
                for (int i = 0; i < type.getDimensions(); i++) {
                    descriptor = '[' + descriptor;
                }
                return new BasicValue(Type.getType(descriptor));
            }
            return new BasicValue(type);
        }
        return newValue;
    }

    @Override // org.mockito.asm.tree.analysis.BasicVerifier
    protected boolean isArrayValue(Value value) {
        Type type = ((BasicValue) value).getType();
        return type != null && ("Lnull;".equals(type.getDescriptor()) || type.getSort() == 9);
    }

    @Override // org.mockito.asm.tree.analysis.BasicVerifier
    protected Value getElementValue(Value value) throws AnalyzerException {
        Type type = ((BasicValue) value).getType();
        if (type != null) {
            if (type.getSort() == 9) {
                return newValue(Type.getType(type.getDescriptor().substring(1)));
            }
            if ("Lnull;".equals(type.getDescriptor())) {
                return value;
            }
        }
        throw new Error("Internal error");
    }

    @Override // org.mockito.asm.tree.analysis.BasicVerifier
    protected boolean isSubTypeOf(Value value, Value value2) {
        Type type = ((BasicValue) value2).getType();
        Type type2 = ((BasicValue) value).getType();
        switch (type.getSort()) {
            case 5:
            case 6:
            case 7:
            case 8:
                return type2 == type;
            case 9:
            case 10:
                if ("Lnull;".equals(type2.getDescriptor())) {
                    return true;
                }
                if (type2.getSort() == 10 || type2.getSort() == 9) {
                    return isAssignableFrom(type, type2);
                }
                return false;
            default:
                throw new Error("Internal error");
        }
    }

    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    public Value merge(Value value, Value value2) {
        if (value.equals(value2)) {
            return value;
        }
        Type type = ((BasicValue) value).getType();
        Type type2 = ((BasicValue) value2).getType();
        if (type != null && ((type.getSort() == 10 || type.getSort() == 9) && type2 != null && (type2.getSort() == 10 || type2.getSort() == 9))) {
            if ("Lnull;".equals(type.getDescriptor())) {
                return value2;
            }
            if ("Lnull;".equals(type2.getDescriptor()) || isAssignableFrom(type, type2)) {
                return value;
            }
            if (isAssignableFrom(type2, type)) {
                return value2;
            }
            while (type != null && !isInterface(type)) {
                type = getSuperClass(type);
                if (isAssignableFrom(type, type2)) {
                    return newValue(type);
                }
            }
            return BasicValue.REFERENCE_VALUE;
        }
        return BasicValue.UNINITIALIZED_VALUE;
    }

    protected boolean isInterface(Type type) {
        Type type2 = this.currentClass;
        if (type2 != null && type.equals(type2)) {
            return this.isInterface;
        }
        return getClass(type).isInterface();
    }

    protected Type getSuperClass(Type type) {
        Type type2 = this.currentClass;
        if (type2 != null && type.equals(type2)) {
            return this.currentSuperClass;
        }
        Class superclass = getClass(type).getSuperclass();
        if (superclass == null) {
            return null;
        }
        return Type.getType(superclass);
    }

    protected boolean isAssignableFrom(Type type, Type type2) {
        if (type.equals(type2)) {
            return true;
        }
        Type type3 = this.currentClass;
        if (type3 != null && type.equals(type3)) {
            if (getSuperClass(type2) == null) {
                return false;
            }
            return isAssignableFrom(type, getSuperClass(type2));
        }
        Type type4 = this.currentClass;
        if (type4 != null && type2.equals(type4)) {
            if (isAssignableFrom(type, this.currentSuperClass)) {
                return true;
            }
            if (this.currentClassInterfaces != null) {
                for (int i = 0; i < this.currentClassInterfaces.size(); i++) {
                    if (isAssignableFrom(type, (Type) this.currentClassInterfaces.get(i))) {
                        return true;
                    }
                }
            }
            return false;
        }
        return getClass(type).isAssignableFrom(getClass(type2));
    }

    protected Class getClass(Type type) {
        try {
            if (type.getSort() == 9) {
                return Class.forName(type.getDescriptor().replace('/', '.'));
            }
            return Class.forName(type.getClassName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e.toString());
        }
    }
}