       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ISBENEZ.
      *================================================================
      * ISBENEZ - BENEFICIARY VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY BENEFIRC.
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
           DISPLAY 'ISBENEZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * BENEFI_01
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_02
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_03
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_04
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_05
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_06
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_07
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * BENEFI_08
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
