       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FPFXQAR.
      *================================================================
      * FPFXQAR - FXQUOTE VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY FXQUOTRC.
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
           DISPLAY 'FPFXQAR READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * FX_QUO_01
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_02
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_03
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_04
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_05
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_06
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_07
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_08
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_09
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_10
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_11
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_12
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_13
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_14
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_15
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_16
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_17
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_18
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_19
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_20
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_21
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_22
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_23
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_24
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_25
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_26
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_27
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_28
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * FX_QUO_29
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
