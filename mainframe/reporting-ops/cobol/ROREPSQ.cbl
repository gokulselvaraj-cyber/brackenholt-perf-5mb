       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ROREPSQ.
      *================================================================
      * ROREPSQ - REPORT VALIDATION (REPORTING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REPORTRC.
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
           DISPLAY 'ROREPSQ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REPORT_01
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_02
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_03
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_04
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_05
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_06
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_07
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_08
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_09
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_10
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_11
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_12
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_13
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_14
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_15
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_16
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_17
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_18
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_19
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_20
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_21
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_22
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPORT_23
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
