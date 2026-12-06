       IDENTIFICATION DIVISION.
       PROGRAM-ID.    OEINVM4.
      *================================================================
      * OEINVM4 - INVITATION VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY INVITARC.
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
           DISPLAY 'OEINVM4 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * INVITA_01
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_02
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_03
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_04
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_05
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_06
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_07
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_08
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_09
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_10
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_11
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_12
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_13
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_14
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_15
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_16
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_17
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_18
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_19
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_20
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_21
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_22
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
