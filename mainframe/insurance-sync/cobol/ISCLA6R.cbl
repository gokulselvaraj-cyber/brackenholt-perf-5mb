       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ISCLA6R.
      *================================================================
      * ISCLA6R - CLAIM VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CLAIMRC.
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
           DISPLAY 'ISCLA6R READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CLAIM_01
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_02
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_03
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_04
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_05
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_06
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_07
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_08
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_09
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_10
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_11
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_12
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_13
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_14
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_15
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_16
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_17
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_18
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_19
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_20
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_21
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_22
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_23
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_24
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_25
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_26
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_27
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_28
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_29
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_30
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
