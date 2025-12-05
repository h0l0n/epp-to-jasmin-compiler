.class public OperacionLogica
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 1

    ldc 5
    ldc 7

    if_icmplt Lower
    ldc "False"
    goto EndIf

    Lower:
    ldc "True"

    EndIf:
    astore 0

    getstatic java/lang/System/out Ljava/io/PrintStream;
    ldc "is 5 lower than 7?: "

    invokevirtual java/io/PrintStream/print(Ljava/lang/String;)V

    getstatic java/lang/System/out Ljava/io/PrintStream;
    aload 0

    invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

    return
.end method