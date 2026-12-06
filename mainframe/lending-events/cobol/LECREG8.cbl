       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LECREG8.
      *================================================================
      * LECREG8 - CREDITDECISION VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CREDITRC.
       WORKING-STORAGE SECTION.
       01  WS-EOF                        PIC X VALUE 'N'.
       01  WS-READ                       PIC 9(09) VALUE ZERO.
       01  WS-FAILED                     PIC 9(09) VALUE ZERO.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT IN-FILE
           PERFORM UNTIL WS-EOF = 'Y'
              READ IN-FILE
                 AT END MOVE 'Y' TO WS-EOF
                 NOT AT END
                    ADD 1 TO WS-READ
                    PERFORM 1000-CHECK
              END-READ
           END-PERFORM
           CLOSE IN-FILE
           DISPLAY 'LECREG8 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CREDIT_01
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_02
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_03
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_04
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_05
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_06
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_07
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_08
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_09
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_10
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_11
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_12
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_13
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_14
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_15
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_16
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_17
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_18
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_19
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_20
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_21
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_22
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_23
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_24
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_25
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_26
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_27
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_28
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_29
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CREDIT_30
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
