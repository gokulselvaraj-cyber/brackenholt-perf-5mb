       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RJREDLG.
      *================================================================
      * RJREDLG - REDEMPTION VALIDATION (REWARDS)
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
           DISPLAY 'RJREDLG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REDEMP_01
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_02
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_03
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_04
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_05
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_06
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_07
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * REDEMP_08
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
