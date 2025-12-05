.class public Multiplicacion
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 1

    ldc 5
    ldc 6
    imul
    istore 0

    getstatic java/lang/System/out Ljava/io/PrintStream;

    ldc "El resultado es: "

    invokevirtual java/io/PrintStream/print(Ljava/lang/String;)V
    
    getstatic java/lang/System/out Ljava/io/PrintStream;

    iload 0
    
    invokevirtual java/io/PrintStream/println(I)V

    return
.end method