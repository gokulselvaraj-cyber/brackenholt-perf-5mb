       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TCCASAQ.
      *================================================================
      * TCCASAQ - CASHFORECAST VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CASHFORC.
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
           DISPLAY 'TCCASAQ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CASH_F_01
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_02
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_03
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_04
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_05
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_06
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_07
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_08
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_09
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_10
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_11
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_12
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_13
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_14
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_15
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_16
           IF WS-READ > 0
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_17
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_18
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_19
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_20
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_21
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * CASH_F_22
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
