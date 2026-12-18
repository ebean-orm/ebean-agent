package io.ebean.enhance.asm;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AsmVersionTest {

  @Test
  void readsJava28ClassFile() {
    ClassWriter writer = new ClassWriter(0);
    writer.visit(Opcodes.V28, Opcodes.ACC_PUBLIC, "test/Java28", null, "java/lang/Object", null);
    writer.visitEnd();

    ClassReader reader = new ClassReader(writer.toByteArray());
    boolean[] visited = new boolean[1];
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM9) {
          @Override
          public void visit(
              int version,
              int access,
              String name,
              String signature,
              String superName,
              String[] interfaces) {
            visited[0] = true;
            assertThat(version).isEqualTo(Opcodes.V28);
          }
        };

    reader.accept(visitor, 0);
    assertThat(visited[0]).isTrue();
  }
}
