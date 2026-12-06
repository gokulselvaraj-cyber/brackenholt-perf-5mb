       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FPFXT62.
      *================================================================
      * FPFXT62 - FXTRADE VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY FXTRADRC.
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
           DISPLAY 'FPFXT62 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * FX_TRA_01
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_02
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_03
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_04
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_05
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_06
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_07
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_08
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_09
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_10
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_11
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_12
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_13
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_14
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_15
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_16
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_17
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_18
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_19
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_20
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_21
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_22
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * FX_TRA_23
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
