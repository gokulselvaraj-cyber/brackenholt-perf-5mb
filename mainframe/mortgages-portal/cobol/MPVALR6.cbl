       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MPVALR6.
      *================================================================
      * MPVALR6 - VALUATION VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY VALUATRC.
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
           DISPLAY 'MPVALR6 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * VALUAT_01
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_02
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_03
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_04
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_05
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_06
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_07
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_08
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_09
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_10
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_11
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_12
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_13
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_14
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_15
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
