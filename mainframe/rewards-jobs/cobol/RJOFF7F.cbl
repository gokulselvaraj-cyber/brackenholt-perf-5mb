       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RJOFF7F.
      *================================================================
      * RJOFF7F - OFFER VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY OFFERRC.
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
           DISPLAY 'RJOFF7F READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * OFFER_01
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_02
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_03
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_04
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_05
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_06
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_07
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
