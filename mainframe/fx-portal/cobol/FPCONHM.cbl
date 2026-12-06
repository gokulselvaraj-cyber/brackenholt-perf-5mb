       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FPCONHM.
      *================================================================
      * FPCONHM - CONFIRMATION VALIDATION (FX)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CONFIRRC.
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
           DISPLAY 'FPCONHM READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CONFIR_01
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_02
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_03
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_04
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_05
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_06
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_07
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_08
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_09
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_10
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_11
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_12
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_13
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_14
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_15
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_16
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_17
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_18
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_19
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_20
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_21
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_22
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * CONFIR_23
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
