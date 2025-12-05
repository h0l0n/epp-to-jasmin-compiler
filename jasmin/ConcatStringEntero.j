.class public ConcatStringEntero
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 6
    .limit locals 1

    ; string inicial
    ldc "El número es: "

    ; de número a string
    ldc 42
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;

    ; concatenar string inicial y numero en string
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;

    ; Imprimirlo
    getstatic java/lang/System/out Ljava/io/PrintStream;
    swap
    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method
