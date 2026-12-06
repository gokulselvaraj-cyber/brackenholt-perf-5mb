       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MPMOR05.
      *================================================================
      * MPMOR05 - MORTGAGECASE VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY MORTGARC.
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
           DISPLAY 'MPMOR05 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * MORTGA_01
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_02
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_03
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_04
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_05
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_06
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_07
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_08
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_09
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_10
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_11
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_12
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_13
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_14
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * MORTGA_15
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
