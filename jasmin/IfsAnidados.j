.class public IfsAnidados
.super java/lang/Object

.method public static main([Ljava/lang/String;)V
    .limit stack 2
    .limit locals 5
    
    ldc 0       
    istore 0    ; a
    ldc 1
    istore 1    ; b
    ldc 5
    istore 2    ; c
    ldc 3
    istore 3    ; d
    getstatic java/lang/System/out Ljava/io/PrintStream;
    astore 4            ; out


    iload 2
    iload 3
    if_icmpgt Else1     ; if (c > d)
        ; THEN
        aload 4
        ldc "c es mayor que d"
        invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

        ; mas codigo...

        goto EndIf1

    Else1:              ; !(c > d)
        aload 4
        ldc "c es menor que d"
        invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

        iload 1
        ifeq Else2          ; if (b == 0)
            ; b == 0
            aload 4
            ldc "b es igual a 0"
            invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

            iload 0
            ifeq Else3          ; if (a == 0)
                ; a == 0
                aload 4
                ldc "a es igual a 0"
                invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V
                goto EndIf3
            Else3:              ; !(a == 0)
                ; a != 0
                aload 4
                ldc "a es distinto a 0"
                invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V
            EndIf3:
            goto EndIf2

        Else2:              ; !(b == 0)
            ; b != 0
            aload 4
            ldc "b es distinto de 0"
            invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V
        EndIf2:

    EndIf1:
    return
.end method