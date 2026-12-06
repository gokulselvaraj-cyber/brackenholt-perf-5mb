       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ROEXTBG.
      *================================================================
      * ROEXTBG - EXTRACT VALIDATION (REPORTING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY EXTRACRC.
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
           DISPLAY 'ROEXTBG READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * EXTRAC_01
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_02
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_03
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_04
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_05
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_06
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_07
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * EXTRAC_08
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
