.class public While
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 1

    ; i = 5
    ldc 2
    istore 0    

    WhileStart:
        ; evaluar condicion
        iload 0
        ldc 10
        if_icmpge WhileEnd

        ; Concatenamos string + contador
        ldc "Variable: "
        iload 0
        invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
        invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
        
        ; imprimimos
        getstatic java/lang/System/out Ljava/io/PrintStream;
        swap
        invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

        ; modificamos
        iload 0
        ldc -2
        imul
        istore 0

        goto WhileStart

    WhileEnd:

    return
.end method 