.class public FuncionUnParam
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 1

    ldc 6
    istore 0

    ; concatenar string y valor inicial
    iload 0
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    ldc " elevado al cuadrado es "
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    ; calcular cuadrado y concatenar
    iload 0
    invokestatic FuncionUnParam/elevarAlCuadrado(I)I
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    ; imprimir
    getstatic java/lang/System/out Ljava/io/PrintStream;
    swap
    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method


.method public static elevarAlCuadrado(I)I
    .limit stack 2
    .limit locals 1

    iload 0     ; local 0 = param 0
    dup
    imul

    ireturn
.end method