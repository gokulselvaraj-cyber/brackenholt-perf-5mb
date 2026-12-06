       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ISPOLQZ.
      *================================================================
      * ISPOLQZ - POLICY VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY POLICYRC.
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
           DISPLAY 'ISPOLQZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * POLICY_01
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_02
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_03
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_04
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_05
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_06
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_07
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_08
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_09
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_10
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_11
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_12
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_13
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_14
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * POLICY_15
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
