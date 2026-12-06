       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MPREDLG.
      *================================================================
      * MPREDLG - REDEMPTION VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REDEMPRC.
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
           DISPLAY 'MPREDLG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REDEMP_01
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_02
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_03
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_04
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_05
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_06
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_07
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_08
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_09
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_10
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_11
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_12
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_13
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_14
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_15
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_16
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_17
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_18
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_19
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_20
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_21
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_22
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_23
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_24
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_25
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_26
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_27
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_28
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_29
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_30
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
