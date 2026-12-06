       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LEREPS2.
      *================================================================
      * LEREPS2 - REPAYMENT VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REPAYMRC.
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
           DISPLAY 'LEREPS2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REPAYM_01
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_02
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_03
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_04
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_05
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_06
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_07
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_08
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
