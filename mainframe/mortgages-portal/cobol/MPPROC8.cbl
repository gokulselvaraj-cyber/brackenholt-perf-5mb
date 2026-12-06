       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MPPROC8.
      *================================================================
      * MPPROC8 - PRODUCT VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PRODUCRC.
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
           DISPLAY 'MPPROC8 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PRODUC_01
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_02
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_03
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_04
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_05
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_06
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_07
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_08
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_09
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_10
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_11
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_12
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_13
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_14
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_15
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_16
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_17
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_18
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_19
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_20
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_21
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_22
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PRODUC_23
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
