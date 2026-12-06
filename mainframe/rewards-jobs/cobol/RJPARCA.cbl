       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RJPARCA.
      *================================================================
      * RJPARCA - PARTNER VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PARTNERC.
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
           DISPLAY 'RJPARCA READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PARTNE_01
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_02
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_03
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_04
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_05
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_06
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_07
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_08
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_09
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_10
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_11
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_12
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_13
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_14
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_15
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_16
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_17
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_18
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_19
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_20
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_21
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_22
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * PARTNE_23
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
