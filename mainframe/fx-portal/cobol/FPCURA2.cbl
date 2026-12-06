       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FPCURA2.
      *================================================================
      * FPCURA2 - CURRENCYPAIR VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CURRENRC.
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
           DISPLAY 'FPCURA2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CURREN_01
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_02
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_03
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_04
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_05
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_06
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_07
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_08
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_09
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_10
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_11
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_12
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_13
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_14
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_15
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_16
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_17
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_18
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_19
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_20
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_21
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_22
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CURREN_23
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
