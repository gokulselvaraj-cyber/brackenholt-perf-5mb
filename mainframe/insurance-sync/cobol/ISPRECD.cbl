       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ISPRECD.
      *================================================================
      * ISPRECD - PREMIUM VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PREMIURC.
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
           DISPLAY 'ISPRECD READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PREMIU_01
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_02
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_03
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_04
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_05
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_06
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_07
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * PREMIU_08
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
