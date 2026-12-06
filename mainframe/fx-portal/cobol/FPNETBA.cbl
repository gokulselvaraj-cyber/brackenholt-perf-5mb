       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FPNETBA.
      *================================================================
      * FPNETBA - NETTING VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY NETTINRC.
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
           DISPLAY 'FPNETBA READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * NETTIN_01
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_02
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_03
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_04
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_05
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_06
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_07
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_08
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_09
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_10
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_11
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_12
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_13
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_14
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_15
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_16
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_17
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_18
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_19
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_20
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_21
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_22
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * NETTIN_23
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
