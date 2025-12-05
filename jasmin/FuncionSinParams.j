.class public FuncionSinParams
.super java/lang/Object

.method public static main([Ljava/lang/String;)V

    invokestatic FuncionSinParams/holaMundo()V

    return
.end method


.method public static holaMundo()V
    .limit stack 2
    .limit locals 0

    getstatic java/lang/System/out Ljava/io/PrintStream;
    ldc "Hola mundo!"
    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method