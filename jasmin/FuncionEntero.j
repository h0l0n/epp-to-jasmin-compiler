.class public FuncionEntero
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2

    ldc "Funcion entera devuelve: "
    invokestatic FuncionEntero/devuelve6()I
    invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
    invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
    
    getstatic java/lang/System/out Ljava/io/PrintStream;
    swap
    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method


.method public static devuelve6()I
    .limit stack 1
    .limit locals 0

    ldc 6

    ireturn
.end method