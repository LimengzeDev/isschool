package org.mockito.asm.tree.analysis;

import java.util.List;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;

public interface Interpreter {
    Value binaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2) throws AnalyzerException;

    Value copyOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException;

    Value merge(Value value, Value value2);

    Value naryOperation(AbstractInsnNode abstractInsnNode, List list) throws AnalyzerException;

    Value newOperation(AbstractInsnNode abstractInsnNode) throws AnalyzerException;

    Value newValue(Type type);

    Value ternaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2, Value value3) throws AnalyzerException;

    Value unaryOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException;
}