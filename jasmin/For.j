.class public For
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 2

    ; limite = 5
    ldc 5
    istore 0    

    ; contador = 0
    ldc 0
    istore 1

    ForStart:
        iload 1
        iload 0
        if_icmpge EndFor    ; if (contador >= limite) goto EndFor

        ; Concatenamos string + contador
        ldc "Contador: "
        iload 1
        invokestatic java/lang/String/valueOf(I)Ljava/lang/String;
        invokevirtual java/lang/String/concat(Ljava/lang/String;)Ljava/lang/String;
        
        ; imprimimos
        getstatic java/lang/System/out Ljava/io/PrintStream;
        swap
        invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

        ; contador ++
        iinc 1 1

        goto ForStart
    EndFor:   

    return
.end method