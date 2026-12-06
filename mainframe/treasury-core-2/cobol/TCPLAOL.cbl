       IDENTIFICATION DIVISION.
       PROGRAM-ID.    TCPLAOL.
      *================================================================
      * TCPLAOL - PLACEMENT VALIDATION (TREASURY)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PLACEMRC.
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
           DISPLAY 'TCPLAOL READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PLACEM_01
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_02
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_03
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_04
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_05
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_06
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_07
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_08
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_09
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_10
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_11
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_12
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_13
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_14
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_15
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_16
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_17
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_18
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_19
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_20
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_21
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_22
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLACEM_23
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
