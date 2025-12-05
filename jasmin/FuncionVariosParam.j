.class public FuncionVariosParam
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 3
    .limit locals 2

    ldc 6
    istore 0
    ldc 4
    istore 1

    ; concatenar string y valor operando 1
    iload 0
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    ldc " + "
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;

    ; concatenar string y valor operando 2
    iload 1
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    ; concatenar asignacion
    ldc " = "
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    ; calcular cuadrado y concatenar
    iload 0
    iload 1
    invokestatic FuncionVariosParam/sumar(II)I
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    ; imprimir
    getstatic java/lang/System/out Ljava/io/PrintStream;
    swap
    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method


.method public static sumar(II)I
    .limit stack 2
    .limit locals 2

    iload 0     ; local 0 = param 0
    iload 1     ; local 1 = param 1
    iadd

    ireturn
.end method