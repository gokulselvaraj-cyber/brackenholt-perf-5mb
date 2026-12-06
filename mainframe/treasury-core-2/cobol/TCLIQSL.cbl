       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TCLIQSL.
      *================================================================
      * TCLIQSL - LIQUIDITYPOSITION VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY LIQUIDRC.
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
           DISPLAY 'TCLIQSL READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * LIQUID_01
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_02
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_03
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_04
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_05
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_06
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_07
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_08
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_09
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_10
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_11
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_12
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_13
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_14
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_15
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_16
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_17
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_18
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_19
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_20
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_21
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_22
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * LIQUID_23
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
