       IDENTIFICATION DIVISION.
       PROGRAM-ID.    OEIDE7F.
      *================================================================
      * OEIDE7F - IDENTITYCHECK VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY IDENTIRC.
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
           DISPLAY 'OEIDE7F READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * IDENTI_01
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_02
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_03
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_04
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_05
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_06
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_07
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_08
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_09
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_10
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_11
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_12
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_13
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_14
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_15
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_16
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_17
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_18
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_19
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_20
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_21
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * IDENTI_22
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
