package io.github.musimusi634.ttmitemtweaks.transformer;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

public class GenericTransformer {
    public static void transform(ClassNode classNode) {
        for (MethodNode methodNode : classNode.methods) {
            if (!isGetCooldowns(methodNode)) continue;
            for (AbstractInsnNode insn : methodNode.instructions.toArray()) {
                if (insn.getOpcode() != Opcodes.ARETURN) continue;
                InsnList instructions = new InsnList();
                instructions.add(new VarInsnNode(Opcodes.ALOAD, 0));
                instructions.add(new MethodInsnNode(
                        Opcodes.INVOKESTATIC,
                        "io/github/musimusi634/ttmitemtweaks/transformer/Methods",
                        "modifyGetCooldowns",
                        "(Lnet/minecraft/world/item/ItemCooldowns;Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/item/ItemCooldowns;",
                        false
                ));
                methodNode.instructions.insertBefore(insn, instructions);
            }
        }
    }

    private static boolean isGetCooldowns(MethodNode method) {
        return (("m_36335_".equals(method.name) || "getCooldowns".equals(method.name))) && "()Lnet/minecraft/world/item/ItemCooldowns;".equals(method.desc);
    }
}
